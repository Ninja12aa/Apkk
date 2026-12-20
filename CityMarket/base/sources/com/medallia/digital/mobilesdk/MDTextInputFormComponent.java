package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class MDTextInputFormComponent extends MDFormComponent<String> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    private final MDFormComponentType f24027q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDTextInputFormComponent(int i10, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable MDFormAutocompleteAttribute mDFormAutocompleteAttribute, @Nullable MDFormViewFormat mDFormViewFormat, @NotNull String uniqueName, @Nullable String str4, boolean z10, @Nullable Q q10) {
        super(i10, uniqueName, str, str2, str3, null, mDFormAutocompleteAttribute, z10, mDFormViewFormat, str4, q10, 32, null);
        Intrinsics.checkNotNullParameter(uniqueName, "uniqueName");
        this.f24027q = MDFormComponentType.TEXT_INPUT;
    }

    public /* synthetic */ MDTextInputFormComponent(int i10, String str, String str2, String str3, MDFormAutocompleteAttribute mDFormAutocompleteAttribute, MDFormViewFormat mDFormViewFormat, String str4, String str5, boolean z10, Q q10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : mDFormAutocompleteAttribute, (i11 & 32) != 0 ? null : mDFormViewFormat, str4, (i11 & 128) != 0 ? null : str5, z10, (i11 & 512) != 0 ? null : q10);
    }

    @Override // com.medallia.digital.mobilesdk.MDFormComponent
    @NotNull
    public MDValidationResult<String> a(@Nullable Object obj) {
        if (obj == null && !isRequired()) {
            return new MDValidationResult<>(null, true, null, 5, null);
        }
        if (isRequired() && (obj == null || ((obj instanceof String) && ((CharSequence) obj).length() == 0))) {
            return new MDValidationResult<>(null, false, "This field is required and cannot be empty.", 1, null);
        }
        String strQ = null;
        if (!(obj instanceof String)) {
            if (obj != null) {
                strQ = p174kotlin.jvm.internal.J.f31221a.b(obj.getClass()).q();
            }
            return new MDValidationResult<>(null, false, android.support.v4.media.session.c.k("Expected String, got ", strQ, "."), 1, null);
        }
        MDFormViewFormat view = getView();
        if ((view != null ? view.getMaxLength() : null) == null || ((String) obj).length() <= getView().getMaxLength().intValue()) {
            return new MDValidationResult<>(obj, true, null, 4, null);
        }
        return new MDValidationResult<>(null, false, "Text exceeds maximum length of " + getView().getMaxLength() + " characters.", 1, null);
    }

    @Override // com.medallia.digital.mobilesdk.MDFormComponent
    @NotNull
    public MDFormComponentType getComponentType() {
        return this.f24027q;
    }
}
