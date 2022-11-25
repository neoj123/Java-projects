import javax.swing.JFrame;

public class main {

	static void newwindow() {
		JFrame Frame = new JFrame();
		Frame.setSize(100,100);
		Frame.setVisible(true);
		newwindow();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		newwindow();
	}

}
