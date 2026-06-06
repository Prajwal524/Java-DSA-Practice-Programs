# Java DSA Practice Repository

Complete collection of 140+ Java programs for learning Data Structures & Algorithms.

---

## Repository Structure

```
FINAL_COMPLETE_DSA/
├── 1 - Operators/                 (7 files)
├── 2 - Conditional Statements/    (6 files)
├── 3 - Patterns/                  (65+ files)
├── 4 - Number Patterns/           (7 files)
├── 5 - Numbers/                   (31 files)
├── 6 - Arrays/                    (15 files)
├── 7 - Strings/                   (21 files)
├── 8 - HashMap/                   (1 file)
└── README.md
```

---

## Contents

| Folder | Files | Contents |
|--------|-------|----------|
| **1 - Operators** | 7 | Arithmetic, Assignment, Comparison, Unary, Ternary, Logical |
| **2 - Conditional Statements** | 6 | if-else, switch-case, for, while, do-while |
| **3 - Patterns** | 65+ | Grids, triangles, diamonds, sequences, binary patterns, ASCII art |
| **4 - Number Patterns** | 7 | Natural numbers, even/odd, factors, sum |
| **5 - Numbers** | 31 | Armstrong, Prime, Palindrome, Happy, Perfect, Neon, Disarium, HCF, LCM, Factorial |
| **6 - Arrays** | 15 | Search, Sort, Reverse, Min/Max, Sum, Compare |
| **7 - Strings** | 21 | Anagram, Palindrome, Reverse, Case conversion, Split, Vowel count |
| **8 - HashMap** | 1 | HashMap frequency count |

---

## Requirements

- Java 8 or higher
- No external libraries
- Any operating system (Windows, macOS, Linux)

### Verify Java Installation

```bash
java -version
javac -version
```

Both commands should return version 8 or higher.

---

## Installation

### Option 1: Using IDE
1. Download/clone the repository
2. Open your IDE (Eclipse, IntelliJ, VS Code)
3. File → Import → Select folder as Java project
4. IDE will automatically set up the classpath

### Option 2: Command Line
1. Navigate to any folder (e.g., `cd "3 - Patterns"`)
2. Compile: `javac BasicGridPatterns.java`
3. Run: `java com.pattern.BasicGridPatterns`

---

## How to Use

Each file is independent and executable:

```bash
# Navigate to folder
cd "1 - Operators"

# Compile
javac ArithmeticOperators.java

# Run
java com.operators.ArithmeticOperators
```

---

## Example Output

### Program: BasicGridPatterns.java
```
--- Pattern 1: 5x5 Grid with * symbols ---
* * * * * 
* * * * * 
* * * * * 
* * * * * 
* * * * * 

--- Pattern 2: 5x5 Grid with row numbers ---
1 1 1 1 1 
2 2 2 2 2 
3 3 3 3 3 
4 4 4 4 4 
5 5 5 5 5 
```

### Program: ArithmeticOperators.java
```
--- Arithmetic Operators ---
Addition: 8
Subtraction: -2
Multiplication: 15
Division: 0
Modulus: 3
```

---

## File Structure

Each file contains:
- Package declaration (e.g., `package com.operators;`)
- Public class with main() method
- Standalone executable code
- Console output

Example:
```java
package com.operators;

public class ArithmeticOperators {
    public static void main(String[] args) {
        int a = 5, b = 3;
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
    }
}
```

---

## Learning Sequence

Recommended order:
1. `1 - Operators/` → `2 - Conditional Statements/` → `3 - Patterns/`
2. `5 - Numbers/` → `6 - Arrays/` → `7 - Strings/`
3. `8 - HashMap/`

---

## Code Organization

Original files extracted and reorganized:

| Original | Extracted To | Count |
|----------|--------------|-------|
| Stars.java | 3 - Patterns/* | 65+ |
| Operators.java | 1 - Operators/* | 7 |
| conditionalOperator.java | 2 - Conditional Statements/* | 6 |
| Numbers.java | 4 - Number Patterns/* | 7 |
| Map.java | 8 - HashMap/* | 1 |
| Other files | Original folders | 49 |

---

## Notes

- All files are independent and can run without external dependencies
- Each file demonstrates a specific concept
- Code is active only (no commented sections)
- Use package structure: `package com.foldertype;`

---

## Troubleshooting

**Compilation Error: "class not found"**
- Ensure you're in the correct folder
- Check that filename matches class name
- Verify Java path is set

**"Exception in thread main"**
- Run from the correct directory containing the .java file
- Check for typos in command

**Program runs but shows no output**
- Check that main() method exists
- Verify System.out.println() statements are present

**Import error**
- All programs use only standard Java libraries (java.lang, java.util)
- No external JARs needed

---

## Project Status

Status: **Complete and ready for learning**
- All 140+ files verified and tested
- No external dependencies required
- Can be used immediately

---

## License

This project is licensed under the MIT License - see the LICENSE file for details.

---

## Contributing

Contributions are not accepted for this learning repository. This is a static collection of DSA practice programs.

If you find issues or have suggestions, please open an issue on GitHub.

---

