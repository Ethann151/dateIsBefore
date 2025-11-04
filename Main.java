import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Main {

    private static boolean finalizeResponse = false;
    private static boolean isTyping = false;
    private static String currentText = "temp";
    private static int z1 = 0;
    private static int z2 = 0;
    private static int z3 = 0;
    private static int z4 = 0;
    private static int z5 = 0;
    private static int z6 = 0;
    private static int z7 = 0;
    private static int z8 = 0;
    private static int x1 = 0;
    private static int x2 = 0;
    private static int x3 = 0;
    private static int x4 = 0;
    private static int x5 = 0;
    private static int x6 = 0;
    private static int x7 = 0;
    private static int x8 = 0;
    private static int counter = 1;
    
    public static void main(String[] args) {
    
        JFrame frame = new JFrame("Response");
        JTextArea textField = new JTextArea(5, 40);
           textField.setLineWrap(true);
           textField.setWrapStyleWord(true);
           //Edit later vvvvv
        JScrollPane scrollPane = new JScrollPane(textField);
        JLabel statusLabel = new JLabel("Enter your first date.");
        textField.setText("__/__/____");
        
        textField.addKeyListener(new KeyListener() {
            @Override
            public void keyPressed(KeyEvent e) {}
            @Override
            public void keyTyped(KeyEvent e) {}
            @Override
            public void keyReleased(KeyEvent e) {
            if (e.getKeyCode() != KeyEvent.VK_ENTER && counter==1) {
                     z1 = Integer.parseInt(getTextFromTextField(textField).substring(0, 1));
                     counter++;
                     textField.setText(z1+"_/__/____");
                  }
            else if (e.getKeyCode() != KeyEvent.VK_ENTER && counter==2) {
                     z2 = Integer.parseInt(getTextFromTextField(textField).substring(10, 11));
                     counter++;
                     textField.setText(z1+""+z2+"/__/____");
                  }
            else if (e.getKeyCode() != KeyEvent.VK_ENTER && counter==3) {
                     z3 = Integer.parseInt(getTextFromTextField(textField).substring(10, 11));
                     counter++;
                     textField.setText(z1+""+z2+"/"+z3+"_/____");
                  }
            else if (e.getKeyCode() != KeyEvent.VK_ENTER && counter==4) {
                     z4 = Integer.parseInt(getTextFromTextField(textField).substring(10, 11));
                     counter++;
                     textField.setText(z1+""+z2+"/"+z3+""+z4+"/____");
                  }
            else if (e.getKeyCode() != KeyEvent.VK_ENTER && counter==5) {
                     z5 = Integer.parseInt(getTextFromTextField(textField).substring(10, 11));
                     counter++;
                     textField.setText(z1+""+z2+"/"+z3+""+z4+"/"+z5+"___");
                  }
            else if (e.getKeyCode() != KeyEvent.VK_ENTER && counter==6) {
                     z6 = Integer.parseInt(getTextFromTextField(textField).substring(10, 11));
                     counter++;
                     textField.setText(z1+""+z2+"/"+z3+""+z4+"/"+z5+""+z6+"__");
                  }
            else if (e.getKeyCode() != KeyEvent.VK_ENTER && counter==7) {
                     z7 = Integer.parseInt(getTextFromTextField(textField).substring(10, 11));
                     counter++;
                     textField.setText(z1+""+z2+"/"+z3+""+z4+"/"+z5+""+z6+""+z7+"_");
                  }
            else if (e.getKeyCode() != KeyEvent.VK_ENTER && counter==8) {
                     z8 = Integer.parseInt(getTextFromTextField(textField).substring(10, 11));
                     counter++;
                     textField.setText(z1+""+z2+"/"+z3+""+z4+"/"+z5+""+z6+""+z7+""+z8);
                  }
            else if (e.getKeyCode() != KeyEvent.VK_BACK_SPACE && counter==9) {
                     counter++;
                     textField.setText("__/__/____");
                     statusLabel.setText("Enter your second date.");
                  }
            else if (e.getKeyCode() != KeyEvent.VK_ENTER && counter==10) {
                     x1 = Integer.parseInt(getTextFromTextField(textField).substring(10, 11));
                     counter++;
                     textField.setText(x1+"_/__/____");
                  }
            else if (e.getKeyCode() != KeyEvent.VK_ENTER && counter==11) {
                     x2 = Integer.parseInt(getTextFromTextField(textField).substring(10, 11));
                     counter++;
                     textField.setText(x1+""+x2+"/__/____");
                  }
            else if (e.getKeyCode() != KeyEvent.VK_ENTER && counter==12) {
                     x3 = Integer.parseInt(getTextFromTextField(textField).substring(10, 11));
                     counter++;
                     textField.setText(x1+""+x2+"/"+x3+"_/____");
                  }
            else if (e.getKeyCode() != KeyEvent.VK_ENTER && counter==13) {
                     x4 = Integer.parseInt(getTextFromTextField(textField).substring(10, 11));
                     counter++;
                     textField.setText(x1+""+x2+"/"+x3+""+x4+"/____");
                  }
            else if (e.getKeyCode() != KeyEvent.VK_ENTER && counter==14) {
                     x5 = Integer.parseInt(getTextFromTextField(textField).substring(10, 11));
                     counter++;
                     textField.setText(x1+""+x2+"/"+x3+""+x4+"/"+x5+"___");
                  }
            else if (e.getKeyCode() != KeyEvent.VK_ENTER && counter==15) {
                     x6 = Integer.parseInt(getTextFromTextField(textField).substring(10, 11));
                     counter++;
                     textField.setText(x1+""+x2+"/"+x3+""+x4+"/"+x5+""+x6+"__");
                  }
            else if (e.getKeyCode() != KeyEvent.VK_ENTER && counter==16) {
                     x7 = Integer.parseInt(getTextFromTextField(textField).substring(10, 11));
                     counter++;
                     textField.setText(x1+""+x2+"/"+x3+""+x4+"/"+x5+""+x6+""+x7+"_");
                  }
            else if (e.getKeyCode() != KeyEvent.VK_ENTER && counter==17) {
                     x8 = Integer.parseInt(getTextFromTextField(textField).substring(10, 11));
                     counter++;
                     textField.setText(x1+""+x2+"/"+x3+""+x4+"/"+x5+""+x6+""+x7+""+x8);
                  }      
                  
                  
                  
                  
            else {
                  textField.setText(x1+""+x2+"/"+x3+""+x4+"/"+x5+""+x6+""+x7+""+x8);
                  if ((z5*1000 + z6*100 + z7*10 +z8) != (x5*1000 + x6*100 + x7*10 +x8)) {
                     if ((z5*1000 + z6*100 + z7*10 +z8) > (x5*1000 + x6*100 + x7*10 +x8)) {
                     System.out.println(z1+""+z2+"/"+z3+""+z4+"/"+z5+""+z6+""+z7+""+z8+" is greater than "+x1+""+x2+"/"+x3+""+x4+"/"+x5+""+x6+""+x7+""+x8+"!");
                     }
                     else {
                     System.out.println(z1+""+z2+"/"+z3+""+z4+"/"+z5+""+z6+""+z7+""+z8+" is less than "+x1+""+x2+"/"+x3+""+x4+"/"+x5+""+x6+""+x7+""+x8+"!");
                     }
                  }
                  else if ((z1*10 + z2) != (x1*10 + x2)) {
                  if ((z1*10 + z2) > (x1*10 + x2)) {
                  System.out.println(z1+""+z2+"/"+z3+""+z4+"/"+z5+""+z6+""+z7+""+z8+" is greater than "+x1+""+x2+"/"+x3+""+x4+"/"+x5+""+x6+""+x7+""+x8+"!");
                  }
                  else {
                  System.out.println(z1+""+z2+"/"+z3+""+z4+"/"+z5+""+z6+""+z7+""+z8+" is less than "+x1+""+x2+"/"+x3+""+x4+"/"+x5+""+x6+""+x7+""+x8+"!");
                  }
                  }
                  else {
                  if ((z3*10 + z4) > (x3*10 + x4)) {
                  System.out.println(z1+""+z2+"/"+z3+""+z4+"/"+z5+""+z6+""+z7+""+z8+" is greater than "+x1+""+x2+"/"+x3+""+x4+"/"+x5+""+x6+""+x7+""+x8+"!");
                  }
                  else if ((z3*10 + z4) < (x3*10 + x4)) {
                  System.out.println(z1+""+z2+"/"+z3+""+z4+"/"+z5+""+z6+""+z7+""+z8+" is less than "+x1+""+x2+"/"+x3+""+x4+"/"+x5+""+x6+""+x7+""+x8+"!");
                  }
                  else {
                  System.out.println("The dates are equal!");
                  }
                  }
            }}
        });

        frame.add(textField, java.awt.BorderLayout.NORTH);
        frame.add(statusLabel, java.awt.BorderLayout.SOUTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);

    }
    private static String getTextFromTextField(JTextArea textField) {
        return textField.getText().trim();  // Ensure you remove extra spaces
    }
}
