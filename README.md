# Registro de Evolución del Desarrollo Asistido por IA
Microservicio Carbon Tracker – EcoLogistics

Stack: Java 17 + Spring Boot 3 + JUnit 5

## Prompt 1 – Definición Arquitectónica y Contexto
Prompt del usuario
Actúa como un Desarrollador Senior Java especializado en microservicios con Spring Boot, Clean Architecture y principios SOLID.

Stack tecnológico obligatorio:
- Java 17
- Spring Boot 3
- Maven
- JUnit 5
- Mockito

Reglas estrictas:
- Arquitectura en capas (Controller, Application, Domain)
- Ninguna lógica de negocio en los controllers
- Validación explícita de entradas
- Uso de excepciones personalizadas
- Código limpio, legible y testeable
- Principios SOLID obligatorios
- Alta cohesión y bajo acoplamiento

Antes de escribir cualquier código:
1. Describe la arquitectura propuesta
2. Define la lógica matemática del cálculo de huella de carbono
3. Identifica casos de error y edge cases
4. Propón estructura de paquetes Java

No escribas código todavía.

Respuesta clave del LLM

Propuso Clean Architecture por capas: Controller, Application, Domain e Infrastructure.

Definió separación estricta de responsabilidades.

Identificó errores y edge cases: valores nulos, negativos, eficiencia cero, tipo no soportado, valores extremos.

Propuso estructura de paquetes coherente con principios SOLID y bajo acoplamiento.

## Prompt 2 – Diseño del Algoritmo (Chain-of-Thought)
Prompt del usuario
Necesitamos calcular la huella de carbono considerando:

- Tipo de vehículo: ELECTRICO, DIESEL, HIBRIDO
- Peso de la carga (toneladas)
- Distancia recorrida (kilómetros)
- Factor de eficiencia energética

Paso 1: Define una fórmula clara y justificable.
Paso 2: Explica cómo varía el cálculo según el tipo de vehículo.
Paso 3: Define reglas de validación de entradas.
Paso 4: Identifica edge cases (valores extremos o inválidos).
Paso 5: Explica cómo el diseño permitiría agregar nuevos tipos de vehículo sin modificar el código existente (Open/Closed Principle).

No escribas código todavía.

Respuesta clave del LLM

Se definió la fórmula:

E = d × (EF_base(tipo) + EF_carga(tipo) × peso) × F_ef

Se explicó:

Diferencias por tipo de vehículo (diésel con mayor factor base, híbrido intermedio, eléctrico dependiente de matriz energética).

Reglas de validación: tipo obligatorio, distancia ≥ 0, peso ≥ 0, eficiencia > 0.

Edge cases: valores cero, valores extremos, datos inválidos.

Diseño basado en patrón Strategy para cumplir Open/Closed Principle y permitir nuevos tipos sin modificar la lógica existente.

## Prompt 3 – Implementación del Dominio
Prompt del usuario
Genera el código de la capa de dominio para el cálculo de huella de carbono.

Requisitos:
- Java puro (sin Spring)
- Single Responsibility Principle
- Uso de interfaces o patrón Strategy
- Excepciones personalizadas
- Tipado fuerte
- Fácil de testear
- Sin dependencias externas

Incluye:
- Interfaz de estrategia de cálculo
- Implementación por tipo de vehículo
- Clase principal orquestadora del cálculo

Respuesta clave del LLM

Implementó dominio puro en Java sin dependencias de Spring.

Aplicó patrón Strategy para encapsular comportamiento por tipo de vehículo.

Creó Value Objects para distancia, peso y eficiencia con validaciones internas.

Implementó excepciones personalizadas de dominio.

Diseñó un orquestador desacoplado y fácilmente testeable.

Cumplimiento de SRP, OCP y bajo acoplamiento.

## Prompt 4 – Refinamiento Iterativo
Prompt del usuario
Refactoriza el código generado anteriormente para mejorar:

- Validaciones de valores negativos
- Manejo de valores cero
- Mensajes de error claros
- Protección contra valores extremos
- Consistencia en excepciones

Antes de mostrar el código:
1. Enumera las mejoras realizadas
2. Justifica cada cambio

Respuesta clave del LLM

Refinó mensajes de error incluyendo nombre del campo y valor inválido.

Implementó manejo explícito de distancia = 0.

Añadió defensas contra valores extremadamente grandes.

Estandarizó propagación de excepciones de dominio.

Verificó compilación y consistencia posterior al refactor.

## Prompt 5 – Implementación Capa Application y Web
Prompt del usuario
Ahora implementa la capa de aplicación y la capa web usando Spring Boot.

Requisitos:
- Controllers solo orquestan, no calculan
- Uso de DTOs para request y response
- Validaciones con Bean Validation
- Manejo global de excepciones (@ControllerAdvice)
- Endpoints REST claros y documentables

Incluye:
- Controller REST
- DTOs
- Application Service
- Manejador global de errores

Finalmente, muestra la estructura completa de paquetes Java.

Respuesta clave del LLM

Implementó Application Service como capa intermedia entre Controller y Domain.

Creó DTOs con anotaciones de Bean Validation.

Implementó REST Controller sin lógica de negocio.

Implementó manejo global de errores con @ControllerAdvice.

Proyecto compiló correctamente con Maven.

Estructura de paquetes coherente con Clean Architecture.

## Prompt 6 – Generación de Pruebas Unitarias
Prompt del usuario
Genera pruebas unitarias usando JUnit 5 para la lógica de dominio.

Cobertura mínima esperada: 90%

Casos a cubrir:
- Cálculo correcto por tipo de vehículo
- Distancia = 0
- Peso negativo
- Factor de eficiencia = 0
- Tipo de vehículo no soportado
- Valores extremadamente grandes

No pruebes controllers ni Spring Context.
Solo dominio.

Respuesta clave del LLM

Generó suite completa de pruebas JUnit 5.

Cubrió casos normales y extremos.

Integró JaCoCo para verificación de cobertura.

Configuró regla mínima de cobertura del 90% para el paquete domain.

Ajustó tests fallidos iniciales hasta lograr cobertura requerida.

Resultado final: pruebas exitosas y verificación aprobada.

## Prompt 7 – Análisis Técnico del Algoritmo
Prompt del usuario
Analiza el algoritmo de cálculo y responde:

- Riesgos numéricos (overflow, precisión)
- Riesgos de rendimiento
- Escenarios no cubiertos
- Posibles mejoras futuras

No generes código.
Solo análisis técnico.

Respuesta clave del LLM

Evaluó riesgos de precisión y recomendó uso de BigDecimal para mayor estabilidad numérica.

Identificó riesgo en eficiencia cercana a cero.

Confirmó complejidad O(1) por solicitud.

Detectó posibles brechas funcionales: factores dependientes de región, fecha o tipo de energía.

Propuso mejoras futuras como versionado de factores, trazabilidad de cálculos y observabilidad.

## Prompt 8
Prompt del usuario
Actúa como un Arquitecto de Software Senior Java.

Revisa el siguiente microservicio y evalúa:

Cumplimiento de principios SOLID
Correcta separación de capas
Problemas de diseño
Riesgos de seguridad
Escalabilidad
Testabilidad
Calidad del código

Entrega:

Problemas encontrados
Nivel de criticidad
Recomendaciones
Propuestas de refactorización

Respuesta clave del LLM 

. Problemas encontrados

P1: Acoplamiento de contrato API al dominio (CalculateCarbonFootprintRequest usa VehicleType del dominio), lo que reduce independencia entre capas.
P2: Validación duplicada en DTO (Bean Validation) y Value Objects del dominio; riesgo de reglas divergentes con el tiempo.
P3: OCP parcial: agregar un nuevo tipo de vehículo exige tocar enum, estrategia y configuración de beans.
P4: CarbonFootprintCalculator captura RuntimeException genérica; puede ocultar errores de programación y dificultar observabilidad.
P5: Mensajes de excepción del dominio están orientados a presentación (texto final en español), mezclando responsabilidades.
P6: Cobertura concentrada en dominio; no hay pruebas de web/application ni del contrato de GlobalExceptionHandler.
P7: Seguridad base incompleta para un microservicio expuesto: sin autenticación/autorización, rate limiting ni hardening explícito de errores.
2. Nivel de criticidad

Alta: P4, P6, P7
Media: P1, P2, P3
Baja: P5 (más mantenibilidad que fallo funcional inmediato)
3. Recomendaciones

Definir frontera limpia: API DTOs independientes del dominio + mapper explícito en capa aplicación.
Mantener validación sintáctica en API (formato/rangos básicos) y validación semántica en dominio; evitar duplicidad innecesaria.
Reducir captura amplia de excepciones: capturar casos esperados y registrar causa técnica (log estructurado con trace/correlation id).
Añadir pruebas de capa web (MockMvc) y pruebas de integración “request→response→error mapping”.
Aplicar baseline de seguridad: Spring Security (aunque sea API key/JWT), límites de tasa y payload, y respuesta de error no verbosa.
Estandarizar codificación UTF-8 para evitar textos corruptos (invÃ¡lida) y asegurar consistencia i18n.
4. Propuestas de refactorización

Introducir puerto de caso de uso (CalculateCarbonFootprintUseCase) e implementarlo en application; el controlador depende del puerto, no de clase concreta.
Sustituir dependencia API→dominio en VehicleType por un enum/valor API propio + mapper (ApiVehicleTypeMapper).
Extraer política de cálculo/redondeo a un objeto dedicado (EmissionCalculationPolicy) para hacer reglas configurables y testeables.
Cambiar InMemoryVehicleEmissionStrategyResolver por registro extensible basado en Map<VehicleType, VehicleEmissionStrategy> inyectado por Spring, con validación de unicidad centralizada.
Separar excepciones de dominio (códigos/keys) de mensajes de usuario; componer el mensaje HTTP en GlobalExceptionHandler.



## Reflexión Crítica

El uso de un LLM como pair programmer permitió acelerar el diseño arquitectónico, fortalecer la separación de responsabilidades y mejorar la cobertura de pruebas mediante refinamiento iterativo.

La calidad final del microservicio no fue producto de generación automática, sino del uso estratégico de ingeniería de prompts estructurada, aplicando técnicas como persona prompting, chain-of-thought y iterative refinement.

No obstante, el proceso evidenció que:

La IA puede producir código correcto sintácticamente pero requiere validación arquitectónica humana.

El desarrollador senior sigue siendo responsable de la coherencia del diseño.

La revisión crítica posterior es indispensable para detectar riesgos técnicos.

El proyecto demuestra que los LLM son herramientas poderosas cuando se utilizan con criterio técnico y dirección estratégica, pero no sustituyen la responsabilidad profesional del ingeniero de software.

La IA no siempre producira codigo sintacticamente correcto y no hacer las verificaciones correctas, ni un proceso de debbuging puede lleva a errores en la ejecucion del codigo, y ese proceso puede ser mas cansino y tardado que incluso hacerlo desde 0 propiamente.

El apartado de seguridad fue completamente obviado por la IA.
