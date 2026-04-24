# CS 320 Portfolio — Software Testing, Automation, and Quality Assurance

This repository holds my portfolio submission for CS 320. It contains the Contact service from Project One (the full source and its JUnit tests) along with the summary and reflections from Project Two.

## Repository Contents

**Project One — Contact Service**
- `Contact.java` — the Contact domain object with field-level validation
- `ContactService.java` — in-memory service that manages a collection of Contacts
- `ContactTest.java` — JUnit tests covering every validation rule on Contact
- `ContactServiceTest.java` — JUnit tests covering add, delete, and the four update methods on ContactService
- `pom.xml` — Maven build file (JUnit 4.13.2, Java 8)

**Project Two — Summary and Reflections**
The reflection section below is the Project Two artifact.

## Running the Tests

From the project root:

```
mvn test
```

Maven compiles the sources and runs all JUnit tests.

## Reflection

### How can I ensure that my code, program, or software is functional and secure?

I treat input validation as the first line of defense. Every field in the Contact class is checked in both the constructor and its setter — null checks, length checks, and a regex for phone numbers — and every check throws `IllegalArgumentException` on bad input. I also mark fields `final` when the requirements say they shouldn't change after creation (like `contactId`), so the compiler enforces the rule instead of relying on me to remember.

On top of that, I prove the code works by writing unit tests for every validation path. Each test targets one rule: null inputs, boundary lengths (one over the limit, one at the limit, one under), and happy paths. If I change the code later, the tests will tell me if I broke something. One thing I took away from this course is that high code coverage isn't the same as testing well — the inputs need to actually exercise the edge cases the requirements care about, not just trip every line.

For security, keeping the attack surface small also helps. `ContactService` only exposes the operations the spec asks for. The `getContact` helper is private, so outside code can't pull the live Contact out of the map and mutate its fields directly — all changes have to go through the setters, which revalidate.

### How do I interpret user needs and incorporate them into a program?

I start by listing every requirement as a concrete rule. For the contact service that meant pulling out things like "contactId must be non-null and at most 10 characters, not updatable" and "phone must be exactly 10 digits." Each rule becomes a line of validation code plus at least one test that proves the rule holds.

When a requirement is ambiguous, I pick the stricter interpretation and note the choice. The phone requirement, for example, could be read as "any 10-character string" or "exactly 10 numeric digits." I chose the stricter reading with the regex `\d{10}`, because it's safer and easier to loosen later if the requirement turns out to be more permissive than I thought.

Writing tests alongside the code also forces me to read the requirements more carefully — I can't write a test that says "too-long name throws" without first deciding exactly where the boundary is. The tests end up doubling as documentation of the rules.

### How do I approach designing software?

I work from the data outward. The Contact class is the core: it owns its own invariants, validates its own fields, and doesn't depend on anything else. Once the domain object is solid, the service layer is mostly plumbing — a `HashMap` for O(1) lookup by ID, a method each for add/delete/update, and a small private helper to centralize the "not found" check.

I try to keep rules in a single place. The setters validate; the update methods in `ContactService` just call those setters. If a requirement ever changes — say, last names grow to 15 characters — I edit one spot instead of hunting for duplicated checks.

I also write tests alongside the code rather than after. Writing a test first makes me think about the interface before the implementation, and it catches small mistakes (a setter assigning the wrong field, a check with the comparison backwards) before the bug gets buried under more code.

Finally, I keep the public API as small as the requirements allow. If the spec doesn't explicitly ask for an operation, I default to private. That's how `getContact` stayed internal to `ContactService` — no outside caller needed it, and the tests work fine against the public surface on its own.
