
package com.sms;

import com.sms.database.DatabaseManager;
import com.sms.gui.LoginFrame;
import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        FlatLightLaf.setup();

        DatabaseManager.initializeDatabase();

        SwingUtilities.invokeLater(() -> {
            LoginFrame login = new LoginFrame();
            login.setVisible(true);
        });
    }
}
