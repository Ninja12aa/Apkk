package com.google.firebase.components;

import com.google.firebase.inject.Provider;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class t implements Provider {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f10352c = new Object();

    /* renamed from: a, reason: collision with root package name */
    private volatile Object f10353a = f10352c;

    /* renamed from: b, reason: collision with root package name */
    private volatile Provider f10354b;

    public t(Provider provider) {
        this.f10354b = provider;
    }

    @Override // com.google.firebase.inject.Provider
    public Object get() {
        Object obj;
        Object obj2 = this.f10353a;
        Object obj3 = f10352c;
        if (obj2 == obj3) {
            synchronized (this) {
                try {
                    obj = this.f10353a;
                    if (obj == obj3) {
                        obj = this.f10354b.get();
                        this.f10353a = obj;
                        this.f10354b = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return obj;
        }
        return obj2;
    }
}
