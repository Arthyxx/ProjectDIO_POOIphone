# 📱 Modelagem do iPhone (POO)

Projeto desenvolvido como parte do desafio **POO – Trilha Java Básico (DIO)**.  
O objetivo é modelar, utilizando **UML e Java**, as principais funcionalidades do iPhone apresentado no lançamento de 2007.

---

## 🧩 Funcionalidades

- **Reprodutor Musical**: tocar, pausar, selecionar música
- **Aparelho Telefônico**: ligar, atender, correio de voz
- **Navegador de Internet**: exibir página, nova aba, atualizar

Cada funcionalidade foi representada por uma **interface**, e a classe `Iphone` implementa todas elas.

---

## 📐 Diagrama UML

```mermaid
classDiagram
    class ReprodutorMusical {
        <<interface>>
        +tocar()
        +pausar()
        +selecionarMusica(String musica)
    }

    class AparelhoTelefonico {
        <<interface>>
        +ligar(String numero)
        +atender()
        +iniciarCorreioVoz()
    }

    class NavegadorInternet {
        <<interface>>
        +exibirPagina(String url)
        +adicionarNovaAba()
        +atualizarPagina()
    }

    class Iphone

    Iphone ..|> ReprodutorMusical
    Iphone ..|> AparelhoTelefonico
    Iphone ..|> NavegadorInternet
 ```

## 🛠️ Tecnologias
- **Java**

- **Programação Orientada a Objetos**

 - **UML (Mermaid)**