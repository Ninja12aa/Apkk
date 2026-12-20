package com.onesignal.common.threading;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoolChoice.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/onesignal/common/threading/A;", "", "Lcom/onesignal/common/threading/f;", "pools", "", "detail", "", "warn", "", "failure", "<init>", "(Lcom/onesignal/common/threading/f;Ljava/lang/String;ZLjava/lang/Throwable;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC2644f f25605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f25606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f25607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Throwable f25608d;

    public A(@NotNull InterfaceC2644f pools, @NotNull String detail, boolean z10, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(pools, "pools");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.f25605a = pools;
        this.f25606b = detail;
        this.f25607c = z10;
        this.f25608d = th;
    }

    public /* synthetic */ A(InterfaceC2644f interfaceC2644f, String str, boolean z10, Throwable th, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC2644f, str, z10, (i10 & 8) != 0 ? null : th);
    }
}
