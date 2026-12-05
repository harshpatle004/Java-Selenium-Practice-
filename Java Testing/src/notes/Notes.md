# Java Notes

## 1. Variables

A variable is a named memory location where data is stored.

Memory allocation and deallocation are managed by
the JVM (Java Virtual Machine).

### Types of Variables

### 1.1 Local Variable

A variable declared inside a method or block is
known as a local variable.

- Scope: Within the declared method or block.
- Memory Allocation: During method or block execution.
- Lifetime: Until execution leaves its scope.

```java
class Demo {
    void show() {
        int a = 10; // Local variable
    }
}
```

### 1.2 Instance Variable

A variable declared inside a class but outside any
method or block, without the static keyword, is
known as an instance variable.

- Belongs to: An individual object.
- Memory Allocation: When an object is created.
- Memory Deallocation: When the object is garbage collected.

```java
class Demo {
    int a = 10; // Instance variable
}
```

### 1.3 Static Variable

A variable declared inside a class but outside any
method or block, with the static keyword, is
known as a static variable.

- Belongs to: The class.
- Memory Allocation: During class preparation.
- Memory Deallocation: Associated with class unloading.

```java
class Demo {
    static int a = 10; // Static variable
}
```

**Note:** Static variables are created only once per
loaded class and shared among all its objects.

---
