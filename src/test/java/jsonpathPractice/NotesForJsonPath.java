package jsonpathPractice;

public class NotesForJsonPath {
    /*
    .findAll { condition }
Returns a list of all elements that match the condition.

🔹 2. .find { condition }
Returns the first element that matches the condition.

🔹 3. .collect { it.property }
Extracts a list of specific fields (like a map function).
List<String> allTitles = response.jsonPath().getList("books.collect { it.title }");


🔹 4. .title or .propertyName
Directly accesses nested properties.

List<String> titlesOver460 = response.jsonPath().getList("books.findAll { it.pages > 460 }.title");

🔹 5. .size()
Gets the number of elements in a list.

int bookCount = response.jsonPath().getInt("books.size()");

🔹 6. *.property
Alternative to collect, grabs all properties with shorthand.


🔹 7. .every { condition } / .any { condition }
every checks if all elements match a condition.

any checks if any element matches a condition.

boolean allOver200 = response.jsonPath().getBoolean("books.every { it.pages > 200 }");
boolean anyOver500 = response.jsonPath().getBoolean("books.any { it.pages > 500 }");

     */

}
