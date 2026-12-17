#!/bin/bash
cd /tmp/claude-0/s/265203206470/scratchpad/worm
for k in hook egg body hearts work danger myth end; do
  
  for w in 0 1 2 3; do SAMPLES=12 THREADS=1 python3 wscenes3d.py $k $w 4 50 >/dev/null 2>&1 & done; wait
  echo done $k >> progress.txt
done
echo ALL >> progress.txt
