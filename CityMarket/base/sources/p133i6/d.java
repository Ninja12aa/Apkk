package p133i6;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: compiled from: CarouselOrientationHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CarouselLayoutManager f28737b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(int i10, CarouselLayoutManager carouselLayoutManager) {
        super(i10, null);
        this.f28737b = carouselLayoutManager;
    }

    @Override // p133i6.f
    public final void a(RectF rectF, RectF rectF2, RectF rectF3) {
        float f10 = rectF2.top;
        float f11 = rectF3.top;
        if (f10 < f11 && rectF2.bottom > f11) {
            float f12 = f11 - f10;
            rectF.top += f12;
            rectF3.top += f12;
        }
        float f13 = rectF2.bottom;
        float f14 = rectF3.bottom;
        if (f13 <= f14 || rectF2.top >= f14) {
            return;
        }
        float f15 = f13 - f14;
        rectF.bottom = Math.max(rectF.bottom - f15, rectF.top);
        rectF2.bottom = Math.max(rectF2.bottom - f15, rectF2.top);
    }

    @Override // p133i6.f
    public final float b(RecyclerView.n nVar) {
        return ((ViewGroup.MarginLayoutParams) nVar).topMargin + ((ViewGroup.MarginLayoutParams) nVar).bottomMargin;
    }

    @Override // p133i6.f
    public final RectF c(float f10, float f11, float f12, float f13) {
        return new RectF(0.0f, f12, f11, f10 - f12);
    }

    @Override // p133i6.f
    public final int d() {
        return this.f28737b.f15634o;
    }

    @Override // p133i6.f
    public final int e() {
        return this.f28737b.f15634o;
    }

    @Override // p133i6.f
    public final int f() {
        return this.f28737b.C();
    }

    @Override // p133i6.f
    public final int g() {
        CarouselLayoutManager carouselLayoutManager = this.f28737b;
        return carouselLayoutManager.f15633n - carouselLayoutManager.D();
    }

    @Override // p133i6.f
    public final int h() {
        return 0;
    }

    @Override // p133i6.f
    public final int i() {
        return 0;
    }

    @Override // p133i6.f
    public final void j(View view, int i10, int i11) {
        RecyclerView.m.L(view, this.f28737b.C(), i10, g(), i11);
    }

    @Override // p133i6.f
    public final void k(RectF rectF, RectF rectF2, RectF rectF3) {
        if (rectF2.bottom <= rectF3.top) {
            float fFloor = ((float) Math.floor(rectF.bottom)) - 1.0f;
            rectF.bottom = fFloor;
            rectF.top = Math.min(rectF.top, fFloor);
        }
        if (rectF2.top >= rectF3.bottom) {
            float fCeil = ((float) Math.ceil(rectF.top)) + 1.0f;
            rectF.top = fCeil;
            rectF.bottom = Math.max(fCeil, rectF.bottom);
        }
    }

    @Override // p133i6.f
    public final void l(View view, Rect rect, float f10, float f11) {
        view.offsetTopAndBottom((int) (f11 - (rect.top + f10)));
    }
}
