package a3;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.expandable.ExpandableWidget;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final View f77a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f78b = false;

    /* renamed from: c, reason: collision with root package name */
    private int f79c = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public a(ExpandableWidget expandableWidget) {
        this.f77a = (View) expandableWidget;
    }

    private void a() {
        ViewParent parent = this.f77a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).f(this.f77a);
        }
    }

    public int b() {
        return this.f79c;
    }

    public boolean c() {
        return this.f78b;
    }

    public void d(Bundle bundle) {
        this.f78b = bundle.getBoolean("expanded", false);
        this.f79c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f78b) {
            a();
        }
    }

    public Bundle e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f78b);
        bundle.putInt("expandedComponentIdHint", this.f79c);
        return bundle;
    }

    public void f(int i6) {
        this.f79c = i6;
    }
}
