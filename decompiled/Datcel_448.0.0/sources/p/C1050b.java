package p;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;
import q.AbstractViewOnTouchListenerC1142v0;
import q.C1112g;
import q.C1114h;
import q.C1118j;
import q.C1120k;

/* renamed from: p.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1050b extends AbstractViewOnTouchListenerC1142v0 {

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ int f14767w = 0;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ View f14768x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1050b(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f14768x = actionMenuItemView;
    }

    @Override // q.AbstractViewOnTouchListenerC1142v0
    public final B b() {
        C1112g c1112g;
        switch (this.f14767w) {
            case 0:
                AbstractC1051c abstractC1051c = ((ActionMenuItemView) this.f14768x).f8562z;
                if (abstractC1051c == null || (c1112g = ((C1114h) abstractC1051c).f15296a.f15309G) == null) {
                    return null;
                }
                return c1112g.a();
            default:
                C1112g c1112g2 = ((C1118j) this.f14768x).f15299d.f15308F;
                if (c1112g2 == null) {
                    return null;
                }
                return c1112g2.a();
        }
    }

    @Override // q.AbstractViewOnTouchListenerC1142v0
    public final boolean c() {
        B b9;
        switch (this.f14767w) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.f14768x;
                k kVar = actionMenuItemView.f8560x;
                return kVar != null && kVar.c(actionMenuItemView.f8557u) && (b9 = b()) != null && b9.b();
            default:
                ((C1118j) this.f14768x).f15299d.l();
                return true;
        }
    }

    @Override // q.AbstractViewOnTouchListenerC1142v0
    public boolean d() {
        switch (this.f14767w) {
            case 1:
                C1120k c1120k = ((C1118j) this.f14768x).f15299d;
                if (c1120k.f15310H != null) {
                    return false;
                }
                c1120k.c();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1050b(C1118j c1118j, C1118j c1118j2) {
        super(c1118j2);
        this.f14768x = c1118j;
    }
}
