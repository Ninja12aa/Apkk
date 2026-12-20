package rd;

import cd.e;
import cd.f;
import java.io.IOException;
import java.security.PrivateKey;
import java.util.Arrays;
import nc.u0;

/* loaded from: classes3.dex */
public class a implements PrivateKey {

    /* renamed from: a, reason: collision with root package name */
    private short[][] f33502a;

    /* renamed from: b, reason: collision with root package name */
    private short[] f33503b;

    /* renamed from: c, reason: collision with root package name */
    private short[][] f33504c;

    /* renamed from: d, reason: collision with root package name */
    private short[] f33505d;

    /* renamed from: e, reason: collision with root package name */
    private hd.a[] f33506e;

    /* renamed from: f, reason: collision with root package name */
    private int[] f33507f;

    public a(vd.a aVar) {
        this(aVar.c(), aVar.a(), aVar.d(), aVar.b(), aVar.f(), aVar.e());
    }

    public short[] a() {
        return this.f33503b;
    }

    public short[] b() {
        return this.f33505d;
    }

    public short[][] c() {
        return this.f33502a;
    }

    public short[][] d() {
        return this.f33504c;
    }

    public hd.a[] e() {
        return this.f33506e;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        boolean z10 = id.a.j(this.f33502a, aVar.c()) && id.a.j(this.f33504c, aVar.d()) && id.a.i(this.f33503b, aVar.a()) && id.a.i(this.f33505d, aVar.b()) && Arrays.equals(this.f33507f, aVar.f());
        if (this.f33506e.length != aVar.e().length) {
            return false;
        }
        for (int length = this.f33506e.length - 1; length >= 0; length--) {
            z10 &= this.f33506e[length].equals(aVar.e()[length]);
        }
        return z10;
    }

    public int[] f() {
        return this.f33507f;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Rainbow";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new sc.b(new tc.a(e.f5961a, u0.f32026a), new f(this.f33502a, this.f33503b, this.f33504c, this.f33505d, this.f33507f, this.f33506e)).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        int length = (((((((((this.f33506e.length * 37) + xd.a.o(this.f33502a)) * 37) + xd.a.n(this.f33503b)) * 37) + xd.a.o(this.f33504c)) * 37) + xd.a.n(this.f33505d)) * 37) + xd.a.m(this.f33507f);
        for (int length2 = this.f33506e.length - 1; length2 >= 0; length2--) {
            length = (length * 37) + this.f33506e[length2].hashCode();
        }
        return length;
    }

    public a(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, hd.a[] aVarArr) {
        this.f33502a = sArr;
        this.f33503b = sArr2;
        this.f33504c = sArr3;
        this.f33505d = sArr4;
        this.f33507f = iArr;
        this.f33506e = aVarArr;
    }
}
