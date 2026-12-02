package com.easytrip.user.core.models.countries;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CountryObject.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\b\u0010\u001a\u001a\u00020\u0003H\u0016R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/easytrip/user/core/models/countries/CountryObject;", "", "iso_2", "", "iso_3", "name_es", "name_en", "country_code", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCountry_code", "()Ljava/lang/String;", "getIso_2", "getIso_3", "getName_en", "getName_es", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CountryObject {
    private final String country_code;
    private final String iso_2;
    private final String iso_3;
    private final String name_en;
    private final String name_es;

    public static /* synthetic */ CountryObject copy$default(CountryObject countryObject, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = countryObject.iso_2;
        }
        if ((i & 2) != 0) {
            str2 = countryObject.iso_3;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = countryObject.name_es;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = countryObject.name_en;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = countryObject.country_code;
        }
        return countryObject.copy(str, str6, str7, str8, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getIso_2() {
        return this.iso_2;
    }

    /* renamed from: component2, reason: from getter */
    public final String getIso_3() {
        return this.iso_3;
    }

    /* renamed from: component3, reason: from getter */
    public final String getName_es() {
        return this.name_es;
    }

    /* renamed from: component4, reason: from getter */
    public final String getName_en() {
        return this.name_en;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCountry_code() {
        return this.country_code;
    }

    public final CountryObject copy(String iso_2, String iso_3, String name_es, String name_en, String country_code) {
        Intrinsics.checkNotNullParameter(iso_2, "iso_2");
        Intrinsics.checkNotNullParameter(iso_3, "iso_3");
        Intrinsics.checkNotNullParameter(name_es, "name_es");
        Intrinsics.checkNotNullParameter(name_en, "name_en");
        Intrinsics.checkNotNullParameter(country_code, "country_code");
        return new CountryObject(iso_2, iso_3, name_es, name_en, country_code);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CountryObject)) {
            return false;
        }
        CountryObject countryObject = (CountryObject) other;
        return Intrinsics.areEqual(this.iso_2, countryObject.iso_2) && Intrinsics.areEqual(this.iso_3, countryObject.iso_3) && Intrinsics.areEqual(this.name_es, countryObject.name_es) && Intrinsics.areEqual(this.name_en, countryObject.name_en) && Intrinsics.areEqual(this.country_code, countryObject.country_code);
    }

    public int hashCode() {
        return (((((((this.iso_2.hashCode() * 31) + this.iso_3.hashCode()) * 31) + this.name_es.hashCode()) * 31) + this.name_en.hashCode()) * 31) + this.country_code.hashCode();
    }

    public CountryObject(String iso_2, String iso_3, String name_es, String name_en, String country_code) {
        Intrinsics.checkNotNullParameter(iso_2, "iso_2");
        Intrinsics.checkNotNullParameter(iso_3, "iso_3");
        Intrinsics.checkNotNullParameter(name_es, "name_es");
        Intrinsics.checkNotNullParameter(name_en, "name_en");
        Intrinsics.checkNotNullParameter(country_code, "country_code");
        this.iso_2 = iso_2;
        this.iso_3 = iso_3;
        this.name_es = name_es;
        this.name_en = name_en;
        this.country_code = country_code;
    }

    public final String getIso_2() {
        return this.iso_2;
    }

    public final String getIso_3() {
        return this.iso_3;
    }

    public final String getName_es() {
        return this.name_es;
    }

    public final String getName_en() {
        return this.name_en;
    }

    public final String getCountry_code() {
        return this.country_code;
    }

    public String toString() {
        return this.name_es;
    }
}
