JUNIT = junit-platform-console-standalone-1.13.4.jar
classes = classes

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

other_test:
	javac -d src -sourcepath src src/Test.java
	java -cp src -enableassertions Test

clean:
	rm -rf classes
	rm -f src/org/ioopm/calculator/ast/*.class
