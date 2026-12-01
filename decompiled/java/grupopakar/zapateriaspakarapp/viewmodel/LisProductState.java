package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.dto.VersionDTO;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ListProductViewModel.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b;\b\u0087\b\u0018\u00002\u00020\u0001B\u008f\u0002\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0006\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010>\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0006HÆ\u0003J\u001b\u0010?\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0006HÆ\u0003J\u0011\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u000fHÆ\u0003J\t\u0010F\u001a\u00020\u0011HÆ\u0003J\t\u0010G\u001a\u00020\u0007HÆ\u0003J\u000f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0011HÆ\u0003J\t\u0010J\u001a\u00020\u0011HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0018HÆ\u0003J\t\u0010M\u001a\u00020\u0011HÆ\u0003J\u0091\u0002\u0010N\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00062\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00072\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00112\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u0011HÆ\u0001J\u0013\u0010O\u001a\u00020\u00112\b\u0010P\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010Q\u001a\u00020\u000fHÖ\u0001J\t\u0010R\u001a\u00020\u0007HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR,\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R#\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010&R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001d\"\u0004\b*\u0010&R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u001dR\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b6\u00100R\u0011\u0010\u0015\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b7\u00100R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b8\u00104R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u001a\u0010\u0019\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00100\"\u0004\b<\u00102¨\u0006S"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/LisProductState;", "", "products", "", "Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "productsN", "", "", "productOptions", "productsSearch", "productsTop", "productsNews", "productsOffer", "productsPreferences", "countSearch", "", "noMoreResults", "", "lastSearchQuery", "historySearch", "logout", "progressBar", "emptyMessage", "versionApp", "Lcom/grupopakar/zapateriaspakarapp/dto/VersionDTO;", "addBagBoolean", "<init>", "(Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;IZLjava/lang/String;Ljava/util/List;ZZLjava/lang/String;Lcom/grupopakar/zapateriaspakarapp/dto/VersionDTO;Z)V", "getProducts", "()Ljava/util/List;", "getProductsN", "()Ljava/util/Map;", "setProductsN", "(Ljava/util/Map;)V", "getProductOptions", "getProductsSearch", "getProductsTop", "setProductsTop", "(Ljava/util/List;)V", "getProductsNews", "getProductsOffer", "getProductsPreferences", "setProductsPreferences", "getCountSearch", "()I", "setCountSearch", "(I)V", "getNoMoreResults", "()Z", "setNoMoreResults", "(Z)V", "getLastSearchQuery", "()Ljava/lang/String;", "getHistorySearch", "getLogout", "getProgressBar", "getEmptyMessage", "getVersionApp", "()Lcom/grupopakar/zapateriaspakarapp/dto/VersionDTO;", "getAddBagBoolean", "setAddBagBoolean", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "hashCode", "toString", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LisProductState {
    public static final int $stable = 8;
    private boolean addBagBoolean;
    private int countSearch;
    private final String emptyMessage;
    private final List<String> historySearch;
    private final String lastSearchQuery;
    private final boolean logout;
    private boolean noMoreResults;
    private final Map<String, List<ProductDTO>> productOptions;
    private final List<ProductDTO> products;
    private Map<String, ? extends List<ProductDTO>> productsN;
    private final List<ProductDTO> productsNews;
    private final List<ProductDTO> productsOffer;
    private List<ProductDTO> productsPreferences;
    private final List<ProductDTO> productsSearch;
    private List<ProductDTO> productsTop;
    private final boolean progressBar;
    private final VersionDTO versionApp;

    public LisProductState() {
        this(null, null, null, null, null, null, null, null, 0, false, null, null, false, false, null, null, false, 131071, null);
    }

    public final List<ProductDTO> component1() {
        return this.products;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getNoMoreResults() {
        return this.noMoreResults;
    }

    /* renamed from: component11, reason: from getter */
    public final String getLastSearchQuery() {
        return this.lastSearchQuery;
    }

    public final List<String> component12() {
        return this.historySearch;
    }

    /* renamed from: component13, reason: from getter */
    public final boolean getLogout() {
        return this.logout;
    }

    /* renamed from: component14, reason: from getter */
    public final boolean getProgressBar() {
        return this.progressBar;
    }

    /* renamed from: component15, reason: from getter */
    public final String getEmptyMessage() {
        return this.emptyMessage;
    }

    /* renamed from: component16, reason: from getter */
    public final VersionDTO getVersionApp() {
        return this.versionApp;
    }

    /* renamed from: component17, reason: from getter */
    public final boolean getAddBagBoolean() {
        return this.addBagBoolean;
    }

    public final Map<String, List<ProductDTO>> component2() {
        return this.productsN;
    }

    public final Map<String, List<ProductDTO>> component3() {
        return this.productOptions;
    }

    public final List<ProductDTO> component4() {
        return this.productsSearch;
    }

    public final List<ProductDTO> component5() {
        return this.productsTop;
    }

    public final List<ProductDTO> component6() {
        return this.productsNews;
    }

    public final List<ProductDTO> component7() {
        return this.productsOffer;
    }

    public final List<ProductDTO> component8() {
        return this.productsPreferences;
    }

    /* renamed from: component9, reason: from getter */
    public final int getCountSearch() {
        return this.countSearch;
    }

    public final LisProductState copy(List<ProductDTO> products, Map<String, ? extends List<ProductDTO>> productsN, Map<String, ? extends List<ProductDTO>> productOptions, List<ProductDTO> productsSearch, List<ProductDTO> productsTop, List<ProductDTO> productsNews, List<ProductDTO> productsOffer, List<ProductDTO> productsPreferences, int countSearch, boolean noMoreResults, String lastSearchQuery, List<String> historySearch, boolean logout, boolean progressBar, String emptyMessage, VersionDTO versionApp, boolean addBagBoolean) {
        Intrinsics.checkNotNullParameter(productsN, "productsN");
        Intrinsics.checkNotNullParameter(productOptions, "productOptions");
        Intrinsics.checkNotNullParameter(lastSearchQuery, "lastSearchQuery");
        Intrinsics.checkNotNullParameter(historySearch, "historySearch");
        return new LisProductState(products, productsN, productOptions, productsSearch, productsTop, productsNews, productsOffer, productsPreferences, countSearch, noMoreResults, lastSearchQuery, historySearch, logout, progressBar, emptyMessage, versionApp, addBagBoolean);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LisProductState)) {
            return false;
        }
        LisProductState lisProductState = (LisProductState) other;
        return Intrinsics.areEqual(this.products, lisProductState.products) && Intrinsics.areEqual(this.productsN, lisProductState.productsN) && Intrinsics.areEqual(this.productOptions, lisProductState.productOptions) && Intrinsics.areEqual(this.productsSearch, lisProductState.productsSearch) && Intrinsics.areEqual(this.productsTop, lisProductState.productsTop) && Intrinsics.areEqual(this.productsNews, lisProductState.productsNews) && Intrinsics.areEqual(this.productsOffer, lisProductState.productsOffer) && Intrinsics.areEqual(this.productsPreferences, lisProductState.productsPreferences) && this.countSearch == lisProductState.countSearch && this.noMoreResults == lisProductState.noMoreResults && Intrinsics.areEqual(this.lastSearchQuery, lisProductState.lastSearchQuery) && Intrinsics.areEqual(this.historySearch, lisProductState.historySearch) && this.logout == lisProductState.logout && this.progressBar == lisProductState.progressBar && Intrinsics.areEqual(this.emptyMessage, lisProductState.emptyMessage) && Intrinsics.areEqual(this.versionApp, lisProductState.versionApp) && this.addBagBoolean == lisProductState.addBagBoolean;
    }

    public int hashCode() {
        List<ProductDTO> list = this.products;
        int hashCode = (((((list == null ? 0 : list.hashCode()) * 31) + this.productsN.hashCode()) * 31) + this.productOptions.hashCode()) * 31;
        List<ProductDTO> list2 = this.productsSearch;
        int hashCode2 = (hashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ProductDTO> list3 = this.productsTop;
        int hashCode3 = (hashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<ProductDTO> list4 = this.productsNews;
        int hashCode4 = (hashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<ProductDTO> list5 = this.productsOffer;
        int hashCode5 = (hashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<ProductDTO> list6 = this.productsPreferences;
        int hashCode6 = (((((((((((((hashCode5 + (list6 == null ? 0 : list6.hashCode())) * 31) + Integer.hashCode(this.countSearch)) * 31) + Boolean.hashCode(this.noMoreResults)) * 31) + this.lastSearchQuery.hashCode()) * 31) + this.historySearch.hashCode()) * 31) + Boolean.hashCode(this.logout)) * 31) + Boolean.hashCode(this.progressBar)) * 31;
        String str = this.emptyMessage;
        int hashCode7 = (hashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        VersionDTO versionDTO = this.versionApp;
        return ((hashCode7 + (versionDTO != null ? versionDTO.hashCode() : 0)) * 31) + Boolean.hashCode(this.addBagBoolean);
    }

    public String toString() {
        return "LisProductState(products=" + this.products + ", productsN=" + this.productsN + ", productOptions=" + this.productOptions + ", productsSearch=" + this.productsSearch + ", productsTop=" + this.productsTop + ", productsNews=" + this.productsNews + ", productsOffer=" + this.productsOffer + ", productsPreferences=" + this.productsPreferences + ", countSearch=" + this.countSearch + ", noMoreResults=" + this.noMoreResults + ", lastSearchQuery=" + this.lastSearchQuery + ", historySearch=" + this.historySearch + ", logout=" + this.logout + ", progressBar=" + this.progressBar + ", emptyMessage=" + this.emptyMessage + ", versionApp=" + this.versionApp + ", addBagBoolean=" + this.addBagBoolean + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LisProductState(List<ProductDTO> list, Map<String, ? extends List<ProductDTO>> productsN, Map<String, ? extends List<ProductDTO>> productOptions, List<ProductDTO> list2, List<ProductDTO> list3, List<ProductDTO> list4, List<ProductDTO> list5, List<ProductDTO> list6, int i, boolean z, String lastSearchQuery, List<String> historySearch, boolean z2, boolean z3, String str, VersionDTO versionDTO, boolean z4) {
        Intrinsics.checkNotNullParameter(productsN, "productsN");
        Intrinsics.checkNotNullParameter(productOptions, "productOptions");
        Intrinsics.checkNotNullParameter(lastSearchQuery, "lastSearchQuery");
        Intrinsics.checkNotNullParameter(historySearch, "historySearch");
        this.products = list;
        this.productsN = productsN;
        this.productOptions = productOptions;
        this.productsSearch = list2;
        this.productsTop = list3;
        this.productsNews = list4;
        this.productsOffer = list5;
        this.productsPreferences = list6;
        this.countSearch = i;
        this.noMoreResults = z;
        this.lastSearchQuery = lastSearchQuery;
        this.historySearch = historySearch;
        this.logout = z2;
        this.progressBar = z3;
        this.emptyMessage = str;
        this.versionApp = versionDTO;
        this.addBagBoolean = z4;
    }

    public final List<ProductDTO> getProducts() {
        return this.products;
    }

    public /* synthetic */ LisProductState(List list, Map map, Map map2, List list2, List list3, List list4, List list5, List list6, int i, boolean z, String str, List list7, boolean z2, boolean z3, String str2, VersionDTO versionDTO, boolean z4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : list, (i2 & 2) != 0 ? MapsKt.emptyMap() : map, (i2 & 4) != 0 ? MapsKt.emptyMap() : map2, (i2 & 8) != 0 ? null : list2, (i2 & 16) != 0 ? null : list3, (i2 & 32) != 0 ? null : list4, (i2 & 64) != 0 ? null : list5, (i2 & 128) != 0 ? null : list6, (i2 & 256) != 0 ? 0 : i, (i2 & 512) != 0 ? false : z, (i2 & 1024) != 0 ? "" : str, (i2 & 2048) != 0 ? CollectionsKt.emptyList() : list7, (i2 & 4096) != 0 ? false : z2, (i2 & 8192) != 0 ? false : z3, (i2 & 16384) != 0 ? null : str2, (i2 & 32768) != 0 ? null : versionDTO, (i2 & 65536) != 0 ? false : z4);
    }

    public final Map<String, List<ProductDTO>> getProductsN() {
        return this.productsN;
    }

    public final void setProductsN(Map<String, ? extends List<ProductDTO>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.productsN = map;
    }

    public final Map<String, List<ProductDTO>> getProductOptions() {
        return this.productOptions;
    }

    public final List<ProductDTO> getProductsSearch() {
        return this.productsSearch;
    }

    public final List<ProductDTO> getProductsTop() {
        return this.productsTop;
    }

    public final void setProductsTop(List<ProductDTO> list) {
        this.productsTop = list;
    }

    public final List<ProductDTO> getProductsNews() {
        return this.productsNews;
    }

    public final List<ProductDTO> getProductsOffer() {
        return this.productsOffer;
    }

    public final List<ProductDTO> getProductsPreferences() {
        return this.productsPreferences;
    }

    public final void setProductsPreferences(List<ProductDTO> list) {
        this.productsPreferences = list;
    }

    public final int getCountSearch() {
        return this.countSearch;
    }

    public final void setCountSearch(int i) {
        this.countSearch = i;
    }

    public final boolean getNoMoreResults() {
        return this.noMoreResults;
    }

    public final void setNoMoreResults(boolean z) {
        this.noMoreResults = z;
    }

    public final String getLastSearchQuery() {
        return this.lastSearchQuery;
    }

    public final List<String> getHistorySearch() {
        return this.historySearch;
    }

    public final boolean getLogout() {
        return this.logout;
    }

    public final boolean getProgressBar() {
        return this.progressBar;
    }

    public final String getEmptyMessage() {
        return this.emptyMessage;
    }

    public final VersionDTO getVersionApp() {
        return this.versionApp;
    }

    public final boolean getAddBagBoolean() {
        return this.addBagBoolean;
    }

    public final void setAddBagBoolean(boolean z) {
        this.addBagBoolean = z;
    }
}
