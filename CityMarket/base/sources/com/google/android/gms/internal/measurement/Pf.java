package com.google.android.gms.internal.measurement;

import com.google.common.collect.AbstractC2397v;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class Pf {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Nf f17640d = Nf.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pf f17641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p080f0.h f17642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17643c = false;

    public /* synthetic */ Pf(Pf pf, p080f0.h hVar, byte[] bArr) {
        if (pf != null) {
            com.google.common.base.o.e(pf.f17643c);
        }
        this.f17641a = pf;
        this.f17642b = hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Pf a(Pf pf, Pf pf2) {
        pf.getClass();
        Pf pf3 = Of.f17624e;
        if (pf == pf3) {
            return pf2;
        }
        pf2.getClass();
        if (pf2 == pf3) {
            return pf;
        }
        AbstractC2397v<Pf> abstractC2397vP = AbstractC2397v.p(2, pf, pf2);
        if (abstractC2397vP.isEmpty()) {
            return pf3;
        }
        if (abstractC2397vP.size() == 1) {
            return (Pf) abstractC2397vP.iterator().next();
        }
        int i10 = 0;
        for (Pf pf4 : abstractC2397vP) {
            do {
                i10 += pf4.f17642b.f27214c;
                pf4 = pf4.f17641a;
            } while (pf4 != null);
        }
        if (i10 == 0) {
            return Of.f17624e;
        }
        p080f0.h hVar = new p080f0.h(i10);
        for (Pf pf5 : abstractC2397vP) {
            do {
                int i11 = 0;
                while (true) {
                    p080f0.h hVar2 = pf5.f17642b;
                    if (i11 >= hVar2.f27214c) {
                        break;
                    }
                    com.google.common.base.o.c(hVar2.g(i11), hVar.put((Nf) hVar2.g(i11), hVar2.j(i11)) == null, "Duplicate bindings: %s");
                    i11++;
                }
                pf5 = pf5.f17641a;
            } while (pf5 != null);
        }
        return new Of(null, hVar, 0 == true ? 1 : 0).b();
    }

    public final Pf b() {
        if (this.f17643c) {
            throw new IllegalStateException("Already frozen");
        }
        this.f17643c = true;
        Pf pf = this.f17641a;
        return (pf == null || !this.f17642b.isEmpty()) ? this : pf;
    }

    public final boolean c(Nf nf) {
        if (this.f17642b.containsKey(nf)) {
            return true;
        }
        Pf pf = this.f17641a;
        return pf != null && pf.c(nf);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SpanExtras<");
        for (Pf pf = this; pf != null; pf = pf.f17641a) {
            for (int i10 = 0; i10 < pf.f17642b.f27214c; i10++) {
                sb2.append('[');
                sb2.append(this.f17642b.j(i10));
                sb2.append("], ");
            }
        }
        sb2.append('>');
        return sb2.toString();
    }
}
