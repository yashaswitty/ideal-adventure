import java.awt.*;
import java.awt.event.*;
public class ButtonDemo extends Frame implements ActionListener 
{
    String msg=" ";
    Button b1,b2,b3;
    public ButtonDemo() 
    {
        setLayout(new FlowLayout());
        b1=new Button("YES");
        b2=new Button("NO");
        b3=new Button("UNDECIDED");
        add(b1);
        add(b2);
        add(b3);
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        addWindowListener(new WindowAdapter() 
        {
            public void windowClosing(WindowEvent we) 
            {
                System.exit(0);
            }
        });
    }
    public void actionPerformed(ActionEvent ae) 
    {
        String str=ae.getActionCommand();
        if(str.equals("YES")) 
        {
            msg="You Clicked YES Button!";
        } 
        else if(str.equals("NO")) 
        {
            msg="You Clicked NO Button!";
        } 
        else 
        {
            msg="You pressed Undecided Button!";
        }
        repaint();
    }

    public void paint(Graphics g) 
    {
        g.drawString(msg,20,100);  
    }
    public static void main(String[] args) 
    {
        ButtonDemo bd=new ButtonDemo();
        bd.setSize(new Dimension(400,200));
        bd.setTitle("Button Demo");
        bd.setVisible(true);
    }
}