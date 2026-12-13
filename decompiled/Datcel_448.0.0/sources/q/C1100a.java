package q;

import androidx.appcompat.widget.ActionBarContextView;

/* renamed from: q.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1100a implements U.Q {

    /* renamed from: a, reason: collision with root package name */
    public int f15239a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f15240b;

    /* renamed from: c, reason: collision with root package name */
    public Object f15241c;

    @Override // U.Q
    public void a() {
        if (this.f15240b) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.f15241c;
        actionBarContextView.f8603f = null;
        super/*android.view.View*/.setVisibility(this.f15239a);
    }

    @Override // U.Q
    public void b() {
        this.f15240b = true;
    }

    @Override // U.Q
    public void c() {
        super/*android.view.View*/.setVisibility(0);
        this.f15240b = false;
    }
}
