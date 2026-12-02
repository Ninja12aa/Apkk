package V3;

import a4.C0672a;
import a4.C0673b;
import a4.C0675d;
import a4.EnumC0674c;
import com.dexterous.flutterlocalnotifications.RuntimeTypeAdapterFactory;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.security.AccessController;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends S3.D {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4614a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4615b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f4616c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f4617d;

    public k(S3.l lVar, S3.D d6, Type type) {
        this.f4614a = 1;
        this.f4615b = lVar;
        this.f4616c = d6;
        this.f4617d = type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [V3.h, a4.b] */
    @Override // S3.D
    public final Object a(C0673b c0673b) {
        switch (this.f4614a) {
            case 0:
                S3.D d6 = (S3.D) ((k) this.f4616c).f4616c;
                S3.D d7 = (S3.D) ((k) this.f4615b).f4616c;
                EnumC0674c R3 = c0673b.R();
                if (R3 == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                Map map = (Map) ((U3.p) this.f4617d).n();
                if (R3 == EnumC0674c.BEGIN_ARRAY) {
                    c0673b.J();
                    while (c0673b.hasNext()) {
                        c0673b.J();
                        Object a6 = d7.a(c0673b);
                        if (map.put(a6, d6.a(c0673b)) == null) {
                            c0673b.F();
                        } else {
                            throw new RuntimeException("duplicate key: " + a6);
                        }
                    }
                    c0673b.F();
                } else {
                    c0673b.d();
                    while (c0673b.hasNext()) {
                        C0672a.f5475a.getClass();
                        C0672a.a(c0673b);
                        Object a7 = d7.a(c0673b);
                        if (map.put(a7, d6.a(c0673b)) != null) {
                            throw new RuntimeException("duplicate key: " + a7);
                        }
                    }
                    c0673b.f();
                }
                return map;
            case 1:
                return ((S3.D) this.f4616c).a(c0673b);
            case 2:
                if (c0673b.R() == EnumC0674c.NULL) {
                    c0673b.N();
                    return null;
                }
                String j = c0673b.j();
                Enum r02 = (Enum) ((HashMap) this.f4615b).get(j);
                if (r02 == null) {
                    return (Enum) ((HashMap) this.f4616c).get(j);
                }
                return r02;
            default:
                S3.n h6 = U3.d.h(c0673b);
                S3.q e5 = h6.e();
                RuntimeTypeAdapterFactory runtimeTypeAdapterFactory = (RuntimeTypeAdapterFactory) this.f4617d;
                S3.n nVar = (S3.n) e5.f4069H.remove(RuntimeTypeAdapterFactory.c(runtimeTypeAdapterFactory));
                if (nVar != null) {
                    String f2 = nVar.f();
                    S3.D d8 = (S3.D) ((LinkedHashMap) this.f4615b).get(f2);
                    if (d8 != 0) {
                        try {
                            ?? c0673b2 = new C0673b(h.f4604m0);
                            c0673b2.f4606i0 = new Object[32];
                            c0673b2.f4607j0 = 0;
                            c0673b2.f4608k0 = new String[32];
                            c0673b2.f4609l0 = new int[32];
                            c0673b2.e0(h6);
                            return d8.a(c0673b2);
                        } catch (IOException e6) {
                            throw new RuntimeException(e6);
                        }
                    }
                    throw new RuntimeException("cannot deserialize " + RuntimeTypeAdapterFactory.a(runtimeTypeAdapterFactory) + " subtype named " + f2 + "; did you forget to register a subtype?");
                }
                throw new RuntimeException("cannot deserialize " + RuntimeTypeAdapterFactory.a(runtimeTypeAdapterFactory) + " because it does not define a field named " + RuntimeTypeAdapterFactory.c(runtimeTypeAdapterFactory));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0136, code lost:
    
        if ((r2 instanceof V3.r) == false) goto L59;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.reflect.Type] */
    @Override // S3.D
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(C0675d c0675d, Object obj) {
        Class<?> cls;
        S3.D c6;
        String str;
        int i6 = this.f4614a;
        Object obj2 = this.f4616c;
        Object obj3 = this.f4617d;
        switch (i6) {
            case 0:
                Map map = (Map) obj;
                k kVar = (k) obj2;
                if (map == null) {
                    c0675d.q();
                    return;
                }
                c0675d.d();
                for (Map.Entry entry : map.entrySet()) {
                    c0675d.c(String.valueOf(entry.getKey()));
                    kVar.b(c0675d, entry.getValue());
                }
                c0675d.f();
                return;
            case 1:
                S3.D d6 = (S3.D) obj2;
                ?? r22 = (Type) obj3;
                if (obj != null && ((r22 instanceof Class) || (r22 instanceof TypeVariable))) {
                    cls = obj.getClass();
                } else {
                    cls = r22;
                }
                if (cls != r22) {
                    S3.D c7 = ((S3.l) this.f4615b).c(new Z3.a(cls));
                    if (c7 instanceof r) {
                        S3.D d7 = d6;
                        while ((d7 instanceof v) && (c6 = ((v) d7).c()) != d7) {
                            d7 = c6;
                        }
                        break;
                    }
                    d6 = c7;
                }
                d6.b(c0675d, obj);
                return;
            case 2:
                Enum r8 = (Enum) obj;
                if (r8 == null) {
                    str = null;
                } else {
                    str = (String) ((HashMap) obj3).get(r8);
                }
                c0675d.P(str);
                return;
            default:
                Class<?> cls2 = obj.getClass();
                RuntimeTypeAdapterFactory runtimeTypeAdapterFactory = (RuntimeTypeAdapterFactory) obj3;
                String str2 = (String) RuntimeTypeAdapterFactory.b(runtimeTypeAdapterFactory).get(cls2);
                S3.D d8 = (S3.D) ((LinkedHashMap) obj2).get(cls2);
                if (d8 != null) {
                    d8.getClass();
                    try {
                        j jVar = new j();
                        d8.b(jVar, obj);
                        ArrayList arrayList = jVar.f4611e0;
                        if (arrayList.isEmpty()) {
                            U3.o oVar = jVar.f4613g0.e().f4069H;
                            if (!oVar.containsKey(RuntimeTypeAdapterFactory.c(runtimeTypeAdapterFactory))) {
                                S3.q qVar = new S3.q();
                                String c8 = RuntimeTypeAdapterFactory.c(runtimeTypeAdapterFactory);
                                S3.s sVar = new S3.s(str2);
                                U3.o oVar2 = qVar.f4069H;
                                oVar2.put(c8, sVar);
                                Iterator it = ((U3.m) oVar.entrySet()).iterator();
                                while (((U3.l) it).hasNext()) {
                                    U3.n b6 = ((U3.l) it).b();
                                    String str3 = (String) b6.getKey();
                                    Object obj4 = (S3.n) b6.getValue();
                                    if (obj4 == null) {
                                        obj4 = S3.p.f4068H;
                                    }
                                    oVar2.put(str3, obj4);
                                }
                                y yVar = D.f4569a;
                                S3.i.e(c0675d, qVar);
                                return;
                            }
                            throw new RuntimeException("cannot serialize " + cls2.getName() + " because it already defines a field named " + RuntimeTypeAdapterFactory.c(runtimeTypeAdapterFactory));
                        }
                        throw new IllegalStateException("Expected one JSON element but was " + arrayList);
                    } catch (IOException e5) {
                        throw new RuntimeException(e5);
                    }
                }
                throw new RuntimeException("cannot serialize " + cls2.getName() + "; did you forget to register a subtype?");
        }
    }

    public k(C0625c c0625c, S3.l lVar, Type type, S3.D d6, Type type2, S3.D d7, U3.p pVar) {
        this.f4614a = 0;
        this.f4615b = new k(lVar, d6, type);
        this.f4616c = new k(lVar, d7, type2);
        this.f4617d = pVar;
    }

    public k(RuntimeTypeAdapterFactory runtimeTypeAdapterFactory, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        this.f4614a = 3;
        this.f4617d = runtimeTypeAdapterFactory;
        this.f4615b = linkedHashMap;
        this.f4616c = linkedHashMap2;
    }

    public k(Class cls) {
        this.f4614a = 2;
        this.f4615b = new HashMap();
        this.f4616c = new HashMap();
        this.f4617d = new HashMap();
        try {
            for (Field field : (Field[]) AccessController.doPrivileged(new C(cls))) {
                Enum r42 = (Enum) field.get(null);
                String name = r42.name();
                String str = r42.toString();
                T3.b bVar = (T3.b) field.getAnnotation(T3.b.class);
                if (bVar != null) {
                    name = bVar.value();
                    for (String str2 : bVar.alternate()) {
                        ((HashMap) this.f4615b).put(str2, r42);
                    }
                }
                ((HashMap) this.f4615b).put(name, r42);
                ((HashMap) this.f4616c).put(str, r42);
                ((HashMap) this.f4617d).put(r42, name);
            }
        } catch (IllegalAccessException e5) {
            throw new AssertionError(e5);
        }
    }
}
