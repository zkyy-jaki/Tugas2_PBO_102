/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Audisi;

/**
 *
 * @author LENOVO
 */
public class Soloist extends Participant {

    public Soloist(String name, int totalCrew) {
        super(name, totalCrew);
    }

    @Override
    public void validateCrew() throws InvalidMemberException {
        if (getTotalCrew() > 3) {
            throw new InvalidMemberException("Soloist hanya boleh maksimal 3 orang (termasuk penyanyi).");
        }
    }

    @Override
    public void performSoundcheck() {
        System.out.println("Menyiapkan 1 mic vokal utama untuk " + getName() + "...");
    }
}
