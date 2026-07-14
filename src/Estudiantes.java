import javax.swing.JOptionPane;

public class Estudiantes {

    // Atributos
    String nombre;
    int edad;
    double promedio;

    public void estudiantes()
    {
        nombre = JOptionPane.showInputDialog("Ingrese el nombre del estudiante");
        edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la edad del estudiante"));
    }

    public void promedio()
    {
        double nota1 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese nota N°1"));
        double nota2 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese nota N°2"));
        double nota3 = Double.parseDouble(JOptionPane.showInputDialog("Ingrese nota N°3"));

        promedio = (nota1 + nota2 + nota3) / 3;
    }

    // Método de verificación
    public void verificarRiesgoAcademico()
    {
        if (promedio < 3.0)
        {
            JOptionPane.showMessageDialog(null, "El estudiante " + nombre + " está en riesgo académico. ¨Promedio: " + promedio);
        } else
            JOptionPane.showMessageDialog(null, "El estudiante " + nombre + " no está en riesgo. Promedio: " + promedio);
    }

    public static void main(String[] args)
    {
        Estudiantes estudiante1 = new Estudiantes();

        estudiante1.estudiantes();
        estudiante1.promedio();
        estudiante1.verificarRiesgoAcademico();
    }
}