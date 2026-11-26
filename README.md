# ScoreGate

A client–server student result lookup built with Java TCP sockets.

The client asks for a USN (University Seat Number) and sends it to the server. The server finds that student in `marks.txt`, works out their total, percentage, SGPA and pass/fail result, and sends it back.

## Files

| File | Description |
|---|---|
| `Server.java` | Listens on port 6789, reads a USN, looks it up in `marks.txt`, calculates the result and sends it back |
| `Client.java` | Connects to the server, reads a USN from the keyboard, sends it and prints the reply |
| `marks.txt` | Student records, one per line: `USN Name mark1 mark2 mark3 mark4` |

## How it works

```
Client                                   Server (port 6789)
  |                                        | waits for a connection
  |---- connect to localhost:6789 -------->|
  |---- send USN ------------------------->|
  |                                        | looks up USN in marks.txt
  |                                        | calculates the result
  |<--- send result -----------------------|
  | prints result                          | closes and exits
```

Both sides send their strings with `DataOutputStream.writeUTF` and receive them with `DataInputStream.readUTF`.

### Result calculation

Each subject is marked out of 100.

- **Total:** sum of all marks
- **Percentage:** total ÷ number of subjects
- **SGPA:** average of the grade points for each subject
- **Result:** PASS only if every subject is 40 or above

| Marks | 90+ | 80–89 | 70–79 | 60–69 | 50–59 | 40–49 | Below 40 |
|---|---|---|---|---|---|---|---|
| Grade point | 10 | 9 | 8 | 7 | 6 | 5 | 0 |

## How to run

You need a JDK (Java 8 or later).

1. Compile both programs:

   ```
   javac Server.java Client.java
   ```

2. Start the server in one terminal. Run it from this folder so it can find `marks.txt`.

   ```
   java Server
   ```

3. Start the client in a second terminal and enter a USN:

   ```
   java Client
   ```

### Sample output

```
Enter USN: 1BG24CS071
Name: Jeffrey
Total: 311/400
Percentage: 77.75%
SGPA: 8.50
Result: PASS
```

If the USN isn't in `marks.txt`, the server replies `USN not found`.

## Notes

- The server handles one client and then exits. Start it again for each lookup.
- SGPA treats every subject as having equal credits.
- The fields in `marks.txt` must be separated by single spaces, and names must be one word.
- The client connects to `localhost`. To run it on another machine, change `"localhost"` in `Client.java` to the server's IP address.
