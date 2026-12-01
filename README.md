# AdventOfCode2026

Welcome to the Advent of Code[^aoc] Kotlin project created by [sebmueller91][github] using the [Advent of Code Kotlin Template][template] delivered by JetBrains.

In this repository, sebmueller91 is about to provide solutions for the puzzles using [Kotlin][kotlin] language.

## Run in IntelliJ IDEA Community on Linux or macOS

1. Open the repository root in IntelliJ IDEA and import it as a Gradle project using the Gradle wrapper.
2. Select JDK 21 as the project SDK and Gradle JVM. Use **Download JDK** in IntelliJ if needed and choose a build for your machine's architecture.
3. Use the **Advent of Code** file template in `src` and enter a two-digit day such as `01`. Put your puzzle input in `src/Day01.txt` and run the day's `main` from the gutter. Use the repository root (`$PROJECT_DIR$`) as the run configuration's working directory so it can find the input.

From a terminal with JDK 21 configured, run `./gradlew build` from the repository root.

If you're stuck with Kotlin-specific questions or anything related to this template, check out the following resources:

- [Kotlin docs][docs]
- [Kotlin Slack][slack]
- Template [issue tracker][issues]


[^aoc]:
    [Advent of Code][aoc] – An annual event of Christmas-oriented programming challenges started December 2015.
    You can solve the puzzle and provide an answer using the language of your choice.

[aoc]: https://adventofcode.com
[docs]: https://kotlinlang.org/docs/home.html
[github]: https://github.com/sebmueller91
[issues]: https://github.com/kotlin-hands-on/advent-of-code-kotlin-template/issues
[kotlin]: https://kotlinlang.org
[slack]: https://surveys.jetbrains.com/s3/kotlin-slack-sign-up
[template]: https://github.com/kotlin-hands-on/advent-of-code-kotlin-template
