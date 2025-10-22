# LeverX Java Development Course Homework

## Homework 1 - Using an external library

### Program Description

This is a console program that prints some information about books stored in an imaginary library.

The user can ask for:
- a list of all the books that are stored in the library;
- a list of all the authors of those books.

The number of authors and the number of books for each author are generated randomly every time the program is run.

Author names and surnames, as well as book titles, are generated randomly using 
the [Apache Commons Lang 3.19.0](https://commons.apache.org/proper/commons-lang/download_lang.cgi) library.

Names and surnames are generated using the [nextAlphabetic(int, int)](https://commons.apache.org/proper/commons-lang/apidocs/org/apache/commons/lang3/RandomStringUtils.html#nextAlphabetic(int,int)) 
method, and so are guaranteed to only contain letters.

Book titles may contain numbers, as they are generated using the [nextAlphanumeric(int, int)](https://commons.apache.org/proper/commons-lang/apidocs/org/apache/commons/lang3/RandomStringUtils.html#nextAlphanumeric(int,int)) method.

### Compiling and Running the Program in the Console

To compile the program in the console, go to its root directory and run ```javac```,
specifying the classpath to the library JAR using the ```-cp``` option:

```
javac -d <path_to_output_directory> -cp "lib\commons-lang3-3.19.0\commons-lang3-3.19.0.jar" src\com\pg\leverx\hw1\*.java
```

To run the program with the external JAR, you need to specify it in the classpath option as well:

```
java -cp "<class files folder>;lib\commons-lang3-3.19.0\commons-lang3-3.19.0.jar" com.pg.leverx.hw1.Library <books|authors|help>
```

Running the app with the ```books``` argument will print a message similar to the following:
```
There are 3 books in the library
"Le9e" by BjOURw DolckHvyBcrPhm
"2biuHgKKSP" by BjOURw DolckHvyBcrPhm
"jGWpa79dy71Wqnzp" by BjOURw DolckHvyBcrPhm
```
Running it with the ```authors``` argument will print a message like the following:

```
There are 3 authors in the library
baHfw, lb
gVE, yBqKeh
MsgvlsTgpfcPyF, VW
```
Running the app with the ```help``` argument, with a wrong argument, or without an argument will print a message 
listing the allowed argument values.

  
### Building an executable JAR

To build an executable JAR with the added external library, update the ```manifest.mf``` file,
adding the classpath for the dependency JAR: 

``` 
Manifest-Version: 1.0
Main-Class: com.pg.leverx.hw1.Library
Class-Path: lib/commons-lang3-3.19.0/commons-lang3-3.19.0.jar
```

Then run the ```jar``` command as before:
```
jar cfm Library.jar manifest.mf -C <class files folder> .
```
Then you can run the created JAR as before: 
```
java -jar Library.jar <books|authors|help>
```
