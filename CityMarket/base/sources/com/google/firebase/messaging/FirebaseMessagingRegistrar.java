package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(p261q7.s sVar, p261q7.b bVar) {
        return new FirebaseMessaging((p183l7.f) bVar.get(p183l7.f.class), (M7.a) bVar.get(M7.a.class), bVar.b(W7.g.class), bVar.b(HeartBeatInfo.class), (O7.e) bVar.get(O7.e.class), bVar.a(sVar), (K7.d) bVar.get(K7.d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<p261q7.a<?>> getComponents() {
        p261q7.s sVar = new p261q7.s(E7.b.class, U4.j.class);
        q7.a.b bVarA = p261q7.a.a(FirebaseMessaging.class);
        bVarA.f35212a = LIBRARY_NAME;
        bVarA.a(p261q7.i.e(p183l7.f.class));
        bVarA.a(p261q7.i.b());
        bVarA.a(p261q7.i.c(W7.g.class));
        bVarA.a(p261q7.i.c(HeartBeatInfo.class));
        bVarA.a(p261q7.i.e(O7.e.class));
        bVarA.a(p261q7.i.d(sVar));
        bVarA.a(p261q7.i.e(K7.d.class));
        bVarA.f35217f = new B.r(sVar, 17);
        bVarA.d(1);
        return Arrays.asList(bVarA.b(), W7.f.a(LIBRARY_NAME, "26.0.1"));
    }
}
