package z2;

import android.content.Context;
import android.graphics.Color;
import t2.b;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a {

    /* renamed from: f, reason: collision with root package name */
    private static final int f15544f = (int) Math.round(5.1000000000000005d);

    /* renamed from: a, reason: collision with root package name */
    private final boolean f15545a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15546b;

    /* renamed from: c, reason: collision with root package name */
    private final int f15547c;

    /* renamed from: d, reason: collision with root package name */
    private final int f15548d;

    /* renamed from: e, reason: collision with root package name */
    private final float f15549e;

    public a(Context context) {
        this(e3.a.b(context, b.f14722p, false), com.google.android.material.color.a.b(context, b.f14721o, 0), com.google.android.material.color.a.b(context, b.f14720n, 0), com.google.android.material.color.a.b(context, b.f14718l, 0), context.getResources().getDisplayMetrics().density);
    }

    private boolean e(int i6) {
        if (androidx.core.graphics.a.j(i6, 255) == this.f15548d) {
            return true;
        }
        return false;
    }

    public float a(float f6) {
        if (this.f15549e <= 0.0f || f6 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f6 / r0)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i6, float f6) {
        int i7;
        float a7 = a(f6);
        int alpha = Color.alpha(i6);
        int i8 = com.google.android.material.color.a.i(androidx.core.graphics.a.j(i6, 255), this.f15546b, a7);
        if (a7 > 0.0f && (i7 = this.f15547c) != 0) {
            i8 = com.google.android.material.color.a.h(i8, androidx.core.graphics.a.j(i7, f15544f));
        }
        return androidx.core.graphics.a.j(i8, alpha);
    }

    public int c(int i6, float f6) {
        if (this.f15545a && e(i6)) {
            return b(i6, f6);
        }
        return i6;
    }

    public boolean d() {
        return this.f15545a;
    }

    public a(boolean z6, int i6, int i7, int i8, float f6) {
        this.f15545a = z6;
        this.f15546b = i6;
        this.f15547c = i7;
        this.f15548d = i8;
        this.f15549e = f6;
    }
}
