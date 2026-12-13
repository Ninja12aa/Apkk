package h6;

import V5.l;
import V5.m;
import V5.n;
import V5.o;
import java.util.ArrayList;
import java.util.EnumMap;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f12381c = {1, 1, 2};

    /* renamed from: a, reason: collision with root package name */
    public final Object f12382a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12383b;

    public j(int i9) {
        switch (i9) {
            case 1:
                this.f12382a = new ArrayList();
                this.f12383b = new ArrayList();
                break;
            default:
                this.f12382a = new i(1);
                this.f12383b = new i(0);
                break;
        }
    }

    public void a(String str, int[] iArr) {
        ((ArrayList) this.f12382a).add(iArr);
        ((ArrayList) this.f12383b).add(str);
    }

    public m b(int i9, int i10, Z5.a aVar) {
        EnumMap enumMap;
        int[] n2 = k.n(aVar, i10, false, f12381c, new int[3]);
        try {
            return ((i) this.f12383b).a(i9, aVar, n2);
        } catch (l unused) {
            i iVar = (i) this.f12382a;
            StringBuilder sb = iVar.f12380b;
            sb.setLength(0);
            int[] iArr = iVar.f12379a;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            iArr[3] = 0;
            int i11 = aVar.f8176b;
            int i12 = n2[1];
            int i13 = 0;
            for (int i14 = 0; i14 < 2 && i12 < i11; i14++) {
                int j9 = k.j(aVar, iArr, i12, k.f12387g);
                sb.append((char) ((j9 % 10) + 48));
                for (int i15 : iArr) {
                    i12 += i15;
                }
                if (j9 >= 10) {
                    i13 |= 1 << (1 - i14);
                }
                if (i14 != 1) {
                    i12 = aVar.f(aVar.e(i12));
                }
            }
            if (sb.length() != 2) {
                throw V5.i.f7080c;
            }
            if (Integer.parseInt(sb.toString()) % 4 != i13) {
                throw V5.i.f7080c;
            }
            String sb2 = sb.toString();
            if (sb2.length() != 2) {
                enumMap = null;
            } else {
                enumMap = new EnumMap(n.class);
                enumMap.put((EnumMap) n.f7096d, (n) Integer.valueOf(sb2));
            }
            float f9 = i9;
            m mVar = new m(sb2, null, new o[]{new o((n2[0] + n2[1]) / 2.0f, f9), new o(i12, f9)}, V5.a.f7041D);
            if (enumMap != null) {
                mVar.a(enumMap);
            }
            return mVar;
        }
    }
}
