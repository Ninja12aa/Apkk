package s7;

import C0.L;
import a7.C0363a;
import java.util.ArrayList;
import java.util.Objects;
import l5.g;
import r7.h;
import r7.j;
import v0.C1372o;

/* renamed from: s7.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1245c extends h {
    @Override // r7.h
    public final void d() {
        L l = (L) this.f15781b;
        l.Y();
        C1372o c1372o = l.f655O;
        Objects.requireNonNull(c1372o);
        int b9 = h.e.b(c1372o.f16982z);
        int i9 = c1372o.f16977u;
        int i10 = c1372o.f16978v;
        if (b9 == 2 || b9 == 4) {
            b9 = h.e.b(0);
            i9 = i10;
            i10 = i9;
        }
        long x8 = l.x();
        C0363a c0363a = this.f15782c;
        j jVar = new j(x8, i9, i10, h.e.c(b9));
        g gVar = (g) c0363a.f8461b;
        ((ArrayList) gVar.f14179c).add(jVar);
        gVar.q();
    }
}
