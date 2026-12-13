package N1;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.google.android.material.carousel.CarouselLayoutManager;

/* renamed from: N1.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0162x extends C0159u {

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f4692q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f4693r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0162x(Object obj, Context context, int i9) {
        super(context);
        this.f4692q = i9;
        this.f4693r = obj;
    }

    @Override // N1.C0159u
    public int b(View view, int i9) {
        switch (this.f4692q) {
            case 1:
                ((CarouselLayoutManager) this.f4693r).getClass();
                return 0;
            default:
                return super.b(view, i9);
        }
    }

    @Override // N1.C0159u
    public int c(View view, int i9) {
        switch (this.f4692q) {
            case 1:
                ((CarouselLayoutManager) this.f4693r).getClass();
                return 0;
            default:
                return super.c(view, i9);
        }
    }

    @Override // N1.C0159u
    public float d(DisplayMetrics displayMetrics) {
        switch (this.f4692q) {
            case 0:
                return 100.0f / displayMetrics.densityDpi;
            default:
                return super.d(displayMetrics);
        }
    }

    @Override // N1.C0159u
    public int e(int i9) {
        switch (this.f4692q) {
            case 0:
                return Math.min(100, super.e(i9));
            default:
                return super.e(i9);
        }
    }

    @Override // N1.C0159u
    public PointF f(int i9) {
        switch (this.f4692q) {
            case 1:
                ((CarouselLayoutManager) this.f4693r).getClass();
                return null;
            default:
                return super.f(i9);
        }
    }

    @Override // N1.C0159u
    public void h(View view, S s5) {
        switch (this.f4692q) {
            case 0:
                C0163y c0163y = (C0163y) this.f4693r;
                int[] a2 = c0163y.a(c0163y.f4694a.getLayoutManager(), view);
                int i9 = a2[0];
                int i10 = a2[1];
                int ceil = (int) Math.ceil(e(Math.max(Math.abs(i9), Math.abs(i10))) / 0.3356d);
                if (ceil > 0) {
                    DecelerateInterpolator decelerateInterpolator = this.f4683j;
                    s5.f4465a = i9;
                    s5.f4466b = i10;
                    s5.f4467c = ceil;
                    s5.f4469e = decelerateInterpolator;
                    s5.f4470f = true;
                    break;
                }
                break;
            default:
                super.h(view, s5);
                break;
        }
    }
}
