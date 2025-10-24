//Program Name: Draw.java
//Author: William Perez
//Description: This program creates a sorting algorithm visualizer app -
//to visualize the speed and behavior of BubbleSort, InsertionSort, QuickSort and SelectionSort

import java.util.ArrayList;
import java.util.Collections;
import javax.swing.*;
import java.awt.*;

public class Draw extends JPanel {
	
    ArrayList<Integer> nums;

    public Draw(ArrayList<Integer> array) {
        nums = array;
        
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int idx = 0; idx < nums.size(); idx++) {
        	
            //super.paintComponent(g);
            g.setColor(Color.magenta);
            g.fillRect(10 + 15 * (idx) + 2 * (idx), 502 - nums.get(idx), 15, nums.get(idx));
            
        }

    }

    public void updateArray(ArrayList<Integer> array) {
    	
        nums = array;
        
    }
}