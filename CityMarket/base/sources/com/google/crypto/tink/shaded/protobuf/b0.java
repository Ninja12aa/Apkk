package com.google.crypto.tink.shaded.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: Protobuf.java */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b0 f21257c = new b0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f21259b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f21258a = new I();

    private b0() {
    }

    public final <T> e0<T> a(Class<T> cls) {
        r<?> rVar;
        e0<T> e0VarC;
        Class<?> cls2;
        C2432z.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f21259b;
        e0<T> e0Var = (e0) concurrentHashMap.get(cls);
        if (e0Var != null) {
            return e0Var;
        }
        I i10 = this.f21258a;
        i10.getClass();
        Class<?> cls3 = f0.f21280a;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && (cls2 = f0.f21280a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        O oA = i10.f21211a.a(cls);
        if (oA.a()) {
            if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
                e0VarC = V.k(f0.f21282c, C2426t.f21377a, oA.b());
            } else {
                l0<?, ?> l0Var = f0.f21281b;
                r<?> rVar2 = C2426t.f21378b;
                if (rVar2 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                e0VarC = V.k(l0Var, rVar2, oA.b());
            }
        } else if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            e0VarC = U.C(oA, Y.f21254b, G.f21194b, f0.f21282c, I.b.f21212a[oA.c().ordinal()] != 1 ? C2426t.f21377a : null, N.f21226b);
        } else {
            W w10 = Y.f21253a;
            E e10 = G.f21193a;
            l0<?, ?> l0Var2 = f0.f21281b;
            if (I.b.f21212a[oA.c().ordinal()] != 1) {
                rVar = C2426t.f21378b;
                if (rVar == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
            } else {
                rVar = null;
            }
            e0VarC = U.C(oA, w10, e10, l0Var2, rVar, N.f21225a);
        }
        e0<T> e0Var2 = (e0) concurrentHashMap.putIfAbsent(cls, e0VarC);
        return e0Var2 != null ? e0Var2 : e0VarC;
    }

    public final <T> e0<T> b(T t10) {
        return a(t10.getClass());
    }
}
