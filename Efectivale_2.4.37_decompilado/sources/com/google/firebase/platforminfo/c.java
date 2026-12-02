package com.google.firebase.platforminfo;

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c {

    /* renamed from: b, reason: collision with root package name */
    private static volatile c f11152b;

    /* renamed from: a, reason: collision with root package name */
    private final Set f11153a = new HashSet();

    c() {
    }

    public static c a() {
        c cVar;
        c cVar2 = f11152b;
        if (cVar2 == null) {
            synchronized (c.class) {
                try {
                    cVar = f11152b;
                    if (cVar == null) {
                        cVar = new c();
                        f11152b = cVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return cVar;
        }
        return cVar2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Set b() {
        Set unmodifiableSet;
        synchronized (this.f11153a) {
            unmodifiableSet = DesugarCollections.unmodifiableSet(this.f11153a);
        }
        return unmodifiableSet;
    }
}
