# AI-Powered Automated Software Testing

An experimental bachelor's thesis project investigating how Large Language Models (LLMs) can generate Java unit tests and how AI-generated test suites compare with human-written ones.

The study evaluates test correctness, code coverage and fault detection effectiveness through iterative prompt engineering and mutation testing.

## Research objectives

- Evaluate the ability of an LLM to generate executable Java unit tests.
- Compare AI-generated and human-written test suites.
- Investigate the impact of class size and cyclomatic complexity on test generation.
- Assess whether iterative prompting can improve test correctness and coverage.
- Evaluate fault detection effectiveness using mutation testing.

## Technologies and tools

| Technology | Purpose |
| --- | --- |
| Java | Language of the source code and test suites |
| Maven | Project build and dependency management |
| JUnit 5 | Unit testing |
| Mockito 3 | Mocking dependencies where needed |
| JaCoCo | Method, line and branch coverage analysis |
| PITest | Mutation testing |
| HuggingChat | Interface used to interact with the LLM |
| Nous-Hermes-2-Mixtral-8x7B-DPO | LLM used for test generation |

## Experimental methodology

The experiment uses Zero-Shot Chain-of-Thought and Prompt-Generated Knowledge techniques to identify test scenarios before generating test code.

1. Define the model's role, objectives and testing requirements using a system prompt.
2. Provide the Java source code and generate initial positive, negative and boundary test cases.
3. Compile and execute the generated tests.
4. Request corrections when compilation errors or test failures occur, with up to three correction attempts.
5. Analyze code coverage with JaCoCo and request additional tests, with up to four coverage-improvement iterations.
6. Compare the resulting test suites with human-written tests using correctness, coverage and mutation testing metrics.

Test generation was conducted through HuggingChat; this repository contains the Java experimental project rather than a standalone automated LLM generation service.

## Dataset

The study examines nine Java classes from open-source projects, grouped by source-code size (LOC, including comments and excluding blank lines) and cyclomatic complexity.

| Category | Classes | Original project |
| --- | --- | --- |
| Small (up to 200 LOC) | Charsets | Apache Commons Lang |
| Small | Primes | Apache Commons Numbers |
| Small | ExtendedBufferedReader | Apache Commons CSV |
| Medium (200–500 LOC) | CharSet | Apache Commons Lang |
| Medium | Month | JFreeChart |
| Medium | Lexer | Apache Commons CSV |
| Large (more than 500 LOC) | Fraction | Apache Commons Numbers |
| Large | CoreFunction | Apache Commons JXPath |
| Large | Conversion | Apache Commons Lang |

Additional trial classes are used to validate the test generation procedure.

## Project structure

```text
ai-powered-automated-software-testing/
├── pom.xml
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── classiProva/
│   │       ├── cattegoria1/
│   │       ├── cattegoria2/
│   │       └── cattegoria3/
│   └── test/
│       └── java/
│           ├── classiProva/
│           ├── cattegoria1/
│           ├── cattegoria2/
│           └── cattegoria3/
└── README.md
```

The main source directory contains the Java classes under test. The test directory contains both human-written and AI-generated suites, organized by size and complexity. AI-generated test classes use the `TestAi.java` naming convention (for example, `MonthTestAi.java` and `LexerTestAi.java`).

## Getting started

### Prerequisites

- Java Development Kit (JDK), compatible with the project's `pom.xml`
- Apache Maven

### Running the tests

From the repository root:

```bash
mvn clean test
```

Some AI-generated tests may intentionally remain failing as part of the experimental dataset. Their failures are relevant to the research and do not necessarily indicate bugs in the source code.

For a valid comparative evaluation, analyze the human-written and AI-generated suites separately using JaCoCo and PITest. See the thesis for the original evaluation procedure.

## Key findings

| Experimental stage | Reported failing AI-generated tests |
| --- | ---: |
| Initial generation | 47% (154 tests) |
| After error correction | 9% (31 tests) |
| After coverage-improvement iterations | 11% (57 tests) |

- Iterative prompting significantly reduced the initial failure rate.
- In most cases, the refined AI-generated test suites achieved similar or slightly lower coverage and mutation testing effectiveness than the human-written suites.
- Larger classes and classes with more dependencies presented greater challenges.
- Manual validation remains necessary, particularly for incorrect assumptions and assertions.

The findings demonstrate the potential of LLMs as assistants in software testing, rather than a replacement for human expertise.

## Future work

- Fine-tuning language models on unit testing datasets.
- Retrieval-Augmented Generation (RAG) using project source code and documentation.
- Multi-agent AI systems for collaborative test generation and validation.

## Academic information

- **Author:** Diego Clemente
- **Thesis:** AI-Powered Automated Software Testing
- **University:** University of Bari Aldo Moro
- **Department:** Computer Science
- **Degree:** Computer Science and Software Production Technologies
- **Academic year:** 2022/2023

## Third-party code and acknowledgments

The experiment uses classes and reference tests originating from Apache Commons and JFreeChart projects. Their respective upstream licenses and copyright notices apply. This repository's original experimental contributions should be distinguished from third-party code.

## References

- [Nous-Hermes-2-Mixtral-8x7B-DPO](https://huggingface.co/NousResearch/Nous-Hermes-2-Mixtral-8x7B-DPO)
- [JUnit](https://junit.org/)
- [Mockito](https://site.mockito.org/)
- [JaCoCo](https://www.jacoco.org/jacoco/)
- [PITest](https://pitest.org/)
