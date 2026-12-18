#!/bin/bash
# uso: ./pm.sh <escena> <frame...>   (vista previa rápida)
cd /tmp/claude-0/s/265203206470/scratchpad/damasco
k=$1; shift
SAMPLES=${SAMPLES:-10} THREADS=${THREADS:-4} python3 dscenes.py $k 0 1 ${SC:-35} "$@"
