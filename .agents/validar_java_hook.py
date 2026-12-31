import re
import sys
from pathlib import Path

REGLAS_PROHIBIDAS = [
    (r"catch\s*\(\s*(Exception|Throwable)\s+\w+\s*\)", "Captura generica Exception/Throwable prohibida"),
    (r"catch\s*\([^)]+\)\s*\{\s*\}", "Bloque catch vacio prohibido"),
    (r"^\s*[#/*]{3,}.*[#/*]{3,}\s*$", "Marco decorativo prohibido"),
]

def analizar_archivo(ruta: Path) -> list[str]:
    hallazgos = []
    texto = ruta.read_text(encoding="utf-8", errors="ignore")
    lineas = texto.splitlines()

    for numero_linea, linea in enumerate(lineas, start=1):
        for patron, motivo in REGLAS_PROHIBIDAS:
            if re.search(patron, linea):
                hallazgos.append(f"{ruta}:{numero_linea} - {motivo}")

        if ruta.name == "ServicioRecepcionMp.java" and re.search(r"\bnew\s+(Validador\w*|Notificador\w*)\s*\(", linea):
            hallazgos.append(f"{ruta}:{numero_linea} - Violacion DIP: instanciacion directa en ServicioRecepcionMp")

        if re.search(r"\b(int|double|float|String|var)\s+[a-z]\s*[=;,\)]", linea):
            hallazgos.append(f"{ruta}:{numero_linea} - Variable de una sola letra prohibida")

    if len(lineas) > 150:
        hallazgos.append(f"{ruta} - Archivo/metodo extenso ({len(lineas)} lineas)")

    return hallazgos

def main() -> int:
    archivos = [Path(arg) for arg in sys.argv[1:] if arg.endswith(".java")]
    if not archivos:
        archivos = list(Path("src").rglob("*.java"))

    errores = []
    for archivo in archivos:
        if archivo.exists():
            errores.extend(analizar_archivo(archivo))

    if errores:
        print("DENY: Se encontraron violaciones SOLID/Clean Code:")
        for error in errores:
            print(f"  * {error}")
        return 2

    print("ALLOW: Validacion SOLID y Clean Code correcta.")
    return 0

if __name__ == "__main__":
    sys.exit(main())
