package hd;

import com.google.common.primitives.UnsignedBytes;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private int f28853a;

    /* renamed from: b, reason: collision with root package name */
    private int f28854b;

    /* renamed from: c, reason: collision with root package name */
    private int f28855c;

    /* renamed from: d, reason: collision with root package name */
    private short[][][] f28856d;

    /* renamed from: e, reason: collision with root package name */
    private short[][][] f28857e;

    /* renamed from: f, reason: collision with root package name */
    private short[][] f28858f;

    /* renamed from: g, reason: collision with root package name */
    private short[] f28859g;

    public a(byte b10, byte b11, short[][][] sArr, short[][][] sArr2, short[][] sArr3, short[] sArr4) {
        int i10 = b10 & UnsignedBytes.MAX_VALUE;
        this.f28853a = i10;
        int i11 = b11 & UnsignedBytes.MAX_VALUE;
        this.f28854b = i11;
        this.f28855c = i11 - i10;
        this.f28856d = sArr;
        this.f28857e = sArr2;
        this.f28858f = sArr3;
        this.f28859g = sArr4;
    }

    public short[][][] a() {
        return this.f28856d;
    }

    public short[][][] b() {
        return this.f28857e;
    }

    public short[] c() {
        return this.f28859g;
    }

    public short[][] d() {
        return this.f28858f;
    }

    public int e() {
        return this.f28855c;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f28853a == aVar.f() && this.f28854b == aVar.g() && this.f28855c == aVar.e() && id.a.k(this.f28856d, aVar.a()) && id.a.k(this.f28857e, aVar.b()) && id.a.j(this.f28858f, aVar.d()) && id.a.i(this.f28859g, aVar.c());
    }

    public int f() {
        return this.f28853a;
    }

    public int g() {
        return this.f28854b;
    }

    public int hashCode() {
        return (((((((((((this.f28853a * 37) + this.f28854b) * 37) + this.f28855c) * 37) + xd.a.p(this.f28856d)) * 37) + xd.a.p(this.f28857e)) * 37) + xd.a.o(this.f28858f)) * 37) + xd.a.n(this.f28859g);
    }
}
