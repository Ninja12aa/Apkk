package c6;

import D6.i;
import E.f;
import E2.e;
import R2.C;
import V5.c;
import V5.k;
import V5.m;
import V5.n;
import V5.o;
import Z5.b;
import androidx.lifecycle.G;
import e6.C0686a;
import e6.C0687b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/* renamed from: c6.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0540a implements k {

    /* renamed from: b, reason: collision with root package name */
    public static final o[] f9849b = new o[0];

    /* renamed from: a, reason: collision with root package name */
    public final G f9850a = new G(7);

    /* JADX WARN: Code restructure failed: missing block: B:105:0x0208, code lost:
    
        if (java.lang.Math.abs(r1.d0(r3, r9).f11676c - r1.d0(r10, r9).f11676c) <= java.lang.Math.abs(r1.d0(r3, r5).f11676c - r1.d0(r10, r5).f11676c)) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02d0, code lost:
    
        if ((java.lang.Math.abs(r7 - r1.d0(r3, r13).f11676c) + java.lang.Math.abs(r5 - r1.d0(r10, r13).f11676c)) <= (java.lang.Math.abs(r7 - r1.d0(r3, r11).f11676c) + java.lang.Math.abs(r5 - r1.d0(r10, r11).f11676c))) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0228  */
    @Override // V5.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m b(C c3, EnumMap enumMap) {
        o oVar;
        o oVar2;
        o oVar3;
        b a02;
        o[] oVarArr;
        i iVar;
        o oVar4;
        int i9;
        int i10;
        G g2 = this.f9850a;
        boolean z8 = false;
        if (enumMap == null || !enumMap.containsKey(c.f7057a)) {
            b5.m mVar = new b5.m(c3.j());
            o[] b9 = ((f) mVar.f9452c).b();
            o oVar5 = b9[0];
            o oVar6 = b9[1];
            o oVar7 = b9[2];
            o oVar8 = b9[3];
            ArrayList arrayList = new ArrayList(4);
            arrayList.add(mVar.d0(oVar5, oVar6));
            arrayList.add(mVar.d0(oVar5, oVar7));
            arrayList.add(mVar.d0(oVar6, oVar8));
            arrayList.add(mVar.d0(oVar7, oVar8));
            Collections.sort(arrayList, new C0687b());
            C0686a c0686a = (C0686a) arrayList.get(0);
            C0686a c0686a2 = (C0686a) arrayList.get(1);
            HashMap hashMap = new HashMap();
            b5.m.P(hashMap, c0686a.f11674a);
            b5.m.P(hashMap, c0686a.f11675b);
            b5.m.P(hashMap, c0686a2.f11674a);
            b5.m.P(hashMap, c0686a2.f11675b);
            o oVar9 = null;
            o oVar10 = null;
            o oVar11 = null;
            for (Map.Entry entry : hashMap.entrySet()) {
                o oVar12 = (o) entry.getKey();
                boolean z9 = z8;
                if (((Integer) entry.getValue()).intValue() == 2) {
                    oVar10 = oVar12;
                } else if (oVar9 == null) {
                    oVar9 = oVar12;
                } else {
                    oVar11 = oVar12;
                }
                z8 = z9;
            }
            boolean z10 = z8;
            if (oVar9 == null || oVar10 == null || oVar11 == null) {
                throw V5.i.f7080c;
            }
            o[] oVarArr2 = {oVar9, oVar10, oVar11};
            o.b(oVarArr2);
            o oVar13 = oVarArr2[z10 ? 1 : 0];
            o oVar14 = oVarArr2[1];
            o oVar15 = oVarArr2[2];
            if (hashMap.containsKey(oVar5)) {
                oVar5 = !hashMap.containsKey(oVar6) ? oVar6 : !hashMap.containsKey(oVar7) ? oVar7 : oVar8;
            }
            C0686a d0 = mVar.d0(oVar15, oVar5);
            C0686a d02 = mVar.d0(oVar13, oVar5);
            int i11 = d0.f11676c;
            if ((i11 & 1) == 1) {
                i11++;
            }
            int i12 = i11 + 2;
            int i13 = d02.f11676c;
            if ((i13 & 1) == 1) {
                i13++;
            }
            int i14 = i13 + 2;
            int i15 = i12 * 4;
            int i16 = i14 * 7;
            float f9 = oVar5.f7105b;
            float f10 = oVar5.f7104a;
            float f11 = oVar15.f7105b;
            float f12 = oVar15.f7104a;
            float f13 = oVar13.f7105b;
            float f14 = oVar13.f7104a;
            if (i15 >= i16 || i14 * 4 >= i12 * 7) {
                oVar = oVar15;
                oVar2 = oVar13;
                oVar3 = oVar14;
                float L8 = b5.m.L(oVar3, oVar2) / i12;
                float H8 = e.H(o.a(oVar, oVar5));
                o oVar16 = new o((((f10 - f12) / H8) * L8) + f10, (L8 * ((f9 - f11) / H8)) + f9);
                float H9 = e.H(o.a(oVar3, oVar)) / i14;
                float H10 = e.H(o.a(oVar2, oVar5));
                o oVar17 = new o((((f10 - f14) / H10) * H9) + f10, (H9 * ((f9 - f13) / H10)) + f9);
                if (mVar.Q(oVar16)) {
                    if (mVar.Q(oVar17)) {
                    }
                    oVar17 = oVar16;
                } else if (!mVar.Q(oVar17)) {
                    oVar17 = null;
                }
                if (oVar17 != null) {
                    oVar5 = oVar17;
                }
                C0686a d03 = mVar.d0(oVar, oVar5);
                C0686a d04 = mVar.d0(oVar2, oVar5);
                int i17 = d03.f11676c;
                if ((i17 & 1) == 1) {
                    i17++;
                }
                int i18 = i17;
                int i19 = d04.f11676c;
                if ((i19 & 1) == 1) {
                    i19++;
                }
                a02 = b5.m.a0((b) mVar.f9451b, oVar, oVar3, oVar2, oVar5, i18, i19);
            } else {
                float min = Math.min(i14, i12);
                float L9 = b5.m.L(oVar14, oVar13) / min;
                float H11 = e.H(o.a(oVar15, oVar5));
                o oVar18 = new o((((f10 - f12) / H11) * L9) + f10, (L9 * ((f9 - f11) / H11)) + f9);
                float H12 = e.H(o.a(oVar14, oVar15)) / min;
                float H13 = e.H(o.a(oVar13, oVar5));
                o oVar19 = new o((((f10 - f14) / H13) * H12) + f10, (H12 * ((f9 - f13) / H13)) + f9);
                if (mVar.Q(oVar18)) {
                    if (mVar.Q(oVar19)) {
                    }
                    oVar4 = oVar18;
                    if (oVar4 != null) {
                    }
                    int max = Math.max(mVar.d0(oVar15, oVar5).f11676c, mVar.d0(oVar13, oVar5).f11676c);
                    i9 = max + 1;
                    if ((i9 & 1) == 1) {
                    }
                    int i20 = i9;
                    a02 = b5.m.a0((b) mVar.f9451b, oVar15, oVar14, oVar13, oVar5, i20, i20);
                    oVar = oVar15;
                    oVar3 = oVar14;
                    oVar2 = oVar13;
                } else {
                    if (!mVar.Q(oVar19)) {
                        oVar4 = null;
                        if (oVar4 != null) {
                            oVar5 = oVar4;
                        }
                        int max2 = Math.max(mVar.d0(oVar15, oVar5).f11676c, mVar.d0(oVar13, oVar5).f11676c);
                        i9 = max2 + 1;
                        if ((i9 & 1) == 1) {
                            i9 = max2 + 2;
                        }
                        int i202 = i9;
                        a02 = b5.m.a0((b) mVar.f9451b, oVar15, oVar14, oVar13, oVar5, i202, i202);
                        oVar = oVar15;
                        oVar3 = oVar14;
                        oVar2 = oVar13;
                    }
                    oVar4 = oVar19;
                    if (oVar4 != null) {
                    }
                    int max22 = Math.max(mVar.d0(oVar15, oVar5).f11676c, mVar.d0(oVar13, oVar5).f11676c);
                    i9 = max22 + 1;
                    if ((i9 & 1) == 1) {
                    }
                    int i2022 = i9;
                    a02 = b5.m.a0((b) mVar.f9451b, oVar15, oVar14, oVar13, oVar5, i2022, i2022);
                    oVar = oVar15;
                    oVar3 = oVar14;
                    oVar2 = oVar13;
                }
            }
            i p9 = g2.p(a02);
            oVarArr = new o[]{oVar, oVar3, oVar2, oVar5};
            iVar = p9;
        } else {
            b j9 = c3.j();
            int[] e9 = j9.e();
            int[] c9 = j9.c();
            if (e9 == null || c9 == null) {
                throw V5.i.f7080c;
            }
            int i21 = e9[0];
            int i22 = e9[1];
            while (true) {
                i10 = j9.f8177a;
                if (i21 >= i10 || !j9.b(i21, i22)) {
                    break;
                }
                i21++;
            }
            if (i21 == i10) {
                throw V5.i.f7080c;
            }
            int i23 = e9[0];
            int i24 = i21 - i23;
            if (i24 == 0) {
                throw V5.i.f7080c;
            }
            int i25 = e9[1];
            int i26 = c9[1];
            int i27 = ((c9[0] - i23) + 1) / i24;
            int i28 = ((i26 - i25) + 1) / i24;
            if (i27 <= 0 || i28 <= 0) {
                throw V5.i.f7080c;
            }
            int i29 = i24 / 2;
            int i30 = i25 + i29;
            int i31 = i23 + i29;
            b bVar = new b(i27, i28);
            for (int i32 = 0; i32 < i28; i32++) {
                int i33 = (i32 * i24) + i30;
                for (int i34 = 0; i34 < i27; i34++) {
                    if (j9.b((i34 * i24) + i31, i33)) {
                        bVar.f(i34, i32);
                    }
                }
            }
            iVar = g2.p(bVar);
            oVarArr = f9849b;
        }
        m mVar2 = new m((String) iVar.f1555c, (byte[]) iVar.f1556d, oVarArr, V5.a.f7048f);
        ArrayList arrayList2 = (ArrayList) iVar.f1557e;
        if (arrayList2 != null) {
            mVar2.b(n.f7094b, arrayList2);
        }
        String str = (String) iVar.f1558f;
        if (str != null) {
            mVar2.b(n.f7095c, str);
        }
        return mVar2;
    }

    @Override // V5.k
    public final void a() {
    }
}
