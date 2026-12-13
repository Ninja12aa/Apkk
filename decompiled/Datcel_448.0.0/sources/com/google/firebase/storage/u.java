package com.google.firebase.storage;

import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: c, reason: collision with root package name */
    public static final u f11071c = new u();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f11072a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final Object f11073b = new Object();

    public final void a(t tVar) {
        synchronized (this.f11073b) {
            try {
                String nVar = tVar.d().toString();
                WeakReference weakReference = (WeakReference) this.f11072a.get(nVar);
                t tVar2 = weakReference != null ? (t) weakReference.get() : null;
                if (tVar2 == null || tVar2 == tVar) {
                    this.f11072a.remove(nVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
