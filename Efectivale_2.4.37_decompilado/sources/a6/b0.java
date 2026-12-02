package a6;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import okhttp3.internal.Internal;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b0 implements Closeable {

    @NotNull
    public static final b Companion;

    @JvmField
    @NotNull
    public static final b0 EMPTY;

    @Nullable
    private Reader reader;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a extends Reader {

        /* renamed from: b, reason: collision with root package name */
        private final BufferedSource f157b;

        /* renamed from: e, reason: collision with root package name */
        private final Charset f158e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f159f;

        /* renamed from: g, reason: collision with root package name */
        private Reader f160g;

        public a(BufferedSource bufferedSource, Charset charset) {
            s5.h.f(bufferedSource, "source");
            s5.h.f(charset, "charset");
            this.f157b = bufferedSource;
            this.f158e = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f159f = true;
            Reader reader = this.f160g;
            if (reader != null) {
                reader.close();
            } else {
                this.f157b.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i6, int i7) {
            s5.h.f(cArr, "cbuf");
            if (!this.f159f) {
                Reader reader = this.f160g;
                if (reader == null) {
                    reader = new InputStreamReader(this.f157b.r0(), _UtilJvmKt.readBomAsCharset(this.f157b, this.f158e));
                    this.f160g = reader;
                }
                return reader.read(cArr, i6, i7);
            }
            throw new IOException("Stream closed");
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static final class a extends b0 {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ v f161b;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ long f162e;

            /* renamed from: f, reason: collision with root package name */
            final /* synthetic */ BufferedSource f163f;

            a(v vVar, long j6, BufferedSource bufferedSource) {
                this.f161b = vVar;
                this.f162e = j6;
                this.f163f = bufferedSource;
            }

            @Override // a6.b0
            public long contentLength() {
                return this.f162e;
            }

            @Override // a6.b0
            public v contentType() {
                return this.f161b;
            }

            @Override // a6.b0
            public BufferedSource source() {
                return this.f163f;
            }
        }

        public /* synthetic */ b(s5.f fVar) {
            this();
        }

        public static /* synthetic */ b0 i(b bVar, okio.f fVar, v vVar, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                vVar = null;
            }
            return bVar.g(fVar, vVar);
        }

        public final b0 a(v vVar, long j6, BufferedSource bufferedSource) {
            s5.h.f(bufferedSource, "content");
            return f(bufferedSource, vVar, j6);
        }

        public final b0 b(v vVar, String str) {
            s5.h.f(str, "content");
            return e(str, vVar);
        }

        public final b0 c(v vVar, okio.f fVar) {
            s5.h.f(fVar, "content");
            return g(fVar, vVar);
        }

        public final b0 d(v vVar, byte[] bArr) {
            s5.h.f(bArr, "content");
            return h(bArr, vVar);
        }

        public final b0 e(String str, v vVar) {
            s5.h.f(str, "<this>");
            g5.k chooseCharset = Internal.chooseCharset(vVar);
            Charset charset = (Charset) chooseCharset.a();
            v vVar2 = (v) chooseCharset.b();
            okio.e M0 = new okio.e().M0(str, charset);
            return f(M0, vVar2, M0.size());
        }

        public final b0 f(BufferedSource bufferedSource, v vVar, long j6) {
            s5.h.f(bufferedSource, "<this>");
            return new a(vVar, j6, bufferedSource);
        }

        public final b0 g(okio.f fVar, v vVar) {
            s5.h.f(fVar, "<this>");
            return f(new okio.e().e0(fVar), vVar, fVar.z());
        }

        public final b0 h(byte[] bArr, v vVar) {
            s5.h.f(bArr, "<this>");
            return f(new okio.e().write(bArr), vVar, bArr.length);
        }

        private b() {
        }
    }

    static {
        b bVar = new b(null);
        Companion = bVar;
        EMPTY = b.i(bVar, okio.f.f14178h, null, 1, null);
    }

    private final Charset b() {
        return Internal.charsetOrUtf8(contentType());
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final b0 create(@Nullable v vVar, long j6, @NotNull BufferedSource bufferedSource) {
        return Companion.a(vVar, j6, bufferedSource);
    }

    @NotNull
    public final InputStream byteStream() {
        return source().r0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v9 */
    @NotNull
    public final okio.f byteString() {
        long contentLength = contentLength();
        if (contentLength <= 2147483647L) {
            BufferedSource source = source();
            okio.f th = null;
            try {
                okio.f Q = source.Q();
                if (source != null) {
                    try {
                        source.close();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                th = th;
                th = Q;
            } catch (Throwable th3) {
                th = th3;
                if (source != null) {
                    try {
                        source.close();
                    } catch (Throwable th4) {
                        g5.b.a(th, th4);
                    }
                }
            }
            if (th == 0) {
                int z6 = th.z();
                if (contentLength != -1 && contentLength != z6) {
                    throw new IOException("Content-Length (" + contentLength + ") and stream length (" + z6 + ") disagree");
                }
                return th;
            }
            throw th;
        }
        throw new IOException("Cannot buffer entire body for content length: " + contentLength);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v9 */
    @NotNull
    public final byte[] bytes() {
        long contentLength = contentLength();
        if (contentLength <= 2147483647L) {
            BufferedSource source = source();
            byte[] th = null;
            try {
                byte[] s6 = source.s();
                if (source != null) {
                    try {
                        source.close();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                th = th;
                th = s6;
            } catch (Throwable th3) {
                th = th3;
                if (source != null) {
                    try {
                        source.close();
                    } catch (Throwable th4) {
                        g5.b.a(th, th4);
                    }
                }
            }
            if (th == 0) {
                int length = th.length;
                if (contentLength != -1 && contentLength != length) {
                    throw new IOException("Content-Length (" + contentLength + ") and stream length (" + length + ") disagree");
                }
                return th;
            }
            throw th;
        }
        throw new IOException("Cannot buffer entire body for content length: " + contentLength);
    }

    @NotNull
    public final Reader charStream() {
        Reader reader = this.reader;
        if (reader == null) {
            a aVar = new a(source(), b());
            this.reader = aVar;
            return aVar;
        }
        return reader;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        _UtilCommonKt.closeQuietly(source());
    }

    public abstract long contentLength();

    public abstract v contentType();

    public abstract BufferedSource source();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v5 */
    @NotNull
    public final String string() {
        BufferedSource source = source();
        String th = null;
        try {
            String K = source.K(_UtilJvmKt.readBomAsCharset(source, b()));
            if (source != null) {
                try {
                    source.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            th = th;
            th = K;
        } catch (Throwable th3) {
            th = th3;
            if (source != null) {
                try {
                    source.close();
                } catch (Throwable th4) {
                    g5.b.a(th, th4);
                }
            }
        }
        if (th == 0) {
            return th;
        }
        throw th;
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final b0 create(@Nullable v vVar, @NotNull String str) {
        return Companion.b(vVar, str);
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final b0 create(@Nullable v vVar, @NotNull okio.f fVar) {
        return Companion.c(vVar, fVar);
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final b0 create(@Nullable v vVar, @NotNull byte[] bArr) {
        return Companion.d(vVar, bArr);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final b0 create(@NotNull String str, @Nullable v vVar) {
        return Companion.e(str, vVar);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final b0 create(@NotNull BufferedSource bufferedSource, @Nullable v vVar, long j6) {
        return Companion.f(bufferedSource, vVar, j6);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final b0 create(@NotNull okio.f fVar, @Nullable v vVar) {
        return Companion.g(fVar, vVar);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final b0 create(@NotNull byte[] bArr, @Nullable v vVar) {
        return Companion.h(bArr, vVar);
    }
}
