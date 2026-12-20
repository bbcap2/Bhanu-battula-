const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_e5m_123";
const BOB_UID = "bob_e5m_456";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function validProfilePayload(uid, overrides = {}) {
  const past = new Date(Date.now() - 5000);
  return {
    userId: uid,
    displayName: "Aarav Sharma",
    nativeLanguage: "HI",
    proficiencyLevel: "BEGINNER",
    dailyGoalMinutes: 5,
    streakDays: 0,
    longestStreak: 0,
    totalXp: 0,
    totalMinutesLearned: 0,
    planTier: "FREE",
    createdAt: past,
    updatedAt: past,
    ...overrides,
  };
}

function validLessonProgressPayload(uid, lessonId, overrides = {}) {
  const past = new Date(Date.now() - 5000);
  return {
    userId: uid,
    lessonId,
    completed: true,
    bestScore: 100,
    attempts: 1,
    minutesSpent: 5,
    createdAt: past,
    updatedAt: past,
    ...overrides,
  };
}

function validSavedPhrasePayload(uid, phraseId, overrides = {}) {
  const past = new Date(Date.now() - 5000);
  return {
    userId: uid,
    phraseId,
    lessonId: "greetings_intro",
    englishText: "Could you please help me?",
    phonetic: "kud yoo pleez help mee",
    nativeLanguage: "TE",
    nativeTranslation: "దయచేసి నాకు సహాయం చేయగలరా?",
    masteryLevel: 1,
    createdAt: past,
    updatedAt: past,
    ...overrides,
  };
}

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated users cannot read or write any E5M collection", async () => {
  const unauth = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauth.collection("users").doc(ALICE_UID).get());
  await assertFails(
    unauth.collection("users").doc(ALICE_UID).set(validProfilePayload(ALICE_UID))
  );
  await assertFails(
    unauth.collection("users").doc(ALICE_UID).collection("lesson_progress").get()
  );
  await assertFails(
    unauth.collection("users").doc(ALICE_UID).collection("saved_phrases").get()
  );
});

test("UserProfile: owner can create FREE profile and update prefs/stats; cannot self-upgrade planTier or spoof identity", async () => {
  const alice = testEnv.authenticatedContext(ALICE_UID).firestore();
  const profileRef = alice.collection("users").doc(ALICE_UID);

  // Create valid FREE profile (no @DocumentId `id` field, no null optional field)
  await assertSucceeds(profileRef.set(validProfilePayload(ALICE_UID)));

  // Reject listing /users
  await assertFails(alice.collection("users").get());

  // Update preferences
  await assertSucceeds(
    profileRef.update({
      nativeLanguage: "TA",
      proficiencyLevel: "ELEMENTARY",
      dailyGoalMinutes: 10,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Update streak & XP stats
  await assertSucceeds(
    profileRef.update({
      streakDays: 1,
      longestStreak: 1,
      totalXp: 50,
      totalMinutesLearned: 5,
      lastPracticeDate: "2026-12-19",
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject client self-escalation to PREMIUM
  await assertFails(
    profileRef.update({
      planTier: "PREMIUM",
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject creating a profile directly as PREMIUM
  const bob = testEnv.authenticatedContext(BOB_UID).firestore();
  await assertFails(
    bob.collection("users").doc(BOB_UID).set(validProfilePayload(BOB_UID, { planTier: "PREMIUM" }))
  );

  // Reject ghost field
  await assertFails(
    profileRef.update({
      nativeLanguage: "KN",
      isAdmin: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject future timestamp
  await assertFails(
    profileRef.update({
      nativeLanguage: "ML",
      updatedAt: new Date(Date.now() + 60000),
    })
  );

  // Reject invalid language code
  await assertFails(
    profileRef.update({
      nativeLanguage: "FR",
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject cross-user profile read/write
  await assertFails(bob.collection("users").doc(ALICE_UID).get());
  await assertFails(
    bob.collection("users").doc(ALICE_UID).update({
      displayName: "Hijacked",
      updatedAt: new Date(Date.now() - 1000),
    })
  );
});

test("UserProfile: rejects immutable createdAt mutation and extra id field on create", async () => {
  const alice = testEnv.authenticatedContext(ALICE_UID).firestore();
  await assertFails(
    alice.collection("users").doc(ALICE_UID).set(
      validProfilePayload(ALICE_UID, { id: ALICE_UID })
    )
  );
  await assertSucceeds(
    alice.collection("users").doc(ALICE_UID).set(validProfilePayload(ALICE_UID))
  );
  await assertFails(
    alice.collection("users").doc(ALICE_UID).update({
      createdAt: new Date(Date.now() - 200),
      updatedAt: new Date(Date.now() - 200),
    })
  );
});

test("LessonProgress: owner can create, list, and monotonically update progress; cross-user denied", async () => {
  const alice = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bob = testEnv.authenticatedContext(BOB_UID).firestore();
  const progressRef = alice
    .collection("users")
    .doc(ALICE_UID)
    .collection("lesson_progress")
    .doc("greetings_intro");

  await assertSucceeds(
    progressRef.set(validLessonProgressPayload(ALICE_UID, "greetings_intro", { bestScore: 67 }))
  );

  // List query matching Kotlin repository (unfiltered subcollection under owner uid)
  await assertSucceeds(
    alice.collection("users").doc(ALICE_UID).collection("lesson_progress").get()
  );

  // Monotonic update succeeds
  await assertSucceeds(
    progressRef.update({
      completed: true,
      bestScore: 100,
      attempts: 2,
      minutesSpent: 10,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Decreasing bestScore fails
  await assertFails(
    progressRef.update({
      bestScore: 50,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Cross-user read/list/write denied
  await assertFails(
    bob.collection("users").doc(ALICE_UID).collection("lesson_progress").get()
  );
  await assertFails(
    bob
      .collection("users")
      .doc(ALICE_UID)
      .collection("lesson_progress")
      .doc("greetings_intro")
      .get()
  );
});

test("SavedPhrase: owner can create, list, update mastery/translation, and delete; cross-user denied", async () => {
  const alice = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bob = testEnv.authenticatedContext(BOB_UID).firestore();
  const phraseRef = alice
    .collection("users")
    .doc(ALICE_UID)
    .collection("saved_phrases")
    .doc("greetings_01");

  await assertSucceeds(
    phraseRef.set(validSavedPhrasePayload(ALICE_UID, "greetings_01"))
  );

  // List matches Kotlin repository
  await assertSucceeds(
    alice.collection("users").doc(ALICE_UID).collection("saved_phrases").get()
  );

  // Update mastery level
  await assertSucceeds(
    phraseRef.update({
      masteryLevel: 4,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject out-of-range mastery level
  await assertFails(
    phraseRef.update({
      masteryLevel: 6,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Update native translation when switching app language
  await assertSucceeds(
    phraseRef.update({
      nativeLanguage: "BN",
      nativeTranslation: "আপনি কি দয়া করে আমাকে সাহায্য করতে পারবেন?",
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Cross-user denied
  await assertFails(
    bob.collection("users").doc(ALICE_UID).collection("saved_phrases").get()
  );
  await assertFails(
    bob.collection("users").doc(ALICE_UID).collection("saved_phrases").doc("greetings_01").delete()
  );

  // Owner delete succeeds
  await assertSucceeds(phraseRef.delete());
});
