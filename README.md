# Verificador de Números Primos (Repaso 4)

Programa en Java que implementa una función lógica para determinar si un número entero es primo, permitiendo múltiples validaciones de usuario.

## 🚀 Funcionalidades
* **Lógica de Primalidad:** Utiliza un método booleano dedicado para verificar si un número solo es divisible por sí mismo y por la unidad.
* **Validación de Rango:** El programa restringe el análisis a números mayores que 1, informando al usuario sobre la definición matemática de número primo.
* **Ejecución Múltiple:** Mediante un bucle `while`, el programa permite evaluar hasta 5 números válidos antes de finalizar.
* **Gestión de Errores:** Controla entradas no numéricas mediante `InputMismatchException`, evitando cierres inesperados.

## 🛠️ Estructura técnica
El programa destaca por su organización funcional y algorítmica:
* **Método `numeroPrimo(int)`**: Encapsula la lógica de negocio. Utiliza un contador de divisores para determinar la primalidad tras recorrer un bucle `for`.
* **Uso del Operador Módulo (`%`)**: Fundamental para verificar la divisibilidad exacta de los números.
* **Modularidad:** Separa la interacción con el usuario (`main`) del cálculo lógico (`numeroPrimo`), siguiendo buenas prácticas de desarrollo.
* **Control de Búfer:** Implementa limpiezas preventivas del objeto `Scanner` para garantizar una experiencia de usuario fluida.