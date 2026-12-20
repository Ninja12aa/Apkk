package cd;

import nc.a1;
import nc.o;
import nc.s;
import nc.t;
import nc.w0;

/* loaded from: classes3.dex */
public class f extends nc.m {

    /* renamed from: a, reason: collision with root package name */
    private nc.k f5987a;

    /* renamed from: b, reason: collision with root package name */
    private nc.n f5988b;

    /* renamed from: c, reason: collision with root package name */
    private byte[][] f5989c;

    /* renamed from: d, reason: collision with root package name */
    private byte[] f5990d;

    /* renamed from: e, reason: collision with root package name */
    private byte[][] f5991e;

    /* renamed from: f, reason: collision with root package name */
    private byte[] f5992f;

    /* renamed from: g, reason: collision with root package name */
    private byte[] f5993g;

    /* renamed from: h, reason: collision with root package name */
    private hd.a[] f5994h;

    private f(t tVar) {
        int i10 = 0;
        if (tVar.D(0) instanceof nc.k) {
            this.f5987a = nc.k.C(tVar.D(0));
        } else {
            this.f5988b = nc.n.J(tVar.D(0));
        }
        t tVar2 = (t) tVar.D(1);
        this.f5989c = new byte[tVar2.size()][];
        for (int i11 = 0; i11 < tVar2.size(); i11++) {
            this.f5989c[i11] = ((o) tVar2.D(i11)).E();
        }
        this.f5990d = ((o) ((t) tVar.D(2)).D(0)).E();
        t tVar3 = (t) tVar.D(3);
        this.f5991e = new byte[tVar3.size()][];
        for (int i12 = 0; i12 < tVar3.size(); i12++) {
            this.f5991e[i12] = ((o) tVar3.D(i12)).E();
        }
        this.f5992f = ((o) ((t) tVar.D(4)).D(0)).E();
        this.f5993g = ((o) ((t) tVar.D(5)).D(0)).E();
        t tVar4 = (t) tVar.D(6);
        byte[][][][] bArr = new byte[tVar4.size()][][][];
        byte[][][][] bArr2 = new byte[tVar4.size()][][][];
        byte[][][] bArr3 = new byte[tVar4.size()][][];
        byte[][] bArr4 = new byte[tVar4.size()][];
        int i13 = 0;
        while (i13 < tVar4.size()) {
            t tVar5 = (t) tVar4.D(i13);
            t tVar6 = (t) tVar5.D(i10);
            bArr[i13] = new byte[tVar6.size()][][];
            for (int i14 = 0; i14 < tVar6.size(); i14++) {
                t tVar7 = (t) tVar6.D(i14);
                bArr[i13][i14] = new byte[tVar7.size()][];
                for (int i15 = 0; i15 < tVar7.size(); i15++) {
                    bArr[i13][i14][i15] = ((o) tVar7.D(i15)).E();
                }
            }
            t tVar8 = (t) tVar5.D(1);
            bArr2[i13] = new byte[tVar8.size()][][];
            for (int i16 = 0; i16 < tVar8.size(); i16++) {
                t tVar9 = (t) tVar8.D(i16);
                bArr2[i13][i16] = new byte[tVar9.size()][];
                for (int i17 = 0; i17 < tVar9.size(); i17++) {
                    bArr2[i13][i16][i17] = ((o) tVar9.D(i17)).E();
                }
            }
            t tVar10 = (t) tVar5.D(2);
            bArr3[i13] = new byte[tVar10.size()][];
            for (int i18 = 0; i18 < tVar10.size(); i18++) {
                bArr3[i13][i18] = ((o) tVar10.D(i18)).E();
            }
            bArr4[i13] = ((o) tVar5.D(3)).E();
            i13++;
            i10 = 0;
        }
        int length = this.f5993g.length - 1;
        this.f5994h = new hd.a[length];
        int i19 = 0;
        while (i19 < length) {
            byte[] bArr5 = this.f5993g;
            int i20 = i19 + 1;
            this.f5994h[i19] = new hd.a(bArr5[i19], bArr5[i20], id.a.f(bArr[i19]), id.a.f(bArr2[i19]), id.a.d(bArr3[i19]), id.a.b(bArr4[i19]));
            i19 = i20;
        }
    }

    public static f w(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(t.C(obj));
        }
        return null;
    }

    public int[] A() {
        return id.a.g(this.f5993g);
    }

    @Override // nc.m, nc.d
    public s m() {
        nc.e eVar = new nc.e();
        nc.d dVar = this.f5987a;
        if (dVar == null) {
            dVar = this.f5988b;
        }
        eVar.a(dVar);
        nc.e eVar2 = new nc.e();
        int i10 = 0;
        while (true) {
            byte[][] bArr = this.f5989c;
            if (i10 >= bArr.length) {
                break;
            }
            eVar2.a(new w0(bArr[i10]));
            i10++;
        }
        eVar.a(new a1(eVar2));
        nc.e eVar3 = new nc.e();
        eVar3.a(new w0(this.f5990d));
        eVar.a(new a1(eVar3));
        nc.e eVar4 = new nc.e();
        int i11 = 0;
        while (true) {
            byte[][] bArr2 = this.f5991e;
            if (i11 >= bArr2.length) {
                break;
            }
            eVar4.a(new w0(bArr2[i11]));
            i11++;
        }
        eVar.a(new a1(eVar4));
        nc.e eVar5 = new nc.e();
        eVar5.a(new w0(this.f5992f));
        eVar.a(new a1(eVar5));
        nc.e eVar6 = new nc.e();
        eVar6.a(new w0(this.f5993g));
        eVar.a(new a1(eVar6));
        nc.e eVar7 = new nc.e();
        for (int i12 = 0; i12 < this.f5994h.length; i12++) {
            nc.e eVar8 = new nc.e();
            byte[][][] e10 = id.a.e(this.f5994h[i12].a());
            nc.e eVar9 = new nc.e();
            for (byte[][] bArr3 : e10) {
                nc.e eVar10 = new nc.e();
                int i13 = 0;
                while (true) {
                    if (i13 < bArr3.length) {
                        eVar10.a(new w0(bArr3[i13]));
                        i13++;
                    }
                }
                eVar9.a(new a1(eVar10));
            }
            eVar8.a(new a1(eVar9));
            byte[][][] e11 = id.a.e(this.f5994h[i12].b());
            nc.e eVar11 = new nc.e();
            for (byte[][] bArr4 : e11) {
                nc.e eVar12 = new nc.e();
                int i14 = 0;
                while (true) {
                    if (i14 < bArr4.length) {
                        eVar12.a(new w0(bArr4[i14]));
                        i14++;
                    }
                }
                eVar11.a(new a1(eVar12));
            }
            eVar8.a(new a1(eVar11));
            byte[][] c10 = id.a.c(this.f5994h[i12].d());
            nc.e eVar13 = new nc.e();
            for (byte[] bArr5 : c10) {
                eVar13.a(new w0(bArr5));
            }
            eVar8.a(new a1(eVar13));
            eVar8.a(new w0(id.a.a(this.f5994h[i12].c())));
            eVar7.a(new a1(eVar8));
        }
        eVar.a(new a1(eVar7));
        return new a1(eVar);
    }

    public short[] u() {
        return id.a.b(this.f5990d);
    }

    public short[] v() {
        return id.a.b(this.f5992f);
    }

    public short[][] x() {
        return id.a.d(this.f5989c);
    }

    public short[][] y() {
        return id.a.d(this.f5991e);
    }

    public hd.a[] z() {
        return this.f5994h;
    }

    public f(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, hd.a[] aVarArr) {
        this.f5987a = new nc.k(1L);
        this.f5989c = id.a.c(sArr);
        this.f5990d = id.a.a(sArr2);
        this.f5991e = id.a.c(sArr3);
        this.f5992f = id.a.a(sArr4);
        this.f5993g = id.a.h(iArr);
        this.f5994h = aVarArr;
    }
}
