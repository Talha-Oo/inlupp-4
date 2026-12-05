JUNIT = junit-platform-console-standalone-1.13.4.jar
classes = classes

all:
	mkdir -p classes
	javac -d classes -sourcepath src $$(find src/org/ioopm/calculator -name "*.java")
	
run:
	java -cp classes org.ioopm.calculator.Calculator

test-%:
	javac -cp "$(JUNIT):classes" -d classes tests/$*.java
	java -jar $(JUNIT) execute --class-path classes --select-class $*

tests: all
	javac -cp "$(JUNIT):classes" -d classes tests/*.java
	java -jar $(JUNIT) execute --class-path classes --scan-class-path

other_test:
	javac -d src -sourcepath src src/CalculatorTest.java
	java -cp src -enableassertions CalculatorTest

clean:
	rm -rf classes
	rm -f src/org/ioopm/calculator/ast/*.class
