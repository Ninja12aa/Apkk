package com.google.firebase.sessions.settings;

import I4.f;
import J4.a;
import K4.e;
import K4.h;
import R4.p;
import X2.AbstractC0323t;
import android.util.Log;
import com.google.firebase.sessions.FirebaseSessions;

@e(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$2", f = "RemoteSettings.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class RemoteSettings$updateSettings$2$2 extends h implements p {
    /* synthetic */ Object L$0;
    int label;

    public RemoteSettings$updateSettings$2$2(f fVar) {
        super(2, fVar);
    }

    @Override // K4.a
    public final f create(Object obj, f fVar) {
        RemoteSettings$updateSettings$2$2 remoteSettings$updateSettings$2$2 = new RemoteSettings$updateSettings$2$2(fVar);
        remoteSettings$updateSettings$2$2.L$0 = obj;
        return remoteSettings$updateSettings$2$2;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f2168S;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC0323t.b(obj);
        Log.e(FirebaseSessions.TAG, "Error failed to fetch the remote configs: " + ((String) this.L$0));
        return F4.p.f1660a;
    }

    @Override // R4.p
    public final Object invoke(String str, f fVar) {
        return ((RemoteSettings$updateSettings$2$2) create(str, fVar)).invokeSuspend(F4.p.f1660a);
    }
}
