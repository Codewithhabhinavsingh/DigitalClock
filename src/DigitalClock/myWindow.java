package DigitalClock;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

public class myWindow extends JFrame
{
    public JLabel heading;
   public JLabel ClockLabel;
    public Font font = new Font("",Font.BOLD,35);

    myWindow(){
        super.setTitle("MY Clock");
        super.setSize(400,400);
        super.setLocation(300,50);
        this.CreateGUI();
        super.setVisible(true);
        this.startclock();
    }
    public void CreateGUI()
    {  // creating gui of clock
        heading=new JLabel("my clock");
        ClockLabel=new JLabel("Clock");
        heading.setFont(font);
        ClockLabel.setFont(font);
        this.setLayout(new GridLayout(2,1));
        this.add(heading);
        this.add(ClockLabel);


    }
    public void startclock()
    {
        Timer timer=new Timer(1000, new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e) {
                String dateTimer=new Date().toString();
                ClockLabel.setText(dateTimer);



            }
        });
        timer.start();
    }


}
