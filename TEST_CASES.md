# Test Cases

Detailed steps for the two scenarios I actually automated (full list of
planned scenarios is in `TEST_SCENARIOS.md`). Each one maps to the matching
automated test in `src/test/kotlin`.

---

## TC-01 — Login with valid credentials (drawer menu)

**Maps to:** Scenario A · `LoginTest.loginWithValidCredentials`

**Goal**
Make sure a user can log in with valid credentials through the drawer menu.

**Preconditions**
- App installed and launched.
- Not currently logged in (fresh state).

**Steps**
1. Open the drawer menu.
2. Tap **Login**.
3. Enter username `bod@example.com`.
4. Enter password `10203040`.
5. Tap **Login**.

**Expected Result**
- Navigates away from the login screen.
- Drawer now shows logged-in state ("Log Out" instead of "Login").
- No error shown.

**Note**
There's a pre-configured locked-out account (`alice@example.com` /
`10203040`) that's a perfect fit for Scenario C — no need to invent a fake
invalid login, the app already has a real failure case built in.

---

## TC-02 — Add a single item to the cart with default options

**Maps to:** Scenario E · `AddToCartTest.addSingleItemWithDefaults`

**Goal**
A logged-in user adds a product to the cart with default options (no
color/quantity changes) and it shows up correctly.

**Preconditions**
- Logs in on its own as part of test setup, using `bod@example.com` /
  `10203040` — doesn't depend on TC-01 having run first.
- On the product catalog screen.

**Steps**
1. Tap the first product in the list.
2. Note the name and price on the detail screen.
3. Tap **Add to Cart**, no changes to color/quantity.
4. Go to the cart.

**Expected Result**
- Cart has exactly one item.
- Name matches the product opened in step 1.
- Price matches what was noted in step 2.
- Quantity is 1.

---

## The rest

B, C, D (login) and F, G, H, I (add-to-cart) are written up at the overview
level in `TEST_SCENARIOS.md` but not turned into full test cases or
automated yet — ran out of time for this round. Same structure as above
would apply.
