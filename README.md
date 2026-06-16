# Diseño de un Sistema de Gestión de Excepciones

El sistema de gestión de una plataforma de servicios bancarios necesita mejorar su manejo de excepciones para ofrecer una experiencia de usuario más robusta y clara. Actualmente, el sistema no diferencia adecuadamente entre tipos de errores, lo que confunde a los usuarios y dificulta la resolución de problemas.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | manejo de excepciones |
| **Nivel** | junior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 3-4 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: JDK 17+, Maven 3.9+, IDE con soporte Java.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Ejecuta `mvn compile` en la raíz. Si no hay errores, estás listo.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Identificación de Tipos de Errores

**Objetivo:** Clasificar los posibles errores que pueden ocurrir en el sistema y definir cómo se deben manejar.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Investiga los diferentes tipos de errores que pueden ocurrir en el sistema de gestión bancaria.
- Clasifica estos errores en categorías (por ejemplo, errores de validación, errores de red, errores de base de datos).

**Entregable:** Una clasificación de errores con una breve descripción de cada categoría.

<details>
<summary>Pistas de conocimiento</summary>

- Considera tanto errores previsibles como imprevisibles.
- Piensa en cómo la clasificación de errores puede mejorar la claridad de la retroalimentación al usuario.

</details>

### Fase 2: Diseño de Mensajes de Error

**Objetivo:** Crear mensajes de error claros y útiles para cada tipo de error identificado.

**Tiempo estimado:** 1 hora

**Instrucciones:**

- Diseña mensajes de error para cada categoría de error identificada en la fase anterior.
- Asegúrate de que los mensajes sean claros, concisos y útiles para el usuario.

**Entregable:** Una lista de mensajes de error para cada categoría de error.

<details>
<summary>Pistas de conocimiento</summary>

- Considera el contexto del usuario al diseñar los mensajes.
- Evita tecnicismos y usa un lenguaje claro y directo.

</details>

### Fase 3: Implementación de Manejo de Excepciones

**Objetivo:** Implementar un sistema de gestión de excepciones que utilice los mensajes de error diseñados.

**Tiempo estimado:** 1-2 horas

**Instrucciones:**

- Implementa un sistema de gestión de excepciones que maneje los diferentes tipos de errores identificados.
- Utiliza los mensajes de error diseñados en la fase anterior para proporcionar retroalimentación al usuario.

**Entregable:** Un sistema de gestión de excepciones funcional que maneje diferentes tipos de errores y proporcione mensajes de error claros.

<details>
<summary>Pistas de conocimiento</summary>

- Piensa en cómo el sistema puede recuperarse de errores y continuar operando.
- Considera la posibilidad de registrar errores para análisis futuro.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es un error de validación y cómo se diferencia de un error de red?
- **paraQueSirve**: ¿Para qué sirve clasificar los errores en categorías?
- **comoSeUsa**: ¿Cómo se utilizan los mensajes de error en el sistema de gestión de excepciones?
- **erroresComunes**: ¿Cuáles son los errores comunes que pueden ocurrir en un sistema de gestión bancaria?
- **queDecisionesImplica**: ¿Qué decisiones implica implementar un sistema de gestión de excepciones?

## Criterios de Evaluacion

- Identificar y clasificar diferentes tipos de errores.
- Diseñar mensajes de error claros y útiles.
- Implementar un sistema de gestión de excepciones funcional.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
