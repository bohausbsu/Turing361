****************
* Project 3
* CS 361 
* 4/30/2026
* Piper Worsham and Bradlee Borgholthaus
**************** 


OVERVIEW:


This program is a simulator for a turing machine. It reads a file that tells
the us how the turing machine should look and what string, if any, to start with. 
Then it runs until it hits the final state and prints out the final tape.



INCLUDED FILES:


Transition.java
TMSimulator.java
README.txt


COMPILING AND RUNNING:

Compile
 $ javac Transition.java TMSimulation.java


 Run the compiled class
 $ java tm.TMSimulator file(number of test file).txt


 Console output will give the results after the program finishes.


PROGRAM DESIGN AND IMPORTANT CONCEPTS:


The goal of this project was to make a tape that was infinite to the left and right.
Initially you think an array would work good for this however its size can't be changed
and it can't move left if it is at index 0. Because of this we decided to use a hashmap. 
The keys are the positions on the tape and the values are the symbols. When the machine
moves somewhere that isn't in the map it is just a blank/0.
The main part of our simulation is the while loop. Inside the loop we check what symbol 
is under the head, what the transition is for the state and symbol, and then it writes
and moves L or R. In this loop we also kept track of where the tape starts and ends so we
can print out the entirety of the string left on the tape at the end.


TESTING:


We tested this using the files provided in the project, we made sure it could
handle starting with an empty tape and very long inouts like file5.txt.



DISCUSSION:
 
A big hurdle for this project was the infinite tape. It was har dto figure out what would 
go infinitly both ways, but in the end we chose a hash map. I am not super confident with 
hashmaps so that was also a little bit of a struggle but in the end I feel like I learned
a lot and could do a hashmap pretty well next time. 
Another thing I didn't really think of until later in the project was how I was going to 
print the entirety of the string still on the tape. It was tricky to think about how to keep
track of where in the map we have gone. The solution we came up with were the tapeStart and tapeEnd
variables to get the string of symbols.
Lastly parsing the file. This wasn't too bad at first but then trying to parse with the commas
was annoying. However, I learned about delimiters and how you can have it count a comma as a seperator
as well and once I got past that it was smooth sailing.
 
 
EXTRA CREDIT:


We didn't really try to make it as fast as possible but it isnt necessarily slow.


SOURCES:
https://www.geeksforgeeks.org/java/scanner-delimiter-method-in-java-with-examples/

----------------------------------------------------------------------------


All content in a README file is expected to be written in clear English with
proper grammar, spelling, and punctuation. If you are not a strong writer,
be sure to get someone else to help you with proofreading. Consider all project
documentation to be professional writing for your boss and/or potential
customers.
