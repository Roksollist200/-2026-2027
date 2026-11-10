package org.example;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Graphs extends JFrame {

    public Graphs(List<Double> glucose, List<Double> insulin) {
        setTitle("Модель зависимости инсулина и глюкозы");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
    }
}
