package L0;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.barhopper.RecognitionOptions;
import n0.C1455b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class G extends C1455b {

    /* renamed from: d, reason: collision with root package name */
    public final RecyclerView f1759d;

    public G(RecyclerView recyclerView) {
        this.f1759d = recyclerView;
        new F(this);
    }

    @Override // n0.C1455b
    public final void a(View view, AccessibilityEvent accessibilityEvent) {
        super.a(view, accessibilityEvent);
        accessibilityEvent.setClassName(RecyclerView.class.getName());
        if ((view instanceof RecyclerView) && !this.f1759d.l()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().A(accessibilityEvent);
            }
        }
    }

    @Override // n0.C1455b
    public final void b(View view, o0.d dVar) {
        AccessibilityNodeInfo accessibilityNodeInfo = dVar.f12179a;
        this.f12068a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = this.f1759d;
        if (!recyclerView.l() && recyclerView.getLayoutManager() != null) {
            s layoutManager = recyclerView.getLayoutManager();
            RecyclerView recyclerView2 = layoutManager.f1851b;
            y yVar = recyclerView2.f6108H;
            C c6 = recyclerView2.f6121Q0;
            if (recyclerView2.canScrollVertically(-1) || layoutManager.f1851b.canScrollHorizontally(-1)) {
                accessibilityNodeInfo.addAction(8192);
                accessibilityNodeInfo.setScrollable(true);
            }
            if (layoutManager.f1851b.canScrollVertically(1) || layoutManager.f1851b.canScrollHorizontally(1)) {
                accessibilityNodeInfo.addAction(RecognitionOptions.AZTEC);
                accessibilityNodeInfo.setScrollable(true);
            }
            accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(layoutManager.x(yVar, c6), layoutManager.q(yVar, c6), false, 0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0083 A[ADDED_TO_REGION] */
    @Override // n0.C1455b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(View view, int i6, Bundle bundle) {
        int i7;
        int s6;
        if (super.c(view, i6, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f1759d;
        if (!recyclerView.l() && recyclerView.getLayoutManager() != null) {
            s layoutManager = recyclerView.getLayoutManager();
            RecyclerView recyclerView2 = layoutManager.f1851b;
            y yVar = recyclerView2.f6108H;
            if (i6 != 4096) {
                if (i6 != 8192) {
                    s6 = 0;
                    i7 = 0;
                } else {
                    if (recyclerView2.canScrollVertically(-1)) {
                        i7 = -((layoutManager.f1856g - layoutManager.u()) - layoutManager.r());
                    } else {
                        i7 = 0;
                    }
                    if (layoutManager.f1851b.canScrollHorizontally(-1)) {
                        s6 = -((layoutManager.f1855f - layoutManager.s()) - layoutManager.t());
                    }
                    s6 = 0;
                }
                if (i7 == 0 || s6 != 0) {
                    layoutManager.f1851b.r(s6, i7);
                    return true;
                }
            } else {
                if (recyclerView2.canScrollVertically(1)) {
                    i7 = (layoutManager.f1856g - layoutManager.u()) - layoutManager.r();
                } else {
                    i7 = 0;
                }
                if (layoutManager.f1851b.canScrollHorizontally(1)) {
                    s6 = (layoutManager.f1855f - layoutManager.s()) - layoutManager.t();
                    if (i7 == 0) {
                    }
                    layoutManager.f1851b.r(s6, i7);
                    return true;
                }
                s6 = 0;
                if (i7 == 0) {
                }
                layoutManager.f1851b.r(s6, i7);
                return true;
            }
        }
        return false;
    }
}
