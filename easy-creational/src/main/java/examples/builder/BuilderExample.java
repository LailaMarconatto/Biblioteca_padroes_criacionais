package examples.builder;

import builder.Builders;

public class BuilderExample {

    public static void main(String[] args) {

        Pessoa pessoa = Builders.of(Pessoa.class)
				                .with("nome", "Laila")
				                .with("idade", 20)
				                .build();

        System.out.println(pessoa.getNome());

        System.out.println(pessoa.getIdade());

    }

}