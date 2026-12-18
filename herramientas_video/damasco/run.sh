#!/bin/bash
cd /tmp/claude-0/s/265203206470/scratchpad/damasco
for k in hook steel forge fold twist quench acid end; do
  for w in 0 1 2 3; do SAMPLES=9 THREADS=1 python3 dscenes.py $k $w 4 50 >/dev/null 2>&1 & done; wait
  echo done $k >> progress.txt
done
echo ALL >> progress.txt
