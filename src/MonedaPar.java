public record MonedaPar(String base, String objetivo) {

    //Sobreescribimos el metodo toString para imprimir los pares en el menú
    @Override
    public String toString(){
        return base + " => " + objetivo;
    }
}
