## How It Works
1. Fetch sports list from Leon API
2. Filter selected sports (Football, Tennis, Ice Hockey, Basketball)
3. Extract top leagues
4. For each league:
   - Fetch events by league_id
   - Filter open events
   - Sort by kickoff time
   - Take first 2 events
5. Print results to console

---

## Multitheading
The application uses `ExecutorService` with fixed thread pool of **3 threads**,  
as required by the assignment.

Each league is processed asynchronously.

---

## How to Run

### Build
`mvn clean package`

### Run
`mvn -q exec:java -Dexec.mainClass=org.example.Main` 

