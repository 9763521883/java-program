import javax.swing.*;
public class menuex {
public static void main(String[] args) {
JFrame frame = new JFrame("Menu Example");
// Create the menu bar
JMenuBar menuBar = new JMenuBar();
// Create a menu
JMenu fileMenu = new JMenu("File");
// Create menu items
JMenuItem newItem = new JMenuItem("New");
JMenuItem exitItem = new JMenuItem("Exit");
// Add menu items to the menu
fileMenu.add(newItem);
fileMenu.add(exitItem);
// Add the menu to the menu bar
menuBar.add(fileMenu);
// Set the menu bar for the frame
frame.setJMenuBar(menuBar);
frame.setSize(400, 300);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setVisible(true);
}
}