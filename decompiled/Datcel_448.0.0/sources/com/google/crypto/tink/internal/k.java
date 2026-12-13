package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: b, reason: collision with root package name */
    public static final k f10764b = new k();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f10765a = new AtomicReference(new q(new b5.m(8)));

    public final Class a(Class cls) {
        HashMap hashMap = ((q) this.f10765a.get()).f10775b;
        if (hashMap.containsKey(cls)) {
            return ((C4.n) hashMap.get(cls)).a();
        }
        throw new GeneralSecurityException("No input primitive class for " + cls + " available");
    }

    public final synchronized void b(o oVar) {
        b5.m mVar = new b5.m((q) this.f10765a.get());
        mVar.Y(oVar);
        this.f10765a.set(new q(mVar));
    }
}
