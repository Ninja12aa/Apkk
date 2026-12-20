package Jd;

import Bd.C0550s;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p394yd.InterfaceC3364b;

/* JADX INFO: renamed from: Jd.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0867t implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f4026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Id.k f4027b;

    public C0867t(B b10, Id.k kVar) {
        this.f4026a = b10;
        this.f4027b = kVar;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        p174kotlin.reflect.jvm.internal.impl.name.f name = (p174kotlin.reflect.jvm.internal.impl.name.f) obj;
        int i10 = B.f3887v;
        Intrinsics.checkNotNullParameter(name, "name");
        B b10 = this.f4026a;
        boolean zContains = b10.f3892r.invoke().contains(name);
        Id.k kVar = this.f4027b;
        InterfaceC3364b interfaceC3364b = b10.f3888n;
        if (zContains) {
            p174kotlin.reflect.jvm.internal.impl.load.java.r rVar = kVar.f3236a.f3203b;
            p174kotlin.reflect.jvm.internal.impl.name.b bVarF = Wd.e.f(interfaceC3364b);
            Intrinsics.c(bVarF);
            Ed.u uVarA = rVar.a(new kotlin.reflect.jvm.internal.impl.load.java.r.a(bVarF.d(name), null, b10.f3889o, 2, null));
            if (uVarA == null) {
                return null;
            }
            C0862n c0862n = new C0862n(kVar, b10.f3888n, uVarA, null, 8, null);
            kVar.f3236a.f3220s.a(c0862n);
            return c0862n;
        }
        if (!b10.f3893s.invoke().contains(name)) {
            Md.n nVar = b10.f3894t.invoke().get(name);
            if (nVar == null) {
                return null;
            }
            LockBasedStorageManager.h hVarE = kVar.f3236a.f3202a.e(new C0872y(b10));
            Id.d dVar = kVar.f3236a;
            return C0550s.K0(dVar.f3202a, b10.f3888n, name, hVarE, Id.h.a(kVar, nVar), dVar.f3211j.a(nVar));
        }
        p013ad.b bVarB = C2979o.b();
        kVar.f3236a.f3225x.d(interfaceC3364b, name, bVarB, kVar);
        p013ad.b bVarA = C2979o.a(bVarB);
        int f31201c = bVarA.getF31201c();
        if (f31201c == 0) {
            return null;
        }
        if (f31201c == 1) {
            return (InterfaceC3364b) CollectionsKt.Z(bVarA);
        }
        throw new IllegalStateException(("Multiple classes with same name are generated: " + bVarA).toString());
    }
}
