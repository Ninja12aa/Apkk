package com.google.firebase.messaging;

import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;
import k3.InterfaceC1493f;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements InterfaceC1493f, FirebaseInstanceIdInternal.NewTokenListener {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8167S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f8168T;

    public /* synthetic */ h(FirebaseMessaging firebaseMessaging, int i5) {
        this.f8167S = i5;
        this.f8168T = firebaseMessaging;
    }

    @Override // com.google.firebase.iid.internal.FirebaseInstanceIdInternal.NewTokenListener
    public void onNewToken(String str) {
        this.f8168T.lambda$new$1(str);
    }

    @Override // k3.InterfaceC1493f
    public void onSuccess(Object obj) {
        switch (this.f8167S) {
            case 0:
                this.f8168T.lambda$new$3((TopicsSubscriber) obj);
                break;
            case 1:
            default:
                this.f8168T.lambda$handleProxiedNotificationData$5((B2.a) obj);
                break;
            case 2:
                this.f8168T.lambda$setNotificationDelegationEnabled$6((Void) obj);
                break;
        }
    }
}
