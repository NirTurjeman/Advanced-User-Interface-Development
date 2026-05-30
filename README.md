# PartDesk Android Assignment

PartDesk is a simple warehouse parts ordering system built as an Android Studio project in Kotlin. It contains two separate applications that share UI helpers, models, repository data, and business logic through a common Android Library module.

## Module Structure

- `common` - Android Library module used by both apps.
- `requesterApp` - Android application for employees who create parts orders.
- `warehouseApp` - Android application for warehouse workers who view and update orders.

## Common Module

The `common` module contains shared code:

- `BaseActivity` - an abstract activity that extends `AppCompatActivity` and provides shared `showMessage(...)` and `setScreenTitle(...)` helpers.
- Models - `Part`, `Order`, `OrderItem`, and `User`.
- Enum - `OrderStatus` with `NEW`, `IN_PROGRESS`, `READY`, and `COLLECTED`.
- `PartsRepository` - an in-memory repository with demo parts, demo users, and demo orders.
- `OrderManager` - shared business logic for creating orders, reading orders, updating order statuses, formatting status text, and counting order items.
- Utility functions - empty field validation and readable order status text.

Both application modules depend on `common`, and their activities inherit from `BaseActivity`.

Examples of shared module use:

- `requesterApp` creates orders through `OrderManager.createOrder(...)`.
- `requesterApp` reads the requester's order list through `OrderManager.getOrdersForRequester(...)`.
- `warehouseApp` reads all orders through `OrderManager.getAllOrders()`.
- `warehouseApp` updates order statuses through `OrderManager.updateOrderStatus(...)`.
- Both apps use `OrderManager.getStatusDisplayText(...)` when showing statuses.
- Both apps inherit from `BaseActivity` and use its shared screen title and toast message helpers.

## Requester App

The requester app is for employees who need parts.

Screens:

- `MainRequesterActivity` - shows available parts in a `RecyclerView`, lets the user select parts, and creates a new order through `OrderManager`.
- `MyOrdersActivity` - shows orders created by the demo requester with order number, item count, and status.

## Warehouse App

The warehouse app is for warehouse workers.

Screens:

- `MainWarehouseActivity` - shows all orders from `OrderManager` with order number, requester name, item count, and status.
- `OrderDetailsActivity` - shows ordered parts and lets the worker mark the order as in progress, ready, or collected through `OrderManager`.

## Demo Video

The project demonstration video is included in the repository:

[Screen Recording 2026-05-30 at 20.45.54.mov](<Screen Recording 2026-05-30 at 20.45.54.mov>)

## Running the Apps

Open the project in Android Studio and let Gradle sync.

To run the requester app:

1. Select the `requesterApp` run configuration.
2. Choose an emulator or Android device.
3. Click Run.

To run the warehouse app:

1. Select the `warehouseApp` run configuration.
2. Choose an emulator or Android device.
3. Click Run.

No backend, Firebase, login, or database is required. All data is stored in memory and resets when the app process restarts.

## Data Note

The project uses in-memory demo data. Since `requesterApp` and `warehouseApp` are separate Android applications running in separate processes, newly created orders in `requesterApp` are not persisted or shared with `warehouseApp`. For this assignment, both apps demonstrate shared code and business logic through the `common` module.
