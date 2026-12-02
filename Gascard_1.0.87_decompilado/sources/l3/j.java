package l3;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: b, reason: collision with root package name */
    public static final j f11512b = new j();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f11513a = new AtomicReference(new p(new d4.d(1)));

    public final Class a(Class cls) {
        HashMap hashMap = ((p) this.f11513a.get()).f11523b;
        if (hashMap.containsKey(cls)) {
            return ((e3.r) hashMap.get(cls)).a();
        }
        throw new GeneralSecurityException("No input primitive class for " + cls + " available");
    }

    public final synchronized void b(n nVar) {
        d4.d dVar = new d4.d((p) this.f11513a.get());
        dVar.a(nVar);
        this.f11513a.set(new p(dVar));
    }
}
