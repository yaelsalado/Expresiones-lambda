package ExpresionesLambda;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Log> historialLogs = List.of(
            new Log("Moneda atorada en ranura", 3),
            new Log("Temperatura agua: 90C",   1),
            new Log("Poco café en contenedor", 2),
            new Log("Fallo en bomba de presión", 3)
        );

        ProcesadorLog formateadorEstandar = (mensaje, codigo) ->
            mensaje.toUpperCase() + " (Level " + codigo + ")";

        ProcesadorLog alertaCritica = (mensaje, codigo) ->
            "CRITICAL ALERT [Code " + codigo + "]: " + mensaje + " !";

        for (Log log : historialLogs) {
            String resultado;
            if (log.nivelGravedad == 3) {
                resultado = alertaCritica.procesar(log.mensaje, log.nivelGravedad);
            } else {
                resultado = formateadorEstandar.procesar(log.mensaje, log.nivelGravedad);
            }
            System.out.println(resultado);
        }
    }
}