package p221o;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.a;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: StandaloneActionMode.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends b implements f.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f33767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ActionBarContextView f33768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b.a f33769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference<View> f33770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f33771g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f33772h;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z10) {
        this.f33767c = context;
        this.f33768d = actionBarContextView;
        this.f33769e = aVar;
        f fVar = new f(actionBarContextView.getContext());
        fVar.f11120l = 1;
        this.f33772h = fVar;
        fVar.f11113e = this;
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final boolean a(@NonNull f fVar, @NonNull MenuItem menuItem) {
        return this.f33769e.a(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.f.a
    public final void b(@NonNull f fVar) {
        i();
        a aVar = this.f33768d.f34733d;
        if (aVar != null) {
            aVar.o();
        }
    }

    @Override // p221o.b
    public final void c() {
        if (this.f33771g) {
            return;
        }
        this.f33771g = true;
        this.f33769e.d(this);
    }

    @Override // p221o.b
    public final View d() {
        WeakReference<View> weakReference = this.f33770f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // p221o.b
    public final f e() {
        return this.f33772h;
    }

    @Override // p221o.b
    public final MenuInflater f() {
        return new g(this.f33768d.getContext());
    }

    @Override // p221o.b
    public final CharSequence g() {
        return this.f33768d.getSubtitle();
    }

    @Override // p221o.b
    public final CharSequence h() {
        return this.f33768d.getTitle();
    }

    @Override // p221o.b
    public final void i() {
        this.f33769e.b(this, this.f33772h);
    }

    @Override // p221o.b
    public final boolean j() {
        return this.f33768d.f11223s;
    }

    @Override // p221o.b
    public final void k(View view) {
        this.f33768d.setCustomView(view);
        this.f33770f = view != null ? new WeakReference<>(view) : null;
    }

    @Override // p221o.b
    public final void l(int i10) {
        m(this.f33767c.getString(i10));
    }

    @Override // p221o.b
    public final void m(CharSequence charSequence) {
        this.f33768d.setSubtitle(charSequence);
    }

    @Override // p221o.b
    public final void n(int i10) {
        o(this.f33767c.getString(i10));
    }

    @Override // p221o.b
    public final void o(CharSequence charSequence) {
        this.f33768d.setTitle(charSequence);
    }

    @Override // p221o.b
    public final void p(boolean z10) {
        this.f33760b = z10;
        this.f33768d.setTitleOptional(z10);
    }
}
