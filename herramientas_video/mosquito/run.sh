#!/bin/bash
cd /tmp/claude-0/s/265203206470/scratchpad/mosq
for k in hook egg larva pupa fly bite swat end; do
  
  for w in 0 1 2 3; do SAMPLES=8 THREADS=1 python3 mscenes3d.py $k $w 4 50 >/dev/null 2>&1 & done; wait
  echo done $k >> progress.txt
done
echo ALL >> progress.txt
