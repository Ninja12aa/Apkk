package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class MDTextFormComponent extends MDFormComponent<String> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final String f24025q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    private final MDFormComponentType f24026r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDTextFormComponent(int i10, @Nullable String str, @Nullable MDFormViewFormat mDFormViewFormat, @NotNull String uniqueName, @Nullable String str2, boolean z10, @Nullable Q q10) {
        super(i10, uniqueName, null, null, null, null, null, z10, mDFormViewFormat, str2, q10, 124, null);
        Intrinsics.checkNotNullParameter(uniqueName, "uniqueName");
        this.f24025q = str;
        this.f24026r = MDFormComponentType.TEXT;
    }

    public /* synthetic */ MDTextFormComponent(int i10, String str, MDFormViewFormat mDFormViewFormat, String str2, String str3, boolean z10, Q q10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : mDFormViewFormat, str2, (i11 & 16) != 0 ? null : str3, z10, (i11 & 64) != 0 ? null : q10);
    }

    @Override // com.medallia.digital.mobilesdk.MDFormComponent
    @NotNull
    public MDValidationResult<String> a(@Nullable Object obj) {
        return new MDValidationResult<>(null, true, null, 5, null);
    }

    @Override // com.medallia.digital.mobilesdk.MDFormComponent
    @NotNull
    public MDFormComponentType getComponentType() {
        return this.f24026r;
    }

    @Nullable
    public final String getText() {
        return this.f24025q;
    }
}
