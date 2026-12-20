package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1685i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f18055a = new ConcurrentHashMap();

    public abstract Object a();

    public final Object b(InterfaceC1651g interfaceC1651g, I i10) {
        ConcurrentHashMap concurrentHashMap = this.f18055a;
        Object obj = concurrentHashMap.get(interfaceC1651g);
        if (obj != null) {
            return obj;
        }
        Object objA = a();
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(interfaceC1651g, objA);
        if (objPutIfAbsent != null) {
            return objPutIfAbsent;
        }
        int iA = i10.a();
        RunnableC1668h runnableC1668h = null;
        for (int i11 = 0; i11 < iA; i11++) {
            if (yg.f18513f.equals(i10.b(i11))) {
                Object objC = i10.c(i11);
                if (objC instanceof AbstractC1752m) {
                    if (runnableC1668h == null) {
                        runnableC1668h = new RunnableC1668h(this, interfaceC1651g);
                    }
                    ((AbstractC1752m) objC).a();
                }
            }
        }
        return objA;
    }
}
