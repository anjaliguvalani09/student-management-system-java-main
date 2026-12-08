package sms;

import sms.gui.LoginFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Ensure DB initialization
        sms.services.DB.init();
        SwingUtilities.invokeLater(() -> new LoginFrame());
    }
}

