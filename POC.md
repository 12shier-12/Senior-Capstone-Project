# State POC — Order Actions Depend on Status

Suppose an online shop has one order, and the same three actions — pay, ship, cancel — are available in every status. The simplest version checks the status in every method:

```java
void pay() {
    if (status == PLACED) status = PAID;
    else throw new IllegalStateException("Cannot pay: " + status);
}
// ship() and cancel() repeat the same kind of status checks
```

## Move each status's rules into its own class

`Order` now holds one field, `state`, and each state class extends `OrderState`, overriding only the moves it allows.

```java
public class Order {
    private OrderState state = new PlacedState();
    public void pay()    { state.pay(this); }
    public void ship()   { state.ship(this); }
    public void cancel() { state.cancel(this); }
    void setState(OrderState s) { state = s; }
    public String getStatus() { return state.name(); }
}

public class PaidState extends OrderState {
    // pay() is not overridden: OrderState rejects it
    public void ship(Order o)   { o.setState(new ShippedState()); }
    public void cancel(Order o) { o.setState(new CancelledState()); }
    public String name()        { return "PAID"; }
}
```

Now the order code becomes:

```java
Order order = new Order();
order.ship();
```

## Output

```text
New order -> PLACED
Paid -> PAID
Shipped -> SHIPPED
Cancel after shipping -> rejected: Cannot cancel in SHIPPED
Cancelled -> CANCELLED
Pay after cancelling -> rejected: Cannot pay in CANCELLED
```

I completed the above with help from AI. Its name is DeepSeek.
