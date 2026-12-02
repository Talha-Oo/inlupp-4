JUNIT = junit-platform-console-standalone-1.13.4.jar
classes = classes
FILE_NAME = environment
INPUT_FILE = $(FILE_NAME).txt
EXPECTED_FILE = $(FILE_NAME)_expected.txt

all:
	javac -d classes -sourcepath src src/org/ioopm/calculator/Calculator.java
	
run:
	java -cp classes org.ioopm.calculator.Calculator

test-%: all
	javac -cp "$(JUNIT):classes" -d classes tests/$*.java
	java -jar $(JUNIT) execute --class-path classes --select-class $*

test: all
	javac -cp "junit-platform-console-standalone-1.13.4.jar:classes" -d classes tests/*.java
	java -jar junit-platform-console-standalone-1.13.4.jar execute --class-path classes --scan-class-path

system_test: all
	java -cp classes org.ioopm.calculator.Calculator < tests/system/input/$(INPUT_FILE) > actual.txt
	diff -u tests/system/expected/$(EXPECTED_FILE) actual.txt

old_test:
	javac -d src -sourcepath src src/Test.java
	java -cp src -enableassertions Test

clean:
	rm -rf classes
	rm -f src/org/ioopm/calculator/ast/*.class
