package a6;

import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import okhttp3.internal.Internal;
import okhttp3.internal._UtilCommonKt;
import okio.BufferedSink;
import okio.Source;
import okio.j0;
import okio.o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class z {

    @NotNull
    public static final a Companion;

    @JvmField
    @NotNull
    public static final z EMPTY;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: a6.z$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0003a extends z {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ v f410a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ File f411b;

            C0003a(v vVar, File file) {
                this.f410a = vVar;
                this.f411b = file;
            }

            @Override // a6.z
            public long contentLength() {
                return this.f411b.length();
            }

            @Override // a6.z
            public v contentType() {
                return this.f410a;
            }

            @Override // a6.z
            public void writeTo(BufferedSink bufferedSink) {
                s5.h.f(bufferedSink, "sink");
                Source h6 = j0.h(this.f411b);
                try {
                    bufferedSink.O(h6);
                    p5.a.a(h6, null);
                } finally {
                }
            }
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static final class b extends z {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ v f412a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ okio.j f413b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ o0 f414c;

            b(v vVar, okio.j jVar, o0 o0Var) {
                this.f412a = vVar;
                this.f413b = jVar;
                this.f414c = o0Var;
            }

            @Override // a6.z
            public long contentLength() {
                Long c7 = this.f413b.metadata(this.f414c).c();
                if (c7 != null) {
                    return c7.longValue();
                }
                return -1L;
            }

            @Override // a6.z
            public v contentType() {
                return this.f412a;
            }

            @Override // a6.z
            public void writeTo(BufferedSink bufferedSink) {
                s5.h.f(bufferedSink, "sink");
                Source source = this.f413b.source(this.f414c);
                try {
                    bufferedSink.O(source);
                    p5.a.a(source, null);
                } finally {
                }
            }
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static final class c extends z {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ v f415a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ okio.f f416b;

            c(v vVar, okio.f fVar) {
                this.f415a = vVar;
                this.f416b = fVar;
            }

            @Override // a6.z
            public long contentLength() {
                return this.f416b.z();
            }

            @Override // a6.z
            public v contentType() {
                return this.f415a;
            }

            @Override // a6.z
            public void writeTo(BufferedSink bufferedSink) {
                s5.h.f(bufferedSink, "sink");
                bufferedSink.e0(this.f416b);
            }
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static final class d extends z {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ v f417a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ FileDescriptor f418b;

            d(v vVar, FileDescriptor fileDescriptor) {
                this.f417a = vVar;
                this.f418b = fileDescriptor;
            }

            @Override // a6.z
            public v contentType() {
                return this.f417a;
            }

            @Override // a6.z
            public boolean isOneShot() {
                return true;
            }

            @Override // a6.z
            public void writeTo(BufferedSink bufferedSink) {
                s5.h.f(bufferedSink, "sink");
                FileInputStream fileInputStream = new FileInputStream(this.f418b);
                try {
                    bufferedSink.a().O(j0.i(fileInputStream));
                    p5.a.a(fileInputStream, null);
                } finally {
                }
            }
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public static final class e extends z {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ v f419a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f420b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ byte[] f421c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f422d;

            e(v vVar, int i6, byte[] bArr, int i7) {
                this.f419a = vVar;
                this.f420b = i6;
                this.f421c = bArr;
                this.f422d = i7;
            }

            @Override // a6.z
            public long contentLength() {
                return this.f420b;
            }

            @Override // a6.z
            public v contentType() {
                return this.f419a;
            }

            @Override // a6.z
            public void writeTo(BufferedSink bufferedSink) {
                s5.h.f(bufferedSink, "sink");
                bufferedSink.write(this.f421c, this.f422d, this.f420b);
            }
        }

        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        public static /* synthetic */ z p(a aVar, v vVar, byte[] bArr, int i6, int i7, int i8, Object obj) {
            if ((i8 & 4) != 0) {
                i6 = 0;
            }
            if ((i8 & 8) != 0) {
                i7 = bArr.length;
            }
            return aVar.f(vVar, bArr, i6, i7);
        }

        public static /* synthetic */ z q(a aVar, okio.f fVar, v vVar, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                vVar = null;
            }
            return aVar.j(fVar, vVar);
        }

        public static /* synthetic */ z r(a aVar, byte[] bArr, v vVar, int i6, int i7, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                vVar = null;
            }
            if ((i8 & 2) != 0) {
                i6 = 0;
            }
            if ((i8 & 4) != 0) {
                i7 = bArr.length;
            }
            return aVar.o(bArr, vVar, i6, i7);
        }

        public final z a(v vVar, File file) {
            s5.h.f(file, "file");
            return g(file, vVar);
        }

        public final z b(v vVar, String str) {
            s5.h.f(str, "content");
            return i(str, vVar);
        }

        public final z c(v vVar, okio.f fVar) {
            s5.h.f(fVar, "content");
            return j(fVar, vVar);
        }

        public final z d(v vVar, byte[] bArr) {
            s5.h.f(bArr, "content");
            return p(this, vVar, bArr, 0, 0, 12, null);
        }

        public final z e(v vVar, byte[] bArr, int i6) {
            s5.h.f(bArr, "content");
            return p(this, vVar, bArr, i6, 0, 8, null);
        }

        public final z f(v vVar, byte[] bArr, int i6, int i7) {
            s5.h.f(bArr, "content");
            return o(bArr, vVar, i6, i7);
        }

        public final z g(File file, v vVar) {
            s5.h.f(file, "<this>");
            return new C0003a(vVar, file);
        }

        public final z h(FileDescriptor fileDescriptor, v vVar) {
            s5.h.f(fileDescriptor, "<this>");
            return new d(vVar, fileDescriptor);
        }

        public final z i(String str, v vVar) {
            s5.h.f(str, "<this>");
            g5.k chooseCharset = Internal.chooseCharset(vVar);
            Charset charset = (Charset) chooseCharset.a();
            v vVar2 = (v) chooseCharset.b();
            byte[] bytes = str.getBytes(charset);
            s5.h.e(bytes, "getBytes(...)");
            return o(bytes, vVar2, 0, bytes.length);
        }

        public final z j(okio.f fVar, v vVar) {
            s5.h.f(fVar, "<this>");
            return new c(vVar, fVar);
        }

        public final z k(o0 o0Var, okio.j jVar, v vVar) {
            s5.h.f(o0Var, "<this>");
            s5.h.f(jVar, "fileSystem");
            return new b(vVar, jVar, o0Var);
        }

        public final z l(byte[] bArr) {
            s5.h.f(bArr, "<this>");
            return r(this, bArr, null, 0, 0, 7, null);
        }

        public final z m(byte[] bArr, v vVar) {
            s5.h.f(bArr, "<this>");
            return r(this, bArr, vVar, 0, 0, 6, null);
        }

        public final z n(byte[] bArr, v vVar, int i6) {
            s5.h.f(bArr, "<this>");
            return r(this, bArr, vVar, i6, 0, 4, null);
        }

        public final z o(byte[] bArr, v vVar, int i6, int i7) {
            s5.h.f(bArr, "<this>");
            _UtilCommonKt.checkOffsetAndCount(bArr.length, i6, i7);
            return new e(vVar, i7, bArr, i6);
        }

        private a() {
        }
    }

    static {
        a aVar = new a(null);
        Companion = aVar;
        EMPTY = a.q(aVar, okio.f.f14178h, null, 1, null);
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final z create(@Nullable v vVar, @NotNull File file) {
        return Companion.a(vVar, file);
    }

    public long contentLength() {
        return -1L;
    }

    public abstract v contentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    @NotNull
    public final okio.f sha256() {
        okio.r a7 = okio.r.f14229f.a(j0.a());
        BufferedSink b7 = j0.b(a7);
        try {
            writeTo(b7);
            g5.r rVar = g5.r.f11914a;
            p5.a.a(b7, null);
            return a7.b();
        } finally {
        }
    }

    public abstract void writeTo(BufferedSink bufferedSink);

    @Deprecated
    @JvmStatic
    @NotNull
    public static final z create(@Nullable v vVar, @NotNull String str) {
        return Companion.b(vVar, str);
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final z create(@Nullable v vVar, @NotNull okio.f fVar) {
        return Companion.c(vVar, fVar);
    }

    @JvmStatic
    @NotNull
    @Deprecated
    @JvmOverloads
    public static final z create(@Nullable v vVar, @NotNull byte[] bArr) {
        return Companion.d(vVar, bArr);
    }

    @JvmStatic
    @NotNull
    @Deprecated
    @JvmOverloads
    public static final z create(@Nullable v vVar, @NotNull byte[] bArr, int i6) {
        return Companion.e(vVar, bArr, i6);
    }

    @JvmStatic
    @NotNull
    @Deprecated
    @JvmOverloads
    public static final z create(@Nullable v vVar, @NotNull byte[] bArr, int i6, int i7) {
        return Companion.f(vVar, bArr, i6, i7);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final z create(@NotNull File file, @Nullable v vVar) {
        return Companion.g(file, vVar);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final z create(@NotNull FileDescriptor fileDescriptor, @Nullable v vVar) {
        return Companion.h(fileDescriptor, vVar);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final z create(@NotNull String str, @Nullable v vVar) {
        return Companion.i(str, vVar);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final z create(@NotNull okio.f fVar, @Nullable v vVar) {
        return Companion.j(fVar, vVar);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final z create(@NotNull o0 o0Var, @NotNull okio.j jVar, @Nullable v vVar) {
        return Companion.k(o0Var, jVar, vVar);
    }

    @JvmStatic
    @JvmName
    @NotNull
    @JvmOverloads
    public static final z create(@NotNull byte[] bArr) {
        return Companion.l(bArr);
    }

    @JvmStatic
    @JvmName
    @NotNull
    @JvmOverloads
    public static final z create(@NotNull byte[] bArr, @Nullable v vVar) {
        return Companion.m(bArr, vVar);
    }

    @JvmStatic
    @JvmName
    @NotNull
    @JvmOverloads
    public static final z create(@NotNull byte[] bArr, @Nullable v vVar, int i6) {
        return Companion.n(bArr, vVar, i6);
    }

    @JvmStatic
    @JvmName
    @NotNull
    @JvmOverloads
    public static final z create(@NotNull byte[] bArr, @Nullable v vVar, int i6, int i7) {
        return Companion.o(bArr, vVar, i6, i7);
    }
}
