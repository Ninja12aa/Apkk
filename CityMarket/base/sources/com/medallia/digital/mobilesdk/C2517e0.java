package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2517e0 extends AbstractC2553k0<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f24677a;

    public C2517e0(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f24677a = data;
    }

    public static /* synthetic */ C2517e0 a(C2517e0 c2517e0, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = c2517e0.f24677a;
        }
        return c2517e0.a(str);
    }

    @NotNull
    public final C2517e0 a(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new C2517e0(data);
    }

    @Override // com.medallia.digital.mobilesdk.Q
    public void a(@NotNull F2 visitor) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        visitor.a(this);
    }

    @NotNull
    public final String b() {
        return this.f24677a;
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2553k0
    @NotNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String a() {
        return this.f24677a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2517e0) && Intrinsics.a(this.f24677a, ((C2517e0) obj).f24677a);
    }

    public int hashCode() {
        return this.f24677a.hashCode();
    }

    @NotNull
    public String toString() {
        return android.support.v4.media.session.c.k("CustomParamNode(data=", this.f24677a, ")");
    }
}
