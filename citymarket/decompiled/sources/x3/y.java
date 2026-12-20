package x3;

import java.io.Serializable;

/* loaded from: classes.dex */
public class y implements Comparable, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final int f36077a;

    /* renamed from: b, reason: collision with root package name */
    public final int f36078b;

    /* renamed from: c, reason: collision with root package name */
    public final int f36079c;

    /* renamed from: d, reason: collision with root package name */
    public final int f36080d;

    public y(String str) {
        int i10;
        int i11;
        int i12;
        int i13 = 0;
        if (v.d(str)) {
            String[] split = str.split("\\.", -1);
            int e10 = split.length > 0 ? e(split[0]) : 0;
            i11 = split.length > 1 ? e(split[1]) : 0;
            i12 = split.length > 2 ? e(split[2]) : 0;
            if (split.length > 3) {
                i10 = e(split[3]);
                i13 = e10;
            } else {
                i13 = e10;
                i10 = 0;
            }
        } else {
            i10 = 0;
            i11 = 0;
            i12 = 0;
        }
        this.f36077a = i13;
        this.f36078b = i11;
        this.f36079c = i12;
        this.f36080d = i10;
    }

    private static int e(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(y yVar) {
        yVar.getClass();
        int[] iArr = {this.f36077a, this.f36078b, this.f36079c, this.f36080d};
        int[] iArr2 = {yVar.f36077a, yVar.f36078b, yVar.f36079c, yVar.f36080d};
        for (int i10 = 0; i10 < 4; i10++) {
            int i11 = iArr[i10];
            int i12 = iArr2[i10];
            if (i11 < i12) {
                return -1;
            }
            if (i11 > i12) {
                return 1;
            }
        }
        return 0;
    }

    public boolean b() {
        return this.f36077a == 0 && this.f36078b == 0 && this.f36079c == 0 && this.f36080d == 0;
    }

    public boolean c(y yVar) {
        return compareTo(yVar) > 0;
    }

    public boolean d(y yVar) {
        return compareTo(yVar) < 0;
    }

    public String toString() {
        return String.format("%s.%s.%s.%s", Integer.valueOf(this.f36077a), Integer.valueOf(this.f36078b), Integer.valueOf(this.f36079c), Integer.valueOf(this.f36080d));
    }
}
