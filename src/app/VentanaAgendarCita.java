package app;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Date;
import java.sql.Time;
import java.util.List;
import model.*;

public class VentanaAgendarCita extends JFrame {

    private JComboBox<String> comboEspecialidad;
    private JComboBox<medico> comboMedico;
    private JTextField txtFecha;
    private JTextField txtHora;
    private JComboBox<String> comboModalidad;
    private JButton btnAgendar;

    public VentanaAgendarCita(paciente pacienteActual) {
        setTitle("Agendamiento de Cita");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel superior con logo y saludo
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(new Color(123, 229, 144));
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JLabel lblTitulo = new JLabel("Agendamiento de cita Sr(a): " + pacienteActual.getNombre());
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setForeground(Color.BLACK);
        panelSuperior.add(lblTitulo, BorderLayout.WEST);

        ImageIcon logoIcon = new ImageIcon("C:\\Users\\samir\\OneDrive\\Escritorio\\OneDrive\\Documentos\\prototipo\\logo2.png");
        Image imagenEscalada = logoIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        JLabel lblLogo = new JLabel(new ImageIcon(imagenEscalada));
        panelSuperior.add(lblLogo, BorderLayout.EAST);

        add(panelSuperior, BorderLayout.NORTH);

        // Panel central con los campos del formulario
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        panelFormulario.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;

        comboEspecialidad = new JComboBox<>();
        comboMedico = new JComboBox<>();
        txtFecha = new JTextField(); // yyyy-mm-dd
        txtHora = new JTextField();  // HH:mm:ss
        comboModalidad = new JComboBox<>(new String[] { "Presencial", "Virtual" });
        btnAgendar = new JButton("Agendar Cita");

        panelFormulario.add(new JLabel("Especialidad:"), gbc); gbc.gridx = 1;
        panelFormulario.add(comboEspecialidad, gbc); gbc.gridx = 0; gbc.gridy++;

        panelFormulario.add(new JLabel("Médico:"), gbc); gbc.gridx = 1;
        panelFormulario.add(comboMedico, gbc); gbc.gridx = 0; gbc.gridy++;

        panelFormulario.add(new JLabel("Fecha (yyyy-mm-dd):"), gbc); gbc.gridx = 1;
        panelFormulario.add(txtFecha, gbc); gbc.gridx = 0; gbc.gridy++;

        panelFormulario.add(new JLabel("Hora (HH:mm:ss):"), gbc); gbc.gridx = 1;
        panelFormulario.add(txtHora, gbc); gbc.gridx = 0; gbc.gridy++;

        panelFormulario.add(new JLabel("Modalidad:"), gbc); gbc.gridx = 1;
        panelFormulario.add(comboModalidad, gbc); gbc.gridx = 0; gbc.gridy++;

        gbc.gridwidth = 2;
        panelFormulario.add(btnAgendar, gbc);

        add(panelFormulario, BorderLayout.CENTER);

        // Llenar combos
        llenarEspecialidades();
        comboEspecialidad.addActionListener(e -> {
            String especialidad = (String) comboEspecialidad.getSelectedItem();
            llenarMedicosPorEspecialidad(especialidad);
        });

        btnAgendar.addActionListener(e -> {
            medico medicoActual = (medico) comboMedico.getSelectedItem();
            if (medicoActual == null) {
                JOptionPane.showMessageDialog(this, "Seleccione un médico válido.");
                return;
            }

            try {
                Date fecha = Date.valueOf(txtFecha.getText());
                Time hora = Time.valueOf(txtHora.getText());
                String modalidad = (String) comboModalidad.getSelectedItem();

                citas nuevaCita = new citas(ERROR, ALLBITS, fecha, hora, modalidad, ABORT);
                nuevaCita.setFecha(fecha);
                nuevaCita.setHora(hora);
                nuevaCita.setModalidad(modalidad);
                nuevaCita.setIdMedico(medicoActual.getIdMedico());
                nuevaCita.setIdPaciente(pacienteActual.getIdPaciente());

                CitaDAO dao = new CitaDAO();
                boolean agendada = dao.agendarCita(nuevaCita);

                if (agendada) {
                    JOptionPane.showMessageDialog(this, "Cita agendada exitosamente.");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Error al agendar la cita.");
                }

            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, "Formato de fecha u hora incorrecto.");
            }
        });

        setVisible(true);
    }

    private void llenarEspecialidades() {
        MedicoDAO dao = new MedicoDAO();
        List<String> especialidades = dao.obtenerEspecialidadesUnicas();
        comboEspecialidad.removeAllItems();
        for (String esp : especialidades) {
            comboEspecialidad.addItem(esp);
        }
        if (!especialidades.isEmpty()) {
            llenarMedicosPorEspecialidad(especialidades.get(0));
        }
    }

    private void llenarMedicosPorEspecialidad(String especialidad) {
        MedicoDAO dao = new MedicoDAO();
        List<medico> medicos = dao.obtenerMedicosPorEspecialidad(especialidad);
        comboMedico.removeAllItems();
        for (medico m : medicos) {
            comboMedico.addItem(m);
        }
    }
}
