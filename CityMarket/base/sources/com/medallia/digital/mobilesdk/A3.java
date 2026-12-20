package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class A3 extends AbstractC2553k0<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f23140a;

    public A3(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f23140a = data;
    }

    public static /* synthetic */ A3 a(A3 a10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = a10.f23140a;
        }
        return a10.a(str);
    }

    @NotNull
    public final A3 a(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new A3(data);
    }

    @Override // com.medallia.digital.mobilesdk.Q
    public void a(@NotNull F2 visitor) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        visitor.a(this);
    }

    @NotNull
    public final String b() {
        return this.f23140a;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2553k0
    @NotNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String a() {
        return this.f23140a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof A3) && Intrinsics.a(this.f23140a, ((A3) obj).f23140a);
    }

    public int hashCode() {
        return this.f23140a.hashCode();
    }

    @NotNull
    public String toString() {
        return android.support.v4.media.session.c.k("StringDataNode(data=", this.f23140a, ")");
    }
}
