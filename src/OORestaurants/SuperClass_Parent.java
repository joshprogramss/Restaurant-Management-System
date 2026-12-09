/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package OORestaurants;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author joshu
 */
public class SuperClass_Parent {
    public double ChickenSandwich;
    public double ChickenSandwichC;
    public double BaconCheeseB;
    public double ChickenSandwichDeluxe;
    public double CheeseBurger;
    
    public double MilkShake;
    public double VanillaCone;
    public double ClasVanilla;
    public double VanMilkShake;
    public double SelfServeDrink;
    
    
    public double Meals;
    public double Drinks;
    public double TotalofMD;
    
    public double AllTotalofMD;
    
    public double getAmount() {
        Meals = ChickenSandwich + ChickenSandwichC + BaconCheeseB + ChickenSandwichDeluxe + CheeseBurger;
        Drinks = MilkShake + VanillaCone + ClasVanilla + VanMilkShake + SelfServeDrink;
        TotalofMD = Meals + Drinks;
        AllTotalofMD = Meals;
        return AllTotalofMD;
    }
    
    private JFrame frame;
    
    public void iExitSystem() {
        frame = new JFrame("Exit");
        
        if (JOptionPane.showConfirmDialog(frame, "Confirm if you want to exit", "Resturant Management Systems",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_NO_OPTION) {
            System.exit(0);
        }
    }
    //=================price=========
    public double pChickenSandwich = 8.50;
    public double pChickenSandwichC = 13.50;
    public double pBaconCheeseB = 10.50;
    public double pChickenSandwichDeluxe = 11.50;
    public double pCheeseBurger = 9.50;
    
    public double pMilkShake = 4.20;
    public double pVanillaCone = 3.00;
    public double pClasVanilla = 5.00;
    public double pVanMilkShake = 5.60;
    public double pSelfServeDrink = 3.30;
    //================
    
    public double mcTax = 0.90;
    public double cFindTax(double cAmount) {
        double FindTax = cAmount - (cAmount * mcTax);
        return FindTax;
    }
    //=============
}
