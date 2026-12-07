# Progressive Software Development Project: Legal Records Manager

## Project Information
Student Name: Oscar Anaya<br>
Course: CSC 223 - Data Structures and Algorithms<br>
Professor: Emilia Butu<br>
Java Version: OpenJDK 21.0.12.1<br>
Github link: https://github.com/oscar-anaya/legal-records-manager<br>

### Current Status: 
11/11/2026 - Created initial project structure and README file. Minimum viable features not yet reached.<br>
11/22/2026 - Created classes for the Client and medical provider models, baseline parsing, JUnit tests and stress testing benchmark. Minimum viable features not yet reached.<br>
12/06/2026 - Created Dynamic Array Sequence Structure, ClientManager and ConsoleManager. The following features work: Display client list, Open Client details, Search Client, Add new Client/Medical Provider, Remove Client/Medical Provider. Minimum viable features not yet reached: missing the letter generating and Client sorting.<br>

---

## Project Proposal

### Project Domain:
Business workflow

### Project Statement: 
The proposed application will help legal assistants track clients in active Records phase and manage requests for pending medical records, using data obtained from a Filevine platform report representing client objects with respective pending medical provider objects. 

### Intended Users: 
Legal assistants in the medical records department

### User needs: 
- Track clients in medical records phase and the pending medical providers<br>
- Generate request letters in pdf format for billing, records or records and billing. Fax cover is optionally added to requests.<br>
- Generate a HIPAA for each request<br>

### Project value
With this application I intend to improve worker efficiency by facilitating the steps to generate a request. Currently, legal assistants need to generate a word document, edit it, convert it to pdf and combine it with HIPAA and/or fax cover. This application will significantly speed up the process by allowing the legal assistant to simply select the client, medical provider and letter type to generate the full packet.

### Primary Data:
#### Client objects. 
Attributes: Record received date, Client ID, Date of Accident, Client Full Name, Client Date of Birth, Client's Details: Social Security Number, Client Address Block, Project Phase, Phase Date, Project Hashtags.

#### Medical Provider Objects. 
Attributes: Records Received date, Provider Name, Ordered Date, Provider Address Block, Provider's Fax Number, Provider Email, Provider Notes

#### Request Type.
Billing, Records, or Records and Billing

#### Include Fax Cover: 
Yes, No

---

## Scope and Feature Plan

### Minimum Viable Features: 

- Display list of all clients in Records phase with pending medical providers, obtained from the Filevine report<br>
- Sort the list of clients by pending number of medical providers<br>
- Display pending medical provider objects for each client<br>
- Generate Request Letters for Billing, Records or Records and Billing for each provider<br>
- Generate and combine a Fax letter upon request<br>
- Generate and combine a HIPAA form<br>

### Optional enhancements:
- Print a .csv file with a list of the clients in records phase and pending number of medical providers. <br>
- Select the folder where the generated pdf packet will be saved, regardless of windows or linux<br>
- Search for a specific client, and/or search a provider to show all the client that contain the medical provider<br>

### Project Boundaries:

- No production deployment<br>
- No authentication system or user selection. The app will use the information for a single user<br>
- No use of real data. All data will be simulated/fake<br>
- No running from web server. The app will be local. <br>
- No dependency on a paid or unstable service. <br>
- For simplicity, the app will not be able to select the filevine report file. A sample report will be saved in the environment folder.<br>
- A HIPAA compliant app needs to track each user, client accessed and request generated. The scope of this app will not include a log. <br>

### Initial Success Criteria:

- Display a list of all clients in records phase with pending medical providers<br>
- I will be able to generate a request letter with HIPAA for a specific client and assigned medical provider<br>

---
## Domain Model

Below are the 3 most important objects in the project, representing its  domain model:

**Clients**<br>
The Client record represents Law Firm clients. Each Client record is unique, and identified by a clientID provided by Filevine. Its main purpose is to store client information and Medical Provider records. Its most important fields are: clientID, doa, name, dob, phase, phaseDate. The rest of fields may be populated blank by filevine, but these fields need to be present in order to organize the client lists and to generate letters. Its constructor validates the required fields named above to make sure they are not empty or null, and normalizes the rest to make sure they get converted to empty if null. There is also an overloaded constructor in order to initialize an empty medicalProviders list. The main operations are: getNumMedItems() –In order to obtain the count of medical providers, for purposes of arrangement, addMedProvdier(MedicalProvidere provider) – Updates the list of Medical Providers assigned to the Client, and the equals() method compares according to clientID. This class is a record, so all attributes are immutable except for the Medical Provider list, which needs to be updated. 

**Medical Providers**<br>
The Medical Provider record represents medical providers where a Client has received treatment, and their medical records and/or bills are outstanding.  These are not unique, since different copies of the same medical provider need to be created to differentiate ordered (Ordered Date) or notes fields for each client’s requests. Due to this fact, we need to create separate instances of this record and add them to each unique Client’s record. Its most important fields is name, so the constructor validates this field to make sure it’s not null or blank, and the rest to make sure they are not null. 
It most supports the Client class by holding medical provider information. The equals() method was left default, since any different medical provider attributes like different requests, address or notes may mean separate requests. This class is a record and immutable.

**RequestType**<br>
The RequestType enum’s main purpose is to define the three valid types of request letters supported by the application: BILLS, RECORDS, RECORDS_AND_BILLS. Its constructor assigns each constant a readable label, and the getDisplayLetterType() method returns the readable label. This class is an enum and immutable.

---
## Sequential Collection Role

The project stores Client records in the order received from the Filevine report. This logical order needs to be preserved by the ExcelParser and SimpleArray, since it makes it possible for the legal assistant to compare the program list to the Filevine report before sorting by more useful categories, such as phase date and number of medical providers with open requests.  The legal-records-manager application supports appending new Clients, in case requests need to be sent out for clients in different categories other than records, such as Confirmed Signed or Offer. However, this operation is expected to be infrequent, since the Client list must be synced with Filevine, so most of the Clients are added from parsing a new Filevine Report when the application is started. Removal of Clients whose records have been completed is also supported, in case the legal assistant needs this function.  Indexed access is supported and expected to be used frequently, since in order to print a records request, the Client record needs to be located by index and accessed. Replacement operation is also supported, in the situation a Client’s details need to be modified. The expectation is a workload of about 250 Clients. 

UML Diagram saved under Documentation

---
## Representation Decision and justification

The dynamically resized array structure was selected for storage of the domain objects, since it’s most efficient for creating a list where objects need to be frequently accessed by index at random intervals. Time complexity for this operation is constant, since the Client and Medical Provider objects can be accessed by index by the array structure, while the operation would need to traverse the sequence for a linked list structure, making it a linear n-complexity operation. Insertion and removal of clients and medical providers is not expected to be frequent, since there is no permanent storage; instead the Filevine report is expected be periodically updated. But, for occasional Client and MedicalProvider insertion, the dynamically resized array structure still works best, since these objects will be appended at the end to keep the order of the logical structure, and there would not be advantage either way for removal, since it would be a random location in the sequence and the complexity for both structures is linear for this operation due to the linked list traversing the sequence to create a new node, or the Simple Array list doing an iteration through the list to remove the gap left, by moving the remaining objects one spot to the left in the array. The dynamically resized array structure creates this efficiency at the cost of using additional memory to reserve empty reference slots up to the new expanded capacity and avoid iterating through the list each time a Client object is appended. However, this small cost in memory is worth the increased efficiency. The main limitations of using an array structure for this project, are that it has a fixed size, and also doesn’t contain a key like the hashmap structure, which is useful to compare Client IDs when adding new clients.  These limitations are overcome by adding the extra capacity I just mentioned; even though the sequence still needs to be traversed to close or create a gap, this operation is infrequent. Additionally, the hashmap key is most useful when parsing the Filevine report to avoid duplicating Clients with multiple pending medical providers. This is overcome by actually using a hashmap for the parsed objects, then converting it to a Simple Array, which will then be most useful for the more frequent operations of accessing Client objects and sorting the Client sequence.

---
## Representation invariants
**Domain Invariants (Client & MedicalProvider)**<br>
- Required fields are validated in the constructor to make sure they are not null or blank. Invalid fields are rejected with an IllegalArgumentException.<br>
- Optional fields are validated to make sure  they are not null by normalizing them to an empty strings. <br>
- CLient creates its own list of MedicalProvider objects in the constructor so it does not get corrupted by an external method. addMedProvider requires a nonnull provider is entered, and removeMedProvider throws IllegalStateException to make sure at least one medical provider remains in the list. If no providers, the Client needs to be removed. <br>

**SimpleArray Invariants**<br>
- Explicit-capacity constructor throws IllegalArgumentException if the entered capacity is less than 0. <br>
- get, set, add and remove methods throw and IndexOutOfBounds Exception if index is invalid. <br>
- add methods makes sure there is enough capacity in the backing array before adding a new object.<br>
- Ensures there is no stale references by nullfying all elements outside of the current list.<br>

**ClientManager**<br>
- throws IllegalArgumentException if input list is null when loading a new sequence.<br>
- throws IllegalArgumentException if attempting to add a new client and new  Client object is null, or if clientID is duplicate<br>
- getClient and removeClient throw IndexOutOfBoudnsException from the SimpleArray's get or remove methods respectively.<br>
- searchClientName throws an illegalArgumentException if user tries to search for a null or blank name<br>

---
## Implemented Project Operations
| Operation | Input | Result | State Change | Failure Behavior |
| :--- | :--- | :--- | :--- | :--- |
|addClient|Client|Client object appended at the<br>end of the sequence|Sequence size increases by one|Reject invalid Client object<br>according to domain policy|
|getClient|Index: int|Retrieve client object at<br>specified index position|None|Index out of bounds, or null at<br>specified position|
|removeClient|Index: int|Remove Client object from<br>the sequence|Sequence size decreases by<br>one|Index out of bounds, or null at<br>specified position|
|searchClientName|name: String|Produces a list of Client<br>objects containing the input<br>String|None|Blank or null input.<br>Client name not found after<br>traversing the full array|
|loadNewSequence|SimpleList<Client>|Clears Client sequence and<br>loads a new one from Client<br>Repository|Sequence size reduced to zero.<br>New sequence is generated|Client array is null, or invalid<br>according to domain policy|
|sortByClient|Void|Reorders Client sequence<br>according to name|Size remains the same but<br>logical order of the sequence is<br>changed|Since field is validated by the<br>constructor, only fails if sequence size<br>is zero|
|sortByPhaseDate|void|Reorders Client sequence<br>according to phase date|Size remains the same but<br>logical order of the sequence is<br>changed|Since field is validated by the<br>constructor, only fails if sequence size<br>is zero|
|sortByCount|void|Reorders Client sequence<br>according to number of<br>pending medical providers|Size remains the same but<br>logical order of the sequence is<br>changed|Since field is validated by the<br>constructor, only fails if sequence size<br>is zero|

---
## Testing strategy and results
### Logical Testing - Baseline Algorithm and JUnit Test Suite
A JUnit testing suite has been created with extensive testing of all project requirements, across the different Domain Suite, service, utility classes. Additionally, the BaselineTesting class has been created to perform extensive Junit testing on the base algorithm using the designated testing
framework. 

**SimpleArrayTest (16 Tests)**<br>
1. newListIsEmpty() — New collection is empty. <br>
2. appendPreservesOrder() — Append one element. Append several elements and preserve order. <br>
3. insertAtBeginningPreservesOrder() — Insert at the beginning. <br>
4. insertionInMiddlePreservesOrder() — Insert in the middle. <br>
5. insertAtCurrentSizeAppends() — Insert at the current size. <br>
6. setReturnsPreviousElement() — Replace an element and return the previous value. <br>
7. removeFirstReturnsElementAndUpdatesList() — Remove the first element. <br>
8. removeMiddleReturnsValueAndClosesGap() — Remove a middle element. <br>
9. removeFinalReturnsElementAndUpdatesList() — Remove the final element. <br>
10. indexOfReturnsFirstMatch() — Search returns the first matching index. Search returns -1 for a missing element. <br>
11. nullElementsAreSupported() — Null search and retrieval work correctly. <br>
12. clearCreatesReusableEmptyList() — Clear creates a reusable empty collection. <br>
13. invalidIndicesThrowException() — Invalid indices throw the required exception. Invariant validation test <br>
14. negativeInitialCapacityThrowsException() — Negative initial capacity throws IllegalArgumentException. Invariant validation test.. <br>
15. growthFromZeroCapacityExpandsAndPreservesOrder() — Growth from zero capacity (Array-specific test) <br>
16. appendTriggersResizing() — Append that triggers resizing; Order preservation after resizing; Multiple resizing events; Capacity remains at least as large as size (Array-specific test) <br>

**MedicalProviderTest (2 Tests)**<br>
17. testIllegalArgumentExceptionOnRequiredFields() — Tests null pointer exception on required fields <br>
18. testToStringAndNullFields() — Tests to make sure the null fields get normalized to an empty string. and also tests the toString() method <br>

**ClientTest (5 Tests)**<br>
19. testAddMedProvider() — Tests the methods addMedProvider. Also tests the getNumMedItems MedicalProvider counter. Also represents best-case scenario <br>
20. testMedProviderInputListPreservation() — Verifies input preservation: makes sure adding medical providers to a Client does not modify the original list used as input <br>
21. testIllegalArgumentExceptionOnRequiredFields() — Tests null pointer exception on required fields (hashtag field now accepts null value but is normalised to empty string instead of throwing exception) <br>
22. testWorstCaseScenario() — Representative worst-case stress test <br>
23. testNullProviderIsNotAddedToClient() — Tests a null provider won't be added to Client <br>

**ClientManagerTest (5 Tests)**<br>
24. newManagerStartsEmpty() — Tests to make sure a new ClientManager starts empty and throws error for invalid index access <br>
25. addClientPreservesOrder() — Tests to make sure order is preserved when appending new Clients <br>
26. addNullOrDuplicateClientThrowsException() — Tests to make sure exception is thrown for attempting to add a null or a duplicate client. <br>
27. removeClientPreservesOrder() — Tests to make sure removing one Client preserves the order of the rest of the sequence <br>
28. loadNewSequenceReplacesExistingClients() — Tests to make sure previous Clients are cleared before starting a new sequence <br>

**ExcelParserTest (1 Test)**<br>
29. testReadReport() — Tests the readReport() method: readReport() returns a List object rather than a Null; a Client list is generated from the FileVine report and it's not misread as being empty <br>

**BaselineTesting (7 Tests)**<br>
30. testNormalCase() — T-01: tests a normal successful case <br>
31. testDifferentNormalCase() — T-02: Tests a second normal case with different data <br>
32. testEmptyInput() — T-03: Tests an empty input (Filevine report contains 0 Clients) <br>
33. testSingleItemInput() — T-04: Tests a single Client input. Also tests to verify multiple Clients are not created when multiple pending Medical Providers share the same clientID <br>
34. testNoMatchInput() — T-05: Tests input with 0 matches (All medical records have received date) <br>
35. testUpperBoundary() — T-06: Tests upper boundary: 5000 Clients each with 20 Medical Providers <br>
36. testInvalidInput() — T-07: Tests invalid input (Filevine report does not exist) <br>

### Benchmark Performance Testing

In order to measure the performance of the Legal Records Manager application, a base algorithm selected to analyze the performance of the Legal Records Manager application was tested against multiple performance benchmark tests in order to measure how the complexity behaves as the n amount of data rows in the Filevine report increases in size.

In order to facilitate benchmark testing, the class StressReportGenerator was created in order to easily generate synthetic Filevine excel reports of different Client sizes. These reports assume each Client has a total of 20 Medical Providers, which is 4 times the usual average of 5 Medical Providers per Client at the Law Firm, as well as the usual benchmark used for personal injury law firms. The data rows are grouped sequentially according to each Client’s unique clientID, as is the case in the report generated by Filevine.

The reports were generated in the following Client sizes: 10, 100, 250 (The approximate caseload at the Law Firm), 1,000 (4x the approximate case load at the Law Firm), 5,000 Clients (20x the expected caseload). The upper boundary case of 5,000 Clients contains 100,000 rows of data to be parsed by the readReport(String) algorithm.

A total of 3 trials were performed for each input size to obtain an average algorithm execution time, measured in seconds. 

The following conditions remained constant during the trials:
- The tests will be performed on a Intel Core I7-9700K PC with 16 GB RAM, running on Linux Mint 21.3
- Java version 21 (OpenJDK 21.0.12.1) in IntelliJ IDEA 2024.3.4.1 (Ultimate Edition)
- The StressTestBenchmark class used for the performance tests warms up the JVM by running the 5,000-Client stress report 5
times.

Additionally, in order to identify bottlenecks in performance, the execution time of the readReport(String) and printExcelReport(List) methods used for the BaseLine Algorithm were measured independently. The goal of a total execution time of under 1 second for the usual case load of 250 Clients was reached. Due to the algorithm complexity following a tight asymptotic boundary of Big Theta(n), the expectation was that performance time would increase linearly as the data rows in the Filevine excel report increased in size. Results are recorded in the table below, and execution time is measured in seconds.<br>

|Input Size|Trial 1|Trial 2|Trial 3|Average|
| :--- | ---: | ---: | ---: | ---: |
|10 Clients<br>(200 rows)|readReport(): .01729 s<br>printExcelReport: .00012 s|readReport(): .01701 s <br>printExcelReport: .00012 s|readReport(): .01705 s<br>printExcelReport: .00024 s|readReport(): .01712 s<br>printExcelReport: .00016 s<br>Total: .01728 s|
|100 Clients<br>(2,000 rows)|readReport(): .11197 s<br>printExcelReport: .00126 s|readReport(): .11255 s<br>printExcelReport: .00124 s|readReport(): .13476 s<br>printExcelReport: .00122 s|readReport(): .11976 s<br>printExcelReport: .00124 s<br>Total: .12100 s|
|250 Clients<br>(5,000 rows)|readReport(): .36191 s<br>printExcelReport: .00276 s|readReport(): .35014 s<br>printExcelReport: .00282 s|readReport(): .37835 s<br>printExcelReport: .00309 s|readReport(): .36347 s<br>printExcelReport: .00289 s<br>Total: .36636 s|
|1,000 Clients<br>(20,000 rows)|readReport(): 1.1756 s<br>printExcelReport: .01122 s|readReport(): 1.0793 s<br>printExcelReport: .01134 s|readReport(): 1.2510 s<br>printExcelReport: .01134 s|readReport(): 1.1686 s<br>printExcelReport: .01163 s<br>Total: 1.1802 s|
|5,000 Clients<br>(100,000 rows)|readReport(): 6.1797 s<br>printExcelReport: .05576 s|readReport(): 6.2224 s<br>printExcelReport: .05166 s|readReport(): 5.9001 s<br>printExcelReport: .04968 s|readReport(): 6.1007 s<br>printExcelReport: .05237 s<br>Total: 6.1531 s|

---
## Complexity Analysis
|Operation|Expected Complexity|Explanation|
| :--- | :---: | :--- |
|addClient|O(n)|In order to verify whether the Client previously exists, the SimpleArray<br>contains() method traverses the sequence to attempt to locate the object.<br>If not found, the new Client is appended to the end of the list|
|getClient|O(1)|This is a constant complexity operation. The getClient() method uses the<br>get() method from SimpleArray to validate the index, then  accessing the<br>object by the SimpleArray index is also a constant complexity operation|
|removeClient|O(1)|Validates index and access the object via index. Constant complexity <br>operations. Additionally, traverses the sequence to move the other <br>elements to close the gap from the removed element.|
|searchClientName|O(n)|Validates string entered by the user, which is a constant complexity<br>operation. Then traverses the sequence to search for Client objects with<br>matching name.|
|loadNewSequence|O(n)|Traverses the sequence to nullify all objects, which is n complexity<br>operation, then reduces size to 0, which is constant complexity|

After the addition of a Dynamic Array Sequence Structure, as well as the ClientManager and ConsoleDriver classes, the milestone 2 baseline operation is retained since the additional operations have kept the same operational complexity. Therefore, as the list of clients grow, we can use it to analyze the performance of the application. 

--- 
## Current Limitations

**Data-source and Interface limitations**<br>
The application is limited to parsing the data from the Filevine-generated .xlsx report. In order to keep the application simple, it does not browse the system directories in order to find the report to be loaded, or to save the generated .pdfs. A dialogue to browse files and to save the generated .pdf may be added if there is enough time after reaching minimum product viability.

**Excluded features**<br>
- Filevine API integration: Due to the need for network authentication, this feature is outside the scope of this assignment and the data will be read from a .xlsx report generated by Filevine.<br>
- Web server/Cloud hosting: Due to HIPAA regulations, a server must be HIPAA-compliant and a contract needs to be signed with the Law Firm upper management. Due to this complexity, it falls outside of the scope of this assignment and the application will run locally on a personal computer<br>
- User authentication access and audit logging: Due to HIPAA regulations,  users accessing protected health information must be verified through some form of authentication. Additionally, user access of each Client’s medical records must be logged in the application in case it may need to be audited in the future. In order to keep the application simple, these features will be left out but need to be implemented before the application can be used for production.<br>

---
## Next Implementation steps
- Sorting methods<br>
- Letter generator<br>
- gui<br>

---
## Build and Execution Instructions

This project contains clean source files inside ('src/') and is structured to be imported directly into a standard Java Integrated Development Environment (IDE) configured for Java 21.

### Recommended Execution: Via IntelliJ IDEA
1. Open the Project: Launch IntelliJ IDEA, click Open, and select this unzipped project root folder.<br>
2. Verify Java Version: Ensure Project SDK/JDK is set to Java 21.0.12.1.<br>
3. Right-click on the main.java.edu.nova.csc223 package and select Build<br>
4. Right-click on the test.java.edu.nova.csc223 package and select Build<br>
5. If Intellij IDEA IDE does not automatically add the JUnit classpath: <br>
    - Click the little red  bulb on a Test and select "Add JUnit to classpath"<br>
    - The IDE will then resolve the standard JUnit 5 testing dependencies<br>
6. Select the JUnit test class you wish to run and click on Run<br>

### Execution via Terminal / Command Line
This approach assumes a standard java development environment with SDK Java 21 and Junit 5 libraries

1. Navigate to the directory containing the src folder with the source code. Do not enter the src folder<br>.
2. Compile the main application code: javac -d out src/main/java/edu/nova/csc223/*.java<br>
3. Compile teh test JUnit test suite: javac -d out -cp out src/test/java/edu/nova/csc223/*.java<br>
4. Execute the JUnit tests: java --class-path out --scan-class-path<br>

---
## Future Enhancements
- Add a removeMedicalProvider() method for the Client class, once the request has been received. Could accept index or MedicalProvider object and return the removedMedicalProviderObject or a boolean<br>
- scanDate(boolean) makes sure no future dates are entered<br>
---

## Responsible AI Use Disclosure
AI-assisted work: I have used Google Gemini as a technical tutor and review assistant while developing this project. Specifically, Gemini was used to:<br>
- Talk through data structure concepts and verify the Big-O time and space complexity of my Filevine parser, SimpleArray, and ClientManager classes.<br>
- Audit my UML class diagram, method signatures, documentation and README section structure against the Milestone rubric requirements.<br>
- Review JUnit test coverage for SimpleArray and ClientManager boundary and integration cases.<br>
- Brainstorm cleaner ways to develop and organize my classes and explain my design decisions in writing.<br><br>
All Java source code, custom data structures, JUnit test suites, benchmark scripts, UML diagrams, and written analyses were independently authored, compiled, executed, and verified by me, and I can trace and explain every class and design decision in this repository.<br>
