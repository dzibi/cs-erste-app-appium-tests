# Test Scenario Overview

## Scope

I focused on two functionalities for this:

1. **Login** — needed before checkout, and there are actually two ways into
   it: the left-hand drawer menu, or getting prompted after opening the cart.
2. **Add to Cart** — the main product flow: picking a color, quantity,
   rating, and adding a product to the cart.

I picked these two together because they form one realistic journey — you
have to log in before you can buy anything — and each one has real logic
worth checking (credential validation and session state for login, multiple
inputs and a state change for add-to-cart), without being more than I could
reasonably cover in the time I had.

Not covering this round: full checkout/payment, catalog sorting, and the
side-menu demo features (WebView, QR scanner, geolocation, drawing, etc.) —
those read more like SDK feature showcases than actual app functionality.

## Planned Scenarios

### Login

**A — Log in with valid credentials via the drawer menu**
The baseline happy path: open the drawer, enter the test credentials, end up
logged in.

**B — Log in with valid credentials triggered from the cart**
The second entry point should behave the same way — opening the cart while
not logged in prompts a login, and a successful one drops you back at the
cart rather than somewhere unexpected.

**C — Log in with a locked-out account**
The app ships a pre-configured locked-out account (`alice@example.com`) —
good chance to confirm it's actually rejected with a clear error, not just
silently denied.

**D — Attempt login with an empty field**
Basic validation check: leaving username and/or password blank should get
blocked with some feedback, not just fail silently or crash.

### Add to Cart

**E — Add a single item to the cart with default options**
Open a product, don't touch any options, add it, check it shows up in the
cart with the right name and price.

**F — Add an item with a specific color and quantity selection**
Make sure whatever you actually pick (color, quantity) is what ends up in
the cart line item, not just whatever the defaults were.

**G — Verify cart totals update correctly after adding an item**
Quantity and price in the cart should match what was selected on the product
screen, and the total should add up correctly too.

**H — Add multiple different items to the cart**
Cart should hold more than one product at once, and each line item should
stay correct on its own — no merging or overwriting between items.

**I — Rate a product and confirm the rating is retained**
A star rating given on product detail shouldn't just vanish if you navigate
away and come back, or after adding the item to cart.

## Automation Coverage

Scenario **A** (login via drawer) and Scenario **E** (add a single item,
default options) are the two I actually automated — the happy-path case for
each.

Both are **independent, isolated tests** — E logs in for itself rather than
assuming A already ran. That way either one can run on its own or in any
order without leaking state into the other.

The rest of the scenarios aren't automated yet but would slot into the same
structure (see `README.md`).
