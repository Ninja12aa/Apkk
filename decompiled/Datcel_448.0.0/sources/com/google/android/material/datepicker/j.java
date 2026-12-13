package com.google.android.material.datepicker;

import android.os.Message;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import k.C0894d;
import o.AbstractC1019a;
import q.W0;

/* loaded from: classes.dex */
public final class j implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10387a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10388b;

    public /* synthetic */ j(Object obj, int i9) {
        this.f10387a = i9;
        this.f10388b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        switch (this.f10387a) {
            case 0:
                k kVar = (k) this.f10388b;
                int i9 = kVar.f10392o0;
                if (i9 != 2) {
                    if (i9 == 1) {
                        kVar.a0(2);
                        break;
                    }
                } else {
                    kVar.a0(1);
                    break;
                }
                break;
            case 1:
                C0894d c0894d = (C0894d) this.f10388b;
                Message obtain = (view != c0894d.f13548i || (message3 = c0894d.f13550k) == null) ? (view != c0894d.l || (message2 = c0894d.f13551n) == null) ? (view != c0894d.f13552o || (message = c0894d.f13554q) == null) ? null : Message.obtain(message) : Message.obtain(message2) : Message.obtain(message3);
                if (obtain != null) {
                    obtain.sendToTarget();
                }
                c0894d.f13538E.obtainMessage(1, c0894d.f13541b).sendToTarget();
                break;
            case 2:
                ((AbstractC1019a) this.f10388b).a();
                break;
            default:
                W0 w02 = ((Toolbar) this.f10388b).f8738b0;
                p.n nVar = w02 == null ? null : w02.f15224b;
                if (nVar != null) {
                    nVar.collapseActionView();
                    break;
                }
                break;
        }
    }
}
