package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.p;
import androidx.core.view.accessibility.q;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class h extends androidx.core.view.a {

    /* renamed from: d, reason: collision with root package name */
    final RecyclerView f4307d;

    /* renamed from: e, reason: collision with root package name */
    private final a f4308e;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a extends androidx.core.view.a {

        /* renamed from: d, reason: collision with root package name */
        final h f4309d;

        /* renamed from: e, reason: collision with root package name */
        private Map f4310e = new WeakHashMap();

        public a(h hVar) {
            this.f4309d = hVar;
        }

        @Override // androidx.core.view.a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = (androidx.core.view.a) this.f4310e.get(view);
            if (aVar != null) {
                return aVar.a(view, accessibilityEvent);
            }
            return super.a(view, accessibilityEvent);
        }

        @Override // androidx.core.view.a
        public q b(View view) {
            androidx.core.view.a aVar = (androidx.core.view.a) this.f4310e.get(view);
            if (aVar != null) {
                return aVar.b(view);
            }
            return super.b(view);
        }

        @Override // androidx.core.view.a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = (androidx.core.view.a) this.f4310e.get(view);
            if (aVar != null) {
                aVar.f(view, accessibilityEvent);
            } else {
                super.f(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.a
        public void g(View view, p pVar) {
            if (!this.f4309d.o() && this.f4309d.f4307d.getLayoutManager() != null) {
                this.f4309d.f4307d.getLayoutManager().O0(view, pVar);
                androidx.core.view.a aVar = (androidx.core.view.a) this.f4310e.get(view);
                if (aVar != null) {
                    aVar.g(view, pVar);
                    return;
                } else {
                    super.g(view, pVar);
                    return;
                }
            }
            super.g(view, pVar);
        }

        @Override // androidx.core.view.a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = (androidx.core.view.a) this.f4310e.get(view);
            if (aVar != null) {
                aVar.h(view, accessibilityEvent);
            } else {
                super.h(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.a
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = (androidx.core.view.a) this.f4310e.get(viewGroup);
            if (aVar != null) {
                return aVar.i(viewGroup, view, accessibilityEvent);
            }
            return super.i(viewGroup, view, accessibilityEvent);
        }

        @Override // androidx.core.view.a
        public boolean j(View view, int i6, Bundle bundle) {
            if (!this.f4309d.o() && this.f4309d.f4307d.getLayoutManager() != null) {
                androidx.core.view.a aVar = (androidx.core.view.a) this.f4310e.get(view);
                if (aVar != null) {
                    if (aVar.j(view, i6, bundle)) {
                        return true;
                    }
                } else if (super.j(view, i6, bundle)) {
                    return true;
                }
                return this.f4309d.f4307d.getLayoutManager().i1(view, i6, bundle);
            }
            return super.j(view, i6, bundle);
        }

        @Override // androidx.core.view.a
        public void l(View view, int i6) {
            androidx.core.view.a aVar = (androidx.core.view.a) this.f4310e.get(view);
            if (aVar != null) {
                aVar.l(view, i6);
            } else {
                super.l(view, i6);
            }
        }

        @Override // androidx.core.view.a
        public void m(View view, AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = (androidx.core.view.a) this.f4310e.get(view);
            if (aVar != null) {
                aVar.m(view, accessibilityEvent);
            } else {
                super.m(view, accessibilityEvent);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public androidx.core.view.a n(View view) {
            return (androidx.core.view.a) this.f4310e.remove(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void o(View view) {
            androidx.core.view.a l6 = ViewCompat.l(view);
            if (l6 != null && l6 != this) {
                this.f4310e.put(view, l6);
            }
        }
    }

    public h(RecyclerView recyclerView) {
        this.f4307d = recyclerView;
        androidx.core.view.a n6 = n();
        if (n6 != null && (n6 instanceof a)) {
            this.f4308e = (a) n6;
        } else {
            this.f4308e = new a(this);
        }
    }

    @Override // androidx.core.view.a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !o()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().K0(accessibilityEvent);
            }
        }
    }

    @Override // androidx.core.view.a
    public void g(View view, p pVar) {
        super.g(view, pVar);
        if (!o() && this.f4307d.getLayoutManager() != null) {
            this.f4307d.getLayoutManager().M0(pVar);
        }
    }

    @Override // androidx.core.view.a
    public boolean j(View view, int i6, Bundle bundle) {
        if (super.j(view, i6, bundle)) {
            return true;
        }
        if (!o() && this.f4307d.getLayoutManager() != null) {
            return this.f4307d.getLayoutManager().g1(i6, bundle);
        }
        return false;
    }

    public androidx.core.view.a n() {
        return this.f4308e;
    }

    boolean o() {
        return this.f4307d.m0();
    }
}
