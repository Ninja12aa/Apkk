package N1;

import U.C0277b;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class Z extends C0277b {

    /* renamed from: d, reason: collision with root package name */
    public final RecyclerView f4510d;

    /* renamed from: e, reason: collision with root package name */
    public final Y f4511e;

    public Z(RecyclerView recyclerView) {
        this.f4510d = recyclerView;
        Y y8 = this.f4511e;
        if (y8 != null) {
            this.f4511e = y8;
        } else {
            this.f4511e = new Y(this);
        }
    }

    @Override // U.C0277b
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || this.f4510d.K()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().R(accessibilityEvent);
        }
    }

    @Override // U.C0277b
    public final void d(View view, V.g gVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f6665a;
        AccessibilityNodeInfo accessibilityNodeInfo = gVar.f6901a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        RecyclerView recyclerView = this.f4510d;
        if (recyclerView.K() || recyclerView.getLayoutManager() == null) {
            return;
        }
        I layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f4434b;
        O o8 = recyclerView2.f9232b;
        if (recyclerView2.canScrollVertically(-1) || layoutManager.f4434b.canScrollHorizontally(-1)) {
            gVar.a(8192);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (layoutManager.f4434b.canScrollVertically(1) || layoutManager.f4434b.canScrollHorizontally(1)) {
            gVar.a(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        U u6 = recyclerView2.f9250p0;
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(layoutManager.H(o8, u6), layoutManager.x(o8, u6), false, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0083 A[ADDED_TO_REGION] */
    @Override // U.C0277b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(View view, int i9, Bundle bundle) {
        int E8;
        int C8;
        if (super.g(view, i9, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f4510d;
        if (!recyclerView.K() && recyclerView.getLayoutManager() != null) {
            I layoutManager = recyclerView.getLayoutManager();
            RecyclerView recyclerView2 = layoutManager.f4434b;
            O o8 = recyclerView2.f9232b;
            if (i9 == 4096) {
                E8 = recyclerView2.canScrollVertically(1) ? (layoutManager.f4445o - layoutManager.E()) - layoutManager.B() : 0;
                if (layoutManager.f4434b.canScrollHorizontally(1)) {
                    C8 = (layoutManager.f4444n - layoutManager.C()) - layoutManager.D();
                    if (E8 == 0) {
                    }
                    layoutManager.f4434b.Z(C8, E8, true);
                    return true;
                }
                C8 = 0;
                if (E8 == 0) {
                }
                layoutManager.f4434b.Z(C8, E8, true);
                return true;
            }
            if (i9 != 8192) {
                C8 = 0;
                E8 = 0;
            } else {
                E8 = recyclerView2.canScrollVertically(-1) ? -((layoutManager.f4445o - layoutManager.E()) - layoutManager.B()) : 0;
                if (layoutManager.f4434b.canScrollHorizontally(-1)) {
                    C8 = -((layoutManager.f4444n - layoutManager.C()) - layoutManager.D());
                }
                C8 = 0;
            }
            if (E8 == 0 || C8 != 0) {
                layoutManager.f4434b.Z(C8, E8, true);
                return true;
            }
        }
        return false;
    }
}
