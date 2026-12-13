package com.google.gson.internal.bind;

import B.j;
import com.google.gson.internal.i;
import com.google.gson.k;
import com.google.gson.l;
import com.google.gson.m;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: A, reason: collision with root package name */
    public static final m f11199A;

    /* renamed from: B, reason: collision with root package name */
    public static final m f11200B;

    /* renamed from: a, reason: collision with root package name */
    public static final m f11201a = new TypeAdapters$31(Class.class, new l() { // from class: com.google.gson.internal.bind.TypeAdapters$1
        @Override // com.google.gson.l
        public final Object b(U5.b bVar) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // com.google.gson.l
        public final void c(U5.c cVar, Object obj) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + ((Class) obj).getName() + ". Forgot to register a type adapter?");
        }
    }.a());

    /* renamed from: b, reason: collision with root package name */
    public static final m f11202b = new TypeAdapters$31(BitSet.class, new l() { // from class: com.google.gson.internal.bind.TypeAdapters$2
        @Override // com.google.gson.l
        public final Object b(U5.b bVar) {
            boolean z8;
            BitSet bitSet = new BitSet();
            bVar.a();
            int x8 = bVar.x();
            int i9 = 0;
            while (x8 != 2) {
                int d4 = j.d(x8);
                if (d4 == 5 || d4 == 6) {
                    int p9 = bVar.p();
                    if (p9 == 0) {
                        z8 = false;
                    } else {
                        if (p9 != 1) {
                            StringBuilder k2 = U4.e.k("Invalid bitset value ", p9, ", expected 0 or 1; at path ");
                            k2.append(bVar.j());
                            throw new k(k2.toString());
                        }
                        z8 = true;
                    }
                } else {
                    if (d4 != 7) {
                        throw new k("Invalid bitset value type: " + U4.e.r(x8) + "; at path " + bVar.h());
                    }
                    z8 = bVar.n();
                }
                if (z8) {
                    bitSet.set(i9);
                }
                i9++;
                x8 = bVar.x();
            }
            bVar.e();
            return bitSet;
        }

        @Override // com.google.gson.l
        public final void c(U5.c cVar, Object obj) {
            BitSet bitSet = (BitSet) obj;
            cVar.b();
            int length = bitSet.length();
            for (int i9 = 0; i9 < length; i9++) {
                cVar.m(bitSet.get(i9) ? 1L : 0L);
            }
            cVar.e();
        }
    }.a());

    /* renamed from: c, reason: collision with root package name */
    public static final l f11203c;

    /* renamed from: d, reason: collision with root package name */
    public static final m f11204d;

    /* renamed from: e, reason: collision with root package name */
    public static final m f11205e;

    /* renamed from: f, reason: collision with root package name */
    public static final m f11206f;

    /* renamed from: g, reason: collision with root package name */
    public static final m f11207g;

    /* renamed from: h, reason: collision with root package name */
    public static final m f11208h;

    /* renamed from: i, reason: collision with root package name */
    public static final m f11209i;

    /* renamed from: j, reason: collision with root package name */
    public static final m f11210j;

    /* renamed from: k, reason: collision with root package name */
    public static final l f11211k;
    public static final m l;
    public static final l m;

    /* renamed from: n, reason: collision with root package name */
    public static final l f11212n;

    /* renamed from: o, reason: collision with root package name */
    public static final l f11213o;

    /* renamed from: p, reason: collision with root package name */
    public static final m f11214p;

    /* renamed from: q, reason: collision with root package name */
    public static final m f11215q;

    /* renamed from: r, reason: collision with root package name */
    public static final m f11216r;

    /* renamed from: s, reason: collision with root package name */
    public static final m f11217s;

    /* renamed from: t, reason: collision with root package name */
    public static final m f11218t;

    /* renamed from: u, reason: collision with root package name */
    public static final m f11219u;

    /* renamed from: v, reason: collision with root package name */
    public static final m f11220v;

    /* renamed from: w, reason: collision with root package name */
    public static final m f11221w;

    /* renamed from: x, reason: collision with root package name */
    public static final m f11222x;

    /* renamed from: y, reason: collision with root package name */
    public static final m f11223y;

    /* renamed from: z, reason: collision with root package name */
    public static final l f11224z;

    static {
        l lVar = new l() { // from class: com.google.gson.internal.bind.TypeAdapters$3
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                int x8 = bVar.x();
                if (x8 != 9) {
                    return x8 == 6 ? Boolean.valueOf(Boolean.parseBoolean(bVar.v())) : Boolean.valueOf(bVar.n());
                }
                bVar.t();
                return null;
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                cVar.n((Boolean) obj);
            }
        };
        f11203c = new l() { // from class: com.google.gson.internal.bind.TypeAdapters$4
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                if (bVar.x() != 9) {
                    return Boolean.valueOf(bVar.v());
                }
                bVar.t();
                return null;
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                Boolean bool = (Boolean) obj;
                cVar.p(bool == null ? "null" : bool.toString());
            }
        };
        f11204d = new TypeAdapters$32(Boolean.TYPE, Boolean.class, lVar);
        f11205e = new TypeAdapters$32(Byte.TYPE, Byte.class, new l() { // from class: com.google.gson.internal.bind.TypeAdapters$5
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                if (bVar.x() == 9) {
                    bVar.t();
                    return null;
                }
                try {
                    int p9 = bVar.p();
                    if (p9 <= 255 && p9 >= -128) {
                        return Byte.valueOf((byte) p9);
                    }
                    StringBuilder k2 = U4.e.k("Lossy conversion from ", p9, " to byte; at path ");
                    k2.append(bVar.j());
                    throw new k(k2.toString());
                } catch (NumberFormatException e9) {
                    throw new k(e9);
                }
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                if (((Number) obj) == null) {
                    cVar.i();
                } else {
                    cVar.m(r4.byteValue());
                }
            }
        });
        f11206f = new TypeAdapters$32(Short.TYPE, Short.class, new l() { // from class: com.google.gson.internal.bind.TypeAdapters$6
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                if (bVar.x() == 9) {
                    bVar.t();
                    return null;
                }
                try {
                    int p9 = bVar.p();
                    if (p9 <= 65535 && p9 >= -32768) {
                        return Short.valueOf((short) p9);
                    }
                    StringBuilder k2 = U4.e.k("Lossy conversion from ", p9, " to short; at path ");
                    k2.append(bVar.j());
                    throw new k(k2.toString());
                } catch (NumberFormatException e9) {
                    throw new k(e9);
                }
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                if (((Number) obj) == null) {
                    cVar.i();
                } else {
                    cVar.m(r4.shortValue());
                }
            }
        });
        f11207g = new TypeAdapters$32(Integer.TYPE, Integer.class, new l() { // from class: com.google.gson.internal.bind.TypeAdapters$7
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                if (bVar.x() == 9) {
                    bVar.t();
                    return null;
                }
                try {
                    return Integer.valueOf(bVar.p());
                } catch (NumberFormatException e9) {
                    throw new k(e9);
                }
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                if (((Number) obj) == null) {
                    cVar.i();
                } else {
                    cVar.m(r4.intValue());
                }
            }
        });
        f11208h = new TypeAdapters$31(AtomicInteger.class, new l() { // from class: com.google.gson.internal.bind.TypeAdapters$8
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                try {
                    return new AtomicInteger(bVar.p());
                } catch (NumberFormatException e9) {
                    throw new k(e9);
                }
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                cVar.m(((AtomicInteger) obj).get());
            }
        }.a());
        f11209i = new TypeAdapters$31(AtomicBoolean.class, new l() { // from class: com.google.gson.internal.bind.TypeAdapters$9
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                return new AtomicBoolean(bVar.n());
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                cVar.q(((AtomicBoolean) obj).get());
            }
        }.a());
        f11210j = new TypeAdapters$31(AtomicIntegerArray.class, new l() { // from class: com.google.gson.internal.bind.TypeAdapters$10
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                ArrayList arrayList = new ArrayList();
                bVar.a();
                while (bVar.k()) {
                    try {
                        arrayList.add(Integer.valueOf(bVar.p()));
                    } catch (NumberFormatException e9) {
                        throw new k(e9);
                    }
                }
                bVar.e();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i9 = 0; i9 < size; i9++) {
                    atomicIntegerArray.set(i9, ((Integer) arrayList.get(i9)).intValue());
                }
                return atomicIntegerArray;
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                cVar.b();
                int length = ((AtomicIntegerArray) obj).length();
                for (int i9 = 0; i9 < length; i9++) {
                    cVar.m(r6.get(i9));
                }
                cVar.e();
            }
        }.a());
        f11211k = new l() { // from class: com.google.gson.internal.bind.TypeAdapters$11
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                if (bVar.x() == 9) {
                    bVar.t();
                    return null;
                }
                try {
                    return Long.valueOf(bVar.q());
                } catch (NumberFormatException e9) {
                    throw new k(e9);
                }
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                Number number = (Number) obj;
                if (number == null) {
                    cVar.i();
                } else {
                    cVar.m(number.longValue());
                }
            }
        };
        new l() { // from class: com.google.gson.internal.bind.TypeAdapters$12
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                if (bVar.x() != 9) {
                    return Float.valueOf((float) bVar.o());
                }
                bVar.t();
                return null;
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                Number number = (Number) obj;
                if (number == null) {
                    cVar.i();
                    return;
                }
                if (!(number instanceof Float)) {
                    number = Float.valueOf(number.floatValue());
                }
                cVar.o(number);
            }
        };
        new l() { // from class: com.google.gson.internal.bind.TypeAdapters$13
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                if (bVar.x() != 9) {
                    return Double.valueOf(bVar.o());
                }
                bVar.t();
                return null;
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                Number number = (Number) obj;
                if (number == null) {
                    cVar.i();
                } else {
                    cVar.l(number.doubleValue());
                }
            }
        };
        l = new TypeAdapters$32(Character.TYPE, Character.class, new l() { // from class: com.google.gson.internal.bind.TypeAdapters$14
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                if (bVar.x() == 9) {
                    bVar.t();
                    return null;
                }
                String v9 = bVar.v();
                if (v9.length() == 1) {
                    return Character.valueOf(v9.charAt(0));
                }
                StringBuilder l8 = h.e.l("Expecting character, got: ", v9, "; at ");
                l8.append(bVar.j());
                throw new k(l8.toString());
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                Character ch = (Character) obj;
                cVar.p(ch == null ? null : String.valueOf(ch));
            }
        });
        l lVar2 = new l() { // from class: com.google.gson.internal.bind.TypeAdapters$15
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                int x8 = bVar.x();
                if (x8 != 9) {
                    return x8 == 8 ? Boolean.toString(bVar.n()) : bVar.v();
                }
                bVar.t();
                return null;
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                cVar.p((String) obj);
            }
        };
        m = new l() { // from class: com.google.gson.internal.bind.TypeAdapters$16
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                if (bVar.x() == 9) {
                    bVar.t();
                    return null;
                }
                String v9 = bVar.v();
                try {
                    return new BigDecimal(v9);
                } catch (NumberFormatException e9) {
                    StringBuilder l8 = h.e.l("Failed parsing '", v9, "' as BigDecimal; at path ");
                    l8.append(bVar.j());
                    throw new k(l8.toString(), e9);
                }
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                cVar.o((BigDecimal) obj);
            }
        };
        f11212n = new l() { // from class: com.google.gson.internal.bind.TypeAdapters$17
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                if (bVar.x() == 9) {
                    bVar.t();
                    return null;
                }
                String v9 = bVar.v();
                try {
                    return new BigInteger(v9);
                } catch (NumberFormatException e9) {
                    StringBuilder l8 = h.e.l("Failed parsing '", v9, "' as BigInteger; at path ");
                    l8.append(bVar.j());
                    throw new k(l8.toString(), e9);
                }
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                cVar.o((BigInteger) obj);
            }
        };
        f11213o = new l() { // from class: com.google.gson.internal.bind.TypeAdapters$18
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                if (bVar.x() != 9) {
                    return new com.google.gson.internal.f(bVar.v());
                }
                bVar.t();
                return null;
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                cVar.o((com.google.gson.internal.f) obj);
            }
        };
        f11214p = new TypeAdapters$31(String.class, lVar2);
        f11215q = new TypeAdapters$31(StringBuilder.class, new l() { // from class: com.google.gson.internal.bind.TypeAdapters$19
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                if (bVar.x() != 9) {
                    return new StringBuilder(bVar.v());
                }
                bVar.t();
                return null;
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                StringBuilder sb = (StringBuilder) obj;
                cVar.p(sb == null ? null : sb.toString());
            }
        });
        f11216r = new TypeAdapters$31(StringBuffer.class, new l() { // from class: com.google.gson.internal.bind.TypeAdapters$20
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                if (bVar.x() != 9) {
                    return new StringBuffer(bVar.v());
                }
                bVar.t();
                return null;
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                StringBuffer stringBuffer = (StringBuffer) obj;
                cVar.p(stringBuffer == null ? null : stringBuffer.toString());
            }
        });
        f11217s = new TypeAdapters$31(URL.class, new l() { // from class: com.google.gson.internal.bind.TypeAdapters$21
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                if (bVar.x() == 9) {
                    bVar.t();
                    return null;
                }
                String v9 = bVar.v();
                if ("null".equals(v9)) {
                    return null;
                }
                return new URL(v9);
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                URL url = (URL) obj;
                cVar.p(url == null ? null : url.toExternalForm());
            }
        });
        f11218t = new TypeAdapters$31(URI.class, new l() { // from class: com.google.gson.internal.bind.TypeAdapters$22
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                if (bVar.x() == 9) {
                    bVar.t();
                    return null;
                }
                try {
                    String v9 = bVar.v();
                    if ("null".equals(v9)) {
                        return null;
                    }
                    return new URI(v9);
                } catch (URISyntaxException e9) {
                    throw new com.google.gson.f(e9);
                }
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                URI uri = (URI) obj;
                cVar.p(uri == null ? null : uri.toASCIIString());
            }
        });
        final l lVar3 = new l() { // from class: com.google.gson.internal.bind.TypeAdapters$23
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                if (bVar.x() != 9) {
                    return InetAddress.getByName(bVar.v());
                }
                bVar.t();
                return null;
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                InetAddress inetAddress = (InetAddress) obj;
                cVar.p(inetAddress == null ? null : inetAddress.getHostAddress());
            }
        };
        final Class<InetAddress> cls = InetAddress.class;
        f11219u = new m() { // from class: com.google.gson.internal.bind.TypeAdapters$34
            @Override // com.google.gson.m
            public final l create(com.google.gson.a aVar, T5.a aVar2) {
                final Class<?> f9 = aVar2.f();
                if (cls.isAssignableFrom(f9)) {
                    return new l() { // from class: com.google.gson.internal.bind.TypeAdapters$34.1
                        @Override // com.google.gson.l
                        public final Object b(U5.b bVar) {
                            Object b9 = lVar3.b(bVar);
                            if (b9 != null) {
                                Class cls2 = f9;
                                if (!cls2.isInstance(b9)) {
                                    throw new k("Expected a " + cls2.getName() + " but was " + b9.getClass().getName() + "; at path " + bVar.j());
                                }
                            }
                            return b9;
                        }

                        @Override // com.google.gson.l
                        public final void c(U5.c cVar, Object obj) {
                            lVar3.c(cVar, obj);
                        }
                    };
                }
                return null;
            }

            public final String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + lVar3 + "]";
            }
        };
        f11220v = new TypeAdapters$31(UUID.class, new l() { // from class: com.google.gson.internal.bind.TypeAdapters$24
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                if (bVar.x() == 9) {
                    bVar.t();
                    return null;
                }
                String v9 = bVar.v();
                try {
                    return UUID.fromString(v9);
                } catch (IllegalArgumentException e9) {
                    StringBuilder l8 = h.e.l("Failed parsing '", v9, "' as UUID; at path ");
                    l8.append(bVar.j());
                    throw new k(l8.toString(), e9);
                }
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                UUID uuid = (UUID) obj;
                cVar.p(uuid == null ? null : uuid.toString());
            }
        });
        f11221w = new TypeAdapters$31(Currency.class, new l() { // from class: com.google.gson.internal.bind.TypeAdapters$25
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                String v9 = bVar.v();
                try {
                    return Currency.getInstance(v9);
                } catch (IllegalArgumentException e9) {
                    StringBuilder l8 = h.e.l("Failed parsing '", v9, "' as Currency; at path ");
                    l8.append(bVar.j());
                    throw new k(l8.toString(), e9);
                }
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                cVar.p(((Currency) obj).getCurrencyCode());
            }
        }.a());
        final l lVar4 = new l() { // from class: com.google.gson.internal.bind.TypeAdapters$26
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                if (bVar.x() == 9) {
                    bVar.t();
                    return null;
                }
                bVar.b();
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                while (bVar.x() != 4) {
                    String r9 = bVar.r();
                    int p9 = bVar.p();
                    if ("year".equals(r9)) {
                        i9 = p9;
                    } else if ("month".equals(r9)) {
                        i10 = p9;
                    } else if ("dayOfMonth".equals(r9)) {
                        i11 = p9;
                    } else if ("hourOfDay".equals(r9)) {
                        i12 = p9;
                    } else if ("minute".equals(r9)) {
                        i13 = p9;
                    } else if ("second".equals(r9)) {
                        i14 = p9;
                    }
                }
                bVar.f();
                return new GregorianCalendar(i9, i10, i11, i12, i13, i14);
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                if (((Calendar) obj) == null) {
                    cVar.i();
                    return;
                }
                cVar.c();
                cVar.g("year");
                cVar.m(r4.get(1));
                cVar.g("month");
                cVar.m(r4.get(2));
                cVar.g("dayOfMonth");
                cVar.m(r4.get(5));
                cVar.g("hourOfDay");
                cVar.m(r4.get(11));
                cVar.g("minute");
                cVar.m(r4.get(12));
                cVar.g("second");
                cVar.m(r4.get(13));
                cVar.f();
            }
        };
        f11222x = new m() { // from class: com.google.gson.internal.bind.TypeAdapters$33
            @Override // com.google.gson.m
            public final l create(com.google.gson.a aVar, T5.a aVar2) {
                Class f9 = aVar2.f();
                if (f9 == Calendar.class || f9 == GregorianCalendar.class) {
                    return l.this;
                }
                return null;
            }

            public final String toString() {
                return "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + l.this + "]";
            }
        };
        f11223y = new TypeAdapters$31(Locale.class, new l() { // from class: com.google.gson.internal.bind.TypeAdapters$27
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                if (bVar.x() == 9) {
                    bVar.t();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(bVar.v(), "_");
                String nextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String nextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String nextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                return (nextToken2 == null && nextToken3 == null) ? new Locale(nextToken) : nextToken3 == null ? new Locale(nextToken, nextToken2) : new Locale(nextToken, nextToken2, nextToken3);
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                Locale locale = (Locale) obj;
                cVar.p(locale == null ? null : locale.toString());
            }
        });
        final l lVar5 = new l() { // from class: com.google.gson.internal.bind.TypeAdapters$28
            public static com.google.gson.e d(U5.b bVar, int i9) {
                int d4 = j.d(i9);
                if (d4 == 5) {
                    return new com.google.gson.j(bVar.v());
                }
                if (d4 == 6) {
                    return new com.google.gson.j(new com.google.gson.internal.f(bVar.v()));
                }
                if (d4 == 7) {
                    return new com.google.gson.j(Boolean.valueOf(bVar.n()));
                }
                if (d4 != 8) {
                    throw new IllegalStateException("Unexpected token: ".concat(U4.e.r(i9)));
                }
                bVar.t();
                return com.google.gson.g.f11106a;
            }

            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                com.google.gson.e bVar2;
                com.google.gson.e bVar3;
                if (bVar instanceof c) {
                    c cVar = (c) bVar;
                    int x8 = cVar.x();
                    if (x8 != 5 && x8 != 2 && x8 != 4 && x8 != 10) {
                        com.google.gson.e eVar = (com.google.gson.e) cVar.J();
                        cVar.D();
                        return eVar;
                    }
                    throw new IllegalStateException("Unexpected " + U4.e.r(x8) + " when reading a JsonElement.");
                }
                int x9 = bVar.x();
                int d4 = j.d(x9);
                if (d4 == 0) {
                    bVar.a();
                    bVar2 = new com.google.gson.b();
                } else if (d4 != 2) {
                    bVar2 = null;
                } else {
                    bVar.b();
                    bVar2 = new com.google.gson.h();
                }
                if (bVar2 == null) {
                    return d(bVar, x9);
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                while (true) {
                    if (bVar.k()) {
                        String r9 = bVar2 instanceof com.google.gson.h ? bVar.r() : null;
                        int x10 = bVar.x();
                        int d7 = j.d(x10);
                        if (d7 == 0) {
                            bVar.a();
                            bVar3 = new com.google.gson.b();
                        } else if (d7 != 2) {
                            bVar3 = null;
                        } else {
                            bVar.b();
                            bVar3 = new com.google.gson.h();
                        }
                        boolean z8 = bVar3 != null;
                        if (bVar3 == null) {
                            bVar3 = d(bVar, x10);
                        }
                        if (bVar2 instanceof com.google.gson.b) {
                            ((com.google.gson.b) bVar2).f11105a.add(bVar3);
                        } else {
                            ((com.google.gson.h) bVar2).w(r9, bVar3);
                        }
                        if (z8) {
                            arrayDeque.addLast(bVar2);
                            bVar2 = bVar3;
                        }
                    } else {
                        if (bVar2 instanceof com.google.gson.b) {
                            bVar.e();
                        } else {
                            bVar.f();
                        }
                        if (arrayDeque.isEmpty()) {
                            return bVar2;
                        }
                        bVar2 = (com.google.gson.e) arrayDeque.removeLast();
                    }
                }
            }

            @Override // com.google.gson.l
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public final void c(U5.c cVar, com.google.gson.e eVar) {
                if (eVar == null || (eVar instanceof com.google.gson.g)) {
                    cVar.i();
                    return;
                }
                boolean z8 = eVar instanceof com.google.gson.j;
                if (z8) {
                    if (!z8) {
                        throw new IllegalStateException("Not a JSON Primitive: " + eVar);
                    }
                    com.google.gson.j jVar = (com.google.gson.j) eVar;
                    Serializable serializable = jVar.f11271a;
                    if (serializable instanceof Number) {
                        cVar.o(jVar.w());
                        return;
                    } else if (serializable instanceof Boolean) {
                        cVar.q(jVar.i());
                        return;
                    } else {
                        cVar.p(jVar.v());
                        return;
                    }
                }
                boolean z9 = eVar instanceof com.google.gson.b;
                if (z9) {
                    cVar.b();
                    if (!z9) {
                        throw new IllegalStateException("Not a JSON Array: " + eVar);
                    }
                    Iterator it = ((com.google.gson.b) eVar).f11105a.iterator();
                    while (it.hasNext()) {
                        c(cVar, (com.google.gson.e) it.next());
                    }
                    cVar.e();
                    return;
                }
                if (!(eVar instanceof com.google.gson.h)) {
                    throw new IllegalArgumentException("Couldn't write " + eVar.getClass());
                }
                cVar.c();
                Iterator it2 = ((com.google.gson.internal.h) eVar.k().f11107a.entrySet()).iterator();
                while (((com.google.gson.internal.g) it2).hasNext()) {
                    i b9 = ((com.google.gson.internal.g) it2).b();
                    cVar.g((String) b9.getKey());
                    c(cVar, (com.google.gson.e) b9.getValue());
                }
                cVar.f();
            }
        };
        f11224z = lVar5;
        final Class<com.google.gson.e> cls2 = com.google.gson.e.class;
        f11199A = new m() { // from class: com.google.gson.internal.bind.TypeAdapters$34
            @Override // com.google.gson.m
            public final l create(com.google.gson.a aVar, T5.a aVar2) {
                final Class f9 = aVar2.f();
                if (cls2.isAssignableFrom(f9)) {
                    return new l() { // from class: com.google.gson.internal.bind.TypeAdapters$34.1
                        @Override // com.google.gson.l
                        public final Object b(U5.b bVar) {
                            Object b9 = lVar5.b(bVar);
                            if (b9 != null) {
                                Class cls22 = f9;
                                if (!cls22.isInstance(b9)) {
                                    throw new k("Expected a " + cls22.getName() + " but was " + b9.getClass().getName() + "; at path " + bVar.j());
                                }
                            }
                            return b9;
                        }

                        @Override // com.google.gson.l
                        public final void c(U5.c cVar, Object obj) {
                            lVar5.c(cVar, obj);
                        }
                    };
                }
                return null;
            }

            public final String toString() {
                return "Factory[typeHierarchy=" + cls2.getName() + ",adapter=" + lVar5 + "]";
            }
        };
        f11200B = new m() { // from class: com.google.gson.internal.bind.TypeAdapters$29
            @Override // com.google.gson.m
            public final l create(com.google.gson.a aVar, T5.a aVar2) {
                final Class f9 = aVar2.f();
                if (!Enum.class.isAssignableFrom(f9) || f9 == Enum.class) {
                    return null;
                }
                if (!f9.isEnum()) {
                    f9 = f9.getSuperclass();
                }
                return new l(f9) { // from class: com.google.gson.internal.bind.TypeAdapters$EnumTypeAdapter

                    /* renamed from: a, reason: collision with root package name */
                    public final HashMap f11173a = new HashMap();

                    /* renamed from: b, reason: collision with root package name */
                    public final HashMap f11174b = new HashMap();

                    /* renamed from: c, reason: collision with root package name */
                    public final HashMap f11175c = new HashMap();

                    {
                        try {
                            for (Field field : (Field[]) AccessController.doPrivileged(new g(f9))) {
                                Enum r42 = (Enum) field.get(null);
                                String name = r42.name();
                                String str = r42.toString();
                                Q5.b bVar = (Q5.b) field.getAnnotation(Q5.b.class);
                                if (bVar != null) {
                                    name = bVar.value();
                                    for (String str2 : bVar.alternate()) {
                                        this.f11173a.put(str2, r42);
                                    }
                                }
                                this.f11173a.put(name, r42);
                                this.f11174b.put(str, r42);
                                this.f11175c.put(r42, name);
                            }
                        } catch (IllegalAccessException e9) {
                            throw new AssertionError(e9);
                        }
                    }

                    @Override // com.google.gson.l
                    public final Object b(U5.b bVar) {
                        if (bVar.x() == 9) {
                            bVar.t();
                            return null;
                        }
                        String v9 = bVar.v();
                        Enum r02 = (Enum) this.f11173a.get(v9);
                        return r02 == null ? (Enum) this.f11174b.get(v9) : r02;
                    }

                    @Override // com.google.gson.l
                    public final void c(U5.c cVar, Object obj) {
                        Enum r32 = (Enum) obj;
                        cVar.p(r32 == null ? null : (String) this.f11175c.get(r32));
                    }
                };
            }
        };
    }

    public static m a(final T5.a aVar, final l lVar) {
        return new m() { // from class: com.google.gson.internal.bind.TypeAdapters$30
            @Override // com.google.gson.m
            public final l create(com.google.gson.a aVar2, T5.a aVar3) {
                if (aVar3.equals(T5.a.this)) {
                    return lVar;
                }
                return null;
            }
        };
    }

    public static m b(Class cls, l lVar) {
        return new TypeAdapters$31(cls, lVar);
    }

    public static m c(Class cls, Class cls2, l lVar) {
        return new TypeAdapters$32(cls, cls2, lVar);
    }
}
