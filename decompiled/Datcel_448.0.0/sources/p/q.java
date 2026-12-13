package p;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class q implements MenuItem.OnActionExpandListener {

    /* renamed from: a, reason: collision with root package name */
    public final MenuItem.OnActionExpandListener f14873a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f14874b;

    public q(s sVar, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f14874b = sVar;
        this.f14873a = onActionExpandListener;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.f14873a.onMenuItemActionCollapse(this.f14874b.k(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.f14873a.onMenuItemActionExpand(this.f14874b.k(menuItem));
    }
}
