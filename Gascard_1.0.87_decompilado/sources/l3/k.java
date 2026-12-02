package l3;

import O3.y;
import e3.AbstractC0924c;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import q3.EnumC1613v0;
import s3.C1668a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: b, reason: collision with root package name */
    public static final k f11514b = new k();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f11515a = new AtomicReference(new u(new y(15)));

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, e3.c] */
    public final AbstractC0924c a(q qVar) {
        AtomicReference atomicReference = this.f11515a;
        u uVar = (u) atomicReference.get();
        uVar.getClass();
        C1668a c1668a = (C1668a) qVar.f11525L;
        if (!uVar.f11536b.containsKey(new s(q.class, c1668a))) {
            try {
                ?? obj = new Object();
                int i6 = f.f11507b[((EnumC1613v0) qVar.f11527Q).ordinal()];
                return obj;
            } catch (GeneralSecurityException e5) {
                throw new RuntimeException("Creating a LegacyProtoKey failed", e5);
            }
        }
        u uVar2 = (u) atomicReference.get();
        uVar2.getClass();
        s sVar = new s(q.class, c1668a);
        HashMap hashMap = uVar2.f11536b;
        if (hashMap.containsKey(sVar)) {
            return ((a) hashMap.get(sVar)).f11499b.c(qVar);
        }
        throw new GeneralSecurityException("No Key Parser for requested key type " + sVar + " available");
    }

    public final synchronized void b(a aVar) {
        y yVar = new y((u) this.f11515a.get());
        yVar.C(aVar);
        this.f11515a.set(new u(yVar));
    }

    public final synchronized void c(c cVar) {
        y yVar = new y((u) this.f11515a.get());
        yVar.D(cVar);
        this.f11515a.set(new u(yVar));
    }

    public final synchronized void d(l lVar) {
        y yVar = new y((u) this.f11515a.get());
        yVar.E(lVar);
        this.f11515a.set(new u(yVar));
    }

    public final synchronized void e(m mVar) {
        y yVar = new y((u) this.f11515a.get());
        yVar.F(mVar);
        this.f11515a.set(new u(yVar));
    }
}
