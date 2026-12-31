---
name: controlar-excepciones-mp
description: Revision estatica y refactorizacion de Recepcion de Materia Prima aplicando SOLID, clausulas de guarda y excepciones especificas.
---

# Skill: Controlar Excepciones MP

- Exigir clausulas de guarda y constantes con nombre (sin numeros magicos).
- Lanzar `DatosRecepcionInvalidosException` o `PesoFueraDeRangoException` en validaciones.
- Mantener inyeccion por constructor en `ServicioRecepcionMp` (DIP y SRP).
- Capturar por separado excepciones especificas; prohibido `catch` vacio o `Exception`/`Throwable`.
- Prohibir variables de una letra, metodos extensos y marcos decorativos.
