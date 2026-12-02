package a6;

import a6.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import okhttp3.internal._UtilJvmKt;
import okio.BufferedSink;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class w extends z {

    /* renamed from: f, reason: collision with root package name */
    public static final b f366f = new b(null);

    /* renamed from: g, reason: collision with root package name */
    public static final v f367g;

    /* renamed from: h, reason: collision with root package name */
    public static final v f368h;

    /* renamed from: i, reason: collision with root package name */
    public static final v f369i;

    /* renamed from: j, reason: collision with root package name */
    public static final v f370j;

    /* renamed from: k, reason: collision with root package name */
    public static final v f371k;

    /* renamed from: l, reason: collision with root package name */
    private static final byte[] f372l;

    /* renamed from: m, reason: collision with root package name */
    private static final byte[] f373m;

    /* renamed from: n, reason: collision with root package name */
    private static final byte[] f374n;

    /* renamed from: a, reason: collision with root package name */
    private final okio.f f375a;

    /* renamed from: b, reason: collision with root package name */
    private final v f376b;

    /* renamed from: c, reason: collision with root package name */
    private final List f377c;

    /* renamed from: d, reason: collision with root package name */
    private final v f378d;

    /* renamed from: e, reason: collision with root package name */
    private long f379e;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final okio.f f380a;

        /* renamed from: b, reason: collision with root package name */
        private v f381b;

        /* renamed from: c, reason: collision with root package name */
        private final List f382c;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public final a a(t tVar, z zVar) {
            s5.h.f(zVar, "body");
            b(c.f383c.a(tVar, zVar));
            return this;
        }

        public final a b(c cVar) {
            s5.h.f(cVar, "part");
            this.f382c.add(cVar);
            return this;
        }

        public final w c() {
            if (!this.f382c.isEmpty()) {
                return new w(this.f380a, this.f381b, _UtilJvmKt.toImmutableList(this.f382c));
            }
            throw new IllegalStateException("Multipart body must have at least one part.");
        }

        public final a d(v vVar) {
            s5.h.f(vVar, "type");
            if (s5.h.a(vVar.g(), "multipart")) {
                this.f381b = vVar;
                return this;
            }
            throw new IllegalArgumentException(("multipart != " + vVar).toString());
        }

        public a(String str) {
            s5.h.f(str, "boundary");
            this.f380a = okio.f.f14177g.d(str);
            this.f381b = w.f367g;
            this.f382c = new ArrayList();
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ a(String str, int i6, s5.f fVar) {
            this(str);
            if ((i6 & 1) != 0) {
                str = UUID.randomUUID().toString();
                s5.h.e(str, "toString(...)");
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {
        public /* synthetic */ b(s5.f fVar) {
            this();
        }

        private b() {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: c, reason: collision with root package name */
        public static final a f383c = new a(null);

        /* renamed from: a, reason: collision with root package name */
        private final t f384a;

        /* renamed from: b, reason: collision with root package name */
        private final z f385b;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static final class a {
            public /* synthetic */ a(s5.f fVar) {
                this();
            }

            public final c a(t tVar, z zVar) {
                String str;
                String str2;
                s5.h.f(zVar, "body");
                s5.f fVar = null;
                if (tVar != null) {
                    str = tVar.a("Content-Type");
                } else {
                    str = null;
                }
                if (str == null) {
                    if (tVar != null) {
                        str2 = tVar.a("Content-Length");
                    } else {
                        str2 = null;
                    }
                    if (str2 == null) {
                        return new c(tVar, zVar, fVar);
                    }
                    throw new IllegalArgumentException("Unexpected header: Content-Length");
                }
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }

            private a() {
            }
        }

        public /* synthetic */ c(t tVar, z zVar, s5.f fVar) {
            this(tVar, zVar);
        }

        public final z a() {
            return this.f385b;
        }

        public final t b() {
            return this.f384a;
        }

        private c(t tVar, z zVar) {
            this.f384a = tVar;
            this.f385b = zVar;
        }
    }

    static {
        v.a aVar = v.f359e;
        f367g = aVar.a("multipart/mixed");
        f368h = aVar.a("multipart/alternative");
        f369i = aVar.a("multipart/digest");
        f370j = aVar.a("multipart/parallel");
        f371k = aVar.a("multipart/form-data");
        f372l = new byte[]{58, 32};
        f373m = new byte[]{13, 10};
        f374n = new byte[]{45, 45};
    }

    public w(okio.f fVar, v vVar, List list) {
        s5.h.f(fVar, "boundaryByteString");
        s5.h.f(vVar, "type");
        s5.h.f(list, "parts");
        this.f375a = fVar;
        this.f376b = vVar;
        this.f377c = list;
        this.f378d = v.f359e.a(vVar + "; boundary=" + a());
        this.f379e = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long b(BufferedSink bufferedSink, boolean z6) {
        okio.e eVar;
        if (z6) {
            bufferedSink = new okio.e();
            eVar = bufferedSink;
        } else {
            eVar = 0;
        }
        int size = this.f377c.size();
        long j6 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            c cVar = (c) this.f377c.get(i6);
            t b7 = cVar.b();
            z a7 = cVar.a();
            s5.h.c(bufferedSink);
            bufferedSink.write(f374n);
            bufferedSink.e0(this.f375a);
            bufferedSink.write(f373m);
            if (b7 != null) {
                int size2 = b7.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    bufferedSink.H(b7.c(i7)).write(f372l).H(b7.f(i7)).write(f373m);
                }
            }
            v contentType = a7.contentType();
            if (contentType != null) {
                bufferedSink.H("Content-Type: ").H(contentType.toString()).write(f373m);
            }
            long contentLength = a7.contentLength();
            if (contentLength == -1 && z6) {
                s5.h.c(eVar);
                eVar.b();
                return -1L;
            }
            byte[] bArr = f373m;
            bufferedSink.write(bArr);
            if (z6) {
                j6 += contentLength;
            } else {
                a7.writeTo(bufferedSink);
            }
            bufferedSink.write(bArr);
        }
        s5.h.c(bufferedSink);
        byte[] bArr2 = f374n;
        bufferedSink.write(bArr2);
        bufferedSink.e0(this.f375a);
        bufferedSink.write(bArr2);
        bufferedSink.write(f373m);
        if (z6) {
            s5.h.c(eVar);
            long size3 = j6 + eVar.size();
            eVar.b();
            return size3;
        }
        return j6;
    }

    public final String a() {
        return this.f375a.F();
    }

    @Override // a6.z
    public long contentLength() {
        long j6 = this.f379e;
        if (j6 == -1) {
            long b7 = b(null, true);
            this.f379e = b7;
            return b7;
        }
        return j6;
    }

    @Override // a6.z
    public v contentType() {
        return this.f378d;
    }

    @Override // a6.z
    public boolean isOneShot() {
        List list = this.f377c;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((c) it.next()).a().isOneShot()) {
                return true;
            }
        }
        return false;
    }

    @Override // a6.z
    public void writeTo(BufferedSink bufferedSink) {
        s5.h.f(bufferedSink, "sink");
        b(bufferedSink, false);
    }
}
