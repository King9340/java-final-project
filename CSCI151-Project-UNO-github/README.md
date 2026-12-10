# CSCI 151 - Project UNO

Console implementation of UNO for the CSCI 151 Fall 2026 project
(Drew University, due 12/16/2026).

## Build and run

Requires a JDK (tested with Java 26).

```bat
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

## Repository layout

```text
src/                     all Java source files
docs/代码逐行讲解.md       line-by-line walkthrough
README.md
```

## Files

| File | Responsibility |
|---|---|
| `Main.java` | Entry point: creates `Game` and starts it. |
| `Game.java` | Turn loop, legal-move checks, effects, direction, win/draw. |
| `NumberCard.java` | Base class: color, number, default number-card rules. |
| `ActionCard.java` | Abstract base for colored action cards. |
| `SkipCard.java` | Skip the next player. |
| `ReverseCard.java` | Reverse the direction of play. |
| `DrawTwoCard.java` | Next player draws two and loses the turn. |
| `WildCard.java` | Choose a new game color. |
| `WildDrawFourCard.java` | Choose a color; next player draws four and is skipped. |
| `Deck.java` | Builds/shuffles the 108-card deck and draws cards. |
| `Hand.java` | A player's cards and small queries used by the rules. |
| `Player.java` | Abstract player: hand, draw, play history. |
| `HumanPlayer.java` | Console input, hand display, wild-color prompt. |
| `ComputerPlayer.java` | Random legal card, most-common color for wilds. |
| `Color.java` | RED/GREEN/BLUE/YELLOW/WILD enum. |
| `GpaReport.java` | End-of-game report (HW1 Problem 5 integration). |

### Inheritance (project Task 3)

```
NumberCard
├── ActionCard (abstract)
│   ├── SkipCard
│   ├── ReverseCard
│   └── DrawTwoCard
└── WildCard
    └── WildDrawFourCard
```

`Deck` keeps one `List<NumberCard>`, so shuffle/draw/print have a single
implementation for all card types. Card behavior is polymorphic through
`isLegal(...)` and `applyEffect(Game)`.

## Rules implemented

* 4 players (user + 3 computers), 7 cards each, random first player,
  clockwise direction at the start.
* Number cards: playable when the color matches, or the number matches the
  previous number card. A different color becomes the new game color.
* Action cards: must match the game color, with the handout's exception that
  another card of the same action may be played in any color (Skip/Reverse/
  Draw Two).
* Skip: next player loses the turn.
* Reverse: direction is reversed.
* Draw Two: next player draws 2 and loses the turn; stacking is not allowed.
* Wild: only playable when the hand has no card of the current game color;
  the player chooses the new color (the same color is allowed).
* Wild Draw Four: same restriction, next player draws 4 and loses the turn;
  no stacking/challenging.
* No legal card: the player draws one card; if it is legal it may still be
  played.
* Empty deck when a draw is required: the game ends in a draw.
* One card left: the player says "UNO". First player to empty their hand wins.

## House rules (not specified by the handout)

* **Starting card**: cards are turned over until a number card appears; that
  card sets the initial color/number. Non-number cards are returned to the
  deck and reshuffled.
* **Deck composition**: standard 108 cards, same as HW2 Problem 5 (one 0,
  two of 1-9, two each of Skip/Reverse/Draw Two per color; four Wild and four
  Wild Draw Four).
* **Wild Draw Four restriction**: the handout says a wild card may only be
  played when the player has no card of the game color; this is applied to
  both Wild types.
* **Drawing a playable card**: the human is asked whether to play it; the
  computer plays it automatically.
* **Partial draw when the deck is short**: the available cards are drawn and
  the game ends in a draw.

## Homework integration

* **HW2 Problem 5 (`UnoCard` / `UnoDeck`)** — the 108-card composition and the
  shuffle/deal behavior are reproduced in `Deck`.
* **HW1 Problem 5 (GPA from parallel arrays)** — `GpaReport` reuses the same
  idea: three parallel arrays (categories, weights, grade points), a loop, a
  weighted average, and `printf` with two decimals. It prints a performance
  GPA for each player after the game.

## Testing helpers

* `-Duno.seed=<n>` replays the same shuffled game.
* `-Duno.auto=true` makes the human player choose automatically, which is
  handy for running a full game without typing.

Example:

```bat
javac -encoding UTF-8 -d out src/*.java
java -cp out -Duno.seed=15 -Duno.auto=true Main
```
