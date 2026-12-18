package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.RestrictTo;
import androidx.work.i;
import androidx.work.impl.workers.DiagnosticsWorker;
import androidx.work.k;
import androidx.work.p;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@RestrictTo
/* loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    private static final String f5103a = i.f("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        i.c().a(f5103a, "Requesting diagnostics", new Throwable[0]);
        try {
            p.f(context).b(k.d(DiagnosticsWorker.class));
        } catch (IllegalStateException e6) {
            i.c().b(f5103a, "WorkManager is not initialized", e6);
        }
    }
}
