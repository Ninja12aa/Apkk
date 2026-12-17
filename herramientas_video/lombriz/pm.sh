#!/bin/bash
cd /tmp/claude-0/s/265203206470/scratchpad/worm
key=$1; shift
SAMPLES=${SAMPLES:-10} THREADS=4 python3 wscenes3d.py $key 0 1 ${SCALE:-35} "$@" 2>&1 | grep -E "Traceback|Error|line [0-9]+" | head -8
