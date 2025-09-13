package app;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import model.*;

public class VentanaHistoriaClinica extends JFrame {

    private paciente pacienteActual;
    private citas citaActual;

    private JTextArea txtMotivoConsulta;
    private JTextArea txtEnfermedadActual;
    private JTextArea txtAntecedentes;
    private JTextArea txtDiagnostico;
    private JTextArea txtTratamiento;

    public VentanaHistoriaClinica(paciente pacienteActual, citas citaActual) {
        this.pacienteActual = pacienteActual;
        this.citaActual = citaActual;

        setTitle("Historia Clínica para " + pacienteActual.getNombre());
        setSize(980, 680);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Encabezado
        JPanel fondo = new JPanel(new BorderLayout());
        fondo.setBackground(new Color(123, 229, 144));

        JLabel bienvenida = new JLabel("Historia Clínica de: " + pacienteActual.getNombre());
        bienvenida.setForeground(Color.BLACK);
        bienvenida.setFont(new Font("Arial", Font.BOLD, 16));
        bienvenida.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 0));
        fondo.add(bienvenida, BorderLayout.WEST);

        ImageIcon logoIcon = new ImageIcon("C:\\Users\\samir\\OneDrive\\Escritorio\\OneDrive\\Documentos\\prototipo\\logo2.png");
        Image imagenEscalada = logoIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        JLabel lblLogo = new JLabel(new ImageIcon(imagenEscalada));
        lblLogo.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 15));
        fondo.add(lblLogo, BorderLayout.EAST);

        add(fondo, BorderLayout.NORTH);

        // Formulario
        JPanel panelFormulario = new JPanel();
        panelFormulario.setLayout(new GridLayout(6, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelFormulario.setBackground(Color.WHITE);

        txtMotivoConsulta = new JTextArea(3, 40);
        txtEnfermedadActual = new JTextArea(3, 40);
        txtAntecedentes = new JTextArea(3, 40);
        txtDiagnostico = new JTextArea(3, 40);
        txtTratamiento = new JTextArea(3, 40);

        panelFormulario.add(new JLabel("Motivo de Consulta:"));
        panelFormulario.add(new JScrollPane(txtMotivoConsulta));

        panelFormulario.add(new JLabel("Enfermedad Actual:"));
        panelFormulario.add(new JScrollPane(txtEnfermedadActual));

        panelFormulario.add(new JLabel("Antecedentes:"));
        panelFormulario.add(new JScrollPane(txtAntecedentes));

        panelFormulario.add(new JLabel("Diagnóstico:"));
        panelFormulario.add(new JScrollPane(txtDiagnostico));

        panelFormulario.add(new JLabel("Tratamiento:"));
        panelFormulario.add(new JScrollPane(txtTratamiento));

        JButton btnGuardar = new JButton("Guardar Historia Clínica");
        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarHistoriaClinica();
            }
        });

        panelFormulario.add(new JLabel()); // Espacio
        panelFormulario.add(btnGuardar);

        add(panelFormulario, BorderLayout.CENTER);

        setVisible(true);
    }

    private void guardarHistoriaClinica() {
        historia_clinica historia = new historia_clinica(ERROR, ALLBITS, ABORT, getName(), getName(), getTitle(), getWarningString(), getName());
        historia.setIdPaciente(pacienteActual.getIdPaciente());
        historia.setIdCita(citaActual.getIdCita());
        historia.setMotivoConsulta(txtMotivoConsulta.getText());
        historia.setEnfermedadActual(txtEnfermedadActual.getText());
        historia.setAntecedentes(txtAntecedentes.getText());
        historia.setDiagnostico(txtDiagnostico.getText());
        historia.setTratamiento(txtTratamiento.getText());

        HistoriaClinicaDAO dao = new HistoriaClinicaDAO();
        boolean exito = dao.agregarHistoria(historia);

        if (exito) {
            JOptionPane.showMessageDialog(this, "Historia clínica guardada exitosamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            dispose(); // Cierra la ventana
        } else {
            JOptionPane.showMessageDialog(this, "Error al guardar la historia clínica.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
