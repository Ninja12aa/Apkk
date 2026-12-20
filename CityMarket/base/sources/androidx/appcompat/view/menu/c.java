package androidx.appcompat.view.menu;

import android.view.MenuItem;

/* JADX INFO: compiled from: CascadingMenuPopup.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b.d f11088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MenuItem f11089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f11090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b.c f11091d;

    public c(b.c cVar, b.d dVar, MenuItem menuItem, f fVar) {
        this.f11091d = cVar;
        this.f11088a = dVar;
        this.f11089b = menuItem;
        this.f11090c = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b.d dVar = this.f11088a;
        if (dVar != null) {
            b.c cVar = this.f11091d;
            b.this.f11056A = true;
            dVar.f11086b.c(false);
            b.this.f11056A = false;
        }
        MenuItem menuItem = this.f11089b;
        if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
            this.f11090c.q(menuItem, null, 4);
        }
    }
}
