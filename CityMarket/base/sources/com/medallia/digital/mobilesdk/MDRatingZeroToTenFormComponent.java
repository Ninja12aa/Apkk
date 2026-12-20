package com.medallia.digital.mobilesdk;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
public final class MDRatingZeroToTenFormComponent extends MDFormComponent<Integer> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    private final MDFormComponentType f24023q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDRatingZeroToTenFormComponent(int i10, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<MDFormAlternative> list, @Nullable MDFormAutocompleteAttribute mDFormAutocompleteAttribute, @Nullable MDFormViewFormat mDFormViewFormat, @NotNull String uniqueName, @Nullable String str4, boolean z10, @Nullable Q q10) {
        super(i10, uniqueName, str, str2, str3, list, mDFormAutocompleteAttribute, z10, mDFormViewFormat, str4, q10, null);
        Intrinsics.checkNotNullParameter(uniqueName, "uniqueName");
        this.f24023q = MDFormComponentType.RATING_0_TO_10;
    }

    public /* synthetic */ MDRatingZeroToTenFormComponent(int i10, String str, String str2, String str3, List list, MDFormAutocompleteAttribute mDFormAutocompleteAttribute, MDFormViewFormat mDFormViewFormat, String str4, String str5, boolean z10, Q q10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : list, (i11 & 32) != 0 ? null : mDFormAutocompleteAttribute, (i11 & 64) != 0 ? null : mDFormViewFormat, str4, (i11 & 256) != 0 ? null : str5, z10, (i11 & 1024) != 0 ? null : q10);
    }

    @Override // com.medallia.digital.mobilesdk.MDFormComponent
    @NotNull
    public MDValidationResult<Integer> a(@Nullable Object obj) {
        String strQ;
        if (obj == null && !isRequired()) {
            return new MDValidationResult<>(null, true, null, 5, null);
        }
        if (obj == null && isRequired()) {
            return new MDValidationResult<>(null, false, "This field is required and cannot be empty.", 1, null);
        }
        if (!(obj instanceof Integer)) {
            int i10 = C2495a2.f24516a.f31263a;
            int i11 = C2495a2.f24516a.f31264b;
            if (obj != null) {
                strQ = p174kotlin.jvm.internal.J.f31221a.b(obj.getClass()).q();
            } else {
                strQ = null;
            }
            return new MDValidationResult<>(null, false, p246p8.a.h(strQ, ".", E.z.l("Expected integer between ", i10, " and ", ", got ", i11)), 1, null);
        }
        IntRange intRange = C2495a2.f24516a;
        int i12 = intRange.f31263a;
        int iIntValue = ((Number) obj).intValue();
        if (i12 <= iIntValue && iIntValue <= intRange.f31264b) {
            return new MDValidationResult<>(obj, true, null, 4, null);
        }
        StringBuilder sbL = E.z.l("Value must be an integer between ", C2495a2.f24516a.f31263a, " and ", ". Value entered: ", C2495a2.f24516a.f31264b);
        sbL.append(obj);
        return new MDValidationResult<>(null, false, sbL.toString(), 1, null);
    }

    @Override // com.medallia.digital.mobilesdk.MDFormComponent
    @NotNull
    public MDFormComponentType getComponentType() {
        return this.f24023q;
    }
}
