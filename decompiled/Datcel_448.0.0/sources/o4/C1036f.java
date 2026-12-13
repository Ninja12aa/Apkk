package o4;

import a7.C0363a;
import androidx.lifecycle.G;

/* renamed from: o4.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1036f implements p4.c {

    /* renamed from: a, reason: collision with root package name */
    public final p4.c f14640a;

    public C1036f(p4.c cVar) {
        this.f14640a = cVar;
    }

    @Override // p4.c
    public Object zza() {
        C1034d c1034d = (C1034d) this.f14640a.zza();
        if (c1034d != null) {
            return c1034d;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    public /* synthetic */ C1036f(u3.k kVar) {
        C0363a c0363a = new C0363a(kVar, 18);
        this.f14640a = p4.b.a(new C1036f(p4.b.a(new C1035e(p4.b.a(new l5.g(6, c0363a, p4.b.a(new G(c0363a, 22)))), p4.b.a(new C0363a(c0363a, 17)), c0363a))));
    }
}
