package com.google.firebase.messaging;

import com.google.firebase.messaging.RequestDeduplicator;
import com.google.firebase.messaging.Store;
import k3.AbstractC1497j;
import k3.InterfaceC1496i;

/* loaded from: classes.dex */
public final /* synthetic */ class i implements InterfaceC1496i, RequestDeduplicator.GetTokenRequest {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f8169S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ String f8170T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Store.Token f8171U;

    public /* synthetic */ i(FirebaseMessaging firebaseMessaging, String str, Store.Token token) {
        this.f8169S = firebaseMessaging;
        this.f8170T = str;
        this.f8171U = token;
    }

    @Override // com.google.firebase.messaging.RequestDeduplicator.GetTokenRequest
    public AbstractC1497j start() {
        AbstractC1497j lambda$blockingGetToken$14;
        lambda$blockingGetToken$14 = this.f8169S.lambda$blockingGetToken$14(this.f8170T, this.f8171U);
        return lambda$blockingGetToken$14;
    }

    @Override // k3.InterfaceC1496i
    public AbstractC1497j then(Object obj) {
        AbstractC1497j lambda$blockingGetToken$13;
        lambda$blockingGetToken$13 = this.f8169S.lambda$blockingGetToken$13(this.f8170T, this.f8171U, (String) obj);
        return lambda$blockingGetToken$13;
    }
}
