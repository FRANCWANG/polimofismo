package sobreescrita;

public class testesobreescrita {
    public static void main(String[] args) {
        animal meuAnimal1 = new cachorro();
        animal meuAnimal2 = new gato();

        meuAnimal1.emitirSom(); // "Au au"
        meuAnimal2.emitirSom(); // "Miau"
    }
}
