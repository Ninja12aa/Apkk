package com.google.android.gms.internal.measurement;

import android.util.Log;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;

/* loaded from: classes.dex */
public abstract class X0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f7183a;

    public abstract Object a();

    public abstract void b(Object obj, long j, byte b2);

    public Object c(n8 n8Var, AbstractC0842h abstractC0842h) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f7183a;
        Object obj = concurrentHashMap.get(n8Var);
        if (obj != null) {
            return obj;
        }
        Object a3 = a();
        Object putIfAbsent = concurrentHashMap.putIfAbsent(n8Var, a3);
        if (putIfAbsent != null) {
            return putIfAbsent;
        }
        int a6 = abstractC0842h.a();
        for (int i5 = 0; i5 < a6; i5++) {
            if (AbstractC0861i8.f7385f.equals(abstractC0842h.h(i5))) {
                abstractC0842h.i(i5);
            }
        }
        return a3;
    }

    public abstract boolean d(long j, Object obj);

    public abstract boolean e(Level level);

    public abstract void f(C0831f8 c0831f8);

    public abstract void g(Object obj, long j, boolean z2);

    public abstract float h(long j, Object obj);

    public void i(RuntimeException runtimeException, C0831f8 c0831f8) {
        Log.e("AbstractAndroidBackend", "Internal logging error", runtimeException);
    }

    public abstract void j(Object obj, long j, float f6);

    public abstract double k(long j, Object obj);

    public abstract void l(Object obj, long j, double d4);

    public X0() {
        this.f7183a = new ConcurrentHashMap();
    }
}
