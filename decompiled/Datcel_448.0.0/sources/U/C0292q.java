package U;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* renamed from: U.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0292q implements r {

    /* renamed from: a, reason: collision with root package name */
    public final ScrollFeedbackProvider f6710a;

    public C0292q(NestedScrollView nestedScrollView) {
        this.f6710a = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // U.r
    public final void b(int i9, int i10, int i11, boolean z8) {
        this.f6710a.onScrollLimit(i9, i10, i11, z8);
    }

    @Override // U.r
    public final void j(int i9, int i10, int i11, int i12) {
        this.f6710a.onScrollProgress(i9, i10, i11, i12);
    }
}
