package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: Protobuf.java */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c0 f14696c = new c0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f14698b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I f14697a = new I();

    private c0() {
    }

    public final <T> f0<T> a(Class<T> cls) {
        r<?> rVar;
        f0<T> f0VarY;
        Class<?> cls2;
        C1463z.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f14698b;
        f0<T> f0Var = (f0) concurrentHashMap.get(cls);
        if (f0Var != null) {
            return f0Var;
        }
        I i10 = this.f14697a;
        i10.getClass();
        Class<?> cls3 = g0.f14711a;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && (cls2 = g0.f14711a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        O oA = i10.f14651a.a(cls);
        if (oA.a()) {
            if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
                f0VarY = V.j(g0.f14713c, C1457t.f14810a, oA.b());
            } else {
                m0<?, ?> m0Var = g0.f14712b;
                r<?> rVar2 = C1457t.f14811b;
                if (rVar2 == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                f0VarY = V.j(m0Var, rVar2, oA.b());
            }
        } else if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            f0VarY = U.y(oA, Y.f14692b, G.f14635b, g0.f14713c, I.b.f14652a[oA.c().ordinal()] != 1 ? C1457t.f14810a : null, N.f14665b);
        } else {
            W w10 = Y.f14691a;
            E e10 = G.f14634a;
            m0<?, ?> m0Var2 = g0.f14712b;
            if (I.b.f14652a[oA.c().ordinal()] != 1) {
                rVar = C1457t.f14811b;
                if (rVar == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
            } else {
                rVar = null;
            }
            f0VarY = U.y(oA, w10, e10, m0Var2, rVar, N.f14664a);
        }
        f0<T> f0Var2 = (f0) concurrentHashMap.putIfAbsent(cls, f0VarY);
        return f0Var2 != null ? f0Var2 : f0VarY;
    }
}
