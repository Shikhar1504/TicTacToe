# Tic Tac Toe (Java Console Edition)

This is a classic Tic Tac Toe game implemented in Java that you can play in your console. It's a clean, object-oriented project that demonstrates core Java concepts and a simple game-playing AI.

## ✨ Features

- **Player vs Player Mode**: Play against a friend on the same computer.
- **Player vs AI Mode**: Challenge an AI opponent with varying difficulty levels.
- **Three AI Difficulties**:
  - **Easy**: The AI makes random moves.
  - **Medium**: The AI will try to win or block you from winning.
  - **Hard**: The AI uses the unbeatable Minimax algorithm.
- **Choose Who Starts**: In AI mode, you can decide whether you or the AI goes first.
- **Replay Option**: Easily start a new game after one finishes.
- **Clear & Modular Code**: The project is structured logically into separate classes for the game, board, and AI.

## 🎮 How to Play

To play the game, you'll need to have Java installed on your system.

### 1. Clone the Repository

```sh
git clone https://github.com/YOUR_USERNAME/TicTacToe.git
cd TicTacToe
```

### 2. Compile the Game

Open your terminal or command prompt and run the following command to compile the Java source files. This will create a `bin` directory to store the compiled `.class` files.

```sh
javac -d bin src/*.java
```

### 3. Run the Game

Once the code is compiled, run the game with this command:

```sh
java -cp bin src.Main
```

You will be greeted with the main menu, where you can choose your desired game mode.

## 📁 Project Structure

```
TicTacToe/
│
├── src/
│   ├── Main.java       # The entry point of the application
│   ├── Game.java       # Handles the main game loop, menus, and player input
│   ├── Board.java      # Represents the game board and its logic
│   └── AIPlayer.java   # Implements the AI logic for different difficulty levels
│
├── bin/                # Directory for compiled .class files (created after compilation)
│
├── .gitignore          # Files and directories to be ignored by Git
└── README.md           # This file
```

## 🤖 AI Difficulty Levels

- **EASY**: The AI selects a random empty square for its move. It's very easy to beat.
- **MEDIUM**: The AI checks for two things:
  1.  Can it win in the next move? If so, it takes the winning move.
  2.  Can the player win in the next move? If so, it blocks the player.
      If neither of the above is true, it makes a random move.
- **HARD**: The AI uses the **Minimax algorithm** to find the optimal move. It recursively explores all possible game states and chooses the move that maximizes its chances of winning and minimizes the player's chances. This AI is unbeatable.

## 🚀 Future Improvements

Here are some ideas for future enhancements:

- **JavaFX GUI**: Create a graphical user interface for a more modern user experience.
- **Scoreboard**: Keep track of wins, losses, and draws.
- **Online Multiplayer**: Play against another person over the internet.
- **Android Port**: Create a version of the game for Android devices.

## 🤝 Contributing

Contributions are welcome! If you have any ideas, suggestions, or improvements, feel free to fork the repository and submit a pull request.
