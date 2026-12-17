import sys; sys.path.insert(0,'.')
import bpy, numpy as np
import scene3d as S
S.clear()
import wmodels as W
w = W.MWorm()
me = w.me; N=len(me.vertices)
e = np.empty(len(me.edges)*2,int); me.edges.foreach_get('vertices', e); e=e.reshape(-1,2)
ds = np.abs(w.s[e[:,0]]-w.s[e[:,1]])
print('N',N,'arc0',w.arc0,'rad',w.rad_nat, 'ds max', ds.max(), 'p99', np.percentile(ds,99), 'p50', np.median(ds), 's range', w.s.min(), w.s.max())
print('a', np.abs(w.a).max(), 'b', np.abs(w.b).max(), 'c', np.abs(w.c).max())
