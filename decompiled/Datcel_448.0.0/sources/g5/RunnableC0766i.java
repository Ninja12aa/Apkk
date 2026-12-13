package g5;

import a7.C0363a;
import b5.C0445b;

/* renamed from: g5.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0766i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12203a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12204b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12205c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f12206d;

    public /* synthetic */ RunnableC0766i(Object obj, b5.c cVar, C0445b c0445b, int i9) {
        this.f12203a = i9;
        this.f12206d = obj;
        this.f12204b = cVar;
        this.f12205c = c0445b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12203a) {
            case 0:
                ((D0.k) this.f12206d).n((b5.c) this.f12204b, false, (C0445b) this.f12205c);
                break;
            case 1:
                ((C0770m) this.f12206d).f12216b.n((b5.c) this.f12204b, false, (C0445b) this.f12205c);
                break;
            default:
                androidx.lifecycle.G g2 = (androidx.lifecycle.G) this.f12205c;
                C0363a c0363a = ((C0771n) g2.f9048b).f12230d;
                l5.i iVar = (l5.i) this.f12206d;
                o5.s sVar = (o5.s) c0363a.f8461b;
                C0764g c0764g = iVar.f14189a;
                o5.s m = sVar.m(c0764g);
                if (!m.isEmpty()) {
                    C0771n c0771n = (C0771n) g2.f9048b;
                    c0771n.m(c0771n.m.g(c0764g, m));
                    ((M) this.f12204b).c(null);
                    break;
                }
                break;
        }
    }

    public RunnableC0766i(androidx.lifecycle.G g2, l5.i iVar, M m) {
        this.f12203a = 2;
        this.f12205c = g2;
        this.f12206d = iVar;
        this.f12204b = m;
    }
}
