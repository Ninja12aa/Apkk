package androidx.work.impl.diagnostics;

import N1.C;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.work.impl.workers.DiagnosticsWorker;
import androidx.work.l;
import androidx.work.m;
import java.util.Collections;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f16110a = l.g("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(@NonNull Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        l lVarE = l.e();
        String str = f16110a;
        lVarE.a(str, "Requesting diagnostics");
        try {
            C cB = C.b(context);
            m.f16167d.getClass();
            Intrinsics.checkNotNullParameter(DiagnosticsWorker.class, "workerClass");
            m mVarA = new m.a(DiagnosticsWorker.class).a();
            cB.getClass();
            cB.a(Collections.singletonList(mVarA));
        } catch (IllegalStateException e10) {
            l.e().d(str, "WorkManager is not initialized", e10);
        }
    }
}
