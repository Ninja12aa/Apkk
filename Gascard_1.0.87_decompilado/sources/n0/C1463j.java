package n0;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1463j implements InterfaceC1464k {

    /* renamed from: H, reason: collision with root package name */
    public final ScrollFeedbackProvider f12087H;

    public C1463j(NestedScrollView nestedScrollView) {
        this.f12087H = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // n0.InterfaceC1464k
    public final void onScrollLimit(int i6, int i7, int i8, boolean z3) {
        this.f12087H.onScrollLimit(i6, i7, i8, z3);
    }

    @Override // n0.InterfaceC1464k
    public final void onScrollProgress(int i6, int i7, int i8, int i9) {
        this.f12087H.onScrollProgress(i6, i7, i8, i9);
    }
}
