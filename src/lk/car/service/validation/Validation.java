/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package lk.car.service.validation;

public enum Validation {
    MOBILE() {
        @Override
        public String validate() {
                return "^(0{1})(7{1})([0|1|2|4|5|6|7|8]{1})([0-9]{7})";
        }
        
    },
    PASSWORD() {
        @Override
        public String validate() {
            return "^.*(?=.{8,})(?=..*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=]).*$";
        }
        
    };

    public String validate() {
        return "";
    }

}
