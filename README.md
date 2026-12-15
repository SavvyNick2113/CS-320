# CS 320: Software Testing, Automation, and Quality Assurance

**Nicholas Akers, Southern New Hampshire University**

This repository holds my work from CS 320: a contact service written in Java, its JUnit 5 tests, and a report on how I tested the full project.

## Files

| File | What it is |
| --- | --- |
| `Contact.java` | Stores one contact and checks every value before saving it |
| `ContactService.java` | Adds, deletes, and updates contacts by ID |
| `ContactTest.java` | 19 tests for the `Contact` class |
| `ContactServiceTest.java` | 16 tests for the `ContactService` class |
| Project Two report (Word) | Summary and reflections on my testing for all of Project One |

## Reflection

### How can I ensure that my code, program, or software is functional and secure?

I start with the requirements and test each rule with values that should pass and values that should fail. For example, a phone number must be exactly 10 digits, so I tested a null value, 9 digits, 11 digits, and 10-character values that had a letter or dashes in them. That last case matters because checking only the length would have let bad data in. The contact classes have 35 JUnit 5 tests, and Eclipse showed 100% coverage on both main classes.

For security, the program checks every value before saving it, blocks duplicate IDs, and does not allow an ID to change after the contact is created. These checks protect the data, but they are only a start. A finished product would also need things this project did not cover, such as user logins and security testing.

### How do I interpret user needs and incorporate them into a program?

I turn each need into a rule that the code can enforce and a test can check. For example, the customer needed every contact to have a unique ID that cannot be updated. In the code, that became a check that rejects duplicate IDs and an ID field that is final and has no setter. Then I wrote tests to prove that both rules work. Going one requirement at a time also makes it easy to look back and confirm that nothing was missed.

### How do I approach designing software?

I break the program into small parts that each have one job. `Contact` holds the data and checks the rules, while `ContactService` manages the group of contacts. The service updates a contact by calling the `Contact` setters, so the rules stay in one place and work the same way for new and updated contacts. I used this same layout for the task and appointment services in Project One, which kept the code consistent and easy to test.

I also think about how each part could fail. I have spent years troubleshooting computers and cars, and the same habit helps in software: check one part at a time, and do not assume something works until it has been tested.
