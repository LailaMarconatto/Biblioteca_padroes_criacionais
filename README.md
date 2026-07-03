# EasyCreational

> Biblioteca Java para simplificação da implementação dos padrões criacionais GoF.

EasyCreational é uma biblioteca desenvolvida em Java que abstrai e automatiza a utilização dos principais padrões criacionais do catálogo GoF, reduzindo código repetitivo e facilitando o gerenciamento da criação de objetos.

## ✨ Funcionalidades

- Singleton genérico
- Factory genérica
- Builder genérico utilizando Reflection
- Prototype genérico utilizando Reflection
- API fluente e reutilizável
- Exceções customizadas
- Testes automatizados com JUnit
- Documentação Javadoc

---

# Estrutura do projeto

```
easycreational

├── singleton
├── factory
├── builder
├── prototype
├── util
├── exceptions
└── examples
```

---

# Tecnologias

- Java 17+
- Maven
- JUnit
- Javadoc

---

# Instalação

Adicione o arquivo `.jar` ao projeto Java ou utilize como dependência Maven.

---

# Singleton

Obtém uma única instância de qualquer classe.

```java
Pessoa pessoa = SingletonRegistry.getInstance(Pessoa.class);
```

---

# Factory

Registra criadores de objetos.

```java
GenericFactory<Veiculo> factory = new GenericFactory<>();

factory.register("carro", Carro::new);

Veiculo carro = factory.create("carro");
```

---

# Builder

Constrói objetos utilizando Reflection.

```java
Pessoa pessoa = Builders.of(Pessoa.class)
                        .with("nome", "Maria")
                        .with("idade", 22)
                        .build();
```

---

# Prototype

Registra objetos protótipos e cria cópias.

```java
PrototypeRegistry<Pessoa> registry = new PrototypeRegistry<>();

registry.register("usuario", pessoa);

Pessoa copia = registry.clone("usuario");
```

---

# Executando os exemplos

Todos os exemplos estão localizados em:

```
examples
```

Cada padrão possui sua própria classe de demonstração.

---

# Testes

Os testes automatizados utilizam JUnit.

Usando Maven, basta executar:

```
mvn test
```

# Desenvolvido por

Laila Marconatto

Instituto Federal Catarinense

2026
