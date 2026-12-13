package u8;

import L0.w;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import k.C0881A;
import k.C0892b;

/* loaded from: classes.dex */
public class e extends C0881A {
    @Override // k.C0881A, l0.DialogInterfaceOnCancelListenerC0958q
    public final Dialog a0(Bundle bundle) {
        this.f13935q0 = false;
        Dialog dialog = this.f13940v0;
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        io.flutter.plugin.platform.c cVar = new io.flutter.plugin.platform.c(this.f13999f);
        c cVar2 = new c();
        Object obj = this.f13974J;
        if (obj == null) {
            obj = o();
        }
        cVar2.f16725a = obj;
        cVar2.f16726b = cVar;
        Context q4 = q();
        int i9 = cVar.f12775a;
        w wVar = i9 > 0 ? new w(q4, i9) : new w(q4);
        C0892b c0892b = (C0892b) wVar.f4274b;
        c0892b.f13529k = false;
        c0892b.f13525g = (String) cVar.f12777c;
        c0892b.f13526h = cVar2;
        c0892b.f13527i = (String) cVar.f12778d;
        c0892b.f13528j = cVar2;
        c0892b.f13524f = (String) cVar.f12779e;
        return wVar.e();
    }
}
