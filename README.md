# My Demo App — Appium + Kotlin Automation

Appium automation for the [Sauce Labs My Demo App (Android)](https://github.com/saucelabs/my-demo-app-android),
done as a take-home assignment for a Mobile Appium QA Engineer role.

`TEST_SCENARIOS.md` has the full planned test scenarios, `TEST_CASES.md` has
the detailed test cases. This README is about the approach, the project
layout, and how to actually run it.

## Approach

I picked two functionalities to focus on: **Login** and **Add to Cart**. They
go together naturally — you have to log in before you can buy anything — and
both have real logic worth checking, not just "does the screen open." I
scoped it to these two rather than trying to cover the whole app, since that
felt more realistic given the time I had. More on the reasoning in
`TEST_SCENARIOS.md`.

Two tests are automated, and each one is **independent**:

- `LoginTest` — logs in with valid credentials via the drawer menu (TC-01).
- `AddToCartTest` — logs in for itself first (own `@BeforeEach`), then adds
  the first catalog product to the cart with default options and checks the
  cart shows the right product, price, quantity, and total (TC-02).

`AddToCartTest` doesn't rely on `LoginTest` having run first — each test gets
itself to its own starting point, so they can run alone or in any order
without one leaking state into the other.

### Architecture: Page Object Model

```
src/test/kotlin/
├── base/
│   └── BaseTest.kt          — Appium driver setup/teardown, shared by all tests
├── pages/
│   ├── LoginPage.kt
│   ├── CatalogPage.kt
│   ├── ProductDetailPage.kt
│   └── CartPage.kt
└── tests/
    ├── LoginTest.kt
    └── AddToCartTest.kt
```

Page objects hold the locators and the actions for one screen each. The test
classes just describe what a user does and what should happen — no raw
locators in there. Mainly so that if the UI changes, I'd only need to fix one
page object instead of hunting through every test that touches that screen.

All the locators came from actually inspecting the running app with Appium
Inspector, not guesswork — there are a couple of comments in the page objects
flagging spots where that mattered (e.g. the drawer needing a scroll before
"Log In" is actually clickable).

### Tooling

| Tool | Purpose |
|---|---|
| Kotlin | Test language |
| Appium (Java client) | Mobile automation driver |
| UiAutomator2 | Underlying Android automation engine |
| JUnit 5 | Test framework/runner |
| AssertJ | Fluent assertions |
| Gradle (Kotlin DSL) | Build & dependency management |

## Prerequisites

1. **JDK 17+** with `JAVA_HOME` set.
2. **Node.js** (v20.19+, Appium 3.x needs it) and **Appium 3.x** installed
   globally, plus the UiAutomator2 driver:
   ```
   npm install -g appium
   appium driver install uiautomator2
   ```
3. **Android SDK** (comes with Android Studio), `ANDROID_HOME` set,
   `platform-tools`/`emulator` on `PATH`.
4. An **Android emulator or physical device** that shows up in `adb devices`.
5. The demo app APK — grab `mda-2.2.0-25.apk` (or similar) from the
   [releases page](https://github.com/saucelabs/my-demo-app-android/releases)
   and drop it in `apps/my-demo-app.apk` (make the `apps/` folder if it's not
   there).

## Running the tests

1. **Appium server**, in its own terminal, left running:
   ```
   appium
   ```

2. **Emulator running** (or a physical device with USB debugging on),
   check it shows up:
   ```
   adb devices
   ```

3. **Run from the project root**:
   ```
   ./gradlew test
   ```

   Or just one class:
   ```
   ./gradlew test --tests "tests.LoginTest"
   ./gradlew test --tests "tests.AddToCartTest"
   ```

   Both also run fine straight from IntelliJ — open the file, click the green
   run arrow next to the class or method.

4. Console shows pass/fail as it goes; a full HTML report lands at
   `build/reports/tests/test/index.html`.

## A note on the environment

Built and run against an Android Studio emulator on Windows — went with a
lighter AVD profile since my machine doesn't have a ton of RAM to spare. The
same setup in `BaseTest.kt` works against a physical device too, no code
changes needed — Appium/adb don't really care which one you point at, you
just need USB debugging on for the real device.

## What's not done yet

Only TC-01 and TC-02 are automated here. The rest of the scenarios in
`TEST_SCENARIOS.md` — the locked-out account, empty-field validation,
picking a specific color/quantity, multiple items in the cart, rating
persistence — are written up but not automated yet, mostly down to time.
They'd slot into the same page-object structure without much extra work.
