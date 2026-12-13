package com.google.crypto.tink.internal;

import J5.B;
import N4.X;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: b, reason: collision with root package name */
    public static final l f10766b = new l();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f10767a = new AtomicReference(new v(new B(21)));

    public final C4.b a(r rVar) {
        AtomicReference atomicReference = this.f10767a;
        v vVar = (v) atomicReference.get();
        vVar.getClass();
        P4.a aVar = (P4.a) rVar.f10777b;
        if (!vVar.f10788b.containsKey(new t(r.class, aVar))) {
            try {
                H4.a aVar2 = new H4.a();
                ((X) rVar.f10779d).ordinal();
                return aVar2;
            } catch (GeneralSecurityException e9) {
                throw new B6.b("Creating a LegacyProtoKey failed", e9);
            }
        }
        v vVar2 = (v) atomicReference.get();
        vVar2.getClass();
        t tVar = new t(r.class, aVar);
        HashMap hashMap = vVar2.f10788b;
        if (hashMap.containsKey(tVar)) {
            return ((c) hashMap.get(tVar)).f10753b.a(rVar);
        }
        throw new GeneralSecurityException("No Key Parser for requested key type " + tVar + " available");
    }

    public final synchronized void b(c cVar) {
        B b9 = new B((v) this.f10767a.get());
        b9.v(cVar);
        this.f10767a.set(new v(b9));
    }

    public final synchronized void c(e eVar) {
        B b9 = new B((v) this.f10767a.get());
        b9.w(eVar);
        this.f10767a.set(new v(b9));
    }

    public final synchronized void d(m mVar) {
        B b9 = new B((v) this.f10767a.get());
        b9.x(mVar);
        this.f10767a.set(new v(b9));
    }

    public final synchronized void e(n nVar) {
        B b9 = new B((v) this.f10767a.get());
        b9.z(nVar);
        this.f10767a.set(new v(b9));
    }
}
