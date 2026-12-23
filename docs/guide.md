## Annotated UI Walkthrough

Each numbered red circle highlights the interactive component and its role in the end-to-end flow.
| Annotated Screen | Result State |
|---|---|
| ![CalculatorBrowser annotated](docs/CalculatorBrowser-annotated.png) | ![CalculatorBrowser result](docs/CalculatorBrowser-result.png) |

| Step | Component | Behavior |
|---|---|---|
| **1** | Expression Display | Shows the live arithmetic expression and evaluated result. |
| **2** | Calculator Keypad | Inputs operands and operators into the local expression evaluator. |
| **3** | Target URL Field | Accepts a web address or quick-chip preset for browser handoff. |
| **4** | Open Website (ACTION_VIEW) | Dispatches an implicit Intent with ACTION_VIEW to the system browser. |

