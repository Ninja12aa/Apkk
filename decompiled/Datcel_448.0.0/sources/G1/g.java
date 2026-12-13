package G1;

import android.text.Layout;
import u7.AbstractC1330t;
import x0.C1434a;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: c, reason: collision with root package name */
    public CharSequence f2413c;

    /* renamed from: a, reason: collision with root package name */
    public long f2411a = 0;

    /* renamed from: b, reason: collision with root package name */
    public long f2412b = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f2414d = 2;

    /* renamed from: e, reason: collision with root package name */
    public float f2415e = -3.4028235E38f;

    /* renamed from: f, reason: collision with root package name */
    public int f2416f = 1;

    /* renamed from: g, reason: collision with root package name */
    public int f2417g = 0;

    /* renamed from: h, reason: collision with root package name */
    public float f2418h = -3.4028235E38f;

    /* renamed from: i, reason: collision with root package name */
    public int f2419i = Integer.MIN_VALUE;

    /* renamed from: j, reason: collision with root package name */
    public float f2420j = 1.0f;

    /* renamed from: k, reason: collision with root package name */
    public int f2421k = Integer.MIN_VALUE;

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0072, code lost:
    
        if (r7 == 0) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1434a a() {
        Layout.Alignment alignment;
        float f9;
        CharSequence charSequence;
        float f10 = this.f2418h;
        float f11 = -3.4028235E38f;
        if (f10 == -3.4028235E38f) {
            int i9 = this.f2414d;
            f10 = i9 != 4 ? i9 != 5 ? 0.5f : 1.0f : 0.0f;
        }
        int i10 = this.f2419i;
        if (i10 == Integer.MIN_VALUE) {
            int i11 = this.f2414d;
            if (i11 != 1) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        if (i11 != 5) {
                            i10 = 1;
                        }
                    }
                }
                i10 = 2;
            }
            i10 = 0;
        }
        C1434a c1434a = new C1434a();
        int i12 = this.f2414d;
        if (i12 != 1) {
            if (i12 != 2) {
                if (i12 != 3) {
                    if (i12 != 4) {
                        if (i12 != 5) {
                            AbstractC1330t.i("Unknown textAlignment: ", i12, "WebvttCueParser");
                            alignment = null;
                        }
                    }
                }
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            c1434a.f17370c = alignment;
            f9 = this.f2415e;
            int i13 = this.f2416f;
            if (f9 != -3.4028235E38f || i13 != 0 || (f9 >= 0.0f && f9 <= 1.0f)) {
                if (f9 == -3.4028235E38f) {
                    f11 = f9;
                }
                c1434a.f17372e = f11;
                c1434a.f17373f = i13;
                c1434a.f17374g = this.f2417g;
                c1434a.f17375h = f10;
                c1434a.f17376i = i10;
                float f12 = this.f2420j;
                if (i10 == 0) {
                    f10 = 1.0f - f10;
                } else if (i10 == 1) {
                    f10 = f10 <= 0.5f ? f10 * 2.0f : (1.0f - f10) * 2.0f;
                } else if (i10 != 2) {
                    throw new IllegalStateException(String.valueOf(i10));
                }
                c1434a.l = Math.min(f12, f10);
                c1434a.f17381p = this.f2421k;
                charSequence = this.f2413c;
                if (charSequence != null) {
                    c1434a.f17368a = charSequence;
                    c1434a.f17369b = null;
                }
                return c1434a;
            }
            f11 = 1.0f;
            c1434a.f17372e = f11;
            c1434a.f17373f = i13;
            c1434a.f17374g = this.f2417g;
            c1434a.f17375h = f10;
            c1434a.f17376i = i10;
            float f122 = this.f2420j;
            if (i10 == 0) {
            }
            c1434a.l = Math.min(f122, f10);
            c1434a.f17381p = this.f2421k;
            charSequence = this.f2413c;
            if (charSequence != null) {
            }
            return c1434a;
        }
        alignment = Layout.Alignment.ALIGN_NORMAL;
        c1434a.f17370c = alignment;
        f9 = this.f2415e;
        int i132 = this.f2416f;
        if (f9 != -3.4028235E38f) {
        }
        if (f9 == -3.4028235E38f) {
        }
        c1434a.f17372e = f11;
        c1434a.f17373f = i132;
        c1434a.f17374g = this.f2417g;
        c1434a.f17375h = f10;
        c1434a.f17376i = i10;
        float f1222 = this.f2420j;
        if (i10 == 0) {
        }
        c1434a.l = Math.min(f1222, f10);
        c1434a.f17381p = this.f2421k;
        charSequence = this.f2413c;
        if (charSequence != null) {
        }
        return c1434a;
    }
}
