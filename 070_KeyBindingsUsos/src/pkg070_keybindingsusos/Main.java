package pkg070_keybindingsusos;

public class Main {
    public static void main(String[] args) {
        // Asociaciones de teclas(Key Bindings) = vincular una acción a una pulsación de tecla
        // no es necesario que haga clic en un componente para enfocarlo
        // todos los componentes de Swing usan Key Bindings
        // mayor flexibilidad en comparación con KeyListeners
        // puede asignar pulsaciones de teclas a componentes Swing individuales
        // más difícil de utilizar y configurar :(
        Game game = new Game();
    }
}
