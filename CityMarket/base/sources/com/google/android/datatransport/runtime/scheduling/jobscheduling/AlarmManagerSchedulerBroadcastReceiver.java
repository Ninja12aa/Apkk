package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import X4.d;
import X4.n;
import X4.r;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import androidx.camera.camera2.impl.RunnableC1312f;

/* JADX INFO: loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f17090a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i10 = intent.getExtras().getInt("attemptNumber");
        r.b(context);
        d.b bVarA = n.a();
        bVarA.b(queryParameter);
        bVarA.f9395c = p116h5.a.b(iIntValue);
        if (queryParameter2 != null) {
            bVarA.f9394b = Base64.decode(queryParameter2, 0);
        }
        p053d5.d dVar = r.a().f9423d;
        d dVarA = bVarA.a();
        p053d5.a aVar = new p053d5.a();
        dVar.getClass();
        dVar.f26464e.execute(new RunnableC1312f(dVar, dVarA, i10, aVar, 1));
    }
}
