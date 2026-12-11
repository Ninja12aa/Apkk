package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class V {

    /* renamed from: c, reason: collision with root package name */
    public static final V f5691c = new V();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f5693b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final H f5692a = new H();

    public final Y a(Class cls) {
        Y x6;
        Class cls2;
        A.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.f5693b;
        Y y6 = (Y) concurrentHashMap.get(cls);
        if (y6 != null) {
            return y6;
        }
        H h6 = this.f5692a;
        h6.getClass();
        Class cls3 = Z.f5701a;
        if (!AbstractC0641y.class.isAssignableFrom(cls) && (cls2 = Z.f5701a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
        X a3 = ((G) h6.f5662a).a(cls);
        if ((a3.f5700d & 2) == 2) {
            boolean isAssignableFrom = AbstractC0641y.class.isAssignableFrom(cls);
            AbstractC0641y abstractC0641y = a3.f5697a;
            if (isAssignableFrom) {
                x6 = new Q(Z.f5703c, AbstractC0635s.f5782a, abstractC0641y);
            } else {
                g0 g0Var = Z.f5702b;
                r rVar = AbstractC0635s.f5783b;
                if (rVar == null) {
                    throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
                }
                x6 = new Q(g0Var, rVar, abstractC0641y);
            }
        } else if (AbstractC0641y.class.isAssignableFrom(cls)) {
            r rVar2 = null;
            S s6 = T.f5690b;
            E e6 = F.f5659b;
            g0 g0Var2 = Z.f5703c;
            if (AbstractC1781v.j(a3.a()) != 1) {
                rVar2 = AbstractC0635s.f5782a;
            }
            r rVar3 = rVar2;
            L l6 = M.f5670b;
            int[] iArr = P.f5672n;
            if (!(a3 instanceof X)) {
                a3.getClass();
                throw new ClassCastException();
            }
            x6 = P.x(a3, s6, e6, g0Var2, rVar3, l6);
        } else {
            r rVar4 = null;
            S s7 = T.f5689a;
            E e7 = F.f5658a;
            g0 g0Var3 = Z.f5702b;
            if (AbstractC1781v.j(a3.a()) != 1 && (rVar4 = AbstractC0635s.f5783b) == null) {
                throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
            }
            r rVar5 = rVar4;
            L l7 = M.f5669a;
            int[] iArr2 = P.f5672n;
            if (!(a3 instanceof X)) {
                a3.getClass();
                throw new ClassCastException();
            }
            x6 = P.x(a3, s7, e7, g0Var3, rVar5, l7);
        }
        Y y7 = (Y) concurrentHashMap.putIfAbsent(cls, x6);
        return y7 != null ? y7 : x6;
    }
}
