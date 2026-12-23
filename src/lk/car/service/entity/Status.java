/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package lk.car.service.entity;

public enum Status {
    ACTIVE(1), INACTIVE(0);
    private final int id;

    private Status(int id) {
        this.id = id;
    }

    public int getId() {
        return this.id;
    }

}
