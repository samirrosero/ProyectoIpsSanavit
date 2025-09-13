package app;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import model.*;

public class VentanaPaciente extends JFrame{
    private JLabel Nombre, Correo, Edad,Telefono ,Sexo ,Direccion ,Identificacion;
    private JButton btnAgendarCita;

    public VentanaPaciente(usuario usuarioActual){
        setTitle("Panel del Paciente");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        

        PacienteDAO pacienteDAO = new PacienteDAO();
        paciente pacienteActual = pacienteDAO.obtenerPacientePorIdUsuario(usuarioActual.getIdUsuario());

        JPanel fondo = new JPanel(new BorderLayout());
        fondo.setBackground(new Color( 110, 180, 255)); // 0, 123, 255 Azul similar a Salud Total

        JLabel lblBienvenida = new JLabel("Bienvenido (a) " + (pacienteActual != null ? pacienteActual.getNombre() : ""));
        lblBienvenida.setForeground(Color.BLACK);
        lblBienvenida.setFont(new Font("Arial", Font.BOLD, 16));
        lblBienvenida.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 0));
        fondo.add(lblBienvenida, BorderLayout.WEST);


        // Cargar el logo
        ImageIcon logoIcon = new ImageIcon("C:\\Users\\samir\\OneDrive\\Escritorio\\OneDrive\\Documentos\\prototipo\\logo2.png"); // CAMBIA esto por la ruta real
        Image imagenEscalada = logoIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        JLabel lblLogo = new JLabel(new ImageIcon(imagenEscalada));
        lblLogo.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 15));
        fondo.add(lblLogo, BorderLayout.EAST);

        add(fondo, BorderLayout.NORTH);
        // FIN ENCABEZADO
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.PAGE_AXIS));
        panel.setBackground(new Color(230, 245, 255));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 80, 50, 80));

        Nombre = new JLabel("Nombre: "+ (pacienteActual != null ? pacienteActual.getNombre(): "No encontrado"));
        Correo = new JLabel("Correo: "+ (pacienteActual != null ? pacienteActual.getCorreo(): "No encontraod"));
        Edad = new JLabel("Edad: "+ (pacienteActual != null? pacienteActual.getEdad():"No encontrada"));
        Telefono = new JLabel("Telefono: "+ (pacienteActual!= null ? pacienteActual.getTelefono():"no genero"));
        Sexo = new JLabel("Sexo: "+ (pacienteActual != null ? pacienteActual.getSexo(): "No encontraod"));
        Direccion = new JLabel("Direccion: "+ (pacienteActual != null? pacienteActual.getDireccion():"No encontrada"));
        Identificacion = new JLabel("Identificacion: "+ (pacienteActual!= null ? pacienteActual.getIdentificacion():"no genero")); 
        
        //Agregar Boton para agendar cita
        btnAgendarCita = new JButton("Agendar Cita");
        btnAgendarCita.addActionListener(e ->{
            new VentanaAgendarCita(pacienteActual);
        });
        panel.add(Nombre);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(Correo);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(Edad);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(Telefono);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(Sexo);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(Direccion);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(Identificacion);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(btnAgendarCita);
        add(panel);
            setVisible(true);

    }
}
