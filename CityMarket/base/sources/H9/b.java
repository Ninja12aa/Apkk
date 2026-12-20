package H9;

import android.content.DialogInterface;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2842b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f2841a = i10;
        this.f2842b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        Object obj = this.f2842b;
        switch (this.f2841a) {
            case 0:
                e eVar = e.f2844a;
                e.a callback = (e.a) obj;
                Intrinsics.checkNotNullParameter(callback, "$callback");
                callback.b();
                break;
            default:
                p136i9.g.V(((p297sb.i) obj).f35903c.f(), "userRejectedGMSUpdate", true, null, false, 12);
                break;
        }
    }
}
