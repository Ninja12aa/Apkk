package w0;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* renamed from: w0.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1833s implements InterfaceC1834t {

    /* renamed from: S, reason: collision with root package name */
    public final ScrollFeedbackProvider f12369S;

    public C1833s(NestedScrollView nestedScrollView) {
        this.f12369S = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // w0.InterfaceC1834t
    public final void b(int i5, int i6, int i7, boolean z2) {
        this.f12369S.onScrollLimit(i5, i6, i7, z2);
    }

    @Override // w0.InterfaceC1834t
    public final void f(int i5, int i6, int i7, int i8) {
        this.f12369S.onScrollProgress(i5, i6, i7, i8);
    }
}
