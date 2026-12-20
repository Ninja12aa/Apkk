package p133i6;

import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: compiled from: CarouselLayoutManager.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ CarouselLayoutManager f28736q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(CarouselLayoutManager carouselLayoutManager, Context context) {
        super(context);
        this.f28736q = carouselLayoutManager;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.w
    public final PointF a(int i10) {
        return this.f28736q.a(i10);
    }

    @Override // androidx.recyclerview.widget.l
    public final int h(int i10, View view) {
        CarouselLayoutManager carouselLayoutManager = this.f28736q;
        if (carouselLayoutManager.f19743u == null || !carouselLayoutManager.L0()) {
            return 0;
        }
        int iF = RecyclerView.m.F(view);
        return (int) (carouselLayoutManager.f19738p - carouselLayoutManager.I0(iF, carouselLayoutManager.H0(iF)));
    }

    @Override // androidx.recyclerview.widget.l
    public final int i(int i10, View view) {
        CarouselLayoutManager carouselLayoutManager = this.f28736q;
        if (carouselLayoutManager.f19743u == null || carouselLayoutManager.L0()) {
            return 0;
        }
        int iF = RecyclerView.m.F(view);
        return (int) (carouselLayoutManager.f19738p - carouselLayoutManager.I0(iF, carouselLayoutManager.H0(iF)));
    }
}
