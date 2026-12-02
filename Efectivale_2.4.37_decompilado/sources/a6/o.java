package a6;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.url._UrlKt;
import okio.BufferedSink;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class o extends z {

    /* renamed from: c, reason: collision with root package name */
    public static final b f322c = new b(null);

    /* renamed from: d, reason: collision with root package name */
    private static final v f323d = v.f359e.a("application/x-www-form-urlencoded");

    /* renamed from: a, reason: collision with root package name */
    private final List f324a;

    /* renamed from: b, reason: collision with root package name */
    private final List f325b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final Charset f326a;

        /* renamed from: b, reason: collision with root package name */
        private final List f327b;

        /* renamed from: c, reason: collision with root package name */
        private final List f328c;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public final a a(String str, String str2) {
            s5.h.f(str, "name");
            s5.h.f(str2, "value");
            this.f327b.add(_UrlKt.canonicalizeWithCharset$default(str, 0, 0, _UrlKt.FORM_ENCODE_SET, false, false, false, false, this.f326a, 91, null));
            this.f328c.add(_UrlKt.canonicalizeWithCharset$default(str2, 0, 0, _UrlKt.FORM_ENCODE_SET, false, false, false, false, this.f326a, 91, null));
            return this;
        }

        public final a b(String str, String str2) {
            s5.h.f(str, "name");
            s5.h.f(str2, "value");
            this.f327b.add(_UrlKt.canonicalizeWithCharset$default(str, 0, 0, _UrlKt.FORM_ENCODE_SET, true, false, true, false, this.f326a, 83, null));
            this.f328c.add(_UrlKt.canonicalizeWithCharset$default(str2, 0, 0, _UrlKt.FORM_ENCODE_SET, true, false, true, false, this.f326a, 83, null));
            return this;
        }

        public final o c() {
            return new o(this.f327b, this.f328c);
        }

        public a(Charset charset) {
            this.f326a = charset;
            this.f327b = new ArrayList();
            this.f328c = new ArrayList();
        }

        public /* synthetic */ a(Charset charset, int i6, s5.f fVar) {
            this((i6 & 1) != 0 ? null : charset);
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

    public o(List list, List list2) {
        s5.h.f(list, "encodedNames");
        s5.h.f(list2, "encodedValues");
        this.f324a = _UtilJvmKt.toImmutableList(list);
        this.f325b = _UtilJvmKt.toImmutableList(list2);
    }

    private final long a(BufferedSink bufferedSink, boolean z6) {
        okio.e a7;
        if (z6) {
            a7 = new okio.e();
        } else {
            s5.h.c(bufferedSink);
            a7 = bufferedSink.a();
        }
        int size = this.f324a.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (i6 > 0) {
                a7.writeByte(38);
            }
            a7.H((String) this.f324a.get(i6));
            a7.writeByte(61);
            a7.H((String) this.f325b.get(i6));
        }
        if (z6) {
            long size2 = a7.size();
            a7.b();
            return size2;
        }
        return 0L;
    }

    @Override // a6.z
    public long contentLength() {
        return a(null, true);
    }

    @Override // a6.z
    public v contentType() {
        return f323d;
    }

    @Override // a6.z
    public void writeTo(BufferedSink bufferedSink) {
        s5.h.f(bufferedSink, "sink");
        a(bufferedSink, false);
    }
}
