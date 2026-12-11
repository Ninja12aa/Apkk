package com.google.firebase.remoteconfig;

import V.J;
import c5.AbstractC0747a;
import c5.AbstractC0767v;
import c5.C0764s;
import c5.U;
import e5.i;
import e5.j;
import e5.l;
import e5.q;
import e5.r;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class RemoteConfigKt$configUpdates$1$registration$1 implements ConfigUpdateListener {
    final /* synthetic */ r $$this$callbackFlow;
    final /* synthetic */ FirebaseRemoteConfig $this_configUpdates;

    public RemoteConfigKt$configUpdates$1$registration$1(FirebaseRemoteConfig firebaseRemoteConfig, r rVar) {
        this.$this_configUpdates = firebaseRemoteConfig;
        this.$$this$callbackFlow = rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onUpdate$lambda$0(r rVar, ConfigUpdate configUpdate) {
        q qVar = (q) rVar;
        Object g2 = qVar.g(configUpdate);
        if (g2 instanceof i) {
            Object obj = ((j) AbstractC0767v.o(new l(qVar, configUpdate, null))).f8788a;
        }
    }

    @Override // com.google.firebase.remoteconfig.ConfigUpdateListener
    public void onError(FirebaseRemoteConfigException error) {
        kotlin.jvm.internal.l.f(error, "error");
        Object obj = this.$$this$callbackFlow;
        CancellationException cancellationException = new CancellationException("Error listening for config updates.");
        cancellationException.initCause(error);
        U u3 = (U) ((AbstractC0747a) obj).f6588U.f(C0764s.f6636T);
        if (u3 != null) {
            u3.c(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + obj).toString());
        }
    }

    @Override // com.google.firebase.remoteconfig.ConfigUpdateListener
    public void onUpdate(ConfigUpdate configUpdate) {
        kotlin.jvm.internal.l.f(configUpdate, "configUpdate");
        this.$this_configUpdates.schedule(new J(28, this.$$this$callbackFlow, configUpdate));
    }
}
