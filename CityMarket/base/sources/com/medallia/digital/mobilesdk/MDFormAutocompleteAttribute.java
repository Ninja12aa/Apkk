package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class MDFormAutocompleteAttribute {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f23980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f23981b;

    /* JADX WARN: Multi-variable type inference failed */
    public MDFormAutocompleteAttribute() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public MDFormAutocompleteAttribute(@Nullable String str, @Nullable String str2) {
        this.f23980a = str;
        this.f23981b = str2;
    }

    public /* synthetic */ MDFormAutocompleteAttribute(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ MDFormAutocompleteAttribute copy$default(MDFormAutocompleteAttribute mDFormAutocompleteAttribute, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mDFormAutocompleteAttribute.f23980a;
        }
        if ((i10 & 2) != 0) {
            str2 = mDFormAutocompleteAttribute.f23981b;
        }
        return mDFormAutocompleteAttribute.copy(str, str2);
    }

    @Nullable
    public final String component1() {
        return this.f23980a;
    }

    @Nullable
    public final String component2() {
        return this.f23981b;
    }

    @NotNull
    public final MDFormAutocompleteAttribute copy(@Nullable String str, @Nullable String str2) {
        return new MDFormAutocompleteAttribute(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDFormAutocompleteAttribute)) {
            return false;
        }
        MDFormAutocompleteAttribute mDFormAutocompleteAttribute = (MDFormAutocompleteAttribute) obj;
        return Intrinsics.a(this.f23980a, mDFormAutocompleteAttribute.f23980a) && Intrinsics.a(this.f23981b, mDFormAutocompleteAttribute.f23981b);
    }

    @Nullable
    public final String getLabel() {
        return this.f23981b;
    }

    @Nullable
    public final String getValue() {
        return this.f23980a;
    }

    public final boolean hasNonNullValues$MedalliaDigitalSDK_release() {
        return (this.f23980a == null && this.f23981b == null) ? false : true;
    }

    public int hashCode() {
        String str = this.f23980a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f23981b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return androidx.camera.camera2.pipe.internal.j.n("MDFormAutocompleteAttribute(value=", this.f23980a, ", label=", this.f23981b, ")");
    }
}
