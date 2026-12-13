package S1;

import android.view.View;
import android.widget.FrameLayout;
import com.linn.datcel.R;

/* loaded from: classes.dex */
public final class w extends n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f6276a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f6277b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f6278c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f6279d;

    public w(i iVar, FrameLayout frameLayout, View view, View view2) {
        this.f6279d = iVar;
        this.f6276a = frameLayout;
        this.f6277b = view;
        this.f6278c = view2;
    }

    @Override // S1.n, S1.l
    public final void b() {
        this.f6276a.getOverlay().remove(this.f6277b);
    }

    @Override // S1.l
    public final void c(m mVar) {
        this.f6278c.setTag(R.id.save_overlay_view, null);
        this.f6276a.getOverlay().remove(this.f6277b);
        mVar.v(this);
    }

    @Override // S1.n, S1.l
    public final void d() {
        View view = this.f6277b;
        if (view.getParent() == null) {
            this.f6276a.getOverlay().add(view);
        } else {
            this.f6279d.c();
        }
    }
}
