package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class MDValidationResult<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final T f24028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f24029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f24030c;

    public MDValidationResult(@Nullable T t10, boolean z10, @Nullable String str) {
        this.f24028a = t10;
        this.f24029b = z10;
        this.f24030c = str;
    }

    public /* synthetic */ MDValidationResult(Object obj, boolean z10, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : obj, z10, (i10 & 4) != 0 ? null : str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MDValidationResult copy$default(MDValidationResult mDValidationResult, Object obj, boolean z10, String str, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = mDValidationResult.f24028a;
        }
        if ((i10 & 2) != 0) {
            z10 = mDValidationResult.f24029b;
        }
        if ((i10 & 4) != 0) {
            str = mDValidationResult.f24030c;
        }
        return mDValidationResult.copy(obj, z10, str);
    }

    @Nullable
    public final T component1() {
        return this.f24028a;
    }

    public final boolean component2() {
        return this.f24029b;
    }

    @Nullable
    public final String component3() {
        return this.f24030c;
    }

    @NotNull
    public final MDValidationResult<T> copy(@Nullable T t10, boolean z10, @Nullable String str) {
        return new MDValidationResult<>(t10, z10, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDValidationResult)) {
            return false;
        }
        MDValidationResult mDValidationResult = (MDValidationResult) obj;
        return Intrinsics.a(this.f24028a, mDValidationResult.f24028a) && this.f24029b == mDValidationResult.f24029b && Intrinsics.a(this.f24030c, mDValidationResult.f24030c);
    }

    @Nullable
    public final String getErrorMessage() {
        return this.f24030c;
    }

    @Nullable
    public final T getValue() {
        return this.f24028a;
    }

    public int hashCode() {
        T t10 = this.f24028a;
        int iF = p183l7.h.f((t10 == null ? 0 : t10.hashCode()) * 31, 31, this.f24029b);
        String str = this.f24030c;
        return iF + (str != null ? str.hashCode() : 0);
    }

    public final boolean isValid() {
        return this.f24029b;
    }

    @NotNull
    public String toString() {
        T t10 = this.f24028a;
        boolean z10 = this.f24029b;
        String str = this.f24030c;
        StringBuilder sb2 = new StringBuilder("MDValidationResult(value=");
        sb2.append(t10);
        sb2.append(", isValid=");
        sb2.append(z10);
        sb2.append(", errorMessage=");
        return p246p8.a.h(str, ")", sb2);
    }
}
