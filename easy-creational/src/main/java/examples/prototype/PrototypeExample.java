package examples.prototype;

import prototype.PrototypeRegistry;

public class PrototypeExample {

    public static void main(String[] args) {

        PrototypeRegistry<Pessoa> registry = new PrototypeRegistry<>();

        Pessoa original = new Pessoa("Laila", 20);

        registry.register("usuario", original);

        Pessoa copia = registry.clone("usuario");

        System.out.println(original == copia);

        System.out.println(copia.getNome());

        System.out.println(copia.getIdade());

    }

}