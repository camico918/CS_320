## Reflection

### How can I ensure that my code, program, or software is functional and secure?

I can make my software more reliable by testing it against the requirements, not just checking that the happy path works. For the Contact service, I tested valid input, invalid input, and boundary values—for example, contact IDs at the 10-character limit and one character over. I also checked that phone numbers contain exactly 10 ASCII digits, rather than assuming that any character Java considers a digit is acceptable. On the service side, I tested cases such as duplicate IDs and rejected updates. A rejected update should not quietly change the contact, so I checked that the old value remained in place after an exception. These tests help catch functional problems and reduce the chance of accepting unexpected input. They are a useful starting point for security, though they do not replace dedicated security testing.

### How do I interpret user needs and incorporate them into a program?

I start by turning each requirement into something observable that I can test. For example, “the contact ID cannot be updated” means the ID should have no setter and should be stored in a `final` field. My `ContactTest` checks both. “Contact IDs must be unique” means the service should reject a duplicate without replacing the original contact, which I check with `assertSame(original, service.getContact("1"))`. I also consider what users would reasonably expect, such as a failed update leaving their existing information unchanged. If a requirement is unclear, I should ask for clarification rather than guess. That helps keep the program focused on what users actually need.

### How do I approach designing software?

I try to give each class a clear responsibility and avoid duplicating rules. The `Contact` class stores and validates contact information, while `ContactService` manages the collection of contacts and enforces unique IDs. The `validateText` helper keeps shared text-field checks in one place, and the constructor uses the setters so the same validation applies during creation and later updates. I also design with testability in mind: small methods and clear responsibilities make it easier to check each behavior independently. As the project grows, I would revisit design choices such as in-memory storage and consider needs like persistence, concurrency, and security.
