# Petri Lab: Grow Your First Colony

This Java program models microbes that eat, use energy, divide, and die. A Petri dish stores them in a fixed-size array and advances them one tick at a time. The demo prints each tick, including a division and starvation deaths. A small test runner checks ordinary, boundary, and invalid inputs.

## Compile and run

Install Java 17 or newer, open a terminal in this folder, then run:

```text
javac -d out src/*.java
java -cp out PetriTests
java -cp out Main
```

## Screenshots

Screenshots from the project run:

- `docs/screenshots/main-output.png`
- `docs/screenshots/tests-passing.png`

![Main output showing eight ticks, divisions, and a death](docs/screenshots/main-output.png)

![All PetriTests checks passing](docs/screenshots/tests-passing.png)

## Design reflection

Species, energy, and generation have no public setters because they define an organism's identity or biologically controlled state. Energy changes through eating, living, and division; generation changes only when a daughter is created. `tick()` saves the starting count so new daughters are not processed during the same tick, which keeps the simulation order consistent and prevents newly added microbes from acting before the next step. During implementation, a test incorrectly expected zero average energy from a populated dish. The check was corrected to use an empty dish, which is where the specification expects `0.0`. This debugging note describes an issue in the AI-generated draft; review it and rewrite it in your own words.

## AI use

OpenAI Codex (GPT-6) generated the initial versions of `Microbe.java`, `PetriDish.java`, `Main.java`, and `PetriTests.java`, plus this README and the class diagram. No student-written code was supplied for editing. The student should review, understand, and revise the code and write the personal bug reflection in their own words before submission. Keep the original prompts as requested by the assignment.
