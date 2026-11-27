// ============================================================
// FIRST SWING WINDOW
// ============================================================
// This is the simplest possible Swing application.
// It creates a JFrame (main window) and displays it.
// ============================================================

import javax.swing.*;  // Swing components (JFrame, JButton, etc.)

public class firstwindow {
    public static void main(String[] args) {

        // Critical: all Swing code must run on the EDT.
        SwingUtilities.invokeLater(() -> createAndShowWindow());
    }

    private static void createAndShowWindow() {

        // 1. Create the JFrame (the main window)
        JFrame frame = new JFrame("My First Swing App");

        // 2. Exit the program when the window closes
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 3. Set the window's size in pixels (width x height)
        frame.setSize(500, 400);

        // 4. Center the window on the screen
        frame.setLocationRelativeTo(null);

        // 5. Make the window visible (hidden by default)
        frame.setVisible(true);

        // Log to console to prove we're on the EDT
        System.out.println("Window created on thread: "
                + Thread.currentThread().getName());
    }
}
