package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import H1.RunnableC0146c;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import c0.RunnableC0726o;
import g3.J1;
import m2.j;
import m2.q;
import s2.g;
import w2.AbstractC1843a;

/* loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f6700a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int intValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i5 = intent.getExtras().getInt("attemptNumber");
        q.b(context);
        J1 a3 = j.a();
        a3.k(queryParameter);
        a3.f9190U = AbstractC1843a.b(intValue);
        if (queryParameter2 != null) {
            a3.f9191V = Base64.decode(queryParameter2, 0);
        }
        g gVar = q.a().f10921d;
        j c6 = a3.c();
        RunnableC0146c runnableC0146c = new RunnableC0146c(24);
        gVar.getClass();
        gVar.f11737e.execute(new RunnableC0726o(gVar, c6, i5, runnableC0146c));
    }
}
