package a1;

import java.util.ArrayList;
import v0.C1342E;
import y0.AbstractC1508c;
import y0.C1521p;

/* renamed from: a1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0353e {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f8322a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8323b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8324c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8325d;

    /* renamed from: e, reason: collision with root package name */
    public final int f8326e;

    /* renamed from: f, reason: collision with root package name */
    public final int f8327f;

    /* renamed from: g, reason: collision with root package name */
    public final int f8328g;

    /* renamed from: h, reason: collision with root package name */
    public final int f8329h;

    /* renamed from: i, reason: collision with root package name */
    public final int f8330i;

    /* renamed from: j, reason: collision with root package name */
    public final int f8331j;

    /* renamed from: k, reason: collision with root package name */
    public final float f8332k;
    public final String l;

    public C0353e(ArrayList arrayList, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, float f9, String str) {
        this.f8322a = arrayList;
        this.f8323b = i9;
        this.f8324c = i10;
        this.f8325d = i11;
        this.f8326e = i12;
        this.f8327f = i13;
        this.f8328g = i14;
        this.f8329h = i15;
        this.f8330i = i16;
        this.f8331j = i17;
        this.f8332k = f9;
        this.l = str;
    }

    public static C0353e a(C1521p c1521p) {
        String str;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        float f9;
        int i15;
        int i16;
        try {
            c1521p.K(4);
            int x8 = (c1521p.x() & 3) + 1;
            if (x8 == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int x9 = c1521p.x() & 31;
            for (int i17 = 0; i17 < x9; i17++) {
                int D8 = c1521p.D();
                int i18 = c1521p.f17718b;
                c1521p.K(D8);
                byte[] bArr = c1521p.f17717a;
                byte[] bArr2 = AbstractC1508c.f17675a;
                byte[] bArr3 = new byte[D8 + 4];
                System.arraycopy(AbstractC1508c.f17675a, 0, bArr3, 0, 4);
                System.arraycopy(bArr, i18, bArr3, 4, D8);
                arrayList.add(bArr3);
            }
            int x10 = c1521p.x();
            for (int i19 = 0; i19 < x10; i19++) {
                int D9 = c1521p.D();
                int i20 = c1521p.f17718b;
                c1521p.K(D9);
                byte[] bArr4 = c1521p.f17717a;
                byte[] bArr5 = AbstractC1508c.f17675a;
                byte[] bArr6 = new byte[D9 + 4];
                System.arraycopy(AbstractC1508c.f17675a, 0, bArr6, 0, 4);
                System.arraycopy(bArr4, i20, bArr6, 4, D9);
                arrayList.add(bArr6);
            }
            if (x9 > 0) {
                z0.n j9 = z0.o.j((byte[]) arrayList.get(0), 4, ((byte[]) arrayList.get(0)).length);
                int i21 = j9.f17949e;
                int i22 = j9.f17950f;
                int i23 = j9.f17952h + 8;
                int i24 = j9.f17953i + 8;
                int i25 = j9.f17958p;
                int i26 = j9.f17959q;
                int i27 = j9.f17960r;
                int i28 = j9.f17961s;
                float f10 = j9.f17951g;
                str = AbstractC1508c.a(j9.f17945a, j9.f17946b, j9.f17947c);
                i12 = i26;
                i13 = i27;
                i14 = i28;
                f9 = f10;
                i10 = i22;
                i11 = i23;
                i15 = i24;
                i16 = i25;
                i9 = i21;
            } else {
                str = null;
                i9 = -1;
                i10 = -1;
                i11 = -1;
                i12 = -1;
                i13 = -1;
                i14 = 16;
                f9 = 1.0f;
                i15 = -1;
                i16 = -1;
            }
            return new C0353e(arrayList, x8, i9, i10, i11, i15, i16, i12, i13, i14, f9, str);
        } catch (ArrayIndexOutOfBoundsException e9) {
            throw C1342E.a(e9, "Error parsing AVC config");
        }
    }
}
