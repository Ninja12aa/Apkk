package com.google.firebase.perf.config;

import k3.InterfaceC1492e;
import k3.InterfaceC1493f;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements InterfaceC1493f, InterfaceC1492e {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ RemoteConfigManager f8190S;

    public /* synthetic */ a(RemoteConfigManager remoteConfigManager) {
        this.f8190S = remoteConfigManager;
    }

    @Override // k3.InterfaceC1492e
    public void onFailure(Exception exc) {
        this.f8190S.lambda$triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch$1(exc);
    }

    @Override // k3.InterfaceC1493f
    public void onSuccess(Object obj) {
        this.f8190S.lambda$triggerFirebaseRemoteConfigFetchAndActivateOnSuccessfulFetch$0((Boolean) obj);
    }
}
