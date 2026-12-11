package com.google.firebase.messaging;

import k3.AbstractC1497j;
import k3.InterfaceC1496i;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements InterfaceC1496i {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8160S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ String f8161T;

    public /* synthetic */ e(String str, int i5) {
        this.f8160S = i5;
        this.f8161T = str;
    }

    @Override // k3.InterfaceC1496i
    public final AbstractC1497j then(Object obj) {
        AbstractC1497j lambda$subscribeToTopic$10;
        AbstractC1497j lambda$unsubscribeFromTopic$11;
        switch (this.f8160S) {
            case 0:
                lambda$subscribeToTopic$10 = FirebaseMessaging.lambda$subscribeToTopic$10(this.f8161T, (TopicsSubscriber) obj);
                return lambda$subscribeToTopic$10;
            default:
                lambda$unsubscribeFromTopic$11 = FirebaseMessaging.lambda$unsubscribeFromTopic$11(this.f8161T, (TopicsSubscriber) obj);
                return lambda$unsubscribeFromTopic$11;
        }
    }
}
