package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class La {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p080f0.a f17547a = new p080f0.a();

    public static synchronized void a() {
        p080f0.a aVar = f17547a;
        Iterator it = ((f0.a.e) aVar.values()).iterator();
        if (it.hasNext()) {
            ((La) it.next()).getClass();
            throw null;
        }
        aVar.clear();
    }
}
