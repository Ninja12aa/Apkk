package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class MDFormAlternative {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f23976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f23977b;

    public MDFormAlternative(@NotNull String alternativeId, @NotNull String label) {
        Intrinsics.checkNotNullParameter(alternativeId, "alternativeId");
        Intrinsics.checkNotNullParameter(label, "label");
        this.f23976a = alternativeId;
        this.f23977b = label;
    }

    public static /* synthetic */ MDFormAlternative copy$default(MDFormAlternative mDFormAlternative, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mDFormAlternative.f23976a;
        }
        if ((i10 & 2) != 0) {
            str2 = mDFormAlternative.f23977b;
        }
        return mDFormAlternative.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.f23976a;
    }

    @NotNull
    public final String component2() {
        return this.f23977b;
    }

    @NotNull
    public final MDFormAlternative copy(@NotNull String alternativeId, @NotNull String label) {
        Intrinsics.checkNotNullParameter(alternativeId, "alternativeId");
        Intrinsics.checkNotNullParameter(label, "label");
        return new MDFormAlternative(alternativeId, label);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDFormAlternative)) {
            return false;
        }
        MDFormAlternative mDFormAlternative = (MDFormAlternative) obj;
        return Intrinsics.a(this.f23976a, mDFormAlternative.f23976a) && Intrinsics.a(this.f23977b, mDFormAlternative.f23977b);
    }

    @NotNull
    public final String getAlternativeId() {
        return this.f23976a;
    }

    @NotNull
    public final String getLabel() {
        return this.f23977b;
    }

    public int hashCode() {
        return this.f23977b.hashCode() + (this.f23976a.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return androidx.camera.camera2.pipe.internal.j.n("MDFormAlternative(alternativeId=", this.f23976a, ", label=", this.f23977b, ")");
    }
}
