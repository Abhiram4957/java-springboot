- java architecture
	- JDK: Develop, compile and run Java programs
	- JRE: Provide the environment to run Java programs
	- JVM: Execute Java bytecode
	- ![[{8535DDAF-58CB-462D-954B-96CFFEA1F633}.png|272]]
	- JDK provides development tools and runtime components, JRE provides the runtime environment, JVM executes bytecode.

- Java code structure:
	 public class Main {
		 public static void main(String[] args) {
		     System.out.println("Hello, Java!");
		    }
		}
	- |`public`|Accessible from outside the class|
	- |`class`|Defines a class|
	- |`Main`|Class name|
	- |`static`|Method belongs to the class|
	- |`void`|Method returns no value|
	- |`main`|Entry point of the program|
	- |`String[] args`|Command-line arguments|
	- |`System.out.println()`|Prints output with a new line|

- data types:
	- ![[{739B4288-8202-4933-B147-6856F72A1850}.png|440]]
	- Primitive data types:
		- byte - 8 bits
		- short - 16
		- int - 32
		- long - 64
		- float - 32
		- double - 64
		- char - 16
		- boolean

- Operators:
		- ![[{73CB71A9-3D35-4473-9DBB-D3CFF2C55BD8}.png|526]]

- Decision making:
		-![[{CE4A3E91-12C2-4552-AD3C-31B3EC6B8119}.png]]

- Methods(functions):
		- ![[{AD8E7897-0AFF-4B53-B7D9-D8A8FA8A74C2}.png|574]]
	- types:
		- Instance method: Belongs to an object and can access instance and static members of its class.
		- Static Method: Belongs to a class and can be called without creating an object.
		- ![[{8753040F-44A2-4E9A-BEA8-3A483F8582DD}.png|362]]


- User input in java:
		  ![[{56E36E50-2390-4E0A-8665-6064097C49BC}.png|341]]


- Arrays: stores multiple values of the same declared type under a single variable name, accessed using index
	- arrays have fixed length after creation.
	- declaring array:
		- int[] arr= new int[5];
		- int[] arr = {10, 20, 30, 40, 50};
	- ![[20261215105713.png|420]]

- Strings: sequence of chars
	- String str = "Hello"; // strings are immutable
	- StringBuilder sb = new StringBuilder("Java");
	- ![[{BFB1F877-E9F7-454E-8EC6-380AF9759AC2}.png|596]]
