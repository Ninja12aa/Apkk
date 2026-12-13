package n7;

import R2.o;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import kotlin.jvm.internal.k;

/* renamed from: n7.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC1010a implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14384a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14385b;

    public /* synthetic */ DialogInterfaceOnClickListenerC1010a(Object obj, int i9) {
        this.f14384a = i9;
        this.f14385b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        switch (this.f14384a) {
            case 0:
                EnumC1015f enumC1015f = EnumC1015f.FAILURE;
                C1011b c1011b = (C1011b) this.f14385b;
                c1011b.f14391v.f(enumC1015f);
                c1011b.e0();
                c1011b.f14390u.startActivity(new Intent("android.settings.SECURITY_SETTINGS"));
                break;
            case 1:
                EnumC1015f enumC1015f2 = EnumC1015f.FAILURE;
                C1011b c1011b2 = (C1011b) this.f14385b;
                c1011b2.f14391v.f(enumC1015f2);
                c1011b2.e0();
                break;
            default:
                R2.i this$0 = (R2.i) this.f14385b;
                k.f(this$0, "this$0");
                View e02 = this$0.e0(false);
                Dialog dialog = this$0.f13940v0;
                if (dialog != null) {
                    dialog.setContentView(e02);
                }
                o oVar = this$0.f5762K0;
                if (oVar != null) {
                    this$0.l0(oVar);
                    break;
                }
                break;
        }
    }
}
