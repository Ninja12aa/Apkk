package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import E1.c;
import L4.a;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import b2.i;
import b2.q;
import h2.RunnableC1033d;
import java.util.concurrent.Executor;
import l2.AbstractC1382a;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f6477a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int intValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i6 = intent.getExtras().getInt("attemptNumber");
        q.b(context);
        C1567k a6 = i.a();
        a6.G(queryParameter);
        a6.f12440Q = AbstractC1382a.b(intValue);
        if (queryParameter2 != null) {
            a6.f12439M = Base64.decode(queryParameter2, 0);
        }
        a aVar = q.a().f6231d;
        ((Executor) aVar.f1921e).execute(new RunnableC1033d(aVar, a6.g(), i6, new c(10)));
    }
}
