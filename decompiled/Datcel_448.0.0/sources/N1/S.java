package N1;

import android.util.Log;
import android.view.animation.BaseInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class S {

    /* renamed from: a, reason: collision with root package name */
    public int f4465a;

    /* renamed from: b, reason: collision with root package name */
    public int f4466b;

    /* renamed from: c, reason: collision with root package name */
    public int f4467c;

    /* renamed from: d, reason: collision with root package name */
    public int f4468d;

    /* renamed from: e, reason: collision with root package name */
    public BaseInterpolator f4469e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f4470f;

    /* renamed from: g, reason: collision with root package name */
    public int f4471g;

    public final void a(RecyclerView recyclerView) {
        int i9 = this.f4468d;
        if (i9 >= 0) {
            this.f4468d = -1;
            recyclerView.M(i9);
            this.f4470f = false;
            return;
        }
        if (!this.f4470f) {
            this.f4471g = 0;
            return;
        }
        BaseInterpolator baseInterpolator = this.f4469e;
        if (baseInterpolator != null && this.f4467c < 1) {
            throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
        }
        int i10 = this.f4467c;
        if (i10 < 1) {
            throw new IllegalStateException("Scroll duration must be a positive number");
        }
        recyclerView.f9247m0.b(this.f4465a, this.f4466b, i10, baseInterpolator);
        int i11 = this.f4471g + 1;
        this.f4471g = i11;
        if (i11 > 10) {
            Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
        }
        this.f4470f = false;
    }
}
