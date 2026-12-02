package com.easytrip.user.core.models.tags;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountTagObject.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u00102\u001a\u00020\bHÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u00105\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\r0\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u00108\u001a\u00020\bHÆ\u0003J°\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0002\u0010:J\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010>\u001a\u00020\u0003HÖ\u0001J\t\u0010?\u001a\u00020\bHÖ\u0001R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0016\u0010\u000f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001aR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0016\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001aR\u0016\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001a¨\u0006@"}, d2 = {"Lcom/easytrip/user/core/models/tags/AccountTagObject;", "Ljava/io/Serializable;", "currentPage", "", "accountTagList", "", "Lcom/easytrip/user/core/models/tags/AccountTagList;", "firstPageUrl", "", "from", "lastPage", "lastPageUrl", "links", "Lcom/easytrip/user/core/models/mytrips/LinksObject;", "nextPageUrl", "path", "perPage", "prevPageUrl", "to", "total", "remoteStatus", "", "(ILjava/util/List;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IILjava/lang/Object;)V", "getAccountTagList", "()Ljava/util/List;", "getCurrentPage", "()I", "getFirstPageUrl", "()Ljava/lang/String;", "getFrom", "getLastPage", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLastPageUrl", "getLinks", "getNextPageUrl", "getPath", "getPerPage", "getPrevPageUrl", "getRemoteStatus", "()Ljava/lang/Object;", "getTo", "getTotal", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ILjava/util/List;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IILjava/lang/Object;)Lcom/easytrip/user/core/models/tags/AccountTagObject;", "equals", "", "other", "hashCode", "toString", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AccountTagObject implements Serializable {

    @SerializedName("data")
    private final List<AccountTagList> accountTagList;

    @SerializedName("current_page")
    private final int currentPage;

    @SerializedName("first_page_url")
    private final String firstPageUrl;

    @SerializedName("from")
    private final int from;

    @SerializedName("last_page")
    private final Integer lastPage;

    @SerializedName("last_page_url")
    private final String lastPageUrl;

    @SerializedName("links")
    private final List<com.easytrip.user.core.models.mytrips.LinksObject> links;

    @SerializedName("next_page_url")
    private final String nextPageUrl;

    @SerializedName("path")
    private final String path;

    @SerializedName("per_page")
    private final int perPage;

    @SerializedName("prev_page_url")
    private final String prevPageUrl;

    @SerializedName("RemoteStatus")
    private final Object remoteStatus;

    @SerializedName("to")
    private final int to;

    @SerializedName("total")
    private final int total;

    /* renamed from: component1, reason: from getter */
    public final int getCurrentPage() {
        return this.currentPage;
    }

    /* renamed from: component10, reason: from getter */
    public final int getPerPage() {
        return this.perPage;
    }

    /* renamed from: component11, reason: from getter */
    public final String getPrevPageUrl() {
        return this.prevPageUrl;
    }

    /* renamed from: component12, reason: from getter */
    public final int getTo() {
        return this.to;
    }

    /* renamed from: component13, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    /* renamed from: component14, reason: from getter */
    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }

    public final List<AccountTagList> component2() {
        return this.accountTagList;
    }

    /* renamed from: component3, reason: from getter */
    public final String getFirstPageUrl() {
        return this.firstPageUrl;
    }

    /* renamed from: component4, reason: from getter */
    public final int getFrom() {
        return this.from;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getLastPage() {
        return this.lastPage;
    }

    /* renamed from: component6, reason: from getter */
    public final String getLastPageUrl() {
        return this.lastPageUrl;
    }

    public final List<com.easytrip.user.core.models.mytrips.LinksObject> component7() {
        return this.links;
    }

    /* renamed from: component8, reason: from getter */
    public final String getNextPageUrl() {
        return this.nextPageUrl;
    }

    /* renamed from: component9, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    public final AccountTagObject copy(int currentPage, List<AccountTagList> accountTagList, String firstPageUrl, int from, Integer lastPage, String lastPageUrl, List<com.easytrip.user.core.models.mytrips.LinksObject> links, String nextPageUrl, String path, int perPage, String prevPageUrl, int to, int total, Object remoteStatus) {
        Intrinsics.checkNotNullParameter(accountTagList, "accountTagList");
        Intrinsics.checkNotNullParameter(firstPageUrl, "firstPageUrl");
        Intrinsics.checkNotNullParameter(links, "links");
        Intrinsics.checkNotNullParameter(path, "path");
        return new AccountTagObject(currentPage, accountTagList, firstPageUrl, from, lastPage, lastPageUrl, links, nextPageUrl, path, perPage, prevPageUrl, to, total, remoteStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountTagObject)) {
            return false;
        }
        AccountTagObject accountTagObject = (AccountTagObject) other;
        return this.currentPage == accountTagObject.currentPage && Intrinsics.areEqual(this.accountTagList, accountTagObject.accountTagList) && Intrinsics.areEqual(this.firstPageUrl, accountTagObject.firstPageUrl) && this.from == accountTagObject.from && Intrinsics.areEqual(this.lastPage, accountTagObject.lastPage) && Intrinsics.areEqual(this.lastPageUrl, accountTagObject.lastPageUrl) && Intrinsics.areEqual(this.links, accountTagObject.links) && Intrinsics.areEqual(this.nextPageUrl, accountTagObject.nextPageUrl) && Intrinsics.areEqual(this.path, accountTagObject.path) && this.perPage == accountTagObject.perPage && Intrinsics.areEqual(this.prevPageUrl, accountTagObject.prevPageUrl) && this.to == accountTagObject.to && this.total == accountTagObject.total && Intrinsics.areEqual(this.remoteStatus, accountTagObject.remoteStatus);
    }

    public int hashCode() {
        int hashCode = ((((((this.currentPage * 31) + this.accountTagList.hashCode()) * 31) + this.firstPageUrl.hashCode()) * 31) + this.from) * 31;
        Integer num = this.lastPage;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.lastPageUrl;
        int hashCode3 = (((hashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.links.hashCode()) * 31;
        String str2 = this.nextPageUrl;
        int hashCode4 = (((((hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.path.hashCode()) * 31) + this.perPage) * 31;
        String str3 = this.prevPageUrl;
        int hashCode5 = (((((hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.to) * 31) + this.total) * 31;
        Object obj = this.remoteStatus;
        return hashCode5 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "AccountTagObject(currentPage=" + this.currentPage + ", accountTagList=" + this.accountTagList + ", firstPageUrl=" + this.firstPageUrl + ", from=" + this.from + ", lastPage=" + this.lastPage + ", lastPageUrl=" + this.lastPageUrl + ", links=" + this.links + ", nextPageUrl=" + this.nextPageUrl + ", path=" + this.path + ", perPage=" + this.perPage + ", prevPageUrl=" + this.prevPageUrl + ", to=" + this.to + ", total=" + this.total + ", remoteStatus=" + this.remoteStatus + ")";
    }

    public AccountTagObject(int i, List<AccountTagList> accountTagList, String firstPageUrl, int i2, Integer num, String str, List<com.easytrip.user.core.models.mytrips.LinksObject> links, String str2, String path, int i3, String str3, int i4, int i5, Object obj) {
        Intrinsics.checkNotNullParameter(accountTagList, "accountTagList");
        Intrinsics.checkNotNullParameter(firstPageUrl, "firstPageUrl");
        Intrinsics.checkNotNullParameter(links, "links");
        Intrinsics.checkNotNullParameter(path, "path");
        this.currentPage = i;
        this.accountTagList = accountTagList;
        this.firstPageUrl = firstPageUrl;
        this.from = i2;
        this.lastPage = num;
        this.lastPageUrl = str;
        this.links = links;
        this.nextPageUrl = str2;
        this.path = path;
        this.perPage = i3;
        this.prevPageUrl = str3;
        this.to = i4;
        this.total = i5;
        this.remoteStatus = obj;
    }

    public /* synthetic */ AccountTagObject(int i, List list, String str, int i2, Integer num, String str2, List list2, String str3, String str4, int i3, String str5, int i4, int i5, Object obj, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, list, str, i2, (i6 & 16) != 0 ? null : num, (i6 & 32) != 0 ? null : str2, list2, (i6 & 128) != 0 ? null : str3, str4, i3, (i6 & 1024) != 0 ? null : str5, i4, i5, (i6 & 8192) != 0 ? null : obj);
    }

    public final int getCurrentPage() {
        return this.currentPage;
    }

    public final List<AccountTagList> getAccountTagList() {
        return this.accountTagList;
    }

    public final String getFirstPageUrl() {
        return this.firstPageUrl;
    }

    public final int getFrom() {
        return this.from;
    }

    public final Integer getLastPage() {
        return this.lastPage;
    }

    public final String getLastPageUrl() {
        return this.lastPageUrl;
    }

    public final List<com.easytrip.user.core.models.mytrips.LinksObject> getLinks() {
        return this.links;
    }

    public final String getNextPageUrl() {
        return this.nextPageUrl;
    }

    public final String getPath() {
        return this.path;
    }

    public final int getPerPage() {
        return this.perPage;
    }

    public final String getPrevPageUrl() {
        return this.prevPageUrl;
    }

    public final int getTo() {
        return this.to;
    }

    public final int getTotal() {
        return this.total;
    }

    public final Object getRemoteStatus() {
        return this.remoteStatus;
    }
}
