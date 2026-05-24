package prograIII;

class Personaje {

    public void atacar() {
        System.out.println("El personaje realiza un ataque básico");
    }

    public void atacar(String arma) {
        System.out.println("El personaje ataca con " + arma);
    }

    public void atacar(String arma, int daño) {
        System.out.println("El personaje ataca con " + arma +
                " causando " + daño + " de daño");
    }
}

class Main {

    public static void main(String[] args) {

        Personaje p = new Personaje();

        p.atacar();
        p.atacar("espada");
        p.atacar("cañón", 50);
    }
}
