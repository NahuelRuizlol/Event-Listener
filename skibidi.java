package Event_Listener;

import javax.swing.*;
import java.awt.event.*;

public class skibidi extends JFrame {

    public skibidi() {
        setTitle("Sigma");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 20, 80, 25);
        JTextField txtNombre = new JTextField();
        txtNombre.setBounds(100, 20, 150, 25);

        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(20, 60, 80, 25);
        JTextField txtApellido = new JTextField();
        txtApellido.setBounds(100, 60, 150, 25);

        JButton btnMostrar = new JButton("Mostrar");
        btnMostrar.setBounds(100, 100, 100, 30);

        btnMostrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nombre = txtNombre.getText();
                String apellido = txtApellido.getText();
                System.out.println("Nombre: " + nombre);
                System.out.println("Apellido: " + apellido);
            }
        });

        add(lblNombre);
        add(txtNombre);
        add(lblApellido);
        add(txtApellido);
        add(btnMostrar);

        setLocationRelativeTo(null);
        setVisible(true); 
    }

    public static void main(String[] args) {
        new skibidi();
    }
}
