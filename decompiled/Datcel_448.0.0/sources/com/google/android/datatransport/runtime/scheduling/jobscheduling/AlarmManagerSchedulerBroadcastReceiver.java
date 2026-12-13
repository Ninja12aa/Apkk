package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import B2.c;
import Y2.i;
import Y2.p;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import e3.e;
import i3.AbstractC0810a;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import p2.b;

/* loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f9906a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int intValue = Integer.valueOf(intent.getData().getQueryParameter(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR)).intValue();
        int i9 = intent.getExtras().getInt("attemptNumber");
        p.b(context);
        b a2 = i.a();
        a2.C(queryParameter);
        a2.f14914d = AbstractC0810a.b(intValue);
        if (queryParameter2 != null) {
            a2.f14913c = Base64.decode(queryParameter2, 0);
        }
        e3.i iVar = p.a().f7886d;
        i j9 = a2.j();
        c cVar = new c(10);
        iVar.getClass();
        iVar.f11563e.execute(new e(iVar, j9, i9, cVar));
    }
}
