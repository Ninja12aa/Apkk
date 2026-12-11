package e1;

import android.view.View;
import android.view.ViewGroup;
import mx.kelder.R;

/* renamed from: e1.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1284D extends t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f8529a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f8530b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f8531c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1296i f8532d;

    public C1284D(C1296i c1296i, ViewGroup viewGroup, View view, View view2) {
        this.f8532d = c1296i;
        this.f8529a = viewGroup;
        this.f8530b = view;
        this.f8531c = view2;
    }

    @Override // e1.t, e1.r
    public final void a() {
        this.f8529a.getOverlay().remove(this.f8530b);
    }

    @Override // e1.t, e1.r
    public final void b() {
        View view = this.f8530b;
        if (view.getParent() == null) {
            this.f8529a.getOverlay().add(view);
        } else {
            this.f8532d.g();
        }
    }

    @Override // e1.r
    public final void e(s sVar) {
        this.f8531c.setTag(R.id.save_overlay_view, null);
        this.f8529a.getOverlay().remove(this.f8530b);
        sVar.z(this);
    }
}
