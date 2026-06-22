#Sistema de gestion de Pedidos-UTN 
Este es un proyecto académico desarrollado en Java para la **Tecnicatura Universitaria en Programacion (Modalidad a distancia)**.El sistema permite la administración y gestión completa de usuarios, productos y pedidos a través de una interfaz de consola modular y robusta.
##Evolución del proyecto(Mejoras y Modificaciones)
Tomando como base la estructura del entregable anterior, el programa fur profundamente modificado y extendido para cumplir con los nuevos requerimientos y reglas lógicas de la cátedra:
-**Persistencia en Memoria:**
Siguiendo las directrices del enunciado, el sistema prescinde de una capa de configuración de bases de datos(`config/`). Toda la información se administra en tiempo de ejecución utilizando colecciones en memoria.
-**Refactorizacion del Modelo(UML):**Incorporación de la herencia desde una clase común `Base`para estandarizar el comportamiento de los identificadores (`id`) y el estado de baja lógica(`eliminado`).
-**Implementación de Contratos:** Integración de la interfaz obligatoria `Calculable`en la entidad `Pedido`para estructurar polimórficamente el método `calcularTotal()`.
-**Consistencia ante Excepciones:** Se migraron los flujos hacia un control estricto de excepciones personalizadas (`EntidadNoEncontradaException`). Si ocurre un error durante la carga de detalles(por ejemplo,datos inválidos o productos inexistentes), el sistema captura la excepción y cancela la creacion del pedido en memoria para evitar dejar registros huérfanos o parciales.
##Arquitectura del Menu Principal
Para resolver los requerimientos de interacción mediante operaciones **CRUD**, se extendieron las clases del dominio lógico aislando la visualización de datos en un paquete específico de **`menus`**controlado por una pantalla central:
1.**Gestion de Usuarios:**
Altas, bajas lógicas y listados discriminando administradores de clientes activos.
2.**Gestion de Productos:**
Carga de catálogo y control de stock.
3.**Gestión de Pedidos:**
Creación interactiva de compras completas, agregación de detalles mediante `addDetallePedido(...)`y actualización dinámica de estados o formas de pago.
0.**Salir del Sistema:**
Cierre seguro de la aplicación.
##Tecnologías utilizadas
-**Lenguaje:**Java(JDK !/ O SUPERIOR)
-**Paradigma:**Programacion Orientada a Objetos (POO)
-**Estructuras:**Colecciones nativas de Java(`List`,`ArrayList`)
-**IDE:++NetBeans
##Cómo ejecutar el proyecto
Para correr la aplicación, siga estos pasos:
1. Asegúrese de tener instalado el **JDK** o superior
2.Abra el proyecto en su IDE
3.Diríjase al paquete `Main`dentro de `Source Packages`
4.**Importante:**Verá dos clases ejecutables.**No**utilice la clase `Main.java`(corresponde a la arquitectura del entregable anterior).
4.Localice la clase **`MainMenus.java`**,haga clic derecho sobre ella y seleccione **"Run File"**
5.El sistema iniciará en la consola mostrando el **Menu Principal**interactivo con soporte CRUD.
##Integrantes
-**Elsa Mercedes Montiel**-
[Enlace a GitHub Opcional]
##Enlaces y entregables obligatorios
-**Video de Presentación del Proyecto:**[Ver video del Proyecto( https://drive.google.com/file/d/1apqEtA9ne_7sOObr_Avy2RCfGOLQ5Kn8/view?usp=sharing )]
-***Documentacion del proyecto(PDF):**
ElPuede consultar el informe detallado con las capturas de pantalla, deciciones de diseño y pruebas de robustez en el siguiente enlace: [Descargar Informe de Proyecto (PDF)](https://drive.google.com/file/d/1mn8lvwPIwlb6hvnD-bDFlOw1Ztrha_8k/view?usp=sharing )


