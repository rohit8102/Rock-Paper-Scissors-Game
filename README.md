# Rock Paper Scissors - Java

A simple command-line Rock-Paper-Scissors game built with Java. Play against the computer, keep track of wins, and replay as many rounds as you like.

## Features

- Random computer moves
- Case-insensitive move comparison
- Tracks player wins, computer wins, and total matches
- Option to play again after each round

## Requirements

- Java Development Kit (JDK)

## How to Run

Open a terminal in the folder containing `RockPaperScissor.java`, then run:

```bash
javac RockPaperScissor.java
java RockPaperScissor
```

## Example

```text
Enter Your Name: Rohit
Welcome Rohit to Rock Paper Scissor Game

Enter your move (Rock, Paper, Scissor): Rock
Computer chose: Scissor
Rohit wins!
Rohit's Total wins: 1
Total matches played: 1
Do you want to play again? (y/n): n

Total matches played: 1
Rohit's Total wins: 1
Computer's Total wins: 0
```

The computer chooses randomly, so the result will vary each time you play. Enter `Rock`, `Paper`, or `Scissor` for your move.

## Sample Output Image

Save the image in this repository with the filename `rock-paper-scissors-java-output.png` to display it here:

![Sample output from the game](rock-paper-scissors-java-output.png)

## Built With

- Java
- `Scanner` for user input
- `Random` for the computer's move
