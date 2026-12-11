package com.google.firebase.remoteconfig;

import k3.AbstractC1497j;
import k3.C1504q;
import k3.InterfaceC1489b;
import k3.InterfaceC1496i;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements InterfaceC1489b, InterfaceC1496i {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8212S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f8213T;

    public /* synthetic */ a(int i5, Object obj) {
        this.f8212S = i5;
        this.f8213T = obj;
    }

    @Override // k3.InterfaceC1489b
    public Object g(AbstractC1497j abstractC1497j) {
        boolean processActivatePutTask;
        FirebaseRemoteConfigInfo lambda$ensureInitialized$0;
        switch (this.f8212S) {
            case 0:
                processActivatePutTask = ((FirebaseRemoteConfig) this.f8213T).processActivatePutTask(abstractC1497j);
                return Boolean.valueOf(processActivatePutTask);
            default:
                lambda$ensureInitialized$0 = FirebaseRemoteConfig.lambda$ensureInitialized$0((C1504q) this.f8213T, abstractC1497j);
                return lambda$ensureInitialized$0;
        }
    }

    @Override // k3.InterfaceC1496i
    public AbstractC1497j then(Object obj) {
        AbstractC1497j lambda$fetchAndActivate$1;
        lambda$fetchAndActivate$1 = ((FirebaseRemoteConfig) this.f8213T).lambda$fetchAndActivate$1((Void) obj);
        return lambda$fetchAndActivate$1;
    }
}
