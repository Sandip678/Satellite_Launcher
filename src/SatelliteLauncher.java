import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SatelliteLauncher extends JFrame {

    //important componants
    private int rocketY = 530;
    private double angle = 0;
    private int earthX = 350;
    private int earthY = 100;
    private int radius = 100;

    //Use Timer class objects
    private Timer rocketTimer, orbitTimer,rocketReturnTimer;

    //componants
    JPanel rocketPanel, earthPanel, satellitePanel;
    JButton disconnectButton,launchButton;

    public SatelliteLauncher() throws HeadlessException {

        // Create JFrame

        setTitle("Satellite Launcher Project");
        setSize(800,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocation(300, 150);
        setLayout(null);

        //set Background image in JFrame
        ImageIcon back = new ImageIcon(getClass().getResource("images/background.png"));
        JLabel backround = new JLabel(back);
        backround.setBounds(0,0,800,600);
        add(backround);

        //create earth

        earthPanel = new JPanel();
        earthPanel.setBounds(earthX, earthY,100,100);
        earthPanel.setOpaque(false);
        backround.add(earthPanel);

        ImageIcon earth = new ImageIcon(getClass().getResource("images/earth.gif"));
        JLabel earthLabel = new JLabel(earth);
        earthLabel.setBounds(0,0,80,80);
        earthPanel.add(earthLabel);

        //create rocket

        rocketPanel = new JPanel();
        rocketPanel.setBounds(370,rocketY, 30, 70);
        rocketPanel.setOpaque(false);
        backround.add(rocketPanel);

        ImageIcon rocket = new ImageIcon(getClass().getResource("images/rocket.png"));
        Image rocket1 = rocket.getImage().getScaledInstance(30, 70, Image.SCALE_DEFAULT);
        ImageIcon rocket2 = new ImageIcon(rocket1);
        JLabel rocketLabel = new JLabel(rocket2);
        rocketLabel.setBounds(0,0,30,70);
        rocketPanel.add(rocketLabel);

        //create satellite

        satellitePanel = new JPanel();
        satellitePanel.setBounds(370,rocketY, 30, 30);
        satellitePanel.setOpaque(false);
        backround.add(satellitePanel);

        ImageIcon satellite = new ImageIcon(getClass().getResource("images/satelite.png"));
        Image satellite1 = satellite.getImage().getScaledInstance(30, 30, Image.SCALE_DEFAULT);
        ImageIcon satellite2 = new ImageIcon(satellite1);
        JLabel satelliteLabel = new JLabel(satellite2);
        satelliteLabel.setBounds(0,0,30,70);
        satellitePanel.add(satelliteLabel);


        //Launch Button
        launchButton = new JButton("Launch");
        launchButton.setBounds(50, 500,100,30);
        launchButton.setBackground(new Color(253, 97,0, 242));
        launchButton.setForeground(new Color(255,255,255));
        launchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                disconnectButton.setEnabled(true);
                disconnectButton.setOpaque(true);
                disconnectButton.setBackground(new Color(0, 73, 9, 187));
                disconnectButton.setForeground(new Color(255,255,255));
                StartRocketAnimation();
                launchButton.setEnabled(false);
                launchButton.setOpaque(false);
            }
        });
        backround.add(launchButton);

        //Disconnect Button
        disconnectButton = new JButton("Disconnect");
        disconnectButton.setBounds(200, 500,100,30);
        disconnectButton.setBackground(new Color(0, 73, 9, 187));
        disconnectButton.setForeground(new Color(255,255,255));
        disconnectButton.setEnabled(false);
        disconnectButton.setOpaque(false);
        disconnectButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                rocketTimer.stop();
                startSatelliteOrbitAnimation();
                disconnectButton.setEnabled(false);
                startRocketReturnAnimation();

            }
        });
        backround.add(disconnectButton);


        setVisible(true);
    }

    //Rocket Animation start
    private  void StartRocketAnimation(){

        rocketTimer = new Timer(50, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(rocketY >150){

                    rocketY = rocketY-5;
                    rocketPanel.setBounds(370,rocketY, 30, 70);
                    satellitePanel.setBounds(370,rocketY, 30, 30);

                }else{
                    rocketTimer.stop();
                }
            }
        });
        rocketTimer.start();
    }
   // satellite orbit start
    private  void startSatelliteOrbitAnimation(){
        orbitTimer = new Timer(50, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                 angle = angle+0.05;
                if(angle>2*Math.PI){
                     angle =0;
                }

                int earthCenterX = earthX +earthPanel.getWidth()/2;
                int earthCenterY = earthY+ earthPanel.getHeight()/2;

                int satelliteX = (int)(earthCenterX+Math.cos(angle)
                        *radius -satellitePanel.getWidth()/2);
                int satelliteY = (int) (earthCenterY+Math.sin(angle)
                        *radius-satellitePanel.getHeight()/2);

                satellitePanel.setBounds(satelliteX, satelliteY, 30, 30);

            }
        });
         orbitTimer.start();
    }

    //rocket return animation

    private void startRocketReturnAnimation(){
        rocketReturnTimer = new Timer(50, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(rocketY< 530){

                    rocketY = rocketY+5;
                    rocketPanel.setBounds(370,rocketY, 30, 70);
                }
            }
        });
      rocketReturnTimer.start();
    }

    public static void main(String[] args) {
        new SatelliteLauncher();
    }
}
