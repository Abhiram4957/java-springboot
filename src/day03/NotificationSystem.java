package day03;

interface Notification{
	void send(String message);
	default void log(){
		System.out.println("Notification is being processed");
	}
}
class Email implements Notification{
	@Override
	public void send(String message){
		log();
		System.out.println("Email:"+message);
	}
}
class SMS implements Notification{
	@Override
	public void send(String message){
		log();
		System.out.println("SMS:"+message);
	}
}
class Push implements Notification{
	@Override
	public void send(String message){
		log();
		System.out.println("Push:"+message);
	}
}

public class NotificationSystem {
	public static void main(String[] args) {

		Notification n1=new Email();
		Notification n2=new SMS();
		Notification n3=new Push();

		n1.send("Welcome to our application");
		n2.send("Your OTP is 1234");
		n3.send("You have a new message");
	}
}
