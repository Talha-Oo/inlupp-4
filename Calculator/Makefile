all:
	javac -d classes -sourcepath src src/org/ioopm/calculator/Calculator.java
	
run:
	java -cp classes org.ioopm.calculator.Calculator

test:
	javac -cp "junit-platform-console-standalone-1.13.4.jar:classes" -d classes tests/MyTests.java
	java -jar junit-platform-console-standalone-1.13.4.jar execute --class-path classes --select-class MyTests

other_test:
	javac -d src -sourcepath src src/Test.java
	java -cp src -enableassertions Test

clean:
	rm -rf classes
	rm -f src/org/ioopm/calculator/ast/*.class
