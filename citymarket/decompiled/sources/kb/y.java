package kb;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class y {

    /* renamed from: h, reason: collision with root package name */
    public static final a f30285h = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f30286a;

    /* renamed from: b, reason: collision with root package name */
    public int f30287b;

    /* renamed from: c, reason: collision with root package name */
    public int f30288c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f30289d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f30290e;

    /* renamed from: f, reason: collision with root package name */
    public y f30291f;

    /* renamed from: g, reason: collision with root package name */
    public y f30292g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public y() {
        this.f30286a = new byte[8192];
        this.f30290e = true;
        this.f30289d = false;
    }

    public final void a() {
        y yVar = this.f30292g;
        int i10 = 0;
        if (!(yVar != this)) {
            throw new IllegalStateException("cannot compact".toString());
        }
        aa.k.c(yVar);
        if (yVar.f30290e) {
            int i11 = this.f30288c - this.f30287b;
            y yVar2 = this.f30292g;
            aa.k.c(yVar2);
            int i12 = 8192 - yVar2.f30288c;
            y yVar3 = this.f30292g;
            aa.k.c(yVar3);
            if (!yVar3.f30289d) {
                y yVar4 = this.f30292g;
                aa.k.c(yVar4);
                i10 = yVar4.f30287b;
            }
            if (i11 > i12 + i10) {
                return;
            }
            y yVar5 = this.f30292g;
            aa.k.c(yVar5);
            g(yVar5, i11);
            b();
            z.b(this);
        }
    }

    public final y b() {
        y yVar = this.f30291f;
        if (yVar == this) {
            yVar = null;
        }
        y yVar2 = this.f30292g;
        aa.k.c(yVar2);
        yVar2.f30291f = this.f30291f;
        y yVar3 = this.f30291f;
        aa.k.c(yVar3);
        yVar3.f30292g = this.f30292g;
        this.f30291f = null;
        this.f30292g = null;
        return yVar;
    }

    public final y c(y yVar) {
        aa.k.f(yVar, "segment");
        yVar.f30292g = this;
        yVar.f30291f = this.f30291f;
        y yVar2 = this.f30291f;
        aa.k.c(yVar2);
        yVar2.f30292g = yVar;
        this.f30291f = yVar;
        return yVar;
    }

    public final y d() {
        this.f30289d = true;
        return new y(this.f30286a, this.f30287b, this.f30288c, true, false);
    }

    public final y e(int i10) {
        y c10;
        if (!(i10 > 0 && i10 <= this.f30288c - this.f30287b)) {
            throw new IllegalArgumentException("byteCount out of range".toString());
        }
        if (i10 >= 1024) {
            c10 = d();
        } else {
            c10 = z.c();
            byte[] bArr = this.f30286a;
            byte[] bArr2 = c10.f30286a;
            int i11 = this.f30287b;
            o9.j.e(bArr, bArr2, 0, i11, i11 + i10, 2, null);
        }
        c10.f30288c = c10.f30287b + i10;
        this.f30287b += i10;
        y yVar = this.f30292g;
        aa.k.c(yVar);
        yVar.c(c10);
        return c10;
    }

    public final y f() {
        byte[] bArr = this.f30286a;
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        aa.k.e(copyOf, "java.util.Arrays.copyOf(this, size)");
        return new y(copyOf, this.f30287b, this.f30288c, false, true);
    }

    public final void g(y yVar, int i10) {
        aa.k.f(yVar, "sink");
        if (!yVar.f30290e) {
            throw new IllegalStateException("only owner can write".toString());
        }
        int i11 = yVar.f30288c;
        if (i11 + i10 > 8192) {
            if (yVar.f30289d) {
                throw new IllegalArgumentException();
            }
            int i12 = yVar.f30287b;
            if ((i11 + i10) - i12 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = yVar.f30286a;
            o9.j.e(bArr, bArr, 0, i12, i11, 2, null);
            yVar.f30288c -= yVar.f30287b;
            yVar.f30287b = 0;
        }
        byte[] bArr2 = this.f30286a;
        byte[] bArr3 = yVar.f30286a;
        int i13 = yVar.f30288c;
        int i14 = this.f30287b;
        o9.j.c(bArr2, bArr3, i13, i14, i14 + i10);
        yVar.f30288c += i10;
        this.f30287b += i10;
    }

    public y(byte[] bArr, int i10, int i11, boolean z10, boolean z11) {
        aa.k.f(bArr, "data");
        this.f30286a = bArr;
        this.f30287b = i10;
        this.f30288c = i11;
        this.f30289d = z10;
        this.f30290e = z11;
    }
}
