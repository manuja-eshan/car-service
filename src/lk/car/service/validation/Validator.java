package lk.car.service.validation;

import javax.swing.JOptionPane;

public class Validator {

    public static boolean isPasswordValid(String value) {
        if (value.isBlank()) {
            JOptionPane.showMessageDialog(null,
                    "Password can not be empty",
                    "Email Validation",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        } else if (!value.matches(Validation.PASSWORD.validate())) {
            JOptionPane.showMessageDialog(null,
                    "Password must include the following characters. \n"
                    + "At least one lowercase, \n"
                    + "at least one uppercase, \n"
                    + "a special character, \n"
                    + "and at least one digit. \n"
                    + "The password must be greater than 4 and less than 8 characters",
                    "Password Validation",
                    JOptionPane.WARNING_MESSAGE);
            return false;

        }
        return true;
    }

    public static boolean isMobileValid(String value) {

        if (value.isBlank()) {
            JOptionPane.showMessageDialog(null,
                    "Mobile No can not be empty",
                    "Mobile Validation",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        } else if (!value.matches(Validation.MOBILE.validate())) {
            JOptionPane.showMessageDialog(null,
                    "Enter a valid Mobile Number",
                    "Mobile Validation",
                    JOptionPane.WARNING_MESSAGE);
            return false;

        }
        return true;
    }

}
