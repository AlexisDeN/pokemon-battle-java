@"
#  Simulador de Batallas Pokémon (Java POO & Patrones de Diseño)

Sistema de combate por turnos desarrollado en **Java** aplicando principios de Programación Orientada a Objetos, arquitectura modular por paquetes y el patrón de diseño creacional **Factory Method**.

##  Arquitectura y Conceptos Aplicados

* **Patrón Factory Method (`src/fabrica/`):** Desacoplamiento en la instanciación de criaturas mediante `CreadorPokemon` y sus fábricas concretas (`CreadorFuego`, `CreadorAgua`).
* **Modelo de Dominio (`src/modelo/`):** Uso de herencia, polimorfismo e interfaces (`PokemonInterface`) para gestionar atributos, tipos elementales y entrenadores.
* **Motor de Combate (`src/batalla/`):** Lógica de turnos, cálculo de daño y estados de batalla.
* **Gestión de Recursos (`src/inventario/`):** Administración de objetos e ítems utilizables durante el combate.

##  Estructura del Proyecto

\`\`\`text
pokemon-battle-java/
├── src/
│   ├── batalla/      # Lógica de combate por turnos
│   ├── fabrica/      # Implementación del patrón Factory Method
│   ├── inventario/   # Gestión de objetos e inventario
│   ├── main/         # Punto de entrada de la aplicación (Main.java)
│   └── modelo/       # Clases base, subtipos elementales e interfaces
├── .gitignore
└── README.md
\`\`\`

## ⚙️ Compilación y Ejecución

Asegúrate de tener instalado el **JDK 17 o superior** y ejecuta desde la raíz del proyecto:

\`\`\`bash
javac -d out src/modelo/*.java src/fabrica/*.java src/inventario/*.java src/batalla/*.java src/main/*.java
java -cp out main.Main
\`\`\`

---
*Nota: Proyecto desarrollado exclusivamente con fines académicos y de aprendizaje de arquitectura de software.*
"@ | Out-File -FilePath README.md -Encoding utf8