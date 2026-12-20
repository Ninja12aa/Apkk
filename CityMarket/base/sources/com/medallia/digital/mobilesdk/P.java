package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class P extends AbstractC2553k0<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24156a;

    public P(int i10) {
        this.f24156a = i10;
    }

    public static /* synthetic */ P a(P p10, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = p10.f24156a;
        }
        return p10.a(i10);
    }

    @NotNull
    public final P a(int i10) {
        return new P(i10);
    }

    @Override // com.medallia.digital.mobilesdk.Q
    public void a(@NotNull F2 visitor) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        visitor.a(this);
    }

    public final int b() {
        return this.f24156a;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2553k0
    @NotNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Integer a() {
        return Integer.valueOf(this.f24156a);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof P) && this.f24156a == ((P) obj).f24156a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f24156a);
    }

    @NotNull
    public String toString() {
        return p183l7.i.h("ComponentIdNode(data=", this.f24156a, ")");
    }
}
