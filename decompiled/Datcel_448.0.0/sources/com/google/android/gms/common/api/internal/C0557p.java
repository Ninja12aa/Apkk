package com.google.android.gms.common.api.internal;

import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.common.api.internal.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0557p extends com.google.android.gms.common.api.q {

    /* renamed from: a, reason: collision with root package name */
    public final BasePendingResult f10073a;

    public C0557p(BasePendingResult basePendingResult) {
        this.f10073a = basePendingResult;
    }

    @Override // com.google.android.gms.common.api.q
    public final com.google.android.gms.common.api.s await(long j9, TimeUnit timeUnit) {
        return this.f10073a.await(0L, TimeUnit.MILLISECONDS);
    }
}
