package com.google.android.gms.internal.measurement;

import java.util.WeakHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Af extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public final /* synthetic */ Object initialValue() {
        Uf uf = new Uf(C1969yd.a(Thread.currentThread()));
        Thread threadCurrentThread = Thread.currentThread();
        WeakHashMap weakHashMap = Cf.f17332c;
        synchronized (weakHashMap) {
            weakHashMap.put(threadCurrentThread, uf);
        }
        return uf;
    }
}
