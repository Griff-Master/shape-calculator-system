🤖 Shape Calculator System (Java oop Project)

---
📌 project overview:
A shape Calculator  system that support multiple shapes
and allow each shape to calculate its own area and perimeter while still being processed through a
common parent type.

----

🛠️ Abstract class

Shape is abstract because:

- It defines a shared design
- Forces all shapes to implement calculateArea() and calculatePerimeter()
- Prevents meaningless object creation like new Shape()

---

💠Method Overriding (Runtime Polymorphism)

- Each subclass (Circle, Rectangle, Triangle, Square) replaces the abstract methods.
- The correct method is chosen at runtime depending on the object type.

---

💠 Method Overloading (Compile-Time Polymorphism)

In ShapeCalculator, multiple methods have:
- Same name
- Different parameters
- Compiler decides which one to use before execution

---

💠 Dynamic Method Dispatch

Happens here:

for (Shape shape : shapes) {

- shape.calculateArea();
- shape.caculatePerimeter();

}
- Even though reference type is Shape, Java calls the actual object's method.

---

🧠 Reflection Questions

1. Why is overriding runtime polymorphism?

    - Because the method that runs is chosen at runtime based on the object type, not the reference type.

2. Why is overloading compile-time polymorphism?

    - Because the compiler decides which method to use based on parameters before the program runs.

3. Where does dynamic dispatch happen?

    - In the loop where `Shape` references call `calculateArea()` and `calculatePerimeter()`.

4. How does this design help with more shapes?

    - New shapes can be added by extending `Shape` without changing existing code.

---

📷 Screenshot Evidence

![Screenshot1](image/Screenshot.png)

---
👤 Author

Griffins Kyei

---