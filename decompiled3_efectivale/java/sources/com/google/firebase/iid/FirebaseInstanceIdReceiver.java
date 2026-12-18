package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.cloudmessaging.a;
import com.google.android.gms.tasks.f;
import com.google.firebase.messaging.h0;
import com.google.firebase.messaging.n;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class FirebaseInstanceIdReceiver extends a {
    @Override // com.google.android.gms.cloudmessaging.a
    protected final int b(Context context, CloudMessage cloudMessage) {
        try {
            return ((Integer) f.a(new n(context).g(cloudMessage.t0()))).intValue();
        } catch (InterruptedException | ExecutionException e6) {
            Log.e("FirebaseMessaging", "Failed to send message to service.", e6);
            return 500;
        }
    }

    @Override // com.google.android.gms.cloudmessaging.a
    protected final void c(Context context, Bundle bundle) {
        Intent putExtras = new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(bundle);
        if (h0.A(putExtras)) {
            h0.s(putExtras);
        }
    }
}
