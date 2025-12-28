# Design Notes

## 1. Why ArrayList was used instead of Array

ArrayList was chosen over a normal array for the following reasons:

- **Dynamic size**: Arrays have a fixed size, while ArrayList can grow or shrink dynamically at runtime.
- **Ease of use**: ArrayList provides built-in methods like `add()`, `remove()`, and `contains()`, which reduce boilerplate code.
- **Better readability**: Code using ArrayList is more expressive and easier to maintain.
- **Real-world suitability**: In most business applications, the number of elements is not known beforehand.

Using ArrayList improves flexibility and reduces the chances of errors related to array size management.

---

## 2. Use of Static Members and Why

Static members were used in the following scenarios:

- **Constants**: Static `final` variables were used for values that should not change (e.g., configuration values).
- **Utility methods**: Helper or utility methods were made static because they do not depend on object state.
- **Shared data**: Static variables were used where a single shared copy was required across all instances.

### Benefits:
- Memory efficient (single copy shared)
- Easy access without object creation
- Clear intent that the data or behavior belongs to the class, not individual objects

---

## 3. Use of Inheritance and Its Benefits

Inheritance was used where a clear **"is-a" relationship** existed between classes.

### Example:
A base class defines common properties and behavior, while child classes extend it to add specific functionality.

### Benefits gained:
- **Code reuse**: Common logic is written once in the parent class.
- **Maintainability**: Changes in shared behavior can be made in one place.
- **Polymorphism**: Parent references can point to child objects, enabling flexible and extensible design.
- **Cleaner structure**: Logical hierarchy makes the system easier to understand.

Inheritance helped in organizing the code and adhering to object-oriented design principles.