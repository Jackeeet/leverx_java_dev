# LeverX Java Development Course Homework

## Homework 1 - Adding ```inner```, ```nested```, ```local``` and ```anonymous``` classes

### Program Description

This is a console program that prints some information about books stored in an imaginary library.

The user can ask for:
- a list of all the books that are stored in the library and the number of their physical copies;
- a list of all the authors of those books;
- info about the library newspaper.

The number of authors and the number of books for each author are generated randomly every time the program is run. 
The number of physical copies for each book is also generated randomly.

Author names and surnames, as well as book titles, are generated randomly using 
the [Apache Commons Lang 3.19.0](https://commons.apache.org/proper/commons-lang/download_lang.cgi) library.

Names and surnames are generated using the [nextAlphabetic(int, int)](https://commons.apache.org/proper/commons-lang/apidocs/org/apache/commons/lang3/RandomStringUtils.html#nextAlphabetic(int,int)) 
method, and so are guaranteed to only contain letters.

Book titles may contain numbers, as they are generated using the [nextAlphanumeric(int, int)](https://commons.apache.org/proper/commons-lang/apidocs/org/apache/commons/lang3/RandomStringUtils.html#nextAlphanumeric(int,int)) method.

### Compiling the Program in the Console

To compile the program in the console, go to its root directory and run ```javac```,
specifying the classpath to the external library JAR using the ```-cp``` option:

```
javac -d <path_to_output_directory> -cp "lib\commons-lang3-3.19.0\commons-lang3-3.19.0.jar" src\com\pg\leverx\hw1\*.java
```

### Compilation results with ```inner```, ```nested```, ```local``` and ```anonymous``` classes

After running the previous ```javac``` command, the ```out``` directory (that was used for the compiler output) 
contains the following files:

- ```Author.class```: class file for the Author class
- ```Book.class```: class file for the Book class
- ```Book$BookCopy.class```: class file for the inner BookCopy class
- ```Book$BookStatus.class```: class file for the static nested BookStatus class
- ```Library.class:``` class file for the Library class
- ```Library$1.class```: class file for the anonymous class (used for representing a newspaper instance)
- ```Library$1RandomDataGenerator.class```: class file for a local class (wrapping random generation logic)
- ```LibraryItem.class```: class file for the LibraryItem interface

### Running the program in the Console

To run the program, execute the following command:

```
java -cp "<class files folder>;lib\commons-lang3-3.19.0\commons-lang3-3.19.0.jar" com.pg.leverx.hw1.Library <books|authors|newspapers|help>
```

Running the app with the ```books``` argument will print a message similar to the following:
```
There are 6 books in the library
"fG9C1uckmQGs" by oHM VYqaCQtQhZeX, 1 copies
"Wbae" by oHM VYqaCQtQhZeX, 1 copies
"RNCmP6FMJi" by oHM VYqaCQtQhZeX, 2 copies
"nJc1WvS" by nFLho vTmLNE, 2 copies
"mJqLtJycZRgW" by fV eaDMjLHkPE, 1 copies
"1M7" by fV eaDMjLHkPE, 1 copies
```
Running it with the ```authors``` argument will print a message like the following:

```
There are 3 authors in the library
baHfw, lb
gVE, yBqKeh
MsgvlsTgpfcPyF, VW
```
Running it with the ```newspapers``` argument produces the following output:
```
There are 1 newspapers in the library
Library News, The Library Press
```

Running the app with the ```help``` argument, with a wrong argument, or without an argument will print a message 
listing the allowed argument values.

  
### Building an executable JAR

To build an executable JAR, make sure the ```manifest.mf``` file contains all the necessary info:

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
java -jar Library.jar <books|authors|newspapers|help>
```
