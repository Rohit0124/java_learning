package JavaPackage;
import javax.swing.*;
import java.awt.*;

public class Project extends JFrame
{
	private JLabel heading;
	private JLabel clockLabel;
	
	private Font font = new Font("Roboto", Font.BOLD, 35);
	
	Project()
	{
		super.setTitle("My Clock");
		super.setSize(400, 400);
		this.createGUI();
		super.setVisible(true);
	
	}
	public void createGUI()
	{
		heading = new JLabel("My Clock");
		clockLabel = new JLabel("clock");
		heading.setFont(font);
		clockLabel.setFont(font);
	}
}
