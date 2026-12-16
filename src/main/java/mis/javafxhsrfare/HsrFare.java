/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */
package mis.javafxhsrfare;

public class HsrFare {
    private String[] stations = {"台北", "台中", "嘉義", "左營"};
    // 票價表：price[起點][終點]
    private int[][] price = {
        {0, 700, 1350, 1490},
        {700, 0, 650, 790},
        {1350, 650, 0, 140},
        {1490, 790, 140, 0}
    };

    private int fromIndex;
    private int toIndex;

    public String[] getStations() {
        return stations;
    }

    public void setTrip(int from, int to) {
        this.fromIndex = from;
        this.toIndex = to;
    }

    public int getFare(boolean child) {
        int basePrice = price[fromIndex][toIndex];
        return child ? basePrice / 2 : basePrice;
    }
}