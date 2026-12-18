package com.google.firebase.platforminfo;

import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class c {

    /* renamed from: b, reason: collision with root package name */
    private static volatile c f11153b;

    /* renamed from: a, reason: collision with root package name */
    private final Set f11154a = new HashSet();

    c() {
    }

    public static c a() {
        c cVar;
        c cVar2 = f11153b;
        if (cVar2 == null) {
            synchronized (c.class) {
                try {
                    cVar = f11153b;
                    if (cVar == null) {
                        cVar = new c();
                        f11153b = cVar;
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
        synchronized (this.f11154a) {
            unmodifiableSet = DesugarCollections.unmodifiableSet(this.f11154a);
        }
        return unmodifiableSet;
    }
}
