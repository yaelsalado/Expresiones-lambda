package ExpresionesLambda;

@FunctionalInterface
public interface ProcesadorLog {
    String procesar(String mensaje, int codigoError);
}