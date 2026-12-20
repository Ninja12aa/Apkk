package com.medallia.digital.mobilesdk;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MDFormComponent<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f23983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f23984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final String f23985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final String f23986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final List<MDFormAlternative> f23987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final MDFormAutocompleteAttribute f23988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f23989h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final MDFormViewFormat f23990i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private final String f23991j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final Q f23992k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private Function0<Unit> f23993l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    private Object f23994m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private T f23995n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private MDValidationResult<T> f23996o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f23997p;

    private MDFormComponent(int i10, String str, String str2, String str3, String str4, List<MDFormAlternative> list, MDFormAutocompleteAttribute mDFormAutocompleteAttribute, boolean z10, MDFormViewFormat mDFormViewFormat, String str5, Q q10) {
        this.f23982a = i10;
        this.f23983b = str;
        this.f23984c = str2;
        this.f23985d = str3;
        this.f23986e = str4;
        this.f23987f = list;
        this.f23988g = mDFormAutocompleteAttribute;
        this.f23989h = z10;
        this.f23990i = mDFormViewFormat;
        this.f23991j = str5;
        this.f23992k = q10;
        this.f23997p = true;
    }

    public /* synthetic */ MDFormComponent(int i10, String str, String str2, String str3, String str4, List list, MDFormAutocompleteAttribute mDFormAutocompleteAttribute, boolean z10, MDFormViewFormat mDFormViewFormat, String str5, Q q10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : list, (i11 & 64) != 0 ? null : mDFormAutocompleteAttribute, z10, (i11 & 256) != 0 ? null : mDFormViewFormat, (i11 & 512) != 0 ? null : str5, (i11 & 1024) != 0 ? null : q10, null);
    }

    public /* synthetic */ MDFormComponent(int i10, String str, String str2, String str3, String str4, List list, MDFormAutocompleteAttribute mDFormAutocompleteAttribute, boolean z10, MDFormViewFormat mDFormViewFormat, String str5, Q q10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str, str2, str3, str4, list, mDFormAutocompleteAttribute, z10, mDFormViewFormat, str5, q10);
    }

    @NotNull
    public abstract MDValidationResult<T> a(@Nullable Object obj);

    @Nullable
    public final List<MDFormAlternative> getAlternatives() {
        return this.f23987f;
    }

    @Nullable
    public final MDFormAutocompleteAttribute getAutocompleteAttribute() {
        return this.f23988g;
    }

    public final int getComponentId() {
        return this.f23982a;
    }

    @NotNull
    public abstract MDFormComponentType getComponentType();

    @Nullable
    public final Q getConditions$MedalliaDigitalSDK_release() {
        return this.f23992k;
    }

    @Nullable
    public final String getDescription() {
        return this.f23986e;
    }

    @Nullable
    public final String getLabel() {
        return this.f23984c;
    }

    @Nullable
    public final String getPlaceholder() {
        return this.f23985d;
    }

    @Nullable
    public final String getRole$MedalliaDigitalSDK_release() {
        return this.f23991j;
    }

    @Nullable
    public final T getSubmittedValue$MedalliaDigitalSDK_release() {
        return this.f23995n;
    }

    @NotNull
    public final String getUniqueName() {
        return this.f23983b;
    }

    @Nullable
    public final MDValidationResult<T> getValidation() {
        return this.f23996o;
    }

    @Nullable
    public final MDFormViewFormat getView() {
        return this.f23990i;
    }

    public final boolean isRequired() {
        return this.f23989h;
    }

    public final boolean isVisible() {
        return this.f23997p;
    }

    public final void onSubmit$MedalliaDigitalSDK_release(@NotNull Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f23993l = block;
    }

    public final void setValidation$MedalliaDigitalSDK_release(@Nullable MDValidationResult<T> mDValidationResult) {
        this.f23996o = mDValidationResult;
    }

    public final void setVisible$MedalliaDigitalSDK_release(boolean z10) {
        this.f23997p = z10;
        if (z10) {
            return;
        }
        this.f23995n = null;
        this.f23994m = null;
    }

    public final void submitUserInput(@Nullable Object obj) {
        MDValidationResult<T> mDValidationResult;
        this.f23994m = obj;
        MDValidationResult<T> mDValidationResultA = a(obj);
        this.f23996o = mDValidationResultA;
        this.f23995n = (mDValidationResultA == null || !mDValidationResultA.isValid() || (mDValidationResult = this.f23996o) == null) ? null : mDValidationResult.getValue();
        Function0<Unit> function0 = this.f23993l;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void validate$MedalliaDigitalSDK_release() {
        Object obj = this.f23995n;
        if (obj == null) {
            obj = this.f23994m;
        }
        this.f23996o = a(obj);
    }
}
