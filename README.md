# Aurora Campus Adventure

A small, standard-library-only Java command-line branching text adventure. Explore the fictional Aurora Campus, make numbered choices, and discover one of three distinct endings. Invalid choices are retried; if input ends, the adventure pauses cleanly.

## Compile

```text
javac Adventure.java AdventureTest.java
```

## Run the adventure

```text
java Adventure
```

Enter `1` or `2` at each prompt.

## Run tests

```text
java AdventureTest
```

The tests exercise every route to an ending, invalid input retries, and end-of-input handling at both the opening and final choice.
## How GitHub Copilot was used

The installed GitHub Copilot CLI generated Adventure.java, AdventureTest.java and the initial README in one prompt-mode session. The prompt requested a fictional campus, numbered choices, three endings, invalid-input retries, end-of-input handling and runnable Java tests. The CLI returned the three files as JSON strings, which were saved, reviewed and compiled locally. The test program passed on Amazon Corretto 26.
