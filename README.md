Refer https://funkynshot.blogspot.com/p/karat-practice-2026.html

01. Badge Access / Security Logs
    Part 1: Find employees who entered without exiting or exited without entering.
    Part 2: Find employees who badged in 3 or more times within any 1-hour window.

02. Subdomain Visit Count & Contiguous Browsing History
    Part 1: Calculate total visit counts for every domain and subdomain from log strings.
    Part 2: Find the longest contiguous sequence of URLs visited by two users.

03. Parent-Child Relationships (Ancestors)
    Part 1: Return individuals with 0 parents and individuals with 1 parent from [parent, child] pairs.
    Part 2: Check if two individuals share a common ancestor (or find the earliest ancestor).

04. Course Schedule & Midpoint Course
    Part 1: Find the halfway/midpoint course in a single linear prerequisite chain.
    Part 2: Find all possible midpoint courses across multiple branching prerequisite tracks.

05. Find Rectangles / Shapes in a 2D Grid
    Part 1: Find the top-left and bottom-right coordinates of a single rectangle of 0s in a grid of 1s.
    Part 2: Find all disconnected rectangles of 0s (and irregular shapes via BFS/DFS in Part 3).

06. Word Search in a 2D Grid
    Part 1: Given a character grid and a target word, return the (row, col) coordinates of each letter in sequence.
    Part 2: Find multiple words in the grid without reusing cells.

07. Basic Calculator (String Expression Evaluation)
    Part 1: Evaluate a math string containing non-negative integers, +, and -.
    Part 2: Extend the evaluator to handle nested parentheses ( and ).

08. Word Wrap / Text Justification
    Part 1: Join words with "-" so each line stays within a given maximum character length.
    Part 2: Evenly distribute dashes/spaces across words on every line except the last.

09. Meeting Rooms & Free Time Slots
    Part 1: Determine if a new [start, end] meeting conflicts with existing schedules.
    Part 2: Merge overlapping meetings across multiple people and return all available free time slots.

10. Friend Cycle & Department Connections
    Part 1: Build an adjacency list of friends for every employee ID.
    Part 2: Identify employees who have at least one friend outside their own department.

11. Sparse Vector / Matrix Operations
    Part 1: Store a large sparse array efficiently and compute its dot product with another vector.
    Part 2: Perform addition or multiplication on sparse matrices.

12. Valid Nonogram / Sudoku Row-Column Validator
    Part 1: Validate whether a N x N matrix contains numbers 1..N in every row and column.
    Part 2: Validate whether rows and columns of a 0/1 grid match given run-length clue instructions.
    Yes, these 12 problems are more than enough to clear a pure coding Karat round. You have captured almost the entire core question bank that Karat rotates for senior Java backend roles.
    Why This List Covers Your Bases

    Complete Pattern Coverage. Your list hits every major algorithmic bucket Karat tests: HashMap/HashSet grouping (#1, #2, #10), sliding time windows (#1, #9), DAG/graph traversal (#3, #4), 2D grid DFS/BFS/backtracking (#5, #6, #12), string/stack parsing (#7, #8), and sparse data representations (#11).
    Exact Progressive Structure. Every single item on your list mirrors Karat's actual two-part escalation format, where Part 1 tests clean data modeling and Part 2 tests edge-case logic or graph/grid expansion.

2 Quick Additions Worth Keeping in Mind
While your 12 problems cover roughly 90% of Karat's coding pool, two small variants also show up frequently and take minimal extra effort to review:
Resource / Recipe Matching ("Which Robots Can We Build?"). Given a string of required parts ("arms,legs,head") and an inventory list ("robotA:arms"), group parts with Map<String, Set<String>> and match subsets using Set.containsAll() (and handle part quantities in Part 2).

Alert / Threshold Rate-Limiter Logs. Given timestamped server error or API logs, find users or endpoints that triggered K errors within T seconds and group overlapping alert windows. (If you already master #1 Badge Access and #9 Meeting Rooms, you can solve this automatically).
How to Practice These 12 Problems Before Your Interview

    Aim for 10–12 minutes on Part 1. Never spend 25 minutes perfecting Part 1. Get a clean, working Map/Set solution running against the provided test cases fast so you have 35+ minutes left for Part 2 and Part 3.
    Memorize clean Java 8+ idioms. Practice writing map.computeIfAbsent(k, x -> new ArrayList<>()).add(v), map.merge(k, 1, Integer::sum), and custom Comparator lambdas without needing IDE autocomplete or Google.
    Practice talking through complexity. Keep 3–4 minutes sharp for the opening Big-O warm-up (especially nested loops with j /= 2 or j += i, recursion trees, and string concatenation inside loops).

_____________________________________________________________________

Important Links

Editor to practice : Sandbox | CoderPad 🔗

GitHub : karat-coding-practice-001 🔗

_____________________________________________________________________

5 Minutes Big-O Warm-Up
Why Those 5 Minutes Matter

    Direct Rubric Points. In Karat's pure coding format, the opening 3 to 4 rapid-fire questions carry explicit rubric points. Missing easy ones lowers your overall score even if your coding goes well.
    Protects Your Coding Clock. If you hesitate or guess on the warm-up snippets, the interviewer probes further and eats into your 50-minute coding window. Answering crisply in 30 seconds gives you maximum time for Part 2 and Part 3.

The 5 Karat Big-O Warm-Up Traps to Memorize
Karat interviewers almost always show short snippets with deliberate complexity traps rather than obvious single loops:

    Halving or Multiplying Inner Loop (j /= 2 or j *= 2). When the outer loop runs N times and the inner loop halves or doubles, the time complexity is \(O(N \log N)\).
    Harmonic Series Inner Loop (j += i). When the inner loop increments by the outer loop variable i, total iterations equal \(N + N/2 + N/3 + \dots + 1\), which simplifies to \(O(N \log N)\), not O(N²).
    String Concatenation or substring() in a Loop. In modern Java, strings are immutable and substring() copies characters. Concatenating or slicing inside a loop of N iterations takes O(N²) time and space.
    Branching Recursion (f(n-1) + f(n-1)). Two recursive calls per step down to depth N take \(O(2^N)\) time and O(N) call-stack space.
    Multi-Variable Inputs (Grids & Graphs). Never default to O(N) when there are two distinct inputs. State complexity in terms of the exact input variables given, such as \(O(R \times C)\) for a matrix or O(V + E) for a graph.

How to Practice
You do not need hours for this. Spend 15 minutes reading 8 to 10 short loop/recursion snippets and practicing saying both Time and Space complexity out loud in one clean sentence.