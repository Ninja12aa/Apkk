package S0;

import B.J;
import e.C1276a;
import e.q;
import f5.B;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final J f3008a;

    /* renamed from: b, reason: collision with root package name */
    public final g f3009b = new g();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f3010c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f3011d;

    public c(J j) {
        this.f3008a = j;
        new LinkedHashSet();
        this.f3010c = new LinkedHashSet();
        this.f3011d = new LinkedHashSet();
    }

    public final void a(f fVar) {
        if (this.f3011d.add(fVar)) {
            this.f3009b.a(this, fVar, -1);
        }
    }

    public final void b(k kVar, int i5) {
        if (i5 != 1 && i5 != 0) {
            throw new IllegalArgumentException(android.support.v4.media.session.a.l(i5, "Unsupported priority value: ").toString());
        }
        if (this.f3011d.add(kVar)) {
            this.f3009b.a(this, kVar, i5);
        }
    }

    public final void c(f input, b bVar) {
        kotlin.jvm.internal.l.f(input, "input");
        g gVar = this.f3009b;
        gVar.getClass();
        if (gVar.f3022g != 0) {
            return;
        }
        q c6 = gVar.c(-1);
        gVar.f3021f = c6;
        gVar.f3022g = -1;
        gVar.f3023h = input;
        if (bVar != null) {
            if (c6 != null) {
                c6.f8498f.handleOnBackStarted(new C1276a(bVar));
            }
            i iVar = new i(bVar);
            B b2 = gVar.f3016a;
            b2.getClass();
            b2.L(null, iVar);
        }
    }
}
