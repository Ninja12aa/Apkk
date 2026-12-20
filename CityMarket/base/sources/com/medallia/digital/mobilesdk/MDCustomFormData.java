package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Unit;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class MDCustomFormData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f23961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f23962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final String f23963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final String f23964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final String f23965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final String f23966f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final String f23967g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private final String f23968h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final String f23969i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final List<MDFormComponent<?>> f23970j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final C2633y3 f23971k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private Function1<? super List<? extends MDFormComponent<?>>, Unit> f23972l;

    /* JADX WARN: Multi-variable type inference failed */
    public MDCustomFormData(@NotNull String formId, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @NotNull List<? extends MDFormComponent<?>> components) {
        Intrinsics.checkNotNullParameter(formId, "formId");
        Intrinsics.checkNotNullParameter(components, "components");
        this.f23961a = formId;
        this.f23962b = str;
        this.f23963c = str2;
        this.f23964d = str3;
        this.f23965e = str4;
        this.f23966f = str5;
        this.f23967g = str6;
        this.f23968h = str7;
        this.f23969i = str8;
        this.f23970j = components;
        this.f23971k = new C2633y3(null, 1, 0 == true ? 1 : 0);
        for (MDFormComponent<?> mDFormComponent : components) {
            mDFormComponent.setVisible$MedalliaDigitalSDK_release(this.f23971k.a(mDFormComponent, this.f23970j));
            mDFormComponent.onSubmit$MedalliaDigitalSDK_release(new P4(this, 4));
        }
    }

    public MDCustomFormData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, (i10 & 512) != 0 ? EmptyList.f31207a : list);
    }

    private final List<MDFormComponent<?>> a() {
        return this.f23970j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a(MDCustomFormData mDCustomFormData) {
        for (MDFormComponent<?> mDFormComponent : mDCustomFormData.f23970j) {
            mDFormComponent.setVisible$MedalliaDigitalSDK_release(mDCustomFormData.f23971k.a(mDFormComponent, mDCustomFormData.f23970j));
        }
        Function1<? super List<? extends MDFormComponent<?>>, Unit> function1 = mDCustomFormData.f23972l;
        if (function1 != null) {
            function1.invoke(mDCustomFormData.f23970j);
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final MDFormSubmissionResult b() {
        MDValidationResult validation;
        Iterator<T> it = this.f23970j.iterator();
        while (it.hasNext()) {
            MDFormComponent mDFormComponent = (MDFormComponent) it.next();
            if (mDFormComponent.isVisible()) {
                mDFormComponent.validate$MedalliaDigitalSDK_release();
            }
        }
        List<MDFormComponent<?>> list = this.f23970j;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            MDFormComponent mDFormComponent2 = (MDFormComponent) obj;
            if (mDFormComponent2.isVisible() && (validation = mDFormComponent2.getValidation()) != null && !validation.isValid()) {
                arrayList.add(obj);
            }
        }
        String str = null;
        Object[] objArr = 0;
        if (arrayList.isEmpty()) {
            return new MDFormSubmissionResult(true, str, 2, objArr == true ? 1 : 0);
        }
        Function1<? super List<? extends MDFormComponent<?>>, Unit> function1 = this.f23972l;
        if (function1 != null) {
            function1.invoke(this.f23970j);
        }
        StringBuilder sb2 = new StringBuilder("Custom Form validation failed. The following components are invalid:");
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            MDFormComponent mDFormComponent3 = (MDFormComponent) obj2;
            String uniqueName = mDFormComponent3.getUniqueName();
            MDValidationResult validation2 = mDFormComponent3.getValidation();
            sb2.append("\n" + uniqueName + ": " + (validation2 != null ? validation2.getErrorMessage() : null));
        }
        String string = sb2.toString();
        J1.c(B.l.k("Form submission failed with error: ", string));
        return new MDFormSubmissionResult(false, string);
    }

    @NotNull
    public final String component1() {
        return this.f23961a;
    }

    @Nullable
    public final String component2() {
        return this.f23962b;
    }

    @Nullable
    public final String component3() {
        return this.f23963c;
    }

    @Nullable
    public final String component4() {
        return this.f23964d;
    }

    @Nullable
    public final String component5() {
        return this.f23965e;
    }

    @Nullable
    public final String component6() {
        return this.f23966f;
    }

    @Nullable
    public final String component7() {
        return this.f23967g;
    }

    @Nullable
    public final String component8() {
        return this.f23968h;
    }

    @Nullable
    public final String component9() {
        return this.f23969i;
    }

    @NotNull
    public final MDCustomFormData copy(@NotNull String formId, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @NotNull List<? extends MDFormComponent<?>> components) {
        Intrinsics.checkNotNullParameter(formId, "formId");
        Intrinsics.checkNotNullParameter(components, "components");
        return new MDCustomFormData(formId, str, str2, str3, str4, str5, str6, str7, str8, components);
    }

    public final void declineForm() {
        J1.b("Custom Form response type is Decline");
        O0 o0C = X0.e().c(this.f23961a);
        if (o0C == null) {
            J1.c(new MDExternalError(MDExternalError.ExternalError.CUSTOM_FORM_INVALID_ID).getMessage());
        } else {
            X0.e().a(o0C);
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDCustomFormData)) {
            return false;
        }
        MDCustomFormData mDCustomFormData = (MDCustomFormData) obj;
        return Intrinsics.a(this.f23961a, mDCustomFormData.f23961a) && Intrinsics.a(this.f23962b, mDCustomFormData.f23962b) && Intrinsics.a(this.f23963c, mDCustomFormData.f23963c) && Intrinsics.a(this.f23964d, mDCustomFormData.f23964d) && Intrinsics.a(this.f23965e, mDCustomFormData.f23965e) && Intrinsics.a(this.f23966f, mDCustomFormData.f23966f) && Intrinsics.a(this.f23967g, mDCustomFormData.f23967g) && Intrinsics.a(this.f23968h, mDCustomFormData.f23968h) && Intrinsics.a(this.f23969i, mDCustomFormData.f23969i) && Intrinsics.a(this.f23970j, mDCustomFormData.f23970j);
    }

    @Nullable
    public final String getDarkModeTitleBackgroundColor() {
        return this.f23965e;
    }

    @Nullable
    public final String getDarkModeTitleTextColor() {
        return this.f23963c;
    }

    @NotNull
    public final String getFormId() {
        return this.f23961a;
    }

    @Nullable
    public final String getSubmitButtonBackgroundColor() {
        return this.f23967g;
    }

    @Nullable
    public final String getSubmitButtonText() {
        return this.f23968h;
    }

    @Nullable
    public final String getSubmitButtonTextColor() {
        return this.f23969i;
    }

    @Nullable
    public final String getTitleBackgroundColor() {
        return this.f23964d;
    }

    @Nullable
    public final String getTitleText() {
        return this.f23966f;
    }

    @Nullable
    public final String getTitleTextColor() {
        return this.f23962b;
    }

    public int hashCode() {
        int iHashCode = this.f23961a.hashCode() * 31;
        String str = this.f23962b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f23963c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f23964d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f23965e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f23966f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f23967g;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f23968h;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f23969i;
        return this.f23970j.hashCode() + ((iHashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31);
    }

    public final void onRender(@NotNull Function1<? super List<? extends MDFormComponent<?>>, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f23972l = block;
        if (block != null) {
            block.invoke(this.f23970j);
        }
    }

    @NotNull
    public final MDFormSubmissionResult submitForm() {
        J1.b("Custom Form response type is Submit");
        MDFormSubmissionResult mDFormSubmissionResultB = b();
        if (mDFormSubmissionResultB.isSuccess()) {
            J1.b("Custom Form response is valid");
            O0 o0C = X0.e().c(this.f23961a);
            if (o0C == null) {
                MDExternalError mDExternalError = new MDExternalError(MDExternalError.ExternalError.CUSTOM_FORM_INVALID_ID);
                J1.c(mDExternalError.getMessage());
                return new MDFormSubmissionResult(false, mDExternalError.getMessage());
            }
            X0.e().a(this.f23961a, o0C, this.f23970j);
        }
        return mDFormSubmissionResultB;
    }

    @NotNull
    public String toString() {
        String str = this.f23961a;
        String str2 = this.f23962b;
        String str3 = this.f23963c;
        String str4 = this.f23964d;
        String str5 = this.f23965e;
        String str6 = this.f23966f;
        String str7 = this.f23967g;
        String str8 = this.f23968h;
        String str9 = this.f23969i;
        List<MDFormComponent<?>> list = this.f23970j;
        StringBuilder sbM = B.l.m("MDCustomFormData(formId=", str, ", titleTextColor=", str2, ", darkModeTitleTextColor=");
        Dc.a.q(sbM, str3, ", titleBackgroundColor=", str4, ", darkModeTitleBackgroundColor=");
        Dc.a.q(sbM, str5, ", titleText=", str6, ", submitButtonBackgroundColor=");
        Dc.a.q(sbM, str7, ", submitButtonText=", str8, ", submitButtonTextColor=");
        sbM.append(str9);
        sbM.append(", components=");
        sbM.append(list);
        sbM.append(")");
        return sbM.toString();
    }
}
