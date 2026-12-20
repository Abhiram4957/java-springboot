package day03;
interface Camera{
	void takePhoto();
}
interface MusicPlayer{
	void playMusic();
}
interface GPS{
	void navigate();
}
class Smartphone implements Camera, MusicPlayer, GPS{
	@Override
	public void takePhoto(){
		System.out.println("Taking photo");
	}
	@Override
	public void playMusic(){
		System.out.println("Playing music");
	}

	@Override
	public void navigate() {
		System.out.println("Navigating to destination");
	}
}
public class MultiInterfaces {
	public static void main(String[] args) {
		Smartphone s1=new Smartphone();
		s1.takePhoto();
		s1.playMusic();
		s1.navigate();
	}
}
