package com.google.firebase.remoteconfig;

import I4.f;
import K4.h;
import R4.p;
import X2.AbstractC0293n4;
import X2.AbstractC0323t;
import e5.r;
import kotlin.jvm.internal.l;

@K4.e(c = "com.google.firebase.remoteconfig.RemoteConfigKt$configUpdates$1", f = "RemoteConfig.kt", l = {76}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class RemoteConfigKt$configUpdates$1 extends h implements p {
    final /* synthetic */ FirebaseRemoteConfig $this_configUpdates;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteConfigKt$configUpdates$1(FirebaseRemoteConfig firebaseRemoteConfig, f fVar) {
        super(2, fVar);
        this.$this_configUpdates = firebaseRemoteConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final F4.p invokeSuspend$lambda$0(ConfigUpdateListenerRegistration configUpdateListenerRegistration) {
        configUpdateListenerRegistration.remove();
        return F4.p.f1660a;
    }

    @Override // K4.a
    public final f create(Object obj, f fVar) {
        RemoteConfigKt$configUpdates$1 remoteConfigKt$configUpdates$1 = new RemoteConfigKt$configUpdates$1(this.$this_configUpdates, fVar);
        remoteConfigKt$configUpdates$1.L$0 = obj;
        return remoteConfigKt$configUpdates$1;
    }

    @Override // R4.p
    public final Object invoke(r rVar, f fVar) {
        return ((RemoteConfigKt$configUpdates$1) create(rVar, fVar)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        int i5 = this.label;
        if (i5 == 0) {
            AbstractC0323t.b(obj);
            r rVar = (r) this.L$0;
            FirebaseRemoteConfig firebaseRemoteConfig = this.$this_configUpdates;
            final ConfigUpdateListenerRegistration addOnConfigUpdateListener = firebaseRemoteConfig.addOnConfigUpdateListener(new RemoteConfigKt$configUpdates$1$registration$1(firebaseRemoteConfig, rVar));
            l.e(addOnConfigUpdateListener, "addOnConfigUpdateListener(...)");
            R4.a aVar2 = new R4.a() { // from class: com.google.firebase.remoteconfig.d
                @Override // R4.a
                public final Object invoke() {
                    F4.p invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = RemoteConfigKt$configUpdates$1.invokeSuspend$lambda$0(ConfigUpdateListenerRegistration.this);
                    return invokeSuspend$lambda$0;
                }
            };
            this.label = 1;
            if (AbstractC0293n4.a(rVar, aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0323t.b(obj);
        }
        return F4.p.f1660a;
    }
}
