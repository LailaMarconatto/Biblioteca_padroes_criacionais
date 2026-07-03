package examples.factory;

import factory.GenericFactory;

public class FactoryExample {

    public static void main(String[] args) {

        GenericFactory<Veiculo> factory = new GenericFactory<>();

        factory.register("carro", Carro::new);
        factory.register("moto", Moto::new);

        Veiculo v1 = factory.create("carro");
        Veiculo v2 = factory.create("moto");

        v1.mover();
        v2.mover();

    }

}