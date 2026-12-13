package J5;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C0564x;
import com.google.android.gms.common.api.internal.DialogInterfaceOnCancelListenerC0565y;
import com.google.android.gms.common.api.internal.T;
import com.google.android.gms.internal.base.zao;
import com.google.android.gms.internal.p002firebaseauthapi.zzaei;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import r2.AbstractC1192f;
import r2.AbstractC1195i;

/* loaded from: classes.dex */
public final class E extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3839a = 0;

    /* renamed from: b, reason: collision with root package name */
    public Object f3840b;

    /* renamed from: c, reason: collision with root package name */
    public Object f3841c;

    public /* synthetic */ E() {
    }

    public void a() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Connectivity change received registered");
        }
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        F f9 = (F) this.f3840b;
        if (f9 != null) {
            Context context = f9.f3844c.f10961b;
            this.f3841c = context;
            context.registerReceiver(this, intentFilter);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f3839a) {
            case 0:
                F f9 = (F) this.f3840b;
                if (f9 != null && f9.a()) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    F f10 = (F) this.f3840b;
                    f10.f3844c.getClass();
                    FirebaseMessaging.b(f10, 0L);
                    Context context2 = (Context) this.f3841c;
                    if (context2 != null) {
                        context2.unregisterReceiver(this);
                    }
                    this.f3840b = null;
                    return;
                }
                return;
            case 1:
                Activity activity = (Activity) ((WeakReference) this.f3840b).get();
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f3841c;
                if (activity == null) {
                    Log.e("FederatedAuthReceiver", "Failed to unregister BroadcastReceiver because the Activity that launched this flow has been garbage collected; please do not finish() your Activity while performing a FederatedAuthProvider operation.");
                    taskCompletionSource.setException(zzaei.zza(new Status(17499, "Activity that started the web operation is no longer alive; see logcat for details", null, null)));
                    D2.p.m(context);
                    return;
                }
                if (intent.hasExtra("com.google.firebase.auth.internal.OPERATION")) {
                    String stringExtra = intent.getStringExtra("com.google.firebase.auth.internal.OPERATION");
                    if ("com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA".equals(stringExtra)) {
                        taskCompletionSource.setResult(intent.getStringExtra("com.google.firebase.auth.internal.RECAPTCHA_TOKEN"));
                        D2.p.m(context);
                        return;
                    } else {
                        taskCompletionSource.setException(zzaei.zza(AbstractC1195i.w("WEB_CONTEXT_CANCELED:Unknown operation received (" + stringExtra + ")")));
                        return;
                    }
                }
                HashMap hashMap = Y4.G.f7908a;
                if (!intent.hasExtra("com.google.firebase.auth.internal.STATUS")) {
                    if (intent.hasExtra("com.google.firebase.auth.internal.EXTRA_CANCELED")) {
                        taskCompletionSource.setException(zzaei.zza(AbstractC1195i.w("WEB_CONTEXT_CANCELED")));
                        D2.p.m(context);
                        return;
                    }
                    return;
                }
                com.google.android.gms.common.internal.D.b(intent.hasExtra("com.google.firebase.auth.internal.STATUS"));
                Parcelable.Creator<Status> creator = Status.CREATOR;
                byte[] byteArrayExtra = intent.getByteArrayExtra("com.google.firebase.auth.internal.STATUS");
                taskCompletionSource.setException(zzaei.zza((Status) (byteArrayExtra != null ? AbstractC1192f.c(byteArrayExtra, creator) : null)));
                D2.p.m(context);
                return;
            default:
                Uri data = intent.getData();
                if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
                    C0564x c0564x = (C0564x) this.f3840b;
                    DialogInterfaceOnCancelListenerC0565y dialogInterfaceOnCancelListenerC0565y = (DialogInterfaceOnCancelListenerC0565y) ((T) c0564x.f10079b).f10034c;
                    dialogInterfaceOnCancelListenerC0565y.f10081b.set(null);
                    zao zaoVar = dialogInterfaceOnCancelListenerC0565y.f10085f.f10056A;
                    zaoVar.sendMessage(zaoVar.obtainMessage(3));
                    AlertDialog alertDialog = (AlertDialog) c0564x.f10078a;
                    if (alertDialog.isShowing()) {
                        alertDialog.dismiss();
                    }
                    synchronized (this) {
                        try {
                            Context context3 = (Context) this.f3841c;
                            if (context3 != null) {
                                context3.unregisterReceiver(this);
                            }
                            this.f3841c = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                return;
        }
    }

    public E(D2.p pVar, Activity activity, TaskCompletionSource taskCompletionSource) {
        this.f3840b = new WeakReference(activity);
        this.f3841c = taskCompletionSource;
    }

    public E(C0564x c0564x) {
        this.f3840b = c0564x;
    }
}
