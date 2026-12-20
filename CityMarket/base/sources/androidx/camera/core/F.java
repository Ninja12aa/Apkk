package androidx.camera.core;

/* JADX INFO: compiled from: DynamicRange.java */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final F f13461c = new F(0, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F f13462d = new F(1, 8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final F f13463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final F f13464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final F f13465g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final F f13466h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final F f13467i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13469b;

    static {
        new F(2, 10);
        f13463e = new F(3, 10);
        f13464f = new F(4, 10);
        f13465g = new F(5, 10);
        f13466h = new F(6, 10);
        f13467i = new F(6, 8);
    }

    public F(int i10, int i11) {
        this.f13468a = i10;
        this.f13469b = i11;
    }

    public final boolean a() {
        return b() && this.f13468a != 1 && this.f13469b == 10;
    }

    public final boolean b() {
        int i10 = this.f13468a;
        return (i10 == 0 || i10 == 2 || this.f13469b == 0) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f10 = (F) obj;
        return this.f13468a == f10.f13468a && this.f13469b == f10.f13469b;
    }

    public final int hashCode() {
        return ((this.f13468a ^ 1000003) * 1000003) ^ this.f13469b;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("DynamicRange@");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("{encoding=");
        switch (this.f13468a) {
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
        sb2.append(str);
        sb2.append(", bitDepth=");
        return p183l7.h.g(sb2, this.f13469b, "}");
    }
}
