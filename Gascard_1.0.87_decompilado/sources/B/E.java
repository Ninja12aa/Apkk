package B;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class E {

    /* renamed from: c, reason: collision with root package name */
    public static final E f106c = new E(0, 0);

    /* renamed from: d, reason: collision with root package name */
    public static final E f107d = new E(1, 8);

    /* renamed from: e, reason: collision with root package name */
    public static final E f108e = new E(3, 10);

    /* renamed from: f, reason: collision with root package name */
    public static final E f109f = new E(4, 10);

    /* renamed from: g, reason: collision with root package name */
    public static final E f110g = new E(5, 10);

    /* renamed from: h, reason: collision with root package name */
    public static final E f111h = new E(6, 10);

    /* renamed from: i, reason: collision with root package name */
    public static final E f112i = new E(6, 8);

    /* renamed from: a, reason: collision with root package name */
    public final int f113a;

    /* renamed from: b, reason: collision with root package name */
    public final int f114b;

    public E(int i6, int i7) {
        this.f113a = i6;
        this.f114b = i7;
    }

    public final boolean a() {
        if (b() && this.f113a != 1 && this.f114b == 10) {
            return true;
        }
        return false;
    }

    public final boolean b() {
        int i6 = this.f113a;
        if (i6 != 0 && i6 != 2 && this.f114b != 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof E) {
            E e5 = (E) obj;
            if (this.f113a == e5.f113a && this.f114b == e5.f114b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f113a ^ 1000003) * 1000003) ^ this.f114b;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("DynamicRange@");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("{encoding=");
        switch (this.f113a) {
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
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "DOLBY_VISION";
                break;
            default:
                str = "<Unknown>";
                break;
        }
        sb.append(str);
        sb.append(", bitDepth=");
        return AbstractC0025m0.n(sb, this.f114b, "}");
    }
}
