package com.google.firebase.components;

import com.google.firebase.inject.Provider;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class u implements Provider {

    /* renamed from: b, reason: collision with root package name */
    private volatile Set f10356b = null;

    /* renamed from: a, reason: collision with root package name */
    private volatile Set f10355a = Collections.newSetFromMap(new ConcurrentHashMap());

    u(Collection collection) {
        this.f10355a.addAll(collection);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static u b(Collection collection) {
        return new u((Set) collection);
    }

    private synchronized void d() {
        try {
            Iterator it = this.f10355a.iterator();
            while (it.hasNext()) {
                this.f10356b.add(((Provider) it.next()).get());
            }
            this.f10355a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(Provider provider) {
        try {
            if (this.f10356b == null) {
                this.f10355a.add(provider);
            } else {
                this.f10356b.add(provider.get());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.firebase.inject.Provider
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Set get() {
        if (this.f10356b == null) {
            synchronized (this) {
                try {
                    if (this.f10356b == null) {
                        this.f10356b = Collections.newSetFromMap(new ConcurrentHashMap());
                        d();
                    }
                } finally {
                }
            }
        }
        return DesugarCollections.unmodifiableSet(this.f10356b);
    }
}
