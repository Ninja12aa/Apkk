package S3;

import V3.C0624b;
import V3.C0625c;
import V3.C0626d;
import a4.C0673b;
import a4.C0675d;
import a4.C0676e;
import a4.EnumC0674c;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l {

    /* renamed from: g, reason: collision with root package name */
    public static final C f4059g = C.DOUBLE;

    /* renamed from: h, reason: collision with root package name */
    public static final C f4060h = C.LAZILY_PARSED_NUMBER;

    /* renamed from: a, reason: collision with root package name */
    public final ThreadLocal f4061a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f4062b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f4063c;

    /* renamed from: d, reason: collision with root package name */
    public final C0625c f4064d;

    /* renamed from: e, reason: collision with root package name */
    public final List f4065e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f4066f;

    public l(U3.i iVar, h hVar, HashMap hashMap, w wVar, ArrayList arrayList, C c6, C c7, ArrayList arrayList2) {
        V3.l lVar;
        i iVar2;
        V3.l lVar2;
        io.sentry.internal.debugmeta.b bVar = new io.sentry.internal.debugmeta.b(hashMap, 29, arrayList2);
        this.f4063c = bVar;
        int i6 = 1;
        this.f4066f = true;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(V3.D.f4567A);
        if (c6 == C.DOUBLE) {
            lVar = V3.p.f4624c;
        } else {
            V3.l lVar3 = V3.p.f4624c;
            lVar = new V3.l(i6, c6);
        }
        arrayList3.add(lVar);
        arrayList3.add(iVar);
        arrayList3.addAll(arrayList);
        arrayList3.add(V3.D.f4583p);
        arrayList3.add(V3.D.f4575g);
        arrayList3.add(V3.D.f4572d);
        arrayList3.add(V3.D.f4573e);
        arrayList3.add(V3.D.f4574f);
        int i7 = 2;
        if (wVar == w.DEFAULT) {
            iVar2 = V3.D.f4578k;
        } else {
            iVar2 = new i(i7);
        }
        arrayList3.add(new V3.z(Long.TYPE, Long.class, iVar2));
        int i8 = 0;
        arrayList3.add(new V3.z(Double.TYPE, Double.class, new i(i8)));
        arrayList3.add(new V3.z(Float.TYPE, Float.class, new i(i6)));
        if (c7 == C.LAZILY_PARSED_NUMBER) {
            lVar2 = V3.n.f4621b;
        } else {
            lVar2 = new V3.l(i8, new V3.n(c7));
        }
        arrayList3.add(lVar2);
        arrayList3.add(V3.D.f4576h);
        arrayList3.add(V3.D.f4577i);
        arrayList3.add(new V3.y(AtomicLong.class, new j(new j(iVar2, 0), 2), i8));
        arrayList3.add(new V3.y(AtomicLongArray.class, new j(new j(iVar2, 1), 2), i8));
        arrayList3.add(V3.D.j);
        arrayList3.add(V3.D.f4579l);
        arrayList3.add(V3.D.f4584q);
        arrayList3.add(V3.D.f4585r);
        arrayList3.add(new V3.y(BigDecimal.class, V3.D.f4580m, i8));
        arrayList3.add(new V3.y(BigInteger.class, V3.D.f4581n, i8));
        arrayList3.add(new V3.y(U3.k.class, V3.D.f4582o, i8));
        arrayList3.add(V3.D.f4586s);
        arrayList3.add(V3.D.f4587t);
        arrayList3.add(V3.D.f4589v);
        arrayList3.add(V3.D.f4590w);
        arrayList3.add(V3.D.f4592y);
        arrayList3.add(V3.D.f4588u);
        arrayList3.add(V3.D.f4570b);
        arrayList3.add(C0626d.f4601b);
        arrayList3.add(V3.D.f4591x);
        if (Y3.b.f5289a) {
            arrayList3.add(Y3.b.f5291c);
            arrayList3.add(Y3.b.f5290b);
            arrayList3.add(Y3.b.f5292d);
        }
        arrayList3.add(C0624b.f4595d);
        arrayList3.add(V3.D.f4569a);
        arrayList3.add(new C0625c(bVar, i8));
        arrayList3.add(new C0625c(bVar, i7));
        C0625c c0625c = new C0625c(bVar, i6);
        this.f4064d = c0625c;
        arrayList3.add(c0625c);
        arrayList3.add(V3.D.f4568B);
        arrayList3.add(new V3.u(bVar, hVar, iVar, c0625c, arrayList2));
        this.f4065e = Collections.unmodifiableList(arrayList3);
    }

    public static void a(double d6) {
        if (!Double.isNaN(d6) && !Double.isInfinite(d6)) {
            return;
        }
        throw new IllegalArgumentException(d6 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, Type type) {
        Z3.a aVar = new Z3.a(type);
        Object obj = null;
        if (str == null) {
            return null;
        }
        C0673b c0673b = new C0673b(new StringReader(str));
        boolean z3 = true;
        c0673b.f5477L = true;
        try {
            try {
                try {
                    try {
                        c0673b.R();
                    } catch (EOFException e5) {
                        e = e5;
                    }
                    try {
                        obj = c(aVar).a(c0673b);
                    } catch (EOFException e6) {
                        e = e6;
                        z3 = false;
                        if (!z3) {
                            throw new RuntimeException(e);
                        }
                        if (obj != null) {
                        }
                        return obj;
                    }
                    if (obj != null) {
                        try {
                            if (c0673b.R() != EnumC0674c.END_DOCUMENT) {
                                throw new RuntimeException("JSON document was not fully consumed.");
                            }
                        } catch (C0676e e7) {
                            throw new RuntimeException(e7);
                        } catch (IOException e8) {
                            throw new RuntimeException(e8);
                        }
                    }
                    return obj;
                } catch (IllegalStateException e9) {
                    throw new RuntimeException(e9);
                }
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            } catch (AssertionError e11) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e11.getMessage(), e11);
            }
        } finally {
            c0673b.f5477L = false;
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, S3.k] */
    public final D c(Z3.a aVar) {
        boolean z3;
        ConcurrentHashMap concurrentHashMap = this.f4062b;
        D d6 = (D) concurrentHashMap.get(aVar);
        if (d6 != null) {
            return d6;
        }
        ThreadLocal threadLocal = this.f4061a;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z3 = true;
        } else {
            D d7 = (D) map.get(aVar);
            if (d7 != null) {
                return d7;
            }
            z3 = false;
        }
        try {
            ?? obj = new Object();
            D d8 = null;
            obj.f4058a = null;
            map.put(aVar, obj);
            Iterator it = this.f4065e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                d8 = ((E) it.next()).create(this, aVar);
                if (d8 != null) {
                    if (obj.f4058a == null) {
                        obj.f4058a = d8;
                        map.put(aVar, d8);
                    } else {
                        throw new AssertionError("Delegate is already set");
                    }
                }
            }
            if (z3) {
                threadLocal.remove();
            }
            if (d8 != null) {
                if (z3) {
                    concurrentHashMap.putAll(map);
                }
                return d8;
            }
            throw new IllegalArgumentException("GSON (2.10.1) cannot handle " + aVar);
        } catch (Throwable th) {
            if (z3) {
                threadLocal.remove();
            }
            throw th;
        }
    }

    public final D d(E e5, Z3.a aVar) {
        List<E> list = this.f4065e;
        if (!list.contains(e5)) {
            e5 = this.f4064d;
        }
        boolean z3 = false;
        for (E e6 : list) {
            if (!z3) {
                if (e6 == e5) {
                    z3 = true;
                }
            } else {
                D create = e6.create(this, aVar);
                if (create != null) {
                    return create;
                }
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public final C0675d e(Writer writer) {
        C0675d c0675d = new C0675d(writer);
        c0675d.f5498Y = this.f4066f;
        c0675d.f5497X = false;
        c0675d.f5500a0 = false;
        return c0675d;
    }

    public final String f(Serializable serializable) {
        if (serializable == null) {
            StringWriter stringWriter = new StringWriter();
            try {
                g(e(stringWriter));
                return stringWriter.toString();
            } catch (IOException e5) {
                throw new RuntimeException(e5);
            }
        }
        Class cls = serializable.getClass();
        StringWriter stringWriter2 = new StringWriter();
        try {
            h(serializable, cls, e(stringWriter2));
            return stringWriter2.toString();
        } catch (IOException e6) {
            throw new RuntimeException(e6);
        }
    }

    public final void g(C0675d c0675d) {
        p pVar = p.f4068H;
        boolean z3 = c0675d.f5497X;
        c0675d.f5497X = true;
        boolean z4 = c0675d.f5498Y;
        c0675d.f5498Y = this.f4066f;
        boolean z6 = c0675d.f5500a0;
        c0675d.f5500a0 = false;
        try {
            try {
                V3.y yVar = V3.D.f4569a;
                i.e(c0675d, pVar);
                c0675d.f5497X = z3;
                c0675d.f5498Y = z4;
                c0675d.f5500a0 = z6;
            } catch (IOException e5) {
                throw new RuntimeException(e5);
            } catch (AssertionError e6) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e6.getMessage(), e6);
            }
        } catch (Throwable th) {
            c0675d.f5497X = z3;
            c0675d.f5498Y = z4;
            c0675d.f5500a0 = z6;
            throw th;
        }
    }

    public final void h(Object obj, Class cls, C0675d c0675d) {
        D c6 = c(new Z3.a(cls));
        boolean z3 = c0675d.f5497X;
        c0675d.f5497X = true;
        boolean z4 = c0675d.f5498Y;
        c0675d.f5498Y = this.f4066f;
        boolean z6 = c0675d.f5500a0;
        c0675d.f5500a0 = false;
        try {
            try {
                try {
                    c6.b(c0675d, obj);
                } catch (IOException e5) {
                    throw new RuntimeException(e5);
                }
            } catch (AssertionError e6) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e6.getMessage(), e6);
            }
        } finally {
            c0675d.f5497X = z3;
            c0675d.f5498Y = z4;
            c0675d.f5500a0 = z6;
        }
    }

    public final String toString() {
        return "{serializeNulls:false,factories:" + this.f4065e + ",instanceCreators:" + this.f4063c + "}";
    }
}
