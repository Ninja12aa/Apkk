package j4;

import com.google.gson.FieldNamingStrategy;
import com.google.gson.ToNumberStrategy;
import com.google.gson.TypeAdapterFactory;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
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

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: x, reason: collision with root package name */
    private static final p4.a f13002x = p4.a.a(Object.class);

    /* renamed from: a, reason: collision with root package name */
    private final ThreadLocal f13003a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f13004b;

    /* renamed from: c, reason: collision with root package name */
    private final k4.c f13005c;

    /* renamed from: d, reason: collision with root package name */
    private final l4.e f13006d;

    /* renamed from: e, reason: collision with root package name */
    final List f13007e;

    /* renamed from: f, reason: collision with root package name */
    final k4.d f13008f;

    /* renamed from: g, reason: collision with root package name */
    final FieldNamingStrategy f13009g;

    /* renamed from: h, reason: collision with root package name */
    final Map f13010h;

    /* renamed from: i, reason: collision with root package name */
    final boolean f13011i;

    /* renamed from: j, reason: collision with root package name */
    final boolean f13012j;

    /* renamed from: k, reason: collision with root package name */
    final boolean f13013k;

    /* renamed from: l, reason: collision with root package name */
    final boolean f13014l;

    /* renamed from: m, reason: collision with root package name */
    final boolean f13015m;

    /* renamed from: n, reason: collision with root package name */
    final boolean f13016n;

    /* renamed from: o, reason: collision with root package name */
    final boolean f13017o;

    /* renamed from: p, reason: collision with root package name */
    final String f13018p;

    /* renamed from: q, reason: collision with root package name */
    final int f13019q;

    /* renamed from: r, reason: collision with root package name */
    final int f13020r;

    /* renamed from: s, reason: collision with root package name */
    final m f13021s;

    /* renamed from: t, reason: collision with root package name */
    final List f13022t;

    /* renamed from: u, reason: collision with root package name */
    final List f13023u;

    /* renamed from: v, reason: collision with root package name */
    final ToNumberStrategy f13024v;

    /* renamed from: w, reason: collision with root package name */
    final ToNumberStrategy f13025w;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends o {
        a() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Double b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            return Double.valueOf(aVar.m0());
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, Number number) {
            if (number == null) {
                cVar.f0();
            } else {
                c.d(number.doubleValue());
                cVar.D0(number);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b extends o {
        b() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Float b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            return Float.valueOf((float) aVar.m0());
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, Number number) {
            if (number == null) {
                cVar.f0();
            } else {
                c.d(number.floatValue());
                cVar.D0(number);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: j4.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0141c extends o {
        C0141c() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            return Long.valueOf(aVar.u0());
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, Number number) {
            if (number == null) {
                cVar.f0();
            } else {
                cVar.E0(number.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d extends o {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ o f13028a;

        d(o oVar) {
            this.f13028a = oVar;
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLong b(q4.a aVar) {
            return new AtomicLong(((Number) this.f13028a.b(aVar)).longValue());
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, AtomicLong atomicLong) {
            this.f13028a.d(cVar, Long.valueOf(atomicLong.get()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class e extends o {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ o f13029a;

        e(o oVar) {
            this.f13029a = oVar;
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLongArray b(q4.a aVar) {
            ArrayList arrayList = new ArrayList();
            aVar.b();
            while (aVar.T()) {
                arrayList.add(Long.valueOf(((Number) this.f13029a.b(aVar)).longValue()));
            }
            aVar.B();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i6 = 0; i6 < size; i6++) {
                atomicLongArray.set(i6, ((Long) arrayList.get(i6)).longValue());
            }
            return atomicLongArray;
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, AtomicLongArray atomicLongArray) {
            cVar.j();
            int length = atomicLongArray.length();
            for (int i6 = 0; i6 < length; i6++) {
                this.f13029a.d(cVar, Long.valueOf(atomicLongArray.get(i6)));
            }
            cVar.B();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class f extends o {

        /* renamed from: a, reason: collision with root package name */
        private o f13030a;

        f() {
        }

        @Override // j4.o
        public Object b(q4.a aVar) {
            o oVar = this.f13030a;
            if (oVar != null) {
                return oVar.b(aVar);
            }
            throw new IllegalStateException();
        }

        @Override // j4.o
        public void d(q4.c cVar, Object obj) {
            o oVar = this.f13030a;
            if (oVar != null) {
                oVar.d(cVar, obj);
                return;
            }
            throw new IllegalStateException();
        }

        public void e(o oVar) {
            if (this.f13030a == null) {
                this.f13030a = oVar;
                return;
            }
            throw new AssertionError();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c() {
        this(r1, r2, r3, false, false, false, true, false, false, false, r11, null, 2, 2, r15, r15, r15, n.f13056b, n.f13057e);
        k4.d dVar = k4.d.f13253j;
        j4.b bVar = j4.b.f12995b;
        Map map = Collections.EMPTY_MAP;
        m mVar = m.f13053b;
        List list = Collections.EMPTY_LIST;
    }

    private static void a(Object obj, q4.a aVar) {
        if (obj != null) {
            try {
                if (aVar.B0() != q4.b.END_DOCUMENT) {
                    throw new g("JSON document was not fully consumed.");
                }
            } catch (q4.d e6) {
                throw new l(e6);
            } catch (IOException e7) {
                throw new g(e7);
            }
        }
    }

    private static o b(o oVar) {
        return new d(oVar).a();
    }

    private static o c(o oVar) {
        return new e(oVar).a();
    }

    static void d(double d6) {
        if (!Double.isNaN(d6) && !Double.isInfinite(d6)) {
            return;
        }
        throw new IllegalArgumentException(d6 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
    }

    private o e(boolean z6) {
        if (z6) {
            return l4.m.f13622v;
        }
        return new a();
    }

    private o f(boolean z6) {
        if (z6) {
            return l4.m.f13621u;
        }
        return new b();
    }

    private static o n(m mVar) {
        if (mVar == m.f13053b) {
            return l4.m.f13620t;
        }
        return new C0141c();
    }

    public Object g(Reader reader, Type type) {
        q4.a o6 = o(reader);
        Object j6 = j(o6, type);
        a(j6, o6);
        return j6;
    }

    public Object h(String str, Class cls) {
        return k4.j.b(cls).cast(i(str, cls));
    }

    public Object i(String str, Type type) {
        if (str == null) {
            return null;
        }
        return g(new StringReader(str), type);
    }

    public Object j(q4.a aVar, Type type) {
        boolean W = aVar.W();
        boolean z6 = true;
        aVar.G0(true);
        try {
            try {
                try {
                    aVar.B0();
                    z6 = false;
                    return l(p4.a.b(type)).b(aVar);
                } catch (EOFException e6) {
                    if (z6) {
                        aVar.G0(W);
                        return null;
                    }
                    throw new l(e6);
                } catch (IllegalStateException e7) {
                    throw new l(e7);
                }
            } catch (IOException e8) {
                throw new l(e8);
            } catch (AssertionError e9) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.9): " + e9.getMessage());
                assertionError.initCause(e9);
                throw assertionError;
            }
        } finally {
            aVar.G0(W);
        }
    }

    public o k(Class cls) {
        return l(p4.a.a(cls));
    }

    public o l(p4.a aVar) {
        p4.a aVar2;
        boolean z6;
        Map map = this.f13004b;
        if (aVar == null) {
            aVar2 = f13002x;
        } else {
            aVar2 = aVar;
        }
        o oVar = (o) map.get(aVar2);
        if (oVar != null) {
            return oVar;
        }
        Map map2 = (Map) this.f13003a.get();
        if (map2 == null) {
            map2 = new HashMap();
            this.f13003a.set(map2);
            z6 = true;
        } else {
            z6 = false;
        }
        f fVar = (f) map2.get(aVar);
        if (fVar != null) {
            return fVar;
        }
        try {
            f fVar2 = new f();
            map2.put(aVar, fVar2);
            Iterator it = this.f13007e.iterator();
            while (it.hasNext()) {
                o a7 = ((TypeAdapterFactory) it.next()).a(this, aVar);
                if (a7 != null) {
                    fVar2.e(a7);
                    this.f13004b.put(aVar, a7);
                    return a7;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.9) cannot handle " + aVar);
        } finally {
            map2.remove(aVar);
            if (z6) {
                this.f13003a.remove();
            }
        }
    }

    public o m(TypeAdapterFactory typeAdapterFactory, p4.a aVar) {
        if (!this.f13007e.contains(typeAdapterFactory)) {
            typeAdapterFactory = this.f13006d;
        }
        boolean z6 = false;
        for (TypeAdapterFactory typeAdapterFactory2 : this.f13007e) {
            if (!z6) {
                if (typeAdapterFactory2 == typeAdapterFactory) {
                    z6 = true;
                }
            } else {
                o a7 = typeAdapterFactory2.a(this, aVar);
                if (a7 != null) {
                    return a7;
                }
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public q4.a o(Reader reader) {
        q4.a aVar = new q4.a(reader);
        aVar.G0(this.f13016n);
        return aVar;
    }

    public q4.c p(Writer writer) {
        if (this.f13013k) {
            writer.write(")]}'\n");
        }
        q4.c cVar = new q4.c(writer);
        if (this.f13015m) {
            cVar.x0("  ");
        }
        cVar.z0(this.f13011i);
        return cVar;
    }

    public String q(j4.f fVar) {
        StringWriter stringWriter = new StringWriter();
        t(fVar, stringWriter);
        return stringWriter.toString();
    }

    public String r(Object obj) {
        if (obj == null) {
            return q(h.f13050b);
        }
        return s(obj, obj.getClass());
    }

    public String s(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        v(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public void t(j4.f fVar, Appendable appendable) {
        try {
            u(fVar, p(k4.k.c(appendable)));
        } catch (IOException e6) {
            throw new g(e6);
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.f13011i + ",factories:" + this.f13007e + ",instanceCreators:" + this.f13005c + "}";
    }

    public void u(j4.f fVar, q4.c cVar) {
        boolean W = cVar.W();
        cVar.y0(true);
        boolean T = cVar.T();
        cVar.w0(this.f13014l);
        boolean S = cVar.S();
        cVar.z0(this.f13011i);
        try {
            try {
                k4.k.b(fVar, cVar);
            } catch (IOException e6) {
                throw new g(e6);
            } catch (AssertionError e7) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.9): " + e7.getMessage());
                assertionError.initCause(e7);
                throw assertionError;
            }
        } finally {
            cVar.y0(W);
            cVar.w0(T);
            cVar.z0(S);
        }
    }

    public void v(Object obj, Type type, Appendable appendable) {
        try {
            w(obj, type, p(k4.k.c(appendable)));
        } catch (IOException e6) {
            throw new g(e6);
        }
    }

    public void w(Object obj, Type type, q4.c cVar) {
        o l6 = l(p4.a.b(type));
        boolean W = cVar.W();
        cVar.y0(true);
        boolean T = cVar.T();
        cVar.w0(this.f13014l);
        boolean S = cVar.S();
        cVar.z0(this.f13011i);
        try {
            try {
                l6.d(cVar, obj);
            } catch (IOException e6) {
                throw new g(e6);
            } catch (AssertionError e7) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.9): " + e7.getMessage());
                assertionError.initCause(e7);
                throw assertionError;
            }
        } finally {
            cVar.y0(W);
            cVar.w0(T);
            cVar.z0(S);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(k4.d dVar, FieldNamingStrategy fieldNamingStrategy, Map map, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, m mVar, String str, int i6, int i7, List list, List list2, List list3, ToNumberStrategy toNumberStrategy, ToNumberStrategy toNumberStrategy2) {
        this.f13003a = new ThreadLocal();
        this.f13004b = new ConcurrentHashMap();
        this.f13008f = dVar;
        this.f13009g = fieldNamingStrategy;
        this.f13010h = map;
        k4.c cVar = new k4.c(map);
        this.f13005c = cVar;
        this.f13011i = z6;
        this.f13012j = z7;
        this.f13013k = z8;
        this.f13014l = z9;
        this.f13015m = z10;
        this.f13016n = z11;
        this.f13017o = z12;
        this.f13021s = mVar;
        this.f13018p = str;
        this.f13019q = i6;
        this.f13020r = i7;
        this.f13022t = list;
        this.f13023u = list2;
        this.f13024v = toNumberStrategy;
        this.f13025w = toNumberStrategy2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(l4.m.V);
        arrayList.add(l4.i.e(toNumberStrategy));
        arrayList.add(dVar);
        arrayList.addAll(list3);
        arrayList.add(l4.m.B);
        arrayList.add(l4.m.f13613m);
        arrayList.add(l4.m.f13607g);
        arrayList.add(l4.m.f13609i);
        arrayList.add(l4.m.f13611k);
        o n6 = n(mVar);
        arrayList.add(l4.m.b(Long.TYPE, Long.class, n6));
        arrayList.add(l4.m.b(Double.TYPE, Double.class, e(z12)));
        arrayList.add(l4.m.b(Float.TYPE, Float.class, f(z12)));
        arrayList.add(l4.h.e(toNumberStrategy2));
        arrayList.add(l4.m.f13615o);
        arrayList.add(l4.m.f13617q);
        arrayList.add(l4.m.a(AtomicLong.class, b(n6)));
        arrayList.add(l4.m.a(AtomicLongArray.class, c(n6)));
        arrayList.add(l4.m.f13619s);
        arrayList.add(l4.m.f13624x);
        arrayList.add(l4.m.D);
        arrayList.add(l4.m.F);
        arrayList.add(l4.m.a(BigDecimal.class, l4.m.f13626z));
        arrayList.add(l4.m.a(BigInteger.class, l4.m.A));
        arrayList.add(l4.m.H);
        arrayList.add(l4.m.J);
        arrayList.add(l4.m.N);
        arrayList.add(l4.m.P);
        arrayList.add(l4.m.T);
        arrayList.add(l4.m.L);
        arrayList.add(l4.m.f13604d);
        arrayList.add(l4.c.f13546b);
        arrayList.add(l4.m.R);
        if (o4.d.f14034a) {
            arrayList.add(o4.d.f14038e);
            arrayList.add(o4.d.f14037d);
            arrayList.add(o4.d.f14039f);
        }
        arrayList.add(l4.a.f13540c);
        arrayList.add(l4.m.f13602b);
        arrayList.add(new l4.b(cVar));
        arrayList.add(new l4.g(cVar, z7));
        l4.e eVar = new l4.e(cVar);
        this.f13006d = eVar;
        arrayList.add(eVar);
        arrayList.add(l4.m.W);
        arrayList.add(new l4.j(cVar, fieldNamingStrategy, dVar, eVar));
        this.f13007e = DesugarCollections.unmodifiableList(arrayList);
    }
}
