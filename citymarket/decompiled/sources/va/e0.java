package va;

import java.io.Closeable;
import java.io.InputStream;
import java.nio.charset.Charset;

/* loaded from: classes3.dex */
public abstract class e0 implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public static final a f34951a = new a(null);

    public static final class a {

        /* renamed from: va.e0$a$a, reason: collision with other inner class name */
        public static final class C0304a extends e0 {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ kb.h f34952b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ y f34953c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ long f34954d;

            C0304a(kb.h hVar, y yVar, long j10) {
                this.f34952b = hVar;
                this.f34953c = yVar;
                this.f34954d = j10;
            }

            @Override // va.e0
            public long c() {
                return this.f34954d;
            }

            @Override // va.e0
            public y d() {
                return this.f34953c;
            }

            @Override // va.e0
            public kb.h e() {
                return this.f34952b;
            }
        }

        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public static /* synthetic */ e0 c(a aVar, byte[] bArr, y yVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                yVar = null;
            }
            return aVar.b(bArr, yVar);
        }

        public final e0 a(kb.h hVar, y yVar, long j10) {
            aa.k.f(hVar, "$this$asResponseBody");
            return new C0304a(hVar, yVar, j10);
        }

        public final e0 b(byte[] bArr, y yVar) {
            aa.k.f(bArr, "$this$toResponseBody");
            return a(new kb.f().write(bArr), yVar, bArr.length);
        }
    }

    private final Charset b() {
        Charset c10;
        y d10 = d();
        return (d10 == null || (c10 = d10.c(ha.d.f28723b)) == null) ? ha.d.f28723b : c10;
    }

    public final InputStream a() {
        return e().V0();
    }

    public abstract long c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        wa.c.j(e());
    }

    public abstract y d();

    public abstract kb.h e();

    public final String f() {
        kb.h e10 = e();
        try {
            String k02 = e10.k0(wa.c.F(e10, b()));
            x9.c.a(e10, null);
            return k02;
        } finally {
        }
    }
}
