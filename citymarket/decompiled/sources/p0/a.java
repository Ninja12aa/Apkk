package p0;

import androidx.room.h;
import t0.f;

/* loaded from: classes.dex */
public abstract class a extends d {
    public a(h hVar) {
        super(hVar);
    }

    protected abstract void g(f fVar, Object obj);

    public final void h(Object obj) {
        f a10 = a();
        try {
            g(a10, obj);
            a10.P0();
        } finally {
            f(a10);
        }
    }
}
