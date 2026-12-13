package com.google.android.gms.common.api;

import com.google.android.gms.common.api.internal.BasePendingResult;

/* loaded from: classes.dex */
public final class x extends BasePendingResult {

    /* renamed from: a, reason: collision with root package name */
    public final Status f10093a;

    public x(Status status) {
        super(null);
        this.f10093a = status;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final s createFailedResult(Status status) {
        return this.f10093a;
    }
}
