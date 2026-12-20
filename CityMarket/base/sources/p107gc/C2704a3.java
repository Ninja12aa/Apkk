package p107gc;

import java.io.Serializable;
import java.util.TreeMap;

/* JADX INFO: renamed from: gc.a3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2704a3 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TreeMap f28136a = new TreeMap();

    public C2704a3() {
    }

    public C2704a3(C2846y2 c2846y2, long j10, byte[] bArr, byte[] bArr2) {
        int i10;
        for (long j11 = 0; j11 < j10; j11++) {
            C2817t3 c2817t3 = c2846y2.f28518a;
            int i11 = c2817t3.f28428b;
            long j12 = j11 >> i11;
            long j13 = (1 << i11) - 1;
            int i12 = (int) (j11 & j13);
            C2728e3.b bVar = new C2728e3.b();
            bVar.f27945c = j12;
            bVar.f28221e = i12;
            C2728e3 c2728e3 = (C2728e3) bVar.a();
            int i13 = 1 << i11;
            int i14 = i13 - 1;
            if (i12 < i14) {
                if (((T2) this.f28136a.get(0)) == null || i12 == 0) {
                    this.f28136a.put(0, new T2(c2817t3, bArr, bArr2, c2728e3));
                }
                TreeMap treeMap = this.f28136a;
            }
            int i15 = 1;
            long j14 = j12;
            while (i15 < c2846y2.f28520c) {
                int i16 = (int) (j14 & j13);
                long j15 = j14 >> i11;
                C2728e3.b bVar2 = new C2728e3.b();
                bVar2.f27944b = i15;
                bVar2.f27945c = j15;
                bVar2.f28221e = i16;
                C2728e3 c2728e4 = (C2728e3) bVar2.a();
                if (i16 >= i14 || j11 == 0) {
                    i10 = i13;
                } else {
                    i11 = i11;
                    j15 = j15;
                    i10 = i13;
                    i14 = i14;
                    if ((j11 + 1) % ((long) Math.pow(i13, i15)) == 0) {
                        if (((T2) this.f28136a.get(Integer.valueOf(i15))) == null) {
                            this.f28136a.put(Integer.valueOf(i15), new T2(c2846y2.f28518a, bArr, bArr2, c2728e4));
                        }
                        Integer numValueOf = Integer.valueOf(i15);
                        Integer numValueOf2 = Integer.valueOf(i15);
                        TreeMap treeMap2 = this.f28136a;
                    }
                }
                i15++;
                i13 = i10;
                i11 = i11;
                j14 = j15;
                i14 = i14;
            }
        }
    }
}
