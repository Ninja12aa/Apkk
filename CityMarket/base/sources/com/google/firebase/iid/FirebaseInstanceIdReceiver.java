package com.google.firebase.iid;

import W5.m;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.messaging.C2470i;
import com.google.firebase.messaging.r;
import java.util.concurrent.ExecutionException;
import p211n5.AbstractC3115c;
import p211n5.C3113a;

/* JADX INFO: loaded from: classes.dex */
public final class FirebaseInstanceIdReceiver extends AbstractC3115c {
    @Override // p211n5.AbstractC3115c
    public final int a(@NonNull Context context, @NonNull C3113a c3113a) {
        try {
            return ((Integer) m.a(new C2470i(context).b(c3113a.f33616a))).intValue();
        } catch (InterruptedException | ExecutionException e10) {
            Log.e("FirebaseMessaging", "Failed to send message to service.", e10);
            return 500;
        }
    }

    @Override // p211n5.AbstractC3115c
    public final void b(@NonNull Bundle bundle) {
        Intent intentPutExtras = new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(bundle);
        if (r.d(intentPutExtras)) {
            r.c(intentPutExtras.getExtras(), "_nd");
        }
    }
}
