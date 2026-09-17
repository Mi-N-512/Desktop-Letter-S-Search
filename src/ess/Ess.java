/*Contributor 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ess;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Ess {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
           String word = JOptionPane.showInputDialog ("Enter a word 'last' to teminate");
      
         while (!(word.equalsIgnoreCase ("last")))
         {
            if (word.indexOf ('s') != -1 || word.indexOf ('S') != -1)
            {
               System.out.println ("the word " + word + " contains an <s>");
            } 
            else
            {
               System.out.println ("there is no <s>");
            }
            word = JOptionPane.showInputDialog ("Enter a word 'last' to teminate");
    
}
    }}