package v0;

import android.net.Uri;
import java.util.Arrays;
import u7.AbstractC1330t;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: v0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1358a {

    /* renamed from: a, reason: collision with root package name */
    public final int f16858a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16859b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri[] f16860c;

    /* renamed from: d, reason: collision with root package name */
    public final C1381x[] f16861d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f16862e;

    /* renamed from: f, reason: collision with root package name */
    public final long[] f16863f;

    /* renamed from: g, reason: collision with root package name */
    public final String[] f16864g;

    static {
        AbstractC1330t.g(0, 1, 2, 3, 4);
        AbstractC1330t.g(5, 6, 7, 8, 9);
        AbstractC1527v.F(10);
    }

    public C1358a(int i9, int i10, int[] iArr, C1381x[] c1381xArr, long[] jArr, String[] strArr) {
        Uri uri;
        int i11 = 0;
        AbstractC1506a.c(iArr.length == c1381xArr.length);
        this.f16858a = i9;
        this.f16859b = i10;
        this.f16862e = iArr;
        this.f16861d = c1381xArr;
        this.f16863f = jArr;
        this.f16860c = new Uri[c1381xArr.length];
        while (true) {
            Uri[] uriArr = this.f16860c;
            if (i11 >= uriArr.length) {
                this.f16864g = strArr;
                return;
            }
            C1381x c1381x = c1381xArr[i11];
            if (c1381x == null) {
                uri = null;
            } else {
                C1378u c1378u = c1381x.f17010b;
                c1378u.getClass();
                uri = c1378u.f17002a;
            }
            uriArr[i11] = uri;
            i11++;
        }
    }

    public final int a(int i9) {
        int i10;
        int i11 = i9 + 1;
        while (true) {
            int[] iArr = this.f16862e;
            if (i11 >= iArr.length || (i10 = iArr[i11]) == 0 || i10 == 1) {
                break;
            }
            i11++;
        }
        return i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1358a.class != obj.getClass()) {
            return false;
        }
        C1358a c1358a = (C1358a) obj;
        return this.f16858a == c1358a.f16858a && this.f16859b == c1358a.f16859b && Arrays.equals(this.f16861d, c1358a.f16861d) && Arrays.equals(this.f16862e, c1358a.f16862e) && Arrays.equals(this.f16863f, c1358a.f16863f) && Arrays.equals(this.f16864g, c1358a.f16864g);
    }

    public final int hashCode() {
        int i9 = ((this.f16858a * 31) + this.f16859b) * 31;
        int i10 = (int) 0;
        return (((((Arrays.hashCode(this.f16863f) + ((Arrays.hashCode(this.f16862e) + ((Arrays.hashCode(this.f16861d) + ((i9 + i10) * 31)) * 31)) * 31)) * 31) + i10) * 961) + Arrays.hashCode(this.f16864g)) * 31;
    }
}
