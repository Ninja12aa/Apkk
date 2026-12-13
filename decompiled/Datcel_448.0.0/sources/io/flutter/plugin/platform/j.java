package io.flutter.plugin.platform;

import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements View.OnFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12791a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f12792b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f12793c;

    public /* synthetic */ j(i iVar, int i9, int i10) {
        this.f12791a = i10;
        this.f12793c = iVar;
        this.f12792b = i9;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z8) {
        switch (this.f12791a) {
            case 0:
                p pVar = (p) this.f12793c;
                int i9 = this.f12792b;
                if (!z8) {
                    io.flutter.plugin.editing.i iVar = pVar.f12836t;
                    if (iVar != null) {
                        iVar.b(i9);
                        break;
                    }
                } else {
                    Z6.r rVar = (Z6.r) pVar.f12837u.f5717b;
                    if (rVar != null) {
                        rVar.a("viewFocused", Integer.valueOf(i9), null);
                        break;
                    }
                }
                break;
            default:
                o oVar = (o) this.f12793c;
                int i10 = this.f12792b;
                if (!z8) {
                    io.flutter.plugin.editing.i iVar2 = oVar.f12811f;
                    if (iVar2 != null) {
                        iVar2.b(i10);
                        break;
                    }
                } else {
                    Z6.r rVar2 = (Z6.r) oVar.f12812t.f5717b;
                    if (rVar2 != null) {
                        rVar2.a("viewFocused", Integer.valueOf(i10), null);
                        break;
                    }
                }
                break;
        }
    }
}
