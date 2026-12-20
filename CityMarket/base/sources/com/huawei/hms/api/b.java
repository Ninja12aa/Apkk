package com.huawei.hms.api;

import com.huawei.hms.support.api.ResolveResult;
import com.huawei.hms.support.api.entity.core.ConnectResp;

/* JADX INFO: compiled from: HuaweiApiClientImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ResolveResult f22656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HuaweiApiClientImpl.e f22657b;

    public b(HuaweiApiClientImpl.e eVar, ResolveResult resolveResult) {
        this.f22657b = eVar;
        this.f22656a = resolveResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HuaweiApiClientImpl.this.a((ResolveResult<ConnectResp>) this.f22656a);
    }
}
