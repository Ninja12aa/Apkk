package com.google.firebase.messaging;

import android.content.Intent;
import k3.AbstractC1497j;
import k3.InterfaceC1489b;
import k3.InterfaceC1491d;

/* loaded from: classes.dex */
public final /* synthetic */ class o implements InterfaceC1489b, InterfaceC1491d {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ Object f8181S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f8182T;

    public /* synthetic */ o(Object obj, Object obj2) {
        this.f8181S = obj;
        this.f8182T = obj2;
    }

    @Override // k3.InterfaceC1489b
    public Object g(AbstractC1497j abstractC1497j) {
        AbstractC1497j lambda$getOrStartGetTokenRequest$0;
        lambda$getOrStartGetTokenRequest$0 = ((RequestDeduplicator) this.f8181S).lambda$getOrStartGetTokenRequest$0((String) this.f8182T, abstractC1497j);
        return lambda$getOrStartGetTokenRequest$0;
    }

    @Override // k3.InterfaceC1491d
    public void onComplete(AbstractC1497j abstractC1497j) {
        ((EnhancedIntentService) this.f8181S).lambda$onStartCommand$1((Intent) this.f8182T, abstractC1497j);
    }
}
