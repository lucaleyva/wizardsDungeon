### Kata: The Wizard's Dungeon

#### Scenario:

Your adventuring party has been captured by the cunning wizard Eldrath, who has trapped you deep within his enchanted dungeon. To escape, your group must solve a magical puzzle by implementing a correct solution in code.

### Puzzle: The Runes of Reversal

In front of you is a mystical door covered in glowing runes. The wizard's voice echoes:

> *"To proceed from where you're held,
> Reverse the words, the spell dispelled!
> But heed this well, adventurers brave,
> Keep numbers fixed or stay compelled."*

#### The Task:
Create test class called WizardsTrapTest.

Implement a function (e.g., `reverse_runes`) that reverses each **word** in a given sentence **but keeps numbers and punctuation in place**. Each word's letters must reverse individually, but digits and punctuation must remain exactly as they originally appeared.

For example:

* Input: `"EVARB SEOREH, EPACSE MOOR 42!"`
* Output: `"BRAVE HEROES, ESCAPE ROOM 42!"`

#### Rules:

* Letters within each word must reverse positions.
* Numbers and punctuation must stay in their original positions.
* Spaces must be preserved.

### Goals for Mob Programming:

* Collaborate to decide on a strategy before coding.
* Rotate regularly through roles: driver, navigator, researcher.
* Communicate clearly to explain logic, reasoning, and coding choices.

---

### Hints (If Needed):

* Think carefully about handling edge cases involving punctuation or numbers.
* Consider splitting your problem into smaller steps (e.g., identify words, reverse letters, recombine while preserving punctuation).

### Bonus (Optional):

If the puzzle feels too simple, add another condition:

* Words with odd lengths should be reversed, words with even lengths remain unchanged.

Example with bonus:

* Input: `"PUZZLES ARE COOL 123!"`
* Output: `"SELZZUP ERA COOL 123!"`

Enjoy your adventure, heroes—and may your coding prowess set you free!
