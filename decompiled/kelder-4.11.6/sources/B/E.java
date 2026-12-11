package B;

/* loaded from: classes.dex */
public final class E {

    /* renamed from: c, reason: collision with root package name */
    public static final E f70c = new E(0, 0);

    /* renamed from: d, reason: collision with root package name */
    public static final E f71d = new E(1, 8);

    /* renamed from: e, reason: collision with root package name */
    public static final E f72e = new E(3, 10);

    /* renamed from: f, reason: collision with root package name */
    public static final E f73f = new E(4, 10);

    /* renamed from: g, reason: collision with root package name */
    public static final E f74g = new E(5, 10);

    /* renamed from: h, reason: collision with root package name */
    public static final E f75h = new E(6, 10);

    /* renamed from: i, reason: collision with root package name */
    public static final E f76i = new E(6, 8);

    /* renamed from: a, reason: collision with root package name */
    public final int f77a;

    /* renamed from: b, reason: collision with root package name */
    public final int f78b;

    public E(int i5, int i6) {
        this.f77a = i5;
        this.f78b = i6;
    }

    public final boolean a() {
        return b() && this.f77a != 1 && this.f78b == 10;
    }

    public final boolean b() {
        int i5 = this.f77a;
        return (i5 == 0 || i5 == 2 || this.f78b == 0) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof E) {
            E e6 = (E) obj;
            if (this.f77a == e6.f77a && this.f78b == e6.f78b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f77a ^ 1000003) * 1000003) ^ this.f78b;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("DynamicRange@");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("{encoding=");
        switch (this.f77a) {
            case 0:
                str = "UNSPECIFIED";
                break;
            case 1:
                str = "SDR";
                break;
            case 2:
                str = "HDR_UNSPECIFIED";
                break;
            case 3:
                str = "HLG";
                break;
            case 4:
                str = "HDR10";
                break;
            case 5:
                str = "HDR10_PLUS";
                break;
            case 6:
                str = "DOLBY_VISION";
                break;
            default:
                str = "<Unknown>";
                break;
        }
        sb.append(str);
        sb.append(", bitDepth=");
        return AbstractC0020i.k(sb, this.f78b, "}");
    }
}
