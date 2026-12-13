package org.mdigital;

public class Golf {
    static void main() {
        System.out.println(scoreFor(5, 3));
    }

    static String scoreFor(int par, int strokes) {
        String[] shotNames = {"Hole in one!", "Eagle", "Birdie", "Par", "Bogey", "Double Bogey", "Quit"};

        if (strokes == 1) {
            return shotNames[0];
        } else if (strokes <= par - 2) {
            return shotNames[1];
        } else if (strokes == par - 1) {
            return shotNames[2];
        } else if (strokes == par) {
            return shotNames[3];
        } else if (strokes == par + 1) {
            return shotNames[4];
        } else if (strokes == par + 2) {
            return shotNames[5];
        } else if (strokes >= par +3) {
            return shotNames[6];
        }
        return "";
    }
}
