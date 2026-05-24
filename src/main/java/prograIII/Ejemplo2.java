package prograIII;

class Persona {

    public void hablar() {
        System.out.println("La persona está hablando");
    }
}

class Pirata extends Persona {

    @Override
    public void hablar() {
        System.out.println("¡Ahoy! Soy un pirata");
    }
}

class Cientifico extends Persona {

    @Override
    public void hablar() {
        System.out.println("El científico explica su experimento");
    }
}

public class Ejemplo2 {

    public static void main(String[] args) {

        Persona p1 = new Pirata();
        Persona p2 = new Cientifico();

        p1.hablar();
        p2.hablar();
    }
}
