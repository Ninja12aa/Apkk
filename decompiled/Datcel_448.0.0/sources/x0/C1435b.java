package x0;

import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.Objects;
import org.apache.tika.utils.StringUtils;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: x0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1435b {

    /* renamed from: A, reason: collision with root package name */
    public static final String f17383A;

    /* renamed from: B, reason: collision with root package name */
    public static final String f17384B;

    /* renamed from: C, reason: collision with root package name */
    public static final String f17385C;

    /* renamed from: D, reason: collision with root package name */
    public static final String f17386D;

    /* renamed from: E, reason: collision with root package name */
    public static final String f17387E;

    /* renamed from: F, reason: collision with root package name */
    public static final String f17388F;

    /* renamed from: G, reason: collision with root package name */
    public static final String f17389G;

    /* renamed from: H, reason: collision with root package name */
    public static final String f17390H;

    /* renamed from: I, reason: collision with root package name */
    public static final String f17391I;

    /* renamed from: J, reason: collision with root package name */
    public static final String f17392J;

    /* renamed from: K, reason: collision with root package name */
    public static final String f17393K;

    /* renamed from: L, reason: collision with root package name */
    public static final String f17394L;

    /* renamed from: s, reason: collision with root package name */
    public static final String f17395s;

    /* renamed from: t, reason: collision with root package name */
    public static final String f17396t;

    /* renamed from: u, reason: collision with root package name */
    public static final String f17397u;

    /* renamed from: v, reason: collision with root package name */
    public static final String f17398v;

    /* renamed from: w, reason: collision with root package name */
    public static final String f17399w;

    /* renamed from: x, reason: collision with root package name */
    public static final String f17400x;

    /* renamed from: y, reason: collision with root package name */
    public static final String f17401y;

    /* renamed from: z, reason: collision with root package name */
    public static final String f17402z;

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f17403a;

    /* renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f17404b;

    /* renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f17405c;

    /* renamed from: d, reason: collision with root package name */
    public final Bitmap f17406d;

    /* renamed from: e, reason: collision with root package name */
    public final float f17407e;

    /* renamed from: f, reason: collision with root package name */
    public final int f17408f;

    /* renamed from: g, reason: collision with root package name */
    public final int f17409g;

    /* renamed from: h, reason: collision with root package name */
    public final float f17410h;

    /* renamed from: i, reason: collision with root package name */
    public final int f17411i;

    /* renamed from: j, reason: collision with root package name */
    public final float f17412j;

    /* renamed from: k, reason: collision with root package name */
    public final float f17413k;
    public final boolean l;
    public final int m;

    /* renamed from: n, reason: collision with root package name */
    public final int f17414n;

    /* renamed from: o, reason: collision with root package name */
    public final float f17415o;

    /* renamed from: p, reason: collision with root package name */
    public final int f17416p;

    /* renamed from: q, reason: collision with root package name */
    public final float f17417q;

    /* renamed from: r, reason: collision with root package name */
    public final int f17418r;

    static {
        new C1435b(StringUtils.EMPTY, null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
        String str = AbstractC1527v.f17731a;
        f17395s = Integer.toString(0, 36);
        f17396t = Integer.toString(17, 36);
        f17397u = Integer.toString(1, 36);
        f17398v = Integer.toString(2, 36);
        f17399w = Integer.toString(3, 36);
        f17400x = Integer.toString(18, 36);
        f17401y = Integer.toString(4, 36);
        f17402z = Integer.toString(5, 36);
        f17383A = Integer.toString(6, 36);
        f17384B = Integer.toString(7, 36);
        f17385C = Integer.toString(8, 36);
        f17386D = Integer.toString(9, 36);
        f17387E = Integer.toString(10, 36);
        f17388F = Integer.toString(11, 36);
        f17389G = Integer.toString(12, 36);
        f17390H = Integer.toString(13, 36);
        f17391I = Integer.toString(14, 36);
        f17392J = Integer.toString(15, 36);
        f17393K = Integer.toString(16, 36);
        f17394L = Integer.toString(19, 36);
    }

    public C1435b(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f9, int i9, int i10, float f10, int i11, int i12, float f11, float f12, float f13, boolean z8, int i13, int i14, float f14, int i15) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            AbstractC1506a.c(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f17403a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f17403a = charSequence.toString();
        } else {
            this.f17403a = null;
        }
        this.f17404b = alignment;
        this.f17405c = alignment2;
        this.f17406d = bitmap;
        this.f17407e = f9;
        this.f17408f = i9;
        this.f17409g = i10;
        this.f17410h = f10;
        this.f17411i = i11;
        this.f17412j = f12;
        this.f17413k = f13;
        this.l = z8;
        this.m = i13;
        this.f17414n = i12;
        this.f17415o = f11;
        this.f17416p = i14;
        this.f17417q = f14;
        this.f17418r = i15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1435b.class == obj.getClass()) {
            C1435b c1435b = (C1435b) obj;
            if (TextUtils.equals(this.f17403a, c1435b.f17403a) && this.f17404b == c1435b.f17404b && this.f17405c == c1435b.f17405c) {
                Bitmap bitmap = c1435b.f17406d;
                Bitmap bitmap2 = this.f17406d;
                if (bitmap2 != null ? !(bitmap == null || !bitmap2.sameAs(bitmap)) : bitmap == null) {
                    if (this.f17407e == c1435b.f17407e && this.f17408f == c1435b.f17408f && this.f17409g == c1435b.f17409g && this.f17410h == c1435b.f17410h && this.f17411i == c1435b.f17411i && this.f17412j == c1435b.f17412j && this.f17413k == c1435b.f17413k && this.l == c1435b.l && this.m == c1435b.m && this.f17414n == c1435b.f17414n && this.f17415o == c1435b.f17415o && this.f17416p == c1435b.f17416p && this.f17417q == c1435b.f17417q && this.f17418r == c1435b.f17418r) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f17403a, this.f17404b, this.f17405c, this.f17406d, Float.valueOf(this.f17407e), Integer.valueOf(this.f17408f), Integer.valueOf(this.f17409g), Float.valueOf(this.f17410h), Integer.valueOf(this.f17411i), Float.valueOf(this.f17412j), Float.valueOf(this.f17413k), Boolean.valueOf(this.l), Integer.valueOf(this.m), Integer.valueOf(this.f17414n), Float.valueOf(this.f17415o), Integer.valueOf(this.f17416p), Float.valueOf(this.f17417q), Integer.valueOf(this.f17418r));
    }
}
