package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class MDFormSubmissionResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f24005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f24006b;

    public MDFormSubmissionResult(boolean z10, @Nullable String str) {
        this.f24005a = z10;
        this.f24006b = str;
    }

    public /* synthetic */ MDFormSubmissionResult(boolean z10, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, (i10 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ MDFormSubmissionResult copy$default(MDFormSubmissionResult mDFormSubmissionResult, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = mDFormSubmissionResult.f24005a;
        }
        if ((i10 & 2) != 0) {
            str = mDFormSubmissionResult.f24006b;
        }
        return mDFormSubmissionResult.copy(z10, str);
    }

    public final boolean component1() {
        return this.f24005a;
    }

    @Nullable
    public final String component2() {
        return this.f24006b;
    }

    @NotNull
    public final MDFormSubmissionResult copy(boolean z10, @Nullable String str) {
        return new MDFormSubmissionResult(z10, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDFormSubmissionResult)) {
            return false;
        }
        MDFormSubmissionResult mDFormSubmissionResult = (MDFormSubmissionResult) obj;
        return this.f24005a == mDFormSubmissionResult.f24005a && Intrinsics.a(this.f24006b, mDFormSubmissionResult.f24006b);
    }

    @Nullable
    public final String getErrorMessage() {
        return this.f24006b;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f24005a) * 31;
        String str = this.f24006b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final boolean isSuccess() {
        return this.f24005a;
    }

    @NotNull
    public String toString() {
        return "MDFormSubmissionResult(isSuccess=" + this.f24005a + ", errorMessage=" + this.f24006b + ")";
    }
}
