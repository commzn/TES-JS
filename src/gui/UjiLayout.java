package gui;

import java.awt.*;
import javax.swing.*;

// kelas sementara untuk E.1: ganti BorderLayout dengan FlowLayout lalu GridLayout(2, 3)
public class UjiLayout {
    public static void main(String[] args) {
        JFrame f = new JFrame("Uji Layout");
        f.setLayout(new BorderLayout());
        f.add(new JButton("NORTH"), BorderLayout.NORTH);
        f.add(new JButton("SOUTH"), BorderLayout.SOUTH);
        f.add(new JButton("WEST"), BorderLayout.WEST);
        f.add(new JButton("EAST"), BorderLayout.EAST);
        f.add(new JButton("CENTER"), BorderLayout.CENTER);
        f.setSize(500, 300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
