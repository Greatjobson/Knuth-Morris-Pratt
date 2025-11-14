# Report Knuth-Morris-Pratt

## Implemented, tested and analyzed Beibarys from SE-2437



## 1 Implementation
### The
        KMP.java
file contains an implementation of the Knuth-Morris-Pratt algorithm.
It has been implemented


* void search - Searches for all occurrences of the pattern in the text
and prints the indexe
* public int[] computeLPSArray -  preprocesses the pattern, building the LPS (Longest Prefix Suffix) array 
and return it

## 2 Testing
### The 
        Main.java
file contains 3 tests for KMP algorithm

### Short string

    String text1 = "ABABAB";
    String pat1 = "ABAB";  

    //return
        === SHORT TEST ===
    Found pattern at index 0
    Found pattern at index 2

### Medium string

    String text2 = "AABACAABABABDABACABAB"; //"AABACA|ABABAB|DABAC|ABAB|"
    String pat2 = "ABAB"; 
    
    //return
    === MEDIUM TEST ===
    Found pattern at index 6
    Found pattern at index 8
    Found pattern at index 17

### Large string
    String text3 = "ABABCABABGABABMABABPOPBABABABCABABABMMABABABABABABABABCABABABABCABABNAGDGDKAJABABDHHDCABABBEBABPOPUPCABAT";
    //ABAB|C|ABAB|G|ABAB|M|ABAB|POPB|ABABAB|C|ABAB|ABMM|ABABABABABABABAB|C|ABAB|ABAB|C|ABAB|NAGDGDKAJ|ABAB|DHHDC|ABAB|BEBABPOPUPCABAT
    String pat3 = "ABAB";
    
    //return
    === LONG TEST ===
    Found pattern at index 0
    Found pattern at index 5
    Found pattern at index 10
    Found pattern at index 15
    Found pattern at index 23
    Found pattern at index 25
    Found pattern at index 30
    Found pattern at index 32
    Found pattern at index 38
    Found pattern at index 40
    Found pattern at index 42
    Found pattern at index 44
    Found pattern at index 46
    Found pattern at index 48
    Found pattern at index 50
    Found pattern at index 55
    Found pattern at index 57
    Found pattern at index 59
    Found pattern at index 64
    Found pattern at index 77
    Found pattern at index 86

### The tests show that the algorithm works correctly regardless of the length of the pattern or the length of the text.

## Analysis of the algorithm’s time and space complexity

### Time complexity
KMP works for O(N + M) 

Since the algorithm goes through the entire text once, this is because the algorithm
does not recheck the text again if the characters have already been checked and they match.

### Space complexity

Space complexity = O(M)

The main memory is allocated to an LPS array of length M.
There are no other large structures.

