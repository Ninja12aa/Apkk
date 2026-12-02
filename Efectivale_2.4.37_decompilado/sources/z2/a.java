package z2;

import android.content.Context;
import android.graphics.Color;
import t2.b;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a {

    /* renamed from: f, reason: collision with root package name */
    private static final int f15558f = (int) Math.round(5.1000000000000005d);

    /* renamed from: a, reason: collision with root package name */
    private final boolean f15559a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15560b;

    /* renamed from: c, reason: collision with root package name */
    private final int f15561c;

    /* renamed from: d, reason: collision with root package name */
    private final int f15562d;

    /* renamed from: e, reason: collision with root package name */
    private final float f15563e;

    public a(Context context) {
        this(e3.a.b(context, b.f14724p, false), com.google.android.material.color.a.b(context, b.f14723o, 0), com.google.android.material.color.a.b(context, b.f14722n, 0), com.google.android.material.color.a.b(context, b.f14720l, 0), context.getResources().getDisplayMetrics().density);
    }

    private boolean e(int i6) {
        if (androidx.core.graphics.a.j(i6, 255) == this.f15562d) {
            return true;
        }
        return false;
    }

    public float a(float f6) {
        if (this.f15563e <= 0.0f || f6 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f6 / r0)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i6, float f6) {
        int i7;
        float a7 = a(f6);
        int alpha = Color.alpha(i6);
        int i8 = com.google.android.material.color.a.i(androidx.core.graphics.a.j(i6, 255), this.f15560b, a7);
        if (a7 > 0.0f && (i7 = this.f15561c) != 0) {
            i8 = com.google.android.material.color.a.h(i8, androidx.core.graphics.a.j(i7, f15558f));
        }
        return androidx.core.graphics.a.j(i8, alpha);
    }

    public int c(int i6, float f6) {
        if (this.f15559a && e(i6)) {
            return b(i6, f6);
        }
        return i6;
    }

    public boolean d() {
        return this.f15559a;
    }

    public a(boolean z6, int i6, int i7, int i8, float f6) {
        this.f15559a = z6;
        this.f15560b = i6;
        this.f15561c = i7;
        this.f15562d = i8;
        this.f15563e = f6;
    }
}
