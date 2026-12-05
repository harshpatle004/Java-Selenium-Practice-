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

## 2. Data Types

A data type specifies the type of data that a
variable can store.

### 2.1 Primitive Data Types

Java has 8 primitive data types.

| Data Type | Size | Example |
|-----------|------|---------|
| byte | 1 byte | 10 |
| short | 2 bytes | 1000 |
| int | 4 bytes | 10000 |
| long | 8 bytes | 100000L |
| float | 4 bytes | 10.5f |
| double | 8 bytes | 10.55 |
| char | 2 bytes | 'A' |
| boolean | JVM-dependent | true |

```java
int age = 21;
float price = 10.5f;
char grade = 'A';
boolean isActive = true;
```

### 2.2 Non-Primitive Data Types

Non-primitive data types store references to objects.

Examples:
- String
- Array
- Class
- Interface

```java
String name = "Harsh";
int[] numbers = {10, 20, 30};
```

**Note:** Primitive variables store values directly,
while non-primitive variables store references to objects.

---

