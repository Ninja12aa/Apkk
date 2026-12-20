package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class MDImageFormComponent extends MDFormComponent<String> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final String f24016q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    private final MDFormComponentType f24017r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDImageFormComponent(int i10, @Nullable String str, @Nullable String str2, @Nullable MDFormViewFormat mDFormViewFormat, @NotNull String uniqueName, @Nullable String str3, boolean z10, @Nullable Q q10) {
        super(i10, uniqueName, null, null, str2, null, null, z10, mDFormViewFormat, str3, q10, 108, null);
        Intrinsics.checkNotNullParameter(uniqueName, "uniqueName");
        this.f24016q = str;
        this.f24017r = MDFormComponentType.IMAGE;
    }

    public /* synthetic */ MDImageFormComponent(int i10, String str, String str2, MDFormViewFormat mDFormViewFormat, String str3, String str4, boolean z10, Q q10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str, str2, mDFormViewFormat, str3, (i11 & 32) != 0 ? null : str4, z10, q10);
    }

    @Override // com.medallia.digital.mobilesdk.MDFormComponent
    @NotNull
    public MDValidationResult<String> a(@Nullable Object obj) {
        return new MDValidationResult<>(null, true, null, 5, null);
    }

    @Override // com.medallia.digital.mobilesdk.MDFormComponent
    @NotNull
    public MDFormComponentType getComponentType() {
        return this.f24017r;
    }

    @Nullable
    public final String getImageUrl() {
        return this.f24016q;
    }
}
