# Time-Based Discounts — Unit Testing with JUnit and jMock

A software-testing project with two parts:

1. **Black-box unit tests for JFreeChart's `Year` class**, covering constructors, navigation, parsing, comparison, equality, hashing and millisecond calculations, including the edges of the valid range (−9999 to 9999).
2. **A seasonal discount system**, designed for testability with dependency injection and tested in isolation by **mocking** its dependency with **jMock**.

**28 tests, all passing.**

## The Discount System

```
DiscountManager ──uses──▶ IDiscountCalculator ◀──implements── DiscountCalculator
                                                               (backed by JFreeChart's Week)
```

| Rule | Result |
|---|---|
| Not discount season | Full price |
| Discount season, special week (week 26) | 20% off |
| Discount season, even week | 7% off |
| Discount season, odd week | 5% off |

`DiscountManager` depends only on the `IDiscountCalculator` interface, so its tests replace the real calculator with a **jMock mock**. They check both the returned price and the exact calls (for example, that the calculator isn't called at all outside discount season).

## Test Suites

| Suite | Tests | What it covers |
|---|---|---|
| `YearTest` | 21 | Constructors (default, year, time zone), `previous()` / `next()` including the range limits, serial index, first/last millisecond, `equals` / `hashCode`, `compareTo`, `toString`, `parseYear` (valid and invalid input) |
| `DiscountCalculatorTest` | 4 | Special-week detection and even/odd week percentages, using real `Week` objects |
| `DiscountManagerTest` | 3 | Price calculation in every branch, with a mocked `IDiscountCalculator` and verified interactions |

## Run the Tests

All dependencies are included in `JFree/lib/` (JUnit 4.13, jMock 2.12, Hamcrest, JFreeChart 1.5.3, JCommon).

```bash
cd JFree
javac -cp "lib/*" -d out src/JFree/*.java src/test/*.java
java  -cp "out:lib/*" org.junit.runner.JUnitCore test.YearTest test.DiscountCalculatorTest test.DiscountManagerTest
```

On Windows, use `;` instead of `:` in the classpath (`"out;lib/*"`).

```
OK (28 tests)
```

## Tech Stack

Java · JUnit 4 · jMock 2 · Hamcrest · JFreeChart
