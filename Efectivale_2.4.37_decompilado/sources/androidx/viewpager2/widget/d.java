package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class d extends ViewPager2.i {

    /* renamed from: a, reason: collision with root package name */
    private final LinearLayoutManager f4885a;

    /* renamed from: b, reason: collision with root package name */
    private ViewPager2.PageTransformer f4886b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(LinearLayoutManager linearLayoutManager) {
        this.f4885a = linearLayoutManager;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ViewPager2.PageTransformer a() {
        return this.f4886b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(ViewPager2.PageTransformer pageTransformer) {
        this.f4886b = pageTransformer;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.i
    public void onPageScrolled(int i6, float f6, int i7) {
        if (this.f4886b != null) {
            float f7 = -f6;
            for (int i8 = 0; i8 < this.f4885a.J(); i8++) {
                View I = this.f4885a.I(i8);
                if (I != null) {
                    this.f4886b.a(I, (this.f4885a.h0(I) - i6) + f7);
                } else {
                    throw new IllegalStateException(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", Integer.valueOf(i8), Integer.valueOf(this.f4885a.J())));
                }
            }
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.i
    public void onPageScrollStateChanged(int i6) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.i
    public void onPageSelected(int i6) {
    }
}
