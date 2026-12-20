package p340v6;

import E0.L;
import E0.V;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import java.util.WeakHashMap;
import p022b6.b;

/* JADX INFO: compiled from: MaterialSideContainerBackHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends a<View> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f36682g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f36683h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f36684i;

    public h(@NonNull View view) {
        super(view);
        Resources resources = view.getResources();
        this.f36682g = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_shrink);
        this.f36683h = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_x_distance_grow);
        this.f36684i = resources.getDimension(R.dimen.m3_back_progress_side_container_max_scale_y_distance);
    }

    public final void b(float f10, boolean z10, int i10) {
        float interpolation = this.f36657a.getInterpolation(f10);
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        V v10 = this.f36658b;
        boolean z11 = (Gravity.getAbsoluteGravity(i10, v10.getLayoutDirection()) & 3) == 3;
        boolean z12 = z10 == z11;
        int width = v10.getWidth();
        int height = v10.getHeight();
        float f11 = width;
        if (f11 > 0.0f) {
            float f12 = height;
            if (f12 <= 0.0f) {
                return;
            }
            float f13 = this.f36682g / f11;
            float f14 = this.f36683h / f11;
            float f15 = this.f36684i / f12;
            if (z11) {
                f11 = 0.0f;
            }
            v10.setPivotX(f11);
            if (!z12) {
                f14 = -f13;
            }
            float fA = b.a(0.0f, f14, interpolation);
            float f16 = fA + 1.0f;
            v10.setScaleX(f16);
            float fA2 = 1.0f - b.a(0.0f, f15, interpolation);
            v10.setScaleY(fA2);
            if (v10 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) v10;
                for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                    View childAt = viewGroup.getChildAt(i11);
                    childAt.setPivotX(z11 ? childAt.getWidth() + (width - childAt.getRight()) : -childAt.getLeft());
                    childAt.setPivotY(-childAt.getTop());
                    float f17 = z12 ? 1.0f - fA : 1.0f;
                    float f18 = fA2 != 0.0f ? (f16 / fA2) * f17 : 1.0f;
                    childAt.setScaleX(f17);
                    childAt.setScaleY(f18);
                }
            }
        }
    }
}
