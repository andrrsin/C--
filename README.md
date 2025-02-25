# C-- Lab03
 Programming Language Developed by me in the Course "Desarrollo de Lenguajes de la Programación" based on Java and C++
## Description
1. Add embedded actions to your grammar to create the
   AST
- **Step by step process**:
  1. Add one embedded action to one production
  2. Generate the code with ANTLR
  3. Check whether CmmParser.java has any errors
     1. If so, locate the origin of the error in Cmm.g4
     2. Think for a solution
     3. Modify the embedded action in Cmm.g4
     4.  Go back to step 2
2. Repeat the process for a new production (step 1)
3. Visualize the AST using Instrospector (previous slide)
4. Test the AST created is the expected one, using the
   input.txt file from lab04, among others
## Objective
1. Take the existing AST implementation (lab 02)
2. Take the language recognizer (lab 04)
3. Adding embedded code to your ANTLR grammar, implement the language parser to create the AST
4. Check its correctness by using Introspector
