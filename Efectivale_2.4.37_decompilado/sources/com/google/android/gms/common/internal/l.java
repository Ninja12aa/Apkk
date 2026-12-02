package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class l extends h2.e {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ BaseGmsClient f7448b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(BaseGmsClient baseGmsClient, Looper looper) {
        super(looper);
        this.f7448b = baseGmsClient;
    }

    private static final void a(Message message) {
        m mVar = (m) message.obj;
        mVar.b();
        mVar.e();
    }

    private static final boolean b(Message message) {
        int i6 = message.what;
        if (i6 == 2 || i6 == 1 || i6 == 7) {
            return true;
        }
        return false;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        BaseGmsClient.BaseConnectionCallbacks baseConnectionCallbacks;
        BaseGmsClient.BaseConnectionCallbacks baseConnectionCallbacks2;
        ConnectionResult connectionResult;
        ConnectionResult connectionResult2;
        ConnectionResult connectionResult3;
        ConnectionResult connectionResult4;
        boolean z6;
        if (this.f7448b.C.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i6 = message.what;
        if ((i6 != 1 && i6 != 7 && ((i6 != 4 || this.f7448b.y()) && message.what != 5)) || this.f7448b.g()) {
            int i7 = message.what;
            PendingIntent pendingIntent = null;
            if (i7 == 4) {
                this.f7448b.f7393z = new ConnectionResult(message.arg2);
                if (BaseGmsClient.m0(this.f7448b)) {
                    BaseGmsClient baseGmsClient = this.f7448b;
                    z6 = baseGmsClient.A;
                    if (!z6) {
                        baseGmsClient.n0(3, null);
                        return;
                    }
                }
                BaseGmsClient baseGmsClient2 = this.f7448b;
                connectionResult3 = baseGmsClient2.f7393z;
                if (connectionResult3 != null) {
                    connectionResult4 = baseGmsClient2.f7393z;
                } else {
                    connectionResult4 = new ConnectionResult(8);
                }
                this.f7448b.f7383p.a(connectionResult4);
                this.f7448b.Q(connectionResult4);
                return;
            }
            if (i7 == 5) {
                BaseGmsClient baseGmsClient3 = this.f7448b;
                connectionResult = baseGmsClient3.f7393z;
                if (connectionResult != null) {
                    connectionResult2 = baseGmsClient3.f7393z;
                } else {
                    connectionResult2 = new ConnectionResult(8);
                }
                this.f7448b.f7383p.a(connectionResult2);
                this.f7448b.Q(connectionResult2);
                return;
            }
            if (i7 == 3) {
                Object obj = message.obj;
                if (obj instanceof PendingIntent) {
                    pendingIntent = (PendingIntent) obj;
                }
                ConnectionResult connectionResult5 = new ConnectionResult(message.arg2, pendingIntent);
                this.f7448b.f7383p.a(connectionResult5);
                this.f7448b.Q(connectionResult5);
                return;
            }
            if (i7 == 6) {
                this.f7448b.n0(5, null);
                BaseGmsClient baseGmsClient4 = this.f7448b;
                baseConnectionCallbacks = baseGmsClient4.f7388u;
                if (baseConnectionCallbacks != null) {
                    baseConnectionCallbacks2 = baseGmsClient4.f7388u;
                    baseConnectionCallbacks2.onConnectionSuspended(message.arg2);
                }
                this.f7448b.R(message.arg2);
                BaseGmsClient.l0(this.f7448b, 5, 1, null);
                return;
            }
            if (i7 == 2 && !this.f7448b.a()) {
                a(message);
                return;
            }
            if (b(message)) {
                ((m) message.obj).c();
                return;
            }
            Log.wtf("GmsClient", "Don't know how to handle message: " + message.what, new Exception());
            return;
        }
        a(message);
    }
}
