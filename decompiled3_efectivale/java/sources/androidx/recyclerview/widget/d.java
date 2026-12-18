package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class d {

    /* renamed from: b, reason: collision with root package name */
    int f4285b;

    /* renamed from: c, reason: collision with root package name */
    int f4286c;

    /* renamed from: d, reason: collision with root package name */
    int f4287d;

    /* renamed from: e, reason: collision with root package name */
    int f4288e;

    /* renamed from: h, reason: collision with root package name */
    boolean f4291h;

    /* renamed from: i, reason: collision with root package name */
    boolean f4292i;

    /* renamed from: a, reason: collision with root package name */
    boolean f4284a = true;

    /* renamed from: f, reason: collision with root package name */
    int f4289f = 0;

    /* renamed from: g, reason: collision with root package name */
    int f4290g = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(RecyclerView.r rVar) {
        int i6 = this.f4286c;
        if (i6 >= 0 && i6 < rVar.b()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View b(RecyclerView.p pVar) {
        View o6 = pVar.o(this.f4286c);
        this.f4286c += this.f4287d;
        return o6;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f4285b + ", mCurrentPosition=" + this.f4286c + ", mItemDirection=" + this.f4287d + ", mLayoutDirection=" + this.f4288e + ", mStartLine=" + this.f4289f + ", mEndLine=" + this.f4290g + '}';
    }
}
