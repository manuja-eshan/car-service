/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.car.service.util;

import com.formdev.flatlaf.extras.FlatSVGIcon;
import java.awt.Image;
import java.net.URL;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class AppIconUtil {

    private static Image appIcon;

    static {
        try {
            URL iconPath = AppIconUtil.class.getResource("/lk/car/service/gui/image/appIcon.svg");
            FlatSVGIcon appicon = new FlatSVGIcon(iconPath);
            AppIconUtil.appIcon = appicon.getImage();
        } catch (NullPointerException e) {
            JOptionPane.showMessageDialog(null, "Invalid icon path...");
        }
    }

    public static void applyIcon(JFrame frame) {
        if (frame != null) {
            frame.setIconImage(appIcon);
        }
    }
}
