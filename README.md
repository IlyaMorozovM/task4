# task4
Code review (part 2):
SQL Injection:
The current approach of building SQL queries by concatenating user input (userId) is unsafe and exposes the application to SQL injection attacks. It’s better to use PreparedStatement with parameters to prevent this.

Resource Management:
Database resources like Connection, Statement, and ResultSet are closed manually. If an exception occurs before closing, this can lead to resource leaks. Using try-with-resources is a safer and cleaner way to handle this.

Error Handling:
Errors are only logged to the console and not communicated back to the client. It would be better to set appropriate HTTP status codes and return meaningful error messages in the response.

Constant Modification:
There’s an attempt to modify a static final field (DB_URL), which isn’t allowed in Java and will cause a compilation error.

Input Validation:
The code checks username.length() before verifying if username is null, which could result in a NullPointerException. It’s important to check for null or empty values first.

HTTP Status Codes:
The code returns HTTP 500 for validation errors, but HTTP 400 (Bad Request) would be more appropriate for client-side input issues.
