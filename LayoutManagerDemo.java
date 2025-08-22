// Aim of the Experiment: Program to demonstrate Layout managers

import javax.swing.*;
import java.awt.*;

public class LayoutManagerDemo {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Layout Managers Demo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        // Create a panel with FlowLayout

        JPanel flowPanel = new JPanel(new FlowLayout());

        JButton btnFlow1 = new JButton("Button 1");

        JButton btnFlow2 = new JButton("Button 2");

        JButton btnFlow3 = new JButton("Button 3");

        flowPanel.add(btnFlow1);

        flowPanel.add(btnFlow2);

        flowPanel.add(btnFlow3);

        // Create a panel with GridLayout

        JPanel gridPanel = new JPanel(new GridLayout(2, 2));

        JButton btnGrid1 = new JButton("Button 1");

        JButton btnGrid2 = new JButton("Button 2");

        JButton btnGrid3 = new JButton("Button 3");

        JButton btnGrid4 = new JButton("Button 4");

        gridPanel.add(btnGrid1);

        gridPanel.add(btnGrid2);

        gridPanel.add(btnGrid3);

        gridPanel.add(btnGrid4);

        // Create a panel with BorderLayout

        JPanel borderPanel = new JPanel(new BorderLayout());

        JButton btnNorth = new JButton("North");

        JButton btnSouth = new JButton("South");

        JButton btnEast = new JButton("East");

        JButton btnWest = new JButton("West");

        JButton btnCenter = new JButton("Center");

        borderPanel.add(btnNorth, BorderLayout.NORTH);

        borderPanel.add(btnSouth, BorderLayout.SOUTH);

        borderPanel.add(btnEast, BorderLayout.EAST);

        borderPanel.add(btnWest, BorderLayout.WEST);
        borderPanel.add(btnCenter, BorderLayout.CENTER);

        // Add panels to the frame

        frame.setLayout(new GridLayout(3, 1)); // Use GridLayout for main layout

        frame.add(flowPanel);

        frame.add(gridPanel);

        frame.add(borderPanel);

        frame.setVisible(true);

    }
}