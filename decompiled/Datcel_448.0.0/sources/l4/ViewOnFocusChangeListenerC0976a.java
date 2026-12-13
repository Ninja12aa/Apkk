package l4;

import android.view.View;

/* renamed from: l4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnFocusChangeListenerC0976a implements View.OnFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14038a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f14039b;

    public /* synthetic */ ViewOnFocusChangeListenerC0976a(o oVar, int i9) {
        this.f14038a = i9;
        this.f14039b = oVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z8) {
        switch (this.f14038a) {
            case 0:
                d dVar = (d) this.f14039b;
                dVar.t(dVar.u());
                break;
            default:
                j jVar = (j) this.f14039b;
                jVar.l = z8;
                jVar.q();
                if (!z8) {
                    jVar.t(false);
                    jVar.m = false;
                    break;
                }
                break;
        }
    }
}
