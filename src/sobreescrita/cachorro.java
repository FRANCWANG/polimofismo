package sobreescrita;

public class cachorro extends animal {
    @Override
    void emitirSom() {
        System.out.println("Au au");
    }

    void emitirSom(String nomeDocachorro){
        System.out.println("Au au"+ "," + nomeDocachorro);
    }
}
