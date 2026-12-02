package com.easytrip.user.core.models.myroute.searchplace;

import com.google.gson.annotations.SerializedName;
import com.nimbusds.jose.jwk.JWKParameterNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchPlaceRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/easytrip/user/core/models/myroute/searchplace/SearchPlaceRequest;", "", "paramSearch", "", "(Ljava/lang/String;)V", "getParamSearch", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SearchPlaceRequest {

    @SerializedName(JWKParameterNames.RSA_SECOND_PRIME_FACTOR)
    private final String paramSearch;

    public static /* synthetic */ SearchPlaceRequest copy$default(SearchPlaceRequest searchPlaceRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = searchPlaceRequest.paramSearch;
        }
        return searchPlaceRequest.copy(str);
    }

    /* renamed from: component1, reason: from getter */
    public final String getParamSearch() {
        return this.paramSearch;
    }

    public final SearchPlaceRequest copy(String paramSearch) {
        Intrinsics.checkNotNullParameter(paramSearch, "paramSearch");
        return new SearchPlaceRequest(paramSearch);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SearchPlaceRequest) && Intrinsics.areEqual(this.paramSearch, ((SearchPlaceRequest) other).paramSearch);
    }

    public int hashCode() {
        return this.paramSearch.hashCode();
    }

    public String toString() {
        return "SearchPlaceRequest(paramSearch=" + this.paramSearch + ")";
    }

    public SearchPlaceRequest(String paramSearch) {
        Intrinsics.checkNotNullParameter(paramSearch, "paramSearch");
        this.paramSearch = paramSearch;
    }

    public final String getParamSearch() {
        return this.paramSearch;
    }
}
