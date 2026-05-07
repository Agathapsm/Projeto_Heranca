# 📚 Projeto Herança

Projeto desenvolvido em Java com o objetivo de praticar os principais conceitos de Programação Orientada a Objetos (POO), especialmente Herança, Polimorfismo, Encapsulamento e uso de classes e objetos.

---

## 🚀 Tecnologias Utilizadas

- Java
- Programação Orientada a Objetos (POO)
- IntelliJ IDEA

---

## 📖 Sobre o Projeto

O sistema realiza o cadastro de pessoas utilizando vetores de objetos.  
A partir da classe base `Pessoa`, foi criada a subclasse `Estudante`, que herda atributos e comportamentos da superclasse.

O projeto demonstra conceitos importantes de orientação a objetos, como:

- Herança
- Polimorfismo
- Encapsulamento
- Sobrescrita de métodos
- Uso de construtores
- Vetores de objetos

---

## 🏗️ Estrutura do Projeto

```bash
src
└── com.github.agpsm.projetoheranca
    ├── core
    │   ├── Pessoa.java
    │   └── Estudante.java
    │
    └── ui
        └── Sistema.java
```

---

## 👤 Classe Pessoa

A classe `Pessoa` representa uma pessoa comum do sistema.

### Atributos:
- nome
- email
- telefone

### Métodos:
- getters e setters
- construtor
- `toString()`

---

## 🎓 Classe Estudante

A classe `Estudante` herda da classe `Pessoa` utilizando:

```java
extends Pessoa
```

Além dos atributos herdados, possui:

- matrícula
- curso

Também sobrescreve o método `toString()`.

---

## 🧬 Herança

A herança acontece quando a classe `Estudante` reutiliza os atributos e métodos da classe `Pessoa`.

```java
public class Estudante extends Pessoa
```

Dessa forma, o estudante já possui:
- nome
- email
- telefone

sem precisar recriar esses atributos.

---

## 🔁 Polimorfismo

O polimorfismo ocorre na sobrescrita do método:

```java
toString()
```

A classe `Estudante` altera o comportamento original do método da classe `Pessoa`, retornando informações adicionais do estudante.

### Classe Pessoa:

```java
public String toString() {
    return this.nome+","+this.email+","+this.telefone;
}
```

### Classe Estudante:

```java
@Override
public String toString() {
    return super.nome+","+super.email+","+super.telefone+","+this.matricula+","+this.curso;
}
```

Quando um objeto `Estudante` utiliza o método `toString()`, o Java executa a versão sobrescrita da subclasse, caracterizando o polimorfismo.

---

## 🔒 Encapsulamento

O encapsulamento é utilizado através dos atributos `private` e `protected`, juntamente com os métodos getters e setters.

Exemplo:

```java
private int matricula;

public int getMatricula() {
    return matricula;
}
```

---

## ▶️ Funcionamento

Na classe principal `Sistema`, é criado um vetor de objetos `Pessoa`:

```java
Pessoa cadastro[] = new Pessoa[5];
```

Depois, os objetos são cadastrados e exibidos utilizando um `for-each`.

```java
for (Pessoa p : cadastro) {
    System.out.println(p.toString());
}
```

---

## 💻 Exemplo de Saída

```bash
Agatha,agathapaiva@gmail.com,219456543
Maria,maria@gmail.com,123456598
Pedro,pedro@gmail.com,23464859
Jose,jose@gmail.com,2133456456
João,joao@gmail.com,2342664859
```

---

## 📚 Conceitos Praticados

✅ Classes e Objetos  
✅ Herança  
✅ Polimorfismo  
✅ Encapsulamento  
✅ Sobrescrita de métodos  
✅ Construtores  
✅ Vetores de Objetos  
✅ Organização em Pacotes  

---

## 👩‍💻 Desenvolvedora

Feito por Ágatha Paiva 💜
