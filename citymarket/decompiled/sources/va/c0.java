package va;

import java.nio.charset.Charset;

/* loaded from: classes3.dex */
public abstract class c0 {

    /* renamed from: a, reason: collision with root package name */
    public static final a f34895a = new a(null);

    public static final class a {

        /* renamed from: va.c0$a$a, reason: collision with other inner class name */
        public static final class C0303a extends c0 {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ byte[] f34896b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ y f34897c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f34898d;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f34899e;

            C0303a(byte[] bArr, y yVar, int i10, int i11) {
                this.f34896b = bArr;
                this.f34897c = yVar;
                this.f34898d = i10;
                this.f34899e = i11;
            }

            @Override // va.c0
            public long a() {
                return this.f34898d;
            }

            @Override // va.c0
            public y b() {
                return this.f34897c;
            }

            @Override // va.c0
            public void f(kb.g gVar) {
                aa.k.f(gVar, "sink");
                gVar.write(this.f34896b, this.f34899e, this.f34898d);
            }
        }

        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public static /* synthetic */ c0 c(a aVar, byte[] bArr, y yVar, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                yVar = null;
            }
            if ((i12 & 2) != 0) {
                i10 = 0;
            }
            if ((i12 & 4) != 0) {
                i11 = bArr.length;
            }
            return aVar.b(bArr, yVar, i10, i11);
        }

        public final c0 a(String str, y yVar) {
            aa.k.f(str, "$this$toRequestBody");
            Charset charset = ha.d.f28723b;
            if (yVar != null) {
                Charset d10 = y.d(yVar, null, 1, null);
                if (d10 == null) {
                    yVar = y.f35145g.b(yVar + "; charset=utf-8");
                } else {
                    charset = d10;
                }
            }
            byte[] bytes = str.getBytes(charset);
            aa.k.e(bytes, "(this as java.lang.String).getBytes(charset)");
            return b(bytes, yVar, 0, bytes.length);
        }

        public final c0 b(byte[] bArr, y yVar, int i10, int i11) {
            aa.k.f(bArr, "$this$toRequestBody");
            wa.c.i(bArr.length, i10, i11);
            return new C0303a(bArr, yVar, i11, i10);
        }
    }

    public static final c0 c(String str, y yVar) {
        return f34895a.a(str, yVar);
    }

    public abstract long a();

    public abstract y b();

    public boolean d() {
        return false;
    }

    public boolean e() {
        return false;
    }

    public abstract void f(kb.g gVar);
}
