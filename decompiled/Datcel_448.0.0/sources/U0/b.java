package U0;

import B0.g;
import B0.h;
import B0.j;
import java.nio.ByteBuffer;
import x1.i;
import x1.l;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class b extends j implements x1.e {

    /* renamed from: n, reason: collision with root package name */
    public final l f6725n;

    public b(l lVar) {
        super(new i[2], new x1.c[2]);
        int i9 = this.f267g;
        g[] gVarArr = this.f265e;
        AbstractC1506a.i(i9 == gVarArr.length);
        for (g gVar : gVarArr) {
            gVar.C(1024);
        }
        this.f6725n = lVar;
    }

    @Override // B0.j
    public final g f() {
        return new i(1);
    }

    @Override // B0.j
    public final h g() {
        return new x1.c(this);
    }

    @Override // B0.j
    public final B0.e h(Throwable th) {
        return new x1.f("Unexpected decode error", th);
    }

    @Override // B0.j
    public final B0.e i(g gVar, h hVar, boolean z8) {
        i iVar = (i) gVar;
        x1.c cVar = (x1.c) hVar;
        try {
            ByteBuffer byteBuffer = iVar.f253e;
            byteBuffer.getClass();
            byte[] array = byteBuffer.array();
            int limit = byteBuffer.limit();
            l lVar = this.f6725n;
            if (z8) {
                lVar.a();
            }
            x1.d l = lVar.l(array, 0, limit);
            long j9 = iVar.f255t;
            long j10 = iVar.f17461w;
            cVar.f258c = j9;
            cVar.f17445e = l;
            if (j10 != Long.MAX_VALUE) {
                j9 = j10;
            }
            cVar.f17446f = j9;
            cVar.f259d = false;
            return null;
        } catch (x1.f e9) {
            return e9;
        }
    }

    @Override // x1.e
    public final void c(long j9) {
    }
}
