package u8;

import android.app.Activity;
import android.content.DialogInterface;
import k.AbstractActivityC0897g;
import kotlin.jvm.internal.k;
import l0.AbstractComponentCallbacksC0965x;
import l0.C0926I;
import l0.C0930M;

/* loaded from: classes.dex */
public final class c implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public Object f16725a;

    /* renamed from: b, reason: collision with root package name */
    public io.flutter.plugin.platform.c f16726b;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        io.flutter.plugin.platform.c cVar = this.f16726b;
        int i10 = cVar.f12776b;
        if (i9 == -1) {
            String[] permissions = (String[]) cVar.f12780f;
            Object obj = this.f16725a;
            if (!(obj instanceof AbstractComponentCallbacksC0965x)) {
                if (!(obj instanceof Activity)) {
                    throw new RuntimeException("Host must be an Activity or Fragment!");
                }
                Activity activity = (Activity) obj;
                (activity instanceof AbstractActivityC0897g ? new v8.a((AbstractActivityC0897g) activity, 1) : new v8.a(activity, 0)).b(i10, permissions);
                return;
            }
            AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = (AbstractComponentCallbacksC0965x) obj;
            if (abstractComponentCallbacksC0965x.f13972H == null) {
                throw new IllegalStateException(h.e.k("Fragment ", abstractComponentCallbacksC0965x, " not attached to Activity"));
            }
            C0930M s5 = abstractComponentCallbacksC0965x.s();
            if (s5.f13759E != null) {
                s5.f13760F.addLast(new C0926I(abstractComponentCallbacksC0965x.f13997e, i10));
                s5.f13759E.a(permissions);
            } else {
                s5.f13790w.getClass();
                k.f(permissions, "permissions");
            }
        }
    }
}
