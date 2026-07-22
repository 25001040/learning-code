/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.randomguess;

import javax.swing.JOptionPane;

/**
 *
 * @author 25001040
 */
public class RandomGuess {

    public static void main(String[] args) {
        
        JOptionPane.showMessageDialog(null,
    "Think of a number between 1 and 10.");
        int randomNumber = (int)
                (Math.random() * 10) + 1;
        JOptionPane.showMessageDialog(null,
                "The number is " + randomNumber);
    }
}
