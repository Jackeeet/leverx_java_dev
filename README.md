# LeverX Java Development Course Homework

## Homework 1 - Base

### Program Description

This is a console program that prints some information about books stored in an imaginary library.

The user can ask for:
- a list of all the books that are stored in the library;
- a list of all the authors of those books.


### Compiling and Running the Program in the Console

To compile the program in the console, go to its root directory and run 

```
javac -d <path_to_output_directory> src\com\pg\leverx\hw1\*.java
```
or create an argument file, for example, ```sources_list.txt```, listing the files to compile:
```
src\com\pg\leverx\hw1\Author.java
src\com\pg\leverx\hw1\Book.java
src\com\pg\leverx\hw1\Library.java
```

Then use the created file with javac:

```
javac -d <path_to_output_directory> @sources_list.txt
```

To run the program, execute the following command:

```
java -cp <class files folder> com.pg.leverx.hw1.Library <books|authors|help>
```

Running the app with the ```books``` argument will print the following message:
```
There are 5 books in the library
"Hamlet - Part I" by William Shakespeare
"Hamlet - Part II" by William Shakespeare
"The first book" by John Doe
"The second book (much better than the first one)" by John Doe
"The third book" by John Doe
```
Running it with the ```authors``` argument will print basic info about the authors:

```
There are 2 authors in the library
Doe, John
Shakespeare, William
```
Running the app with the ```help``` argument, with a wrong argument, or without an argument will print a message 
listing the allowed argument values.

  
### Building an executable JAR

To build an executable JAR called ```Library.jar```, create a ```manifest.mf```:
``` 
Manifest-Version: 1.0
Main-Class: com.pg.leverx.hw1.Library
```

and run the following command:
```
jar cfm Library.jar manifest.mf -C <class files folder> .
```
and run the created JAR with 
```
java -jar Library.jar <books|authors|help>
```
