package v0;

import java.util.Arrays;
import y0.AbstractC1527v;

/* renamed from: v0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1359b {

    /* renamed from: c, reason: collision with root package name */
    public static final C1359b f16869c = new C1359b(new C1358a[0]);

    /* renamed from: d, reason: collision with root package name */
    public static final C1358a f16870d;

    /* renamed from: a, reason: collision with root package name */
    public final int f16871a;

    /* renamed from: b, reason: collision with root package name */
    public final C1358a[] f16872b;

    static {
        C1358a c1358a = new C1358a(-1, -1, new int[0], new C1381x[0], new long[0], new String[0]);
        int[] iArr = c1358a.f16862e;
        int length = iArr.length;
        int max = Math.max(0, length);
        int[] copyOf = Arrays.copyOf(iArr, max);
        Arrays.fill(copyOf, length, max, 0);
        long[] jArr = c1358a.f16863f;
        int length2 = jArr.length;
        int max2 = Math.max(0, length2);
        long[] copyOf2 = Arrays.copyOf(jArr, max2);
        Arrays.fill(copyOf2, length2, max2, -9223372036854775807L);
        f16870d = new C1358a(0, c1358a.f16859b, copyOf, (C1381x[]) Arrays.copyOf(c1358a.f16861d, 0), copyOf2, (String[]) Arrays.copyOf(c1358a.f16864g, 0));
        AbstractC1527v.F(1);
        AbstractC1527v.F(2);
        AbstractC1527v.F(3);
        AbstractC1527v.F(4);
    }

    public C1359b(C1358a[] c1358aArr) {
        this.f16871a = c1358aArr.length;
        this.f16872b = c1358aArr;
    }

    public final C1358a a(int i9) {
        return i9 < 0 ? f16870d : this.f16872b[i9];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1359b.class != obj.getClass()) {
            return false;
        }
        C1359b c1359b = (C1359b) obj;
        return this.f16871a == c1359b.f16871a && Arrays.equals(this.f16872b, c1359b.f16872b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f16872b) + (((((this.f16871a * 961) + ((int) 0)) * 31) + ((int) (-9223372036854775807L))) * 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[");
        int i9 = 0;
        while (true) {
            C1358a[] c1358aArr = this.f16872b;
            if (i9 >= c1358aArr.length) {
                sb.append("])");
                return sb.toString();
            }
            sb.append("adGroup(timeUs=0, ads=[");
            c1358aArr[i9].getClass();
            for (int i10 = 0; i10 < c1358aArr[i9].f16862e.length; i10++) {
                sb.append("ad(state=");
                int i11 = c1358aArr[i9].f16862e[i10];
                if (i11 == 0) {
                    sb.append('_');
                } else if (i11 == 1) {
                    sb.append('R');
                } else if (i11 == 2) {
                    sb.append('S');
                } else if (i11 == 3) {
                    sb.append('P');
                } else if (i11 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(c1358aArr[i9].f16863f[i10]);
                sb.append(')');
                if (i10 < c1358aArr[i9].f16862e.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i9 < c1358aArr.length - 1) {
                sb.append(", ");
            }
            i9++;
        }
    }
}
