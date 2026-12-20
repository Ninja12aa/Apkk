package rd;

import cd.e;
import cd.g;
import java.security.PublicKey;
import nc.u0;

/* loaded from: classes3.dex */
public class b implements PublicKey {

    /* renamed from: a, reason: collision with root package name */
    private short[][] f33508a;

    /* renamed from: b, reason: collision with root package name */
    private short[][] f33509b;

    /* renamed from: c, reason: collision with root package name */
    private short[] f33510c;

    /* renamed from: d, reason: collision with root package name */
    private int f33511d;

    public b(int i10, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.f33511d = i10;
        this.f33508a = sArr;
        this.f33509b = sArr2;
        this.f33510c = sArr3;
    }

    public short[][] a() {
        return this.f33508a;
    }

    public short[] b() {
        return xd.a.e(this.f33510c);
    }

    public short[][] c() {
        short[][] sArr = new short[this.f33509b.length][];
        int i10 = 0;
        while (true) {
            short[][] sArr2 = this.f33509b;
            if (i10 == sArr2.length) {
                return sArr;
            }
            sArr[i10] = xd.a.e(sArr2[i10]);
            i10++;
        }
    }

    public int d() {
        return this.f33511d;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f33511d == bVar.d() && id.a.j(this.f33508a, bVar.a()) && id.a.j(this.f33509b, bVar.c()) && id.a.i(this.f33510c, bVar.b());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Rainbow";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return td.a.a(new tc.a(e.f5961a, u0.f32026a), new g(this.f33511d, this.f33508a, this.f33509b, this.f33510c));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return (((((this.f33511d * 37) + xd.a.o(this.f33508a)) * 37) + xd.a.o(this.f33509b)) * 37) + xd.a.n(this.f33510c);
    }

    public b(vd.b bVar) {
        this(bVar.d(), bVar.a(), bVar.c(), bVar.b());
    }
}
