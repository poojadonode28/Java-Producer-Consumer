# Producer-Consumer Problem in Java

A Java implementation of the classic Producer-Consumer problem using multithreading, synchronization, inter-thread communication, and the Java Concurrency API.

## Overview

The Producer-Consumer problem is a classic concurrency problem where multiple threads share a bounded buffer.

- **Producer:** Generates data and inserts it into the shared queue.
- **Consumer:** Retrieves and processes data from the shared queue.
- **Shared Buffer:** Stores data with a fixed capacity.
- **Thread Safety:** Ensures safe concurrent access to shared resources.

The producer waits when the buffer is full, and the consumer waits when the buffer is empty.

## Implementations

This repository demonstrates two approaches:

### 1. Using synchronized, wait() and notifyAll()

Manual implementation of thread synchronization using Java's intrinsic locking mechanism.

- Uses `LinkedList` as a shared queue.
- Uses `synchronized` to ensure mutual exclusion.
- Uses `wait()` to release the monitor lock and suspend execution.
- Uses `notifyAll()` to notify waiting threads.
- Implements bounded buffer capacity.
- Handles thread interruption.

### 2. Using BlockingQueue

Modern implementation using Java's built-in concurrency utilities.

- Uses `ArrayBlockingQueue` with a fixed capacity.
- Uses `put()` to insert elements.
- Uses `take()` to retrieve elements.
- Provides built-in thread safety.
- Eliminates manual synchronization and notification handling.

## Project Structure

| File | Description |
|---|---|
| `ProducerConsumerNotifyAndWait.java` | Shared buffer implementation using synchronized, wait and notifyAll |
| `ProducerConsumerMain.java` | Executes the manual synchronization implementation |
| `ProducerConsumerUsingBlockingQueue.java` | Implementation using BlockingQueue |

## Implementation Comparison

| Feature | Wait and NotifyAll | BlockingQueue |
|---|---|---|
| Synchronization | Manual | Built-in |
| Thread safety | Synchronized methods | Built-in locking |
| Waiting mechanism | wait() | put() and take() |
| Notification | notifyAll() | Automatic |
| Queue implementation | LinkedList | ArrayBlockingQueue |
| Bounded capacity | Manual | Built-in |
| Code complexity | Higher | Lower |
| Production preference | Specialized requirements | Generally recommended |

## Concurrency Concepts Covered

- Java Multithreading
- Thread Synchronization
- Intrinsic Locks
- Inter-thread Communication
- Race Condition Prevention
- Thread Interruption
- Mutual Exclusion
- BlockingQueue
- Bounded Buffer
- Backpressure
- Thread Safety

## Sample Output

```text
Producer: 0
Consumer: 0
Producer: 1
Consumer: 1
Producer: 2
Consumer: 2
Producer: 3
Consumer: 3
...
Producer: 9
Consumer: 9
```

The actual execution order may vary depending on thread scheduling.

## Getting Started

### Prerequisites

- Java 21 or compatible JDK
- IntelliJ IDEA or any Java IDE
- Git

### Clone the Repository

```bash
git clone https://github.com/poojadonode28/Java-Producer-Consumer.git

cd Java-Producer-Consumer
```

### Run the Application

Open the project in IntelliJ IDEA and execute either of the following classes:

- `ProducerConsumerMain.java`
- `ProducerConsumerUsingBlockingQueue.java`

No external dependencies are required.

## Complexity Analysis

| Operation | Time Complexity |
|---|---|
| Produce | O(1) |
| Consume | O(1) |

The time complexity excludes thread waiting and lock acquisition time.

**Space Complexity:** O(N), where N is the configured buffer capacity.


## Real-World Use Cases

- Asynchronous task processing
- Background job execution
- Event-driven systems
- Logging pipelines
- Message processing systems
- Thread pool task queues
- Data processing pipelines

## Future Enhancements

- Multiple producers and consumers
- ExecutorService implementation
- ReentrantLock and Condition implementation
- Graceful shutdown using poison pills
- Java 21 virtual threads
- Unit and concurrency tests

## Technology Stack

- Java 21
- Java Collections Framework
- Java Concurrency API
- IntelliJ IDEA
- Git and GitHub

## Author

[Pooja Donode](https://github.com/poojadonode28)

Built as part of Java concurrency and software engineering interview preparation.
