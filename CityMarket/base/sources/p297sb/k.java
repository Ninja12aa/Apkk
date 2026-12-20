package p297sb;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import com.huawei.hms.api.ConnectionResult;
import com.onesignal.common.AndroidUtils;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p227o5.C3128e;
import p227o5.C3129f;
import p316te.G;

/* JADX INFO: compiled from: GooglePlayServicesUpgradePrompt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@e(c = "com.onesignal.notifications.internal.registration.impl.GooglePlayServicesUpgradePrompt$showUpdateGPSDialog$2", f = "GooglePlayServicesUpgradePrompt.kt", l = {}, m = "invokeSuspend")
public final class k extends i implements Function2<G, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f35906a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(i iVar, b<? super k> bVar) {
        super(2, bVar);
        this.f35906a = iVar;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
        return new k(this.f35906a, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<? super Unit> bVar) {
        return ((k) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        q.b(obj);
        final i iVar = this.f35906a;
        final Activity f25776f = iVar.f35901a.getF25776f();
        if (f25776f == null) {
            return Unit.f31176a;
        }
        AndroidUtils.f25600a.getClass();
        String strD = AndroidUtils.d(f25776f, "onesignal_gms_missing_alert_text", "To receive push notifications please press 'Update' to enable 'Google Play services'.");
        String strD2 = AndroidUtils.d(f25776f, "onesignal_gms_missing_alert_button_update", "Update");
        String strD3 = AndroidUtils.d(f25776f, "onesignal_gms_missing_alert_button_skip", "Skip");
        new AlertDialog.Builder(f25776f).setMessage(strD).setPositiveButton(strD2, new DialogInterface.OnClickListener() { // from class: sb.j
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                Activity activity = f25776f;
                int i11 = i.f35900d;
                i iVar2 = iVar;
                iVar2.getClass();
                try {
                    C3128e c3128e = C3128e.f33900e;
                    Intrinsics.checkNotNullExpressionValue(c3128e, "getInstance(...)");
                    PendingIntent activity2 = null;
                    Intent intentB = c3128e.b(activity, c3128e.c(iVar2.f35901a.f(), C3129f.f33902a), null);
                    if (intentB != null) {
                        activity2 = PendingIntent.getActivity(activity, ConnectionResult.NETWORK_ERROR, intentB, 201326592);
                    }
                    if (activity2 != null) {
                        activity2.send();
                    }
                } catch (PendingIntent.CanceledException e10) {
                    e10.printStackTrace();
                }
            }
        }).setNegativeButton(strD3, new H9.b(iVar, 1)).setNeutralButton(AndroidUtils.d(f25776f, "onesignal_gms_missing_alert_button_close", "Close"), (DialogInterface.OnClickListener) null).create().show();
        return Unit.f31176a;
    }
}
