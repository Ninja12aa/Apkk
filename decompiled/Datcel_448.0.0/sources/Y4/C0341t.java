package Y4;

import X4.AbstractC0315o;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzaei;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import r2.AbstractC1192f;
import r2.AbstractC1195i;

/* renamed from: Y4.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0341t extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f8010a;

    /* renamed from: b, reason: collision with root package name */
    public final TaskCompletionSource f8011b;

    /* renamed from: c, reason: collision with root package name */
    public final FirebaseAuth f8012c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC0315o f8013d;

    public C0341t(D2.p pVar, Activity activity, TaskCompletionSource taskCompletionSource, FirebaseAuth firebaseAuth, AbstractC0315o abstractC0315o) {
        this.f8010a = new WeakReference(activity);
        this.f8011b = taskCompletionSource;
        this.f8012c = firebaseAuth;
        this.f8013d = abstractC0315o;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i9 = 2;
        int i10 = 1;
        int i11 = 0;
        Activity activity = (Activity) this.f8010a.get();
        TaskCompletionSource taskCompletionSource = this.f8011b;
        if (activity == null) {
            Log.e("FederatedAuthReceiver", "Failed to unregister BroadcastReceiver because the Activity that launched this flow has been garbage collected; please do not finish() your Activity while performing a FederatedAuthProvider operation.");
            taskCompletionSource.setException(zzaei.zza(new Status(17499, "Activity that started the web operation is no longer alive; see logcat for details", null, null)));
            D2.p.m(context);
            return;
        }
        if (!intent.hasExtra("com.google.firebase.auth.internal.OPERATION")) {
            HashMap hashMap = G.f7908a;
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
        }
        String stringExtra = intent.getStringExtra("com.google.firebase.auth.internal.OPERATION");
        if ("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN".equals(stringExtra)) {
            this.f8012c.g(D2.p.l(intent)).addOnSuccessListener(new r(taskCompletionSource, context, i11)).addOnFailureListener(new C0339q(taskCompletionSource, context, i11));
            return;
        }
        boolean equals = "com.google.firebase.auth.internal.NONGMSCORE_LINK".equals(stringExtra);
        AbstractC0315o abstractC0315o = this.f8013d;
        if (equals) {
            X4.K l = D2.p.l(intent);
            abstractC0315o.getClass();
            FirebaseAuth.getInstance(Q4.i.g(((C0329g) abstractC0315o).f7967c)).h(abstractC0315o, l).addOnSuccessListener(new r(taskCompletionSource, context, i10)).addOnFailureListener(new C0339q(taskCompletionSource, context, i10));
        } else if ("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE".equals(stringExtra)) {
            X4.K l8 = D2.p.l(intent);
            abstractC0315o.getClass();
            FirebaseAuth.getInstance(Q4.i.g(((C0329g) abstractC0315o).f7967c)).p(abstractC0315o, l8).addOnSuccessListener(new r(taskCompletionSource, context, i9)).addOnFailureListener(new C0339q(taskCompletionSource, context, i9));
        } else {
            taskCompletionSource.setException(zzaei.zza(AbstractC1195i.w("WEB_CONTEXT_CANCELED:Unknown operation received (" + stringExtra + ")")));
        }
    }
}
