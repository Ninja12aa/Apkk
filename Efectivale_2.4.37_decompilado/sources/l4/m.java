package l4;

import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class m {
    public static final j4.o A;
    public static final TypeAdapterFactory B;
    public static final j4.o C;
    public static final TypeAdapterFactory D;
    public static final j4.o E;
    public static final TypeAdapterFactory F;
    public static final j4.o G;
    public static final TypeAdapterFactory H;
    public static final j4.o I;
    public static final TypeAdapterFactory J;
    public static final j4.o K;
    public static final TypeAdapterFactory L;
    public static final j4.o M;
    public static final TypeAdapterFactory N;
    public static final j4.o O;
    public static final TypeAdapterFactory P;
    public static final j4.o Q;
    public static final TypeAdapterFactory R;
    public static final j4.o S;
    public static final TypeAdapterFactory T;
    public static final j4.o U;
    public static final TypeAdapterFactory V;
    public static final TypeAdapterFactory W;

    /* renamed from: a, reason: collision with root package name */
    public static final j4.o f13601a;

    /* renamed from: b, reason: collision with root package name */
    public static final TypeAdapterFactory f13602b;

    /* renamed from: c, reason: collision with root package name */
    public static final j4.o f13603c;

    /* renamed from: d, reason: collision with root package name */
    public static final TypeAdapterFactory f13604d;

    /* renamed from: e, reason: collision with root package name */
    public static final j4.o f13605e;

    /* renamed from: f, reason: collision with root package name */
    public static final j4.o f13606f;

    /* renamed from: g, reason: collision with root package name */
    public static final TypeAdapterFactory f13607g;

    /* renamed from: h, reason: collision with root package name */
    public static final j4.o f13608h;

    /* renamed from: i, reason: collision with root package name */
    public static final TypeAdapterFactory f13609i;

    /* renamed from: j, reason: collision with root package name */
    public static final j4.o f13610j;

    /* renamed from: k, reason: collision with root package name */
    public static final TypeAdapterFactory f13611k;

    /* renamed from: l, reason: collision with root package name */
    public static final j4.o f13612l;

    /* renamed from: m, reason: collision with root package name */
    public static final TypeAdapterFactory f13613m;

    /* renamed from: n, reason: collision with root package name */
    public static final j4.o f13614n;

    /* renamed from: o, reason: collision with root package name */
    public static final TypeAdapterFactory f13615o;

    /* renamed from: p, reason: collision with root package name */
    public static final j4.o f13616p;

    /* renamed from: q, reason: collision with root package name */
    public static final TypeAdapterFactory f13617q;

    /* renamed from: r, reason: collision with root package name */
    public static final j4.o f13618r;

    /* renamed from: s, reason: collision with root package name */
    public static final TypeAdapterFactory f13619s;

    /* renamed from: t, reason: collision with root package name */
    public static final j4.o f13620t;

    /* renamed from: u, reason: collision with root package name */
    public static final j4.o f13621u;

    /* renamed from: v, reason: collision with root package name */
    public static final j4.o f13622v;

    /* renamed from: w, reason: collision with root package name */
    public static final j4.o f13623w;

    /* renamed from: x, reason: collision with root package name */
    public static final TypeAdapterFactory f13624x;

    /* renamed from: y, reason: collision with root package name */
    public static final j4.o f13625y;

    /* renamed from: z, reason: collision with root package name */
    public static final j4.o f13626z;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends j4.o {
        a() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicIntegerArray b(q4.a aVar) {
            ArrayList arrayList = new ArrayList();
            aVar.b();
            while (aVar.T()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.t0()));
                } catch (NumberFormatException e6) {
                    throw new j4.l(e6);
                }
            }
            aVar.B();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i6 = 0; i6 < size; i6++) {
                atomicIntegerArray.set(i6, ((Integer) arrayList.get(i6)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, AtomicIntegerArray atomicIntegerArray) {
            cVar.j();
            int length = atomicIntegerArray.length();
            for (int i6 = 0; i6 < length; i6++) {
                cVar.B0(atomicIntegerArray.get(i6));
            }
            cVar.B();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a0 extends j4.o {
        a0() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(q4.a aVar) {
            q4.b B0 = aVar.B0();
            if (B0 == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            if (B0 == q4.b.STRING) {
                return Boolean.valueOf(Boolean.parseBoolean(aVar.z0()));
            }
            return Boolean.valueOf(aVar.f0());
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, Boolean bool) {
            cVar.C0(bool);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b extends j4.o {
        b() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            try {
                return Long.valueOf(aVar.u0());
            } catch (NumberFormatException e6) {
                throw new j4.l(e6);
            }
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, Number number) {
            cVar.D0(number);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b0 extends j4.o {
        b0() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            return Boolean.valueOf(aVar.z0());
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, Boolean bool) {
            String bool2;
            if (bool == null) {
                bool2 = "null";
            } else {
                bool2 = bool.toString();
            }
            cVar.E0(bool2);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c extends j4.o {
        c() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            return Float.valueOf((float) aVar.m0());
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, Number number) {
            cVar.D0(number);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c0 extends j4.o {
        c0() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            try {
                return Byte.valueOf((byte) aVar.t0());
            } catch (NumberFormatException e6) {
                throw new j4.l(e6);
            }
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, Number number) {
            cVar.D0(number);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class d extends j4.o {
        d() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            return Double.valueOf(aVar.m0());
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, Number number) {
            cVar.D0(number);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class d0 extends j4.o {
        d0() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            try {
                return Short.valueOf((short) aVar.t0());
            } catch (NumberFormatException e6) {
                throw new j4.l(e6);
            }
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, Number number) {
            cVar.D0(number);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class e extends j4.o {
        e() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Character b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            String z02 = aVar.z0();
            if (z02.length() == 1) {
                return Character.valueOf(z02.charAt(0));
            }
            throw new j4.l("Expecting character, got: " + z02);
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, Character ch) {
            String valueOf;
            if (ch == null) {
                valueOf = null;
            } else {
                valueOf = String.valueOf(ch);
            }
            cVar.E0(valueOf);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class e0 extends j4.o {
        e0() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            try {
                return Integer.valueOf(aVar.t0());
            } catch (NumberFormatException e6) {
                throw new j4.l(e6);
            }
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, Number number) {
            cVar.D0(number);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class f extends j4.o {
        f() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public String b(q4.a aVar) {
            q4.b B0 = aVar.B0();
            if (B0 == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            if (B0 == q4.b.BOOLEAN) {
                return Boolean.toString(aVar.f0());
            }
            return aVar.z0();
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, String str) {
            cVar.E0(str);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class f0 extends j4.o {
        f0() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicInteger b(q4.a aVar) {
            try {
                return new AtomicInteger(aVar.t0());
            } catch (NumberFormatException e6) {
                throw new j4.l(e6);
            }
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, AtomicInteger atomicInteger) {
            cVar.B0(atomicInteger.get());
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class g extends j4.o {
        g() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigDecimal b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            try {
                return new BigDecimal(aVar.z0());
            } catch (NumberFormatException e6) {
                throw new j4.l(e6);
            }
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, BigDecimal bigDecimal) {
            cVar.D0(bigDecimal);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class g0 extends j4.o {
        g0() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicBoolean b(q4.a aVar) {
            return new AtomicBoolean(aVar.f0());
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, AtomicBoolean atomicBoolean) {
            cVar.F0(atomicBoolean.get());
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class h extends j4.o {
        h() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigInteger b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            try {
                return new BigInteger(aVar.z0());
            } catch (NumberFormatException e6) {
                throw new j4.l(e6);
            }
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, BigInteger bigInteger) {
            cVar.D0(bigInteger);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class h0 extends j4.o {

        /* renamed from: a, reason: collision with root package name */
        private final Map f13627a = new HashMap();

        /* renamed from: b, reason: collision with root package name */
        private final Map f13628b = new HashMap();

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements PrivilegedAction {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Field f13629a;

            a(Field field) {
                this.f13629a = field;
            }

            @Override // java.security.PrivilegedAction
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void run() {
                this.f13629a.setAccessible(true);
                return null;
            }
        }

        public h0(Class cls) {
            try {
                for (Field field : cls.getDeclaredFields()) {
                    if (field.isEnumConstant()) {
                        AccessController.doPrivileged(new a(field));
                        Enum r42 = (Enum) field.get(null);
                        String name = r42.name();
                        SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
                        if (serializedName != null) {
                            name = serializedName.value();
                            for (String str : serializedName.alternate()) {
                                this.f13627a.put(str, r42);
                            }
                        }
                        this.f13627a.put(name, r42);
                        this.f13628b.put(r42, name);
                    }
                }
            } catch (IllegalAccessException e6) {
                throw new AssertionError(e6);
            }
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Enum b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            return (Enum) this.f13627a.get(aVar.z0());
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, Enum r32) {
            String str;
            if (r32 == null) {
                str = null;
            } else {
                str = (String) this.f13628b.get(r32);
            }
            cVar.E0(str);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class i extends j4.o {
        i() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuilder b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            return new StringBuilder(aVar.z0());
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, StringBuilder sb) {
            String sb2;
            if (sb == null) {
                sb2 = null;
            } else {
                sb2 = sb.toString();
            }
            cVar.E0(sb2);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class j extends j4.o {
        j() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuffer b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            return new StringBuffer(aVar.z0());
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, StringBuffer stringBuffer) {
            String stringBuffer2;
            if (stringBuffer == null) {
                stringBuffer2 = null;
            } else {
                stringBuffer2 = stringBuffer.toString();
            }
            cVar.E0(stringBuffer2);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class k extends j4.o {
        k() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Class b(q4.a aVar) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, Class cls) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class l extends j4.o {
        l() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public URL b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            String z02 = aVar.z0();
            if ("null".equals(z02)) {
                return null;
            }
            return new URL(z02);
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, URL url) {
            String externalForm;
            if (url == null) {
                externalForm = null;
            } else {
                externalForm = url.toExternalForm();
            }
            cVar.E0(externalForm);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: l4.m$m, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0152m extends j4.o {
        C0152m() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public URI b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            try {
                String z02 = aVar.z0();
                if ("null".equals(z02)) {
                    return null;
                }
                return new URI(z02);
            } catch (URISyntaxException e6) {
                throw new j4.g(e6);
            }
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, URI uri) {
            String aSCIIString;
            if (uri == null) {
                aSCIIString = null;
            } else {
                aSCIIString = uri.toASCIIString();
            }
            cVar.E0(aSCIIString);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class n extends j4.o {
        n() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public InetAddress b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            return InetAddress.getByName(aVar.z0());
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, InetAddress inetAddress) {
            String hostAddress;
            if (inetAddress == null) {
                hostAddress = null;
            } else {
                hostAddress = inetAddress.getHostAddress();
            }
            cVar.E0(hostAddress);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class o extends j4.o {
        o() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public UUID b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            return UUID.fromString(aVar.z0());
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, UUID uuid) {
            String uuid2;
            if (uuid == null) {
                uuid2 = null;
            } else {
                uuid2 = uuid.toString();
            }
            cVar.E0(uuid2);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class p extends j4.o {
        p() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Currency b(q4.a aVar) {
            return Currency.getInstance(aVar.z0());
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, Currency currency) {
            cVar.E0(currency.getCurrencyCode());
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class q extends j4.o {
        q() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Calendar b(q4.a aVar) {
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            aVar.c();
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (aVar.B0() != q4.b.END_OBJECT) {
                String v02 = aVar.v0();
                int t02 = aVar.t0();
                if ("year".equals(v02)) {
                    i6 = t02;
                } else if ("month".equals(v02)) {
                    i7 = t02;
                } else if ("dayOfMonth".equals(v02)) {
                    i8 = t02;
                } else if ("hourOfDay".equals(v02)) {
                    i9 = t02;
                } else if ("minute".equals(v02)) {
                    i10 = t02;
                } else if ("second".equals(v02)) {
                    i11 = t02;
                }
            }
            aVar.R();
            return new GregorianCalendar(i6, i7, i8, i9, i10, i11);
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, Calendar calendar) {
            if (calendar == null) {
                cVar.f0();
                return;
            }
            cVar.m();
            cVar.b0("year");
            cVar.B0(calendar.get(1));
            cVar.b0("month");
            cVar.B0(calendar.get(2));
            cVar.b0("dayOfMonth");
            cVar.B0(calendar.get(5));
            cVar.b0("hourOfDay");
            cVar.B0(calendar.get(11));
            cVar.b0("minute");
            cVar.B0(calendar.get(12));
            cVar.b0("second");
            cVar.B0(calendar.get(13));
            cVar.R();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class r extends j4.o {
        r() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Locale b(q4.a aVar) {
            String str;
            String str2;
            String str3 = null;
            if (aVar.B0() == q4.b.NULL) {
                aVar.x0();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(aVar.z0(), "_");
            if (stringTokenizer.hasMoreElements()) {
                str = stringTokenizer.nextToken();
            } else {
                str = null;
            }
            if (stringTokenizer.hasMoreElements()) {
                str2 = stringTokenizer.nextToken();
            } else {
                str2 = null;
            }
            if (stringTokenizer.hasMoreElements()) {
                str3 = stringTokenizer.nextToken();
            }
            if (str2 == null && str3 == null) {
                return new Locale(str);
            }
            if (str3 == null) {
                return new Locale(str, str2);
            }
            return new Locale(str, str2, str3);
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, Locale locale) {
            String locale2;
            if (locale == null) {
                locale2 = null;
            } else {
                locale2 = locale.toString();
            }
            cVar.E0(locale2);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class s extends j4.o {
        s() {
        }

        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public j4.f b(q4.a aVar) {
            switch (z.f13643a[aVar.B0().ordinal()]) {
                case 1:
                    return new j4.k(new k4.g(aVar.z0()));
                case 2:
                    return new j4.k(Boolean.valueOf(aVar.f0()));
                case 3:
                    return new j4.k(aVar.z0());
                case 4:
                    aVar.x0();
                    return j4.h.f13050b;
                case 5:
                    j4.e eVar = new j4.e();
                    aVar.b();
                    while (aVar.T()) {
                        eVar.h(b(aVar));
                    }
                    aVar.B();
                    return eVar;
                case 6:
                    j4.i iVar = new j4.i();
                    aVar.c();
                    while (aVar.T()) {
                        iVar.h(aVar.v0(), b(aVar));
                    }
                    aVar.R();
                    return iVar;
                default:
                    throw new IllegalArgumentException();
            }
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, j4.f fVar) {
            if (fVar != null && !fVar.e()) {
                if (fVar.g()) {
                    j4.k c7 = fVar.c();
                    if (c7.m()) {
                        cVar.D0(c7.i());
                        return;
                    } else if (c7.k()) {
                        cVar.F0(c7.h());
                        return;
                    } else {
                        cVar.E0(c7.j());
                        return;
                    }
                }
                if (fVar.d()) {
                    cVar.j();
                    Iterator it = fVar.a().iterator();
                    while (it.hasNext()) {
                        d(cVar, (j4.f) it.next());
                    }
                    cVar.B();
                    return;
                }
                if (fVar.f()) {
                    cVar.m();
                    for (Map.Entry entry : fVar.b().i()) {
                        cVar.b0((String) entry.getKey());
                        d(cVar, (j4.f) entry.getValue());
                    }
                    cVar.R();
                    return;
                }
                throw new IllegalArgumentException("Couldn't write " + fVar.getClass());
            }
            cVar.f0();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class t implements TypeAdapterFactory {
        t() {
        }

        @Override // com.google.gson.TypeAdapterFactory
        public j4.o a(j4.c cVar, p4.a aVar) {
            Class c7 = aVar.c();
            if (Enum.class.isAssignableFrom(c7) && c7 != Enum.class) {
                if (!c7.isEnum()) {
                    c7 = c7.getSuperclass();
                }
                return new h0(c7);
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class u extends j4.o {
        u() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
        
            if (java.lang.Integer.parseInt(r1) != 0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
        
            r5 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0067, code lost:
        
            if (r8.t0() != 0) goto L23;
         */
        @Override // j4.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public BitSet b(q4.a aVar) {
            BitSet bitSet = new BitSet();
            aVar.b();
            q4.b B0 = aVar.B0();
            int i6 = 0;
            while (B0 != q4.b.END_ARRAY) {
                int i7 = z.f13643a[B0.ordinal()];
                boolean z6 = true;
                if (i7 != 1) {
                    if (i7 != 2) {
                        if (i7 == 3) {
                            String z02 = aVar.z0();
                            try {
                            } catch (NumberFormatException unused) {
                                throw new j4.l("Error: Expecting: bitset number value (1, 0), Found: " + z02);
                            }
                        } else {
                            throw new j4.l("Invalid bitset value type: " + B0);
                        }
                    } else {
                        z6 = aVar.f0();
                    }
                    if (z6) {
                        bitSet.set(i6);
                    }
                    i6++;
                    B0 = aVar.B0();
                }
            }
            aVar.B();
            return bitSet;
        }

        @Override // j4.o
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(q4.c cVar, BitSet bitSet) {
            cVar.j();
            int length = bitSet.length();
            for (int i6 = 0; i6 < length; i6++) {
                cVar.B0(bitSet.get(i6) ? 1L : 0L);
            }
            cVar.B();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class v implements TypeAdapterFactory {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f13631b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ j4.o f13632e;

        v(Class cls, j4.o oVar) {
            this.f13631b = cls;
            this.f13632e = oVar;
        }

        @Override // com.google.gson.TypeAdapterFactory
        public j4.o a(j4.c cVar, p4.a aVar) {
            if (aVar.c() == this.f13631b) {
                return this.f13632e;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f13631b.getName() + ",adapter=" + this.f13632e + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class w implements TypeAdapterFactory {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f13633b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Class f13634e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ j4.o f13635f;

        w(Class cls, Class cls2, j4.o oVar) {
            this.f13633b = cls;
            this.f13634e = cls2;
            this.f13635f = oVar;
        }

        @Override // com.google.gson.TypeAdapterFactory
        public j4.o a(j4.c cVar, p4.a aVar) {
            Class c7 = aVar.c();
            if (c7 != this.f13633b && c7 != this.f13634e) {
                return null;
            }
            return this.f13635f;
        }

        public String toString() {
            return "Factory[type=" + this.f13634e.getName() + "+" + this.f13633b.getName() + ",adapter=" + this.f13635f + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class x implements TypeAdapterFactory {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f13636b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Class f13637e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ j4.o f13638f;

        x(Class cls, Class cls2, j4.o oVar) {
            this.f13636b = cls;
            this.f13637e = cls2;
            this.f13638f = oVar;
        }

        @Override // com.google.gson.TypeAdapterFactory
        public j4.o a(j4.c cVar, p4.a aVar) {
            Class c7 = aVar.c();
            if (c7 != this.f13636b && c7 != this.f13637e) {
                return null;
            }
            return this.f13638f;
        }

        public String toString() {
            return "Factory[type=" + this.f13636b.getName() + "+" + this.f13637e.getName() + ",adapter=" + this.f13638f + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class y implements TypeAdapterFactory {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f13639b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ j4.o f13640e;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a extends j4.o {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Class f13641a;

            a(Class cls) {
                this.f13641a = cls;
            }

            @Override // j4.o
            public Object b(q4.a aVar) {
                Object b7 = y.this.f13640e.b(aVar);
                if (b7 != null && !this.f13641a.isInstance(b7)) {
                    throw new j4.l("Expected a " + this.f13641a.getName() + " but was " + b7.getClass().getName());
                }
                return b7;
            }

            @Override // j4.o
            public void d(q4.c cVar, Object obj) {
                y.this.f13640e.d(cVar, obj);
            }
        }

        y(Class cls, j4.o oVar) {
            this.f13639b = cls;
            this.f13640e = oVar;
        }

        @Override // com.google.gson.TypeAdapterFactory
        public j4.o a(j4.c cVar, p4.a aVar) {
            Class<?> c7 = aVar.c();
            if (!this.f13639b.isAssignableFrom(c7)) {
                return null;
            }
            return new a(c7);
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.f13639b.getName() + ",adapter=" + this.f13640e + "]";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class z {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13643a;

        static {
            int[] iArr = new int[q4.b.values().length];
            f13643a = iArr;
            try {
                iArr[q4.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13643a[q4.b.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13643a[q4.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13643a[q4.b.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13643a[q4.b.BEGIN_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13643a[q4.b.BEGIN_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13643a[q4.b.END_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13643a[q4.b.NAME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13643a[q4.b.END_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13643a[q4.b.END_ARRAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    static {
        j4.o a7 = new k().a();
        f13601a = a7;
        f13602b = a(Class.class, a7);
        j4.o a8 = new u().a();
        f13603c = a8;
        f13604d = a(BitSet.class, a8);
        a0 a0Var = new a0();
        f13605e = a0Var;
        f13606f = new b0();
        f13607g = b(Boolean.TYPE, Boolean.class, a0Var);
        c0 c0Var = new c0();
        f13608h = c0Var;
        f13609i = b(Byte.TYPE, Byte.class, c0Var);
        d0 d0Var = new d0();
        f13610j = d0Var;
        f13611k = b(Short.TYPE, Short.class, d0Var);
        e0 e0Var = new e0();
        f13612l = e0Var;
        f13613m = b(Integer.TYPE, Integer.class, e0Var);
        j4.o a9 = new f0().a();
        f13614n = a9;
        f13615o = a(AtomicInteger.class, a9);
        j4.o a10 = new g0().a();
        f13616p = a10;
        f13617q = a(AtomicBoolean.class, a10);
        j4.o a11 = new a().a();
        f13618r = a11;
        f13619s = a(AtomicIntegerArray.class, a11);
        f13620t = new b();
        f13621u = new c();
        f13622v = new d();
        e eVar = new e();
        f13623w = eVar;
        f13624x = b(Character.TYPE, Character.class, eVar);
        f fVar = new f();
        f13625y = fVar;
        f13626z = new g();
        A = new h();
        B = a(String.class, fVar);
        i iVar = new i();
        C = iVar;
        D = a(StringBuilder.class, iVar);
        j jVar = new j();
        E = jVar;
        F = a(StringBuffer.class, jVar);
        l lVar = new l();
        G = lVar;
        H = a(URL.class, lVar);
        C0152m c0152m = new C0152m();
        I = c0152m;
        J = a(URI.class, c0152m);
        n nVar = new n();
        K = nVar;
        L = d(InetAddress.class, nVar);
        o oVar = new o();
        M = oVar;
        N = a(UUID.class, oVar);
        j4.o a12 = new p().a();
        O = a12;
        P = a(Currency.class, a12);
        q qVar = new q();
        Q = qVar;
        R = c(Calendar.class, GregorianCalendar.class, qVar);
        r rVar = new r();
        S = rVar;
        T = a(Locale.class, rVar);
        s sVar = new s();
        U = sVar;
        V = d(j4.f.class, sVar);
        W = new t();
    }

    public static TypeAdapterFactory a(Class cls, j4.o oVar) {
        return new v(cls, oVar);
    }

    public static TypeAdapterFactory b(Class cls, Class cls2, j4.o oVar) {
        return new w(cls, cls2, oVar);
    }

    public static TypeAdapterFactory c(Class cls, Class cls2, j4.o oVar) {
        return new x(cls, cls2, oVar);
    }

    public static TypeAdapterFactory d(Class cls, j4.o oVar) {
        return new y(cls, oVar);
    }
}
