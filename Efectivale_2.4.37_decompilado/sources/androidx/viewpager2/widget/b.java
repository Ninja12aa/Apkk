package androidx.viewpager2.widget;

import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class b extends ViewPager2.i {

    /* renamed from: a, reason: collision with root package name */
    private final List f4881a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(int i6) {
        this.f4881a = new ArrayList(i6);
    }

    private void b(ConcurrentModificationException concurrentModificationException) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", concurrentModificationException);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ViewPager2.i iVar) {
        this.f4881a.add(iVar);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.i
    public void onPageScrollStateChanged(int i6) {
        try {
            Iterator it = this.f4881a.iterator();
            while (it.hasNext()) {
                ((ViewPager2.i) it.next()).onPageScrollStateChanged(i6);
            }
        } catch (ConcurrentModificationException e6) {
            b(e6);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.i
    public void onPageScrolled(int i6, float f6, int i7) {
        try {
            Iterator it = this.f4881a.iterator();
            while (it.hasNext()) {
                ((ViewPager2.i) it.next()).onPageScrolled(i6, f6, i7);
            }
        } catch (ConcurrentModificationException e6) {
            b(e6);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.i
    public void onPageSelected(int i6) {
        try {
            Iterator it = this.f4881a.iterator();
            while (it.hasNext()) {
                ((ViewPager2.i) it.next()).onPageSelected(i6);
            }
        } catch (ConcurrentModificationException e6) {
            b(e6);
        }
    }
}
