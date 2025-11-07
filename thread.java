import javax.swing.*;
public class thread {
public static void main(String[] args) {
// Ensure the UI is created and updated in the Event Dispatch Thread
SwingUtilities.invokeLater(new Runnable() {
@Override
public void run() {
JFrame frame = new JFrame("Swing EDT Example");
frame.setSize(300, 200);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setVisible(true);
}
});
}
}