package biblioteca.ui;

import biblioteca.ui.servicio.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PanelAdmin extends JPanel {

    private final MySqlBibliotecaService bd;
    private final UsuarioSesion usuario;
    private final Runnable actualizar;

    private final DefaultTableModel modelo =
        new DefaultTableModel(
            new Object[]{"ID", "Titulo", "Autor", "Categoria", "Stock"}, 0
        ) {
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

    private final JTable tabla = new JTable(modelo);

    public PanelAdmin(
            MySqlBibliotecaService bd,
            UsuarioSesion usuario,
            Runnable actualizar) {

        this.bd = bd;
        this.usuario = usuario;
        this.actualizar = actualizar;

        setLayout(new BorderLayout(15, 15));
        setBackground(Estilos.FONDO);
        setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        add(Estilos.titulo("Administracion de biblioteca"),
            BorderLayout.NORTH);

        Estilos.tabla(tabla);

        tabla.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        acciones.setOpaque(false);

        JButton nuevo = Estilos.boton("Nuevo libro");
        JButton editar = Estilos.boton("Editar libro");
        JButton borrar = Estilos.boton("Eliminar libro");
        JButton registrar = Estilos.boton("Registrar usuario");
        JButton refrescar = Estilos.boton("Actualizar");

        acciones.add(nuevo);
        acciones.add(editar);
        acciones.add(borrar);
        acciones.add(registrar);
        acciones.add(refrescar);

        add(acciones, BorderLayout.SOUTH);

        nuevo.addActionListener(e ->
            accion(() -> formularioLibro(0)));

        editar.addActionListener(e -> accion(() -> {
            Integer id = seleccionado();
            if (id != null) formularioLibro(id);
        }));

        borrar.addActionListener(e -> accion(() -> {
            Integer id = seleccionado();

            if (id != null &&
                JOptionPane.showConfirmDialog(
                    this,
                    "Deseas eliminar el libro " + id + "?",
                    "Confirmar eliminacion",
                    JOptionPane.YES_NO_OPTION
                ) == JOptionPane.YES_OPTION) {

                bd.eliminarLibro(usuario.correo(), id);
            }
        }));

        registrar.addActionListener(e ->
            accion(this::registrarUsuario));

        refrescar.addActionListener(e ->
            accion(() -> {}));

        cargarLibros();
    }

    private void cargarLibros() {

        modelo.setRowCount(0);

        for (LibroDTO l : bd.listarLibros()) {

            modelo.addRow(new Object[]{
                l.id(),
                l.titulo(),
                l.autor(),
                l.categoria(),
                l.stock()
            });
        }
    }

    private Integer seleccionado() {

        int fila = tabla.getSelectedRow();

        if (fila < 0) {
            JOptionPane.showMessageDialog(
                this, "Selecciona un libro de la tabla."
            );
            return null;
        }

        return (Integer) modelo.getValueAt(
            tabla.convertRowIndexToModel(fila), 0
        );
    }

    private void formularioLibro(int id) {

        LibroDTO l = id == 0
            ? new LibroDTO(0, "", "", "", 0)
            : bd.listarLibros().stream()
                .filter(x -> x.id() == id)
                .findFirst()
                .orElseThrow(() ->
                    new IllegalArgumentException("Libro inexistente"));

        JTextField t = new JTextField(l.titulo());
        JTextField a = new JTextField(l.autor());
        JTextField c = new JTextField(l.categoria());
        JTextField s = new JTextField("" + l.stock());

        int resultado = JOptionPane.showConfirmDialog(
            this,
            new Object[]{
                "Titulo", t,
                "Autor", a,
                "Categoria", c,
                "Stock disponible", s
            },
            id == 0 ? "Nuevo libro" : "Editar libro",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (resultado != JOptionPane.OK_OPTION) return;

        if (t.getText().isBlank() ||
            a.getText().isBlank() ||
            c.getText().isBlank()) {

            throw new IllegalArgumentException(
                "Completa todos los campos."
            );
        }

        int stock = Integer.parseInt(s.getText().trim());

        if (stock < 0) {
            throw new IllegalArgumentException(
                "El stock no puede ser negativo."
            );
        }

        bd.guardarLibro(
            usuario.correo(),
            id,
            t.getText().trim(),
            a.getText().trim(),
            c.getText().trim(),
            stock
        );

        JOptionPane.showMessageDialog(
            this, "Libro guardado correctamente."
        );
    }

    private void registrarUsuario() {

        JTextField n = new JTextField();
        JTextField c = new JTextField();
        JPasswordField p = new JPasswordField();

        JComboBox<String> tipo = new JComboBox<>(
            new String[]{
                "Estudiante",
                "Docente",
                "Bibliotecario"
            }
        );

        int resultado = JOptionPane.showConfirmDialog(
            this,
            new Object[]{
                "Nombre", n,
                "Correo", c,
                "Contrasena", p,
                "Rol", tipo
            },
            "Registrar usuario",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (resultado != JOptionPane.OK_OPTION) return;

        if (n.getText().isBlank() ||
            !c.getText().trim().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            throw new IllegalArgumentException(
                "Introduce un nombre y correo validos."
            );
        }

        if (p.getPassword().length < 8) {
            throw new IllegalArgumentException(
                "La contrasena debe tener al menos 8 caracteres."
            );
        }

        bd.registrarUsuario(
            usuario.correo(),
            n.getText().trim(),
            c.getText().trim(),
            new String(p.getPassword()),
            (String) tipo.getSelectedItem()
        );

        JOptionPane.showMessageDialog(
            this, "Usuario registrado correctamente."
        );
    }

    private void accion(Runnable r) {

        try {
            r.run();
            cargarLibros();
            actualizar.run();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "El stock debe ser un numero entero.",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );

        } catch (RuntimeException e) {

            JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
