package com.google.gson;

import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.ArrayTypeAdapter;
import com.google.gson.internal.bind.CollectionTypeAdapterFactory;
import com.google.gson.internal.bind.DateTypeAdapter;
import com.google.gson.internal.bind.JsonAdapterAnnotationTypeAdapterFactory;
import com.google.gson.internal.bind.MapTypeAdapterFactory;
import com.google.gson.internal.bind.NumberTypeAdapter;
import com.google.gson.internal.bind.ObjectTypeAdapter;
import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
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
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final ThreadLocal f11099a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f11100b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final b5.m f11101c;

    /* renamed from: d, reason: collision with root package name */
    public final JsonAdapterAnnotationTypeAdapterFactory f11102d;

    /* renamed from: e, reason: collision with root package name */
    public final List f11103e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f11104f;

    public a(Excluder excluder, HashMap hashMap, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        b5.m mVar = new b5.m(9, hashMap, arrayList4);
        this.f11101c = mVar;
        this.f11104f = true;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(com.google.gson.internal.bind.h.f11199A);
        arrayList5.add(ObjectTypeAdapter.f11137b);
        arrayList5.add(excluder);
        arrayList5.addAll(arrayList3);
        arrayList5.add(com.google.gson.internal.bind.h.f11214p);
        arrayList5.add(com.google.gson.internal.bind.h.f11207g);
        arrayList5.add(com.google.gson.internal.bind.h.f11204d);
        arrayList5.add(com.google.gson.internal.bind.h.f11205e);
        arrayList5.add(com.google.gson.internal.bind.h.f11206f);
        final l lVar = com.google.gson.internal.bind.h.f11211k;
        arrayList5.add(com.google.gson.internal.bind.h.c(Long.TYPE, Long.class, lVar));
        arrayList5.add(com.google.gson.internal.bind.h.c(Double.TYPE, Double.class, new Gson$1()));
        arrayList5.add(com.google.gson.internal.bind.h.c(Float.TYPE, Float.class, new Gson$2()));
        arrayList5.add(NumberTypeAdapter.f11135a);
        arrayList5.add(com.google.gson.internal.bind.h.f11208h);
        arrayList5.add(com.google.gson.internal.bind.h.f11209i);
        arrayList5.add(com.google.gson.internal.bind.h.b(AtomicLong.class, new TypeAdapter$1(new l() { // from class: com.google.gson.Gson$4
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                return new AtomicLong(((Number) l.this.b(bVar)).longValue());
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                l.this.c(cVar, Long.valueOf(((AtomicLong) obj).get()));
            }
        })));
        arrayList5.add(com.google.gson.internal.bind.h.b(AtomicLongArray.class, new TypeAdapter$1(new l() { // from class: com.google.gson.Gson$5
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                ArrayList arrayList6 = new ArrayList();
                bVar.a();
                while (bVar.k()) {
                    arrayList6.add(Long.valueOf(((Number) l.this.b(bVar)).longValue()));
                }
                bVar.e();
                int size = arrayList6.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i9 = 0; i9 < size; i9++) {
                    atomicLongArray.set(i9, ((Long) arrayList6.get(i9)).longValue());
                }
                return atomicLongArray;
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                cVar.b();
                int length = atomicLongArray.length();
                for (int i9 = 0; i9 < length; i9++) {
                    l.this.c(cVar, Long.valueOf(atomicLongArray.get(i9)));
                }
                cVar.e();
            }
        })));
        arrayList5.add(com.google.gson.internal.bind.h.f11210j);
        arrayList5.add(com.google.gson.internal.bind.h.l);
        arrayList5.add(com.google.gson.internal.bind.h.f11215q);
        arrayList5.add(com.google.gson.internal.bind.h.f11216r);
        arrayList5.add(com.google.gson.internal.bind.h.b(BigDecimal.class, com.google.gson.internal.bind.h.m));
        arrayList5.add(com.google.gson.internal.bind.h.b(BigInteger.class, com.google.gson.internal.bind.h.f11212n));
        arrayList5.add(com.google.gson.internal.bind.h.b(com.google.gson.internal.f.class, com.google.gson.internal.bind.h.f11213o));
        arrayList5.add(com.google.gson.internal.bind.h.f11217s);
        arrayList5.add(com.google.gson.internal.bind.h.f11218t);
        arrayList5.add(com.google.gson.internal.bind.h.f11220v);
        arrayList5.add(com.google.gson.internal.bind.h.f11221w);
        arrayList5.add(com.google.gson.internal.bind.h.f11223y);
        arrayList5.add(com.google.gson.internal.bind.h.f11219u);
        arrayList5.add(com.google.gson.internal.bind.h.f11202b);
        arrayList5.add(DateTypeAdapter.f11127b);
        arrayList5.add(com.google.gson.internal.bind.h.f11222x);
        if (com.google.gson.internal.sql.a.f11267a) {
            arrayList5.add(com.google.gson.internal.sql.a.f11269c);
            arrayList5.add(com.google.gson.internal.sql.a.f11268b);
            arrayList5.add(com.google.gson.internal.sql.a.f11270d);
        }
        arrayList5.add(ArrayTypeAdapter.f11121c);
        arrayList5.add(com.google.gson.internal.bind.h.f11201a);
        arrayList5.add(new CollectionTypeAdapterFactory(mVar));
        arrayList5.add(new MapTypeAdapterFactory(mVar));
        JsonAdapterAnnotationTypeAdapterFactory jsonAdapterAnnotationTypeAdapterFactory = new JsonAdapterAnnotationTypeAdapterFactory(mVar);
        this.f11102d = jsonAdapterAnnotationTypeAdapterFactory;
        arrayList5.add(jsonAdapterAnnotationTypeAdapterFactory);
        arrayList5.add(com.google.gson.internal.bind.h.f11200B);
        arrayList5.add(new ReflectiveTypeAdapterFactory(mVar, excluder, jsonAdapterAnnotationTypeAdapterFactory, arrayList4));
        this.f11103e = Collections.unmodifiableList(arrayList5);
    }

    public static void a(double d4) {
        if (Double.isNaN(d4) || Double.isInfinite(d4)) {
            throw new IllegalArgumentException(d4 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, Type type) {
        T5.a<?> c3 = T5.a.c(type);
        Object obj = null;
        if (str == null) {
            return null;
        }
        U5.b bVar = new U5.b(new StringReader(str));
        boolean z8 = true;
        bVar.f6814b = true;
        try {
            try {
                try {
                    try {
                        bVar.x();
                    } catch (EOFException e9) {
                        e = e9;
                    }
                    try {
                        obj = c(c3).b(bVar);
                    } catch (EOFException e10) {
                        e = e10;
                        z8 = false;
                        if (!z8) {
                            throw new k(e);
                        }
                        if (obj != null) {
                        }
                        return obj;
                    }
                    if (obj != null) {
                        try {
                            if (bVar.x() != 10) {
                                throw new k("JSON document was not fully consumed.");
                            }
                        } catch (U5.d e11) {
                            throw new k(e11);
                        } catch (IOException e12) {
                            throw new f(e12);
                        }
                    }
                    return obj;
                } catch (IllegalStateException e13) {
                    throw new k(e13);
                }
            } catch (IOException e14) {
                throw new k(e14);
            } catch (AssertionError e15) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e15.getMessage(), e15);
            }
        } finally {
            bVar.f6814b = false;
        }
    }

    public final l c(T5.a aVar) {
        boolean z8;
        Objects.requireNonNull(aVar, "type must not be null");
        ConcurrentHashMap concurrentHashMap = this.f11100b;
        l lVar = (l) concurrentHashMap.get(aVar);
        if (lVar != null) {
            return lVar;
        }
        ThreadLocal threadLocal = this.f11099a;
        Map map = (Map) threadLocal.get();
        if (map == null) {
            map = new HashMap();
            threadLocal.set(map);
            z8 = true;
        } else {
            l lVar2 = (l) map.get(aVar);
            if (lVar2 != null) {
                return lVar2;
            }
            z8 = false;
        }
        try {
            Gson$FutureTypeAdapter gson$FutureTypeAdapter = new Gson$FutureTypeAdapter();
            map.put(aVar, gson$FutureTypeAdapter);
            Iterator it = this.f11103e.iterator();
            l lVar3 = null;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                lVar3 = ((m) it.next()).create(this, aVar);
                if (lVar3 != null) {
                    if (gson$FutureTypeAdapter.f11097a != null) {
                        throw new AssertionError("Delegate is already set");
                    }
                    gson$FutureTypeAdapter.f11097a = lVar3;
                    map.put(aVar, lVar3);
                }
            }
            if (z8) {
                threadLocal.remove();
            }
            if (lVar3 != null) {
                if (z8) {
                    concurrentHashMap.putAll(map);
                }
                return lVar3;
            }
            throw new IllegalArgumentException("GSON (2.10.1) cannot handle " + aVar);
        } catch (Throwable th) {
            if (z8) {
                threadLocal.remove();
            }
            throw th;
        }
    }

    public final l d(m mVar, T5.a aVar) {
        List<m> list = this.f11103e;
        if (!list.contains(mVar)) {
            mVar = this.f11102d;
        }
        boolean z8 = false;
        for (m mVar2 : list) {
            if (z8) {
                l create = mVar2.create(this, aVar);
                if (create != null) {
                    return create;
                }
            } else if (mVar2 == mVar) {
                z8 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public final U5.c e(Writer writer) {
        U5.c cVar = new U5.c(writer);
        cVar.f6834f = this.f11104f;
        cVar.f6833e = false;
        cVar.f6836u = false;
        return cVar;
    }

    public final String f(Serializable serializable) {
        if (serializable == null) {
            StringWriter stringWriter = new StringWriter();
            try {
                g(e(stringWriter));
                return stringWriter.toString();
            } catch (IOException e9) {
                throw new f(e9);
            }
        }
        Class cls = serializable.getClass();
        StringWriter stringWriter2 = new StringWriter();
        try {
            h(serializable, cls, e(stringWriter2));
            return stringWriter2.toString();
        } catch (IOException e10) {
            throw new f(e10);
        }
    }

    public final void g(U5.c cVar) {
        g gVar = g.f11106a;
        boolean z8 = cVar.f6833e;
        cVar.f6833e = true;
        boolean z9 = cVar.f6834f;
        cVar.f6834f = this.f11104f;
        boolean z10 = cVar.f6836u;
        cVar.f6836u = false;
        try {
            try {
                com.google.gson.internal.bind.h.f11224z.c(cVar, gVar);
                cVar.f6833e = z8;
                cVar.f6834f = z9;
                cVar.f6836u = z10;
            } catch (IOException e9) {
                throw new f(e9);
            } catch (AssertionError e10) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e10.getMessage(), e10);
            }
        } catch (Throwable th) {
            cVar.f6833e = z8;
            cVar.f6834f = z9;
            cVar.f6836u = z10;
            throw th;
        }
    }

    public final void h(Serializable serializable, Class cls, U5.c cVar) {
        l c3 = c(T5.a.c(cls));
        boolean z8 = cVar.f6833e;
        cVar.f6833e = true;
        boolean z9 = cVar.f6834f;
        cVar.f6834f = this.f11104f;
        boolean z10 = cVar.f6836u;
        cVar.f6836u = false;
        try {
            try {
                try {
                    c3.c(cVar, serializable);
                } catch (IOException e9) {
                    throw new f(e9);
                }
            } catch (AssertionError e10) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e10.getMessage(), e10);
            }
        } finally {
            cVar.f6833e = z8;
            cVar.f6834f = z9;
            cVar.f6836u = z10;
        }
    }

    public final String toString() {
        return "{serializeNulls:false,factories:" + this.f11103e + ",instanceCreators:" + this.f11101c + "}";
    }
}
