package androidx.recyclerview.widget;

import E0.C0580a;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import java.util.WeakHashMap;
import okio.Segment;

/* JADX INFO: compiled from: RecyclerViewAccessibilityDelegate.java */
/* JADX INFO: loaded from: classes.dex */
public class t extends C0580a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RecyclerView f15893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f15894e;

    /* JADX INFO: compiled from: RecyclerViewAccessibilityDelegate.java */
    public static class a extends C0580a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final t f15895d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final WeakHashMap f15896e = new WeakHashMap();

        public a(@NonNull t tVar) {
            this.f15895d = tVar;
        }

        @Override // E0.C0580a
        public final boolean a(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            C0580a c0580a = (C0580a) this.f15896e.get(view);
            return c0580a != null ? c0580a.a(view, accessibilityEvent) : this.f1524a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // E0.C0580a
        public final F0.i b(@NonNull View view) {
            C0580a c0580a = (C0580a) this.f15896e.get(view);
            return c0580a != null ? c0580a.b(view) : super.b(view);
        }

        @Override // E0.C0580a
        public final void c(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            C0580a c0580a = (C0580a) this.f15896e.get(view);
            if (c0580a != null) {
                c0580a.c(view, accessibilityEvent);
            } else {
                super.c(view, accessibilityEvent);
            }
        }

        @Override // E0.C0580a
        public final void d(View view, F0.h hVar) {
            t tVar = this.f15895d;
            boolean zK = tVar.f15893d.K();
            View.AccessibilityDelegate accessibilityDelegate = this.f1524a;
            AccessibilityNodeInfo accessibilityNodeInfo = hVar.f1943a;
            if (!zK) {
                RecyclerView recyclerView = tVar.f15893d;
                if (recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().T(view, hVar);
                    C0580a c0580a = (C0580a) this.f15896e.get(view);
                    if (c0580a != null) {
                        c0580a.d(view, hVar);
                        return;
                    } else {
                        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                        return;
                    }
                }
            }
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        }

        @Override // E0.C0580a
        public final void e(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            C0580a c0580a = (C0580a) this.f15896e.get(view);
            if (c0580a != null) {
                c0580a.e(view, accessibilityEvent);
            } else {
                super.e(view, accessibilityEvent);
            }
        }

        @Override // E0.C0580a
        public final boolean f(@NonNull ViewGroup viewGroup, @NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            C0580a c0580a = (C0580a) this.f15896e.get(viewGroup);
            return c0580a != null ? c0580a.f(viewGroup, view, accessibilityEvent) : this.f1524a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        @Override // E0.C0580a
        public final boolean g(View view, int i10, Bundle bundle) {
            t tVar = this.f15895d;
            if (!tVar.f15893d.K()) {
                RecyclerView recyclerView = tVar.f15893d;
                if (recyclerView.getLayoutManager() != null) {
                    C0580a c0580a = (C0580a) this.f15896e.get(view);
                    if (c0580a != null) {
                        if (c0580a.g(view, i10, bundle)) {
                            return true;
                        }
                    } else if (super.g(view, i10, bundle)) {
                        return true;
                    }
                    RecyclerView.s sVar = recyclerView.getLayoutManager().f15621b.f15537b;
                    return false;
                }
            }
            return super.g(view, i10, bundle);
        }

        @Override // E0.C0580a
        public final void h(@NonNull View view, int i10) {
            C0580a c0580a = (C0580a) this.f15896e.get(view);
            if (c0580a != null) {
                c0580a.h(view, i10);
            } else {
                super.h(view, i10);
            }
        }

        @Override // E0.C0580a
        public final void i(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            C0580a c0580a = (C0580a) this.f15896e.get(view);
            if (c0580a != null) {
                c0580a.i(view, accessibilityEvent);
            } else {
                super.i(view, accessibilityEvent);
            }
        }
    }

    public t(@NonNull RecyclerView recyclerView) {
        this.f15893d = recyclerView;
        a aVar = this.f15894e;
        if (aVar != null) {
            this.f15894e = aVar;
        } else {
            this.f15894e = new a(this);
        }
    }

    @Override // E0.C0580a
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || this.f15893d.K()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().S(accessibilityEvent);
        }
    }

    @Override // E0.C0580a
    public final void d(View view, F0.h hVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f1524a;
        AccessibilityNodeInfo accessibilityNodeInfo = hVar.f1943a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        RecyclerView recyclerView = this.f15893d;
        if (recyclerView.K() || recyclerView.getLayoutManager() == null) {
            return;
        }
        RecyclerView.m layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f15621b;
        RecyclerView.s sVar = recyclerView2.f15537b;
        if (recyclerView2.canScrollVertically(-1) || layoutManager.f15621b.canScrollHorizontally(-1)) {
            hVar.a(Segment.SIZE);
            accessibilityNodeInfo.setScrollable(true);
        }
        if (layoutManager.f15621b.canScrollVertically(1) || layoutManager.f15621b.canScrollHorizontally(1)) {
            hVar.a(4096);
            accessibilityNodeInfo.setScrollable(true);
        }
        RecyclerView.x xVar = recyclerView2.f15544e0;
        hVar.k(new F0.h.e(AccessibilityNodeInfo.CollectionInfo.obtain(layoutManager.H(sVar, xVar), layoutManager.x(sVar, xVar), false, 0)));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[PHI: r0
      0x0056: PHI (r0v8 int) = (r0v4 int), (r0v12 int) binds: [B:27:0x0073, B:19:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // E0.C0580a
    public final boolean g(View view, int i10, Bundle bundle) {
        int iE;
        int iC;
        if (super.g(view, i10, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f15893d;
        if (recyclerView.K() || recyclerView.getLayoutManager() == null) {
            return false;
        }
        RecyclerView.m layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f15621b;
        RecyclerView.s sVar = recyclerView2.f15537b;
        if (i10 == 4096) {
            iE = recyclerView2.canScrollVertically(1) ? (layoutManager.f15634o - layoutManager.E()) - layoutManager.B() : 0;
            if (layoutManager.f15621b.canScrollHorizontally(1)) {
                iC = (layoutManager.f15633n - layoutManager.C()) - layoutManager.D();
            } else {
                iC = 0;
            }
        } else if (i10 != 8192) {
            iC = 0;
            iE = 0;
        } else {
            iE = recyclerView2.canScrollVertically(-1) ? -((layoutManager.f15634o - layoutManager.E()) - layoutManager.B()) : 0;
            if (layoutManager.f15621b.canScrollHorizontally(-1)) {
                iC = -((layoutManager.f15633n - layoutManager.C()) - layoutManager.D());
            } else {
                iC = 0;
            }
        }
        if (iE == 0 && iC == 0) {
            return false;
        }
        layoutManager.f15621b.a0(iC, iE, true);
        return true;
    }
}
