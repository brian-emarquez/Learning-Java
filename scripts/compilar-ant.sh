#!/usr/bin/env bash
# Compila los ejercicios que no usan Maven (proyectos Ant/NetBeans y carpetas src sueltas).
# Las clases se generan en un directorio temporal: no deja archivos en el repositorio.
#
# Uso:  ./scripts/compilar-ant.sh        (requiere JDK 21 o superior en el PATH)
set -uo pipefail
cd "$(dirname "$0")/.."

salida="$(mktemp -d)"
trap 'rm -rf "$salida"' EXIT
export salida

compilar() {
    local proyecto="$1" destino log
    destino="$(mktemp -d "$salida/XXXXXX")"
    if log="$(find "$proyecto/src" -name '*.java' -print0 |
        xargs -0 javac -J-XX:TieredStopAtLevel=1 -encoding UTF-8 --release 21 -proc:none -nowarn -d "$destino" 2>&1)"; then
        echo "OK     $proyecto"
    else
        printf 'ERROR  %s\n%s\n' "$proyecto" "$log"
        return 1
    fi
}
export -f compilar

for dir in */; do
    proyecto="${dir%/}"
    [[ -f "$proyecto/pom.xml" || ! -d "$proyecto/src" ]] && continue
    [[ -z "$(find "$proyecto/src" -name '*.java' -print -quit)" ]] && continue
    printf '%s\0' "$proyecto"
done | xargs -0 -P 4 -I{} bash -c 'compilar "$1"' _ {}
