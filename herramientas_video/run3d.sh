#!/bin/bash
cd /tmp/claude-0/s/265203206470/scratchpad/dino
for k in hook trias juras creta ptero aster birds cta; do
  for w in 0 1 2 3; do SAMPLES=8 THREADS=1 python3 scenes3d.py $k $w 4 50 >/dev/null 2>&1 & done
  wait
  echo "done $k $(date +%T)" >> run3d.log
done
echo ALLDONE >> run3d.log
