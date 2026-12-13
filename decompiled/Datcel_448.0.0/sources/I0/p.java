package I0;

import a1.H;
import a1.I;
import java.io.EOFException;
import java.util.Arrays;
import java.util.Objects;
import k1.C0905b;
import l1.C0968a;
import v0.AbstractC1341D;
import v0.C1371n;
import v0.C1372o;
import v0.InterfaceC1365h;
import y0.AbstractC1506a;
import y0.C1521p;

/* loaded from: classes.dex */
public final class p implements I {

    /* renamed from: f, reason: collision with root package name */
    public static final C1372o f3125f;

    /* renamed from: g, reason: collision with root package name */
    public static final C1372o f3126g;

    /* renamed from: a, reason: collision with root package name */
    public final I f3127a;

    /* renamed from: b, reason: collision with root package name */
    public final C1372o f3128b;

    /* renamed from: c, reason: collision with root package name */
    public C1372o f3129c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f3130d;

    /* renamed from: e, reason: collision with root package name */
    public int f3131e;

    static {
        C1371n c1371n = new C1371n();
        c1371n.m = AbstractC1341D.n("application/id3");
        f3125f = new C1372o(c1371n);
        C1371n c1371n2 = new C1371n();
        c1371n2.m = AbstractC1341D.n("application/x-emsg");
        f3126g = new C1372o(c1371n2);
    }

    public p(I i9, int i10) {
        this.f3127a = i9;
        if (i10 == 1) {
            this.f3128b = f3125f;
        } else {
            if (i10 != 3) {
                throw new IllegalArgumentException(h.e.i(i10, "Unknown metadataType: "));
            }
            this.f3128b = f3126g;
        }
        this.f3130d = new byte[0];
        this.f3131e = 0;
    }

    @Override // a1.I
    public final int a(InterfaceC1365h interfaceC1365h, int i9, boolean z8) {
        int i10 = this.f3131e + i9;
        byte[] bArr = this.f3130d;
        if (bArr.length < i10) {
            this.f3130d = Arrays.copyOf(bArr, (i10 / 2) + i10);
        }
        int read = interfaceC1365h.read(this.f3130d, this.f3131e, i9);
        if (read != -1) {
            this.f3131e += read;
            return read;
        }
        if (z8) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // a1.I
    public final void b(long j9, int i9, int i10, int i11, H h9) {
        this.f3129c.getClass();
        int i12 = this.f3131e - i11;
        C1521p c1521p = new C1521p(Arrays.copyOfRange(this.f3130d, i12 - i10, i12));
        byte[] bArr = this.f3130d;
        System.arraycopy(bArr, i12, bArr, 0, i11);
        this.f3131e = i11;
        String str = this.f3129c.f16970n;
        C1372o c1372o = this.f3128b;
        if (!Objects.equals(str, c1372o.f16970n)) {
            if (!"application/x-emsg".equals(this.f3129c.f16970n)) {
                AbstractC1506a.A("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.f3129c.f16970n);
                return;
            }
            C0968a E8 = C0905b.E(c1521p);
            C1372o a2 = E8.a();
            String str2 = c1372o.f16970n;
            if (a2 == null || !Objects.equals(str2, a2.f16970n)) {
                AbstractC1506a.A("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str2 + " but actual wrapped format: " + E8.a());
                return;
            }
            byte[] b9 = E8.b();
            b9.getClass();
            c1521p = new C1521p(b9);
        }
        int a4 = c1521p.a();
        I i13 = this.f3127a;
        i13.d(c1521p, a4, 0);
        i13.b(j9, i9, a4, 0, h9);
    }

    @Override // a1.I
    public final void c(C1372o c1372o) {
        this.f3129c = c1372o;
        this.f3127a.c(this.f3128b);
    }

    @Override // a1.I
    public final void d(C1521p c1521p, int i9, int i10) {
        int i11 = this.f3131e + i9;
        byte[] bArr = this.f3130d;
        if (bArr.length < i11) {
            this.f3130d = Arrays.copyOf(bArr, (i11 / 2) + i11);
        }
        c1521p.i(this.f3130d, this.f3131e, i9);
        this.f3131e += i9;
    }
}
