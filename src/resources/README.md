# Hoodie Shop

Coursework for Object Oriented Programming (5COSC018C).

## Product

Our product is a **hoodie**. The program is a Java console app where a customer designs their own hoodie, adds it to an order and pays for it.

## Main features

- Choose a hoodie type (pullover, zip-up or oversized), a colour and a size. Each type has its own price, and the bigger sizes cost a little more.
- Customise the hoodie with a front print, embroidered initials, fleece lining or thumb holes. Each one adds to the price.
- Undo the last customisation. Pressing undo again goes back one more step.
- A front print and embroidered initials can not be on the same hoodie, because they go in the same place on the chest. Each customisation can also be added only once.
- After every change the customer gets a notification with the new description and price of the hoodie.
- One order can hold several hoodies. The customer can view the order and remove a hoodie from it.
- At checkout the customer can choose to get SMS updates about the order. This is only an imitation, so the SMS is printed in the console.
- Payment imitation by card or cash. A card number must have 16 digits, and with cash the program shows the change.
- The order can be cancelled before it is paid.
- Wrong input does not crash the program. It explains what to type and asks again.

## Design patterns

### Creational pattern (Factory)

`HoodieFactory` creates the hoodie objects. The menu only tells the factory which type the customer picked, and the factory decides which class to create (`PulloverHoodie`, `ZipUpHoodie` or `OversizedHoodie`). The rest of the program works with the `Hoodie` interface and never calls `new PulloverHoodie(...)` itself. This keeps all the creation code in one place. If the shop starts selling a new type of hoodie, only the factory and the new class need to change.

### Structural pattern (Decorator)

Every customisation is a decorator. `HoodieDecorator` wraps a hoodie and adds one thing on top of it, and `PrintDecorator`, `EmbroideryDecorator`, `FleeceLiningDecorator` and `ThumbHolesDecorator` extend it. A decorator can wrap another decorator, so the customer can stack as many customisations as they want, in any order. Each decorator adds its own price and its own line to the description. Without this pattern we would need a separate class for every mix of options, like "pullover with a print and fleece lining", and that would grow very fast. It also makes undo easy, because `HoodieCustomiser` keeps the older versions of the hoodie in a stack and simply goes back to the previous one.

### Behavioural pattern (Observer)

The program has to tell the customer when a customisation is added and when the order is placed, so the Observer pattern is used for the notifications. `Subject` keeps a list of observers and sends them a message when something happens. `HoodieCustomiser` and `Order` both extend `Subject`. `ScreenNotifier` shows the message on the screen and `SmsNotifier` imitates an SMS. The order and the customiser do not need to know how the message is shown. The SMS observer is only added at checkout if the customer gives a phone number, which shows that a new way of notifying can be added without changing the order code.

## Where the OOP principles are used

- **Encapsulation.** All instance fields are private, and other classes use public methods to read or change them. For example `setColour()` checks the value before it is saved.
- **Inheritance.** `PulloverHoodie`, `ZipUpHoodie` and `OversizedHoodie` extend `BaseHoodie` and reuse its fields and methods. The four decorators extend `HoodieDecorator`. `Order` and `HoodieCustomiser` extend `Subject`.
- **Abstraction.** `Hoodie`, `Observer` and `PaymentMethod` are interfaces, and `BaseHoodie`, `HoodieDecorator` and `Subject` are abstract classes. The order and the menus only work with these types.
- **Polymorphism.** One `Hoodie` variable can hold a plain hoodie or a hoodie wrapped in many decorators, and `getPrice()` gives the right price for each one. A `PaymentMethod` variable can be a card or a cash payment, and `pay()` does the right thing for each.

## Git usernames and student IDs

| Git username | Student ID |
|---|---|
| shokhjakhon-dev | 00019963 |
| Imronbekdev (some commits show the name Imron Xoshimov) | 00020184 |

## Notes for the user

- Run `Main.java` in `src/com/hoodieshop`. The project needs Java 17 or newer.
- Type the number of an option and press Enter.
- All prices are in US dollars.
- The payment is only an imitation. No real money is taken, and any 16 digit card number works.
- The SMS is not really sent. It is printed in the console. The phone number should be an Uzbek mobile number, for example 90 123 45 67, with or without +998.
- The print text can be up to 15 characters and the initials up to 3 letters.
- After an order is paid or cancelled, a new order can be started.
- The class diagram is `class_diagram_19963_20184.png` in this folder.


