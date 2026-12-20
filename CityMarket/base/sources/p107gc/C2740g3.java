package p107gc;

/* JADX INFO: renamed from: gc.g3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2740g3 {
    public static Y2 a(Z0 z10, C2780n1 c2780n1, l5 l5Var) {
        double d10;
        int i10;
        int i11;
        int i12;
        long j10;
        int i13;
        int iCeil = z10.f28106a.f28311d;
        byte[][] bArrP = C2852z2.p(c2780n1.f28353a);
        Y2[] y2Arr = new Y2[bArrP.length];
        for (int i14 = 0; i14 < bArrP.length; i14++) {
            y2Arr[i14] = new Y2(0, bArrP[i14]);
        }
        l5.b bVar = new l5.b();
        bVar.f27944b = l5Var.f27939a;
        bVar.f27945c = l5Var.f27940b;
        bVar.f28333e = l5Var.f28330e;
        bVar.f28334f = 0;
        bVar.f28335g = l5Var.f28332g;
        bVar.f27946d = l5Var.f27942d;
        Q1 q1A = bVar.a();
        while (true) {
            l5 l5Var2 = (l5) q1A;
            if (iCeil <= 1) {
                return y2Arr[0];
            }
            int i15 = 0;
            while (true) {
                d10 = iCeil / 2;
                int iFloor = (int) Math.floor(d10);
                i10 = l5Var2.f27942d;
                i11 = l5Var2.f28331f;
                i12 = l5Var2.f28330e;
                j10 = l5Var2.f27940b;
                i13 = l5Var2.f27939a;
                if (i15 >= iFloor) {
                    break;
                }
                l5.b bVar2 = new l5.b();
                bVar2.f27944b = i13;
                bVar2.f27945c = j10;
                bVar2.f28333e = i12;
                bVar2.f28334f = i11;
                bVar2.f28335g = i15;
                bVar2.f27946d = i10;
                l5Var2 = (l5) bVar2.a();
                int i16 = i15 * 2;
                y2Arr[i15] = b(z10, y2Arr[i16], y2Arr[i16 + 1], l5Var2);
                i15++;
            }
            if (iCeil % 2 == 1) {
                y2Arr[(int) Math.floor(d10)] = y2Arr[iCeil - 1];
            }
            iCeil = (int) Math.ceil(((double) iCeil) / 2.0d);
            l5.b bVar3 = new l5.b();
            bVar3.f27944b = i13;
            bVar3.f27945c = j10;
            bVar3.f28333e = i12;
            bVar3.f28334f = i11 + 1;
            bVar3.f28335g = l5Var2.f28332g;
            bVar3.f27946d = i10;
            q1A = bVar3.a();
        }
    }

    public static Y2 b(Z0 z10, Y2 y10, Y2 y11, Q1 q10) {
        if (y10 == null) {
            throw new NullPointerException("left == null");
        }
        if (y11 == null) {
            throw new NullPointerException("right == null");
        }
        int i10 = y11.f28102a;
        int i11 = y10.f28102a;
        if (i11 != i10) {
            throw new IllegalStateException("height of both nodes must be equal");
        }
        byte[] bArrO = C2852z2.o(z10.f28109d);
        if (q10 instanceof l5) {
            l5 l5Var = (l5) q10;
            l5.b bVar = new l5.b();
            bVar.f27944b = l5Var.f27939a;
            bVar.f27945c = l5Var.f27940b;
            bVar.f28333e = l5Var.f28330e;
            bVar.f28334f = l5Var.f28331f;
            bVar.f28335g = l5Var.f28332g;
            bVar.f27946d = 0;
            q10 = (l5) bVar.a();
        } else if (q10 instanceof D) {
            D d10 = (D) q10;
            D.b bVar2 = new D.b();
            bVar2.f27944b = d10.f27939a;
            bVar2.f27945c = d10.f27940b;
            bVar2.f27651e = d10.f27649e;
            bVar2.f27652f = d10.f27650f;
            bVar2.f27946d = 0;
            q10 = (D) bVar2.a();
        }
        byte[] bArrA = q10.a();
        e5 e5Var = z10.f28107b;
        byte[] bArrB = e5Var.b(bArrO, bArrA);
        if (q10 instanceof l5) {
            l5 l5Var2 = (l5) q10;
            l5.b bVar3 = new l5.b();
            bVar3.f27944b = l5Var2.f27939a;
            bVar3.f27945c = l5Var2.f27940b;
            bVar3.f28333e = l5Var2.f28330e;
            bVar3.f28334f = l5Var2.f28331f;
            bVar3.f28335g = l5Var2.f28332g;
            bVar3.f27946d = 1;
            q10 = (l5) bVar3.a();
        } else if (q10 instanceof D) {
            D d11 = (D) q10;
            D.b bVar4 = new D.b();
            bVar4.f27944b = d11.f27939a;
            bVar4.f27945c = d11.f27940b;
            bVar4.f27651e = d11.f27649e;
            bVar4.f27652f = d11.f27650f;
            bVar4.f27946d = 1;
            q10 = (D) bVar4.a();
        }
        byte[] bArrB2 = e5Var.b(bArrO, q10.a());
        if (q10 instanceof l5) {
            l5 l5Var3 = (l5) q10;
            l5.b bVar5 = new l5.b();
            bVar5.f27944b = l5Var3.f27939a;
            bVar5.f27945c = l5Var3.f27940b;
            bVar5.f28333e = l5Var3.f28330e;
            bVar5.f28334f = l5Var3.f28331f;
            bVar5.f28335g = l5Var3.f28332g;
            bVar5.f27946d = 2;
            q10 = (l5) bVar5.a();
        } else if (q10 instanceof D) {
            D d12 = (D) q10;
            D.b bVar6 = new D.b();
            bVar6.f27944b = d12.f27939a;
            bVar6.f27945c = d12.f27940b;
            bVar6.f27651e = d12.f27649e;
            bVar6.f27652f = d12.f27650f;
            bVar6.f27946d = 2;
            q10 = (D) bVar6.a();
        }
        byte[] bArrB3 = e5Var.b(bArrO, q10.a());
        int i12 = z10.f28106a.f28309b;
        int i13 = i12 * 2;
        byte[] bArr = new byte[i13];
        for (int i14 = 0; i14 < i12; i14++) {
            bArr[i14] = (byte) (C2852z2.o(y10.f28103b)[i14] ^ bArrB2[i14]);
        }
        for (int i15 = 0; i15 < i12; i15++) {
            bArr[i15 + i12] = (byte) (C2852z2.o(y11.f28103b)[i15] ^ bArrB3[i15]);
        }
        int length = bArrB.length;
        int i16 = e5Var.f28228b;
        if (length != i16) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (i13 == i16 * 2) {
            return new Y2(i11, e5Var.a(bArrB, 1, bArr));
        }
        throw new IllegalArgumentException("wrong in length");
    }
}
