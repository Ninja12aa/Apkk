package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class MDDropdownFormComponent extends MDFormComponent<String> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    private final MDFormComponentType f23973q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDDropdownFormComponent(int i10, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull List<MDFormAlternative> alternatives, @Nullable MDFormAutocompleteAttribute mDFormAutocompleteAttribute, @Nullable MDFormViewFormat mDFormViewFormat, @NotNull String uniqueName, @Nullable String str4, boolean z10, @Nullable Q q10) {
        super(i10, uniqueName, str, str2, str3, alternatives, mDFormAutocompleteAttribute, z10, mDFormViewFormat, str4, q10, null);
        Intrinsics.checkNotNullParameter(alternatives, "alternatives");
        Intrinsics.checkNotNullParameter(uniqueName, "uniqueName");
        this.f23973q = MDFormComponentType.DROPDOWN;
    }

    public /* synthetic */ MDDropdownFormComponent(int i10, String str, String str2, String str3, List list, MDFormAutocompleteAttribute mDFormAutocompleteAttribute, MDFormViewFormat mDFormViewFormat, String str4, String str5, boolean z10, Q q10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, list, (i11 & 32) != 0 ? null : mDFormAutocompleteAttribute, (i11 & 64) != 0 ? null : mDFormViewFormat, str4, (i11 & 256) != 0 ? null : str5, z10, (i11 & 1024) != 0 ? null : q10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.collections.z] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Iterable, java.util.List] */
    @Override // com.medallia.digital.mobilesdk.MDFormComponent
    @NotNull
    public MDValidationResult<String> a(@Nullable Object obj) {
        ?? arrayList;
        boolean z10;
        List<MDFormAlternative> alternatives = getAlternatives();
        if (alternatives != null) {
            arrayList = new ArrayList(p174kotlin.collections.q.m(alternatives, 10));
            Iterator it = alternatives.iterator();
            while (it.hasNext()) {
                arrayList.add(((MDFormAlternative) it.next()).getAlternativeId());
            }
        } else {
            arrayList = EmptyList.f31207a;
        }
        ?? r10 = arrayList;
        if (obj == null && !isRequired()) {
            return new MDValidationResult<>(null, true, null, 5, null);
        }
        if ((isRequired() && obj == null) || (((z10 = obj instanceof String)) && ((CharSequence) obj).length() == 0)) {
            return new MDValidationResult<>(null, false, "This field is required and cannot be empty.", 1, null);
        }
        if (z10) {
            return !r10.contains(obj) ? new MDValidationResult<>(null, false, B.l.k("Value should match the ID of one of the provided alternatives ", CollectionsKt.N(r10, ", ", null, null, 0, null, 62)), 1, null) : new MDValidationResult<>(obj, true, null, 4, null);
        }
        return new MDValidationResult<>(null, false, android.support.v4.media.session.c.k("Expected String, got ", obj != null ? p174kotlin.jvm.internal.J.f31221a.b(obj.getClass()).q() : null, "."), 1, null);
    }

    @Override // com.medallia.digital.mobilesdk.MDFormComponent
    @NotNull
    public MDFormComponentType getComponentType() {
        return this.f23973q;
    }
}
