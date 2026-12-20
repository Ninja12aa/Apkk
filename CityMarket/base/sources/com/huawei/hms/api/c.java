package com.huawei.hms.api;

import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.entity.core.DisconnectResp;

/* JADX INFO: compiled from: HuaweiApiClientImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ResolveResult f22658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HuaweiApiClientImpl.f f22659b;

    public c(HuaweiApiClientImpl.f fVar, ResolveResult resolveResult) {
        this.f22659b = fVar;
        this.f22658a = resolveResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HuaweiApiClientImpl.this.b((ResolveResult<DisconnectResp>) this.f22658a);
    }
}
