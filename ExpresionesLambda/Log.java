package ExpresionesLambda;

public class Log {
    public String mensaje;
    public int nivelGravedad; // 1 = Info, 2 = Advertencia, 3 = Critico

    public Log(String mensaje, int nivelGravedad) {
        this.mensaje = mensaje;
        this.nivelGravedad = nivelGravedad;
    }
}

