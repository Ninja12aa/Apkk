package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class V implements com.google.android.gms.common.api.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BasePendingResult f10035a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0564x f10036b;

    public V(C0564x c0564x, BasePendingResult basePendingResult) {
        this.f10035a = basePendingResult;
        Objects.requireNonNull(c0564x);
        this.f10036b = c0564x;
    }

    @Override // com.google.android.gms.common.api.p
    public final void a(Status status) {
        ((Map) this.f10036b.f10078a).remove(this.f10035a);
    }
}
