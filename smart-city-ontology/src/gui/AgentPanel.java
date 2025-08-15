package gui;

import javax.swing.*;
import java.awt.*;

public class AgentPanel extends JPanel {
    public AgentPanel() {
        setLayout(new GridLayout(2, 1));
        add(new JLabel("Simulation Multi-Agent pour assistance intelligente"));
    }
}