package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.BrandsDTO;
import com.grupopakar.zapateriaspakarapp.dto.CollectionDTO;
import com.grupopakar.zapateriaspakarapp.dto.ItemMenuDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollectionViewModel.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001d\u001a\u00020\fHÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\nHÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006$"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/CollectionState;", "", "collections", "", "Lcom/grupopakar/zapateriaspakarapp/dto/CollectionDTO;", "categoriesMenu", "Lcom/grupopakar/zapateriaspakarapp/dto/ItemMenuDTO;", "rowMarcas", "Lcom/grupopakar/zapateriaspakarapp/dto/BrandsDTO;", "emptyScreenMessage", "", "progressBar", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V", "getCollections", "()Ljava/util/List;", "setCollections", "(Ljava/util/List;)V", "getCategoriesMenu", "getRowMarcas", "getEmptyScreenMessage", "()Ljava/lang/String;", "getProgressBar", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CollectionState {
    public static final int $stable = 8;
    private final List<ItemMenuDTO> categoriesMenu;
    private List<CollectionDTO> collections;
    private final String emptyScreenMessage;
    private final boolean progressBar;
    private final List<BrandsDTO> rowMarcas;

    public CollectionState() {
        this(null, null, null, null, false, 31, null);
    }

    public static /* synthetic */ CollectionState copy$default(CollectionState collectionState, List list, List list2, List list3, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = collectionState.collections;
        }
        if ((i & 2) != 0) {
            list2 = collectionState.categoriesMenu;
        }
        List list4 = list2;
        if ((i & 4) != 0) {
            list3 = collectionState.rowMarcas;
        }
        List list5 = list3;
        if ((i & 8) != 0) {
            str = collectionState.emptyScreenMessage;
        }
        String str2 = str;
        if ((i & 16) != 0) {
            z = collectionState.progressBar;
        }
        return collectionState.copy(list, list4, list5, str2, z);
    }

    public final List<CollectionDTO> component1() {
        return this.collections;
    }

    public final List<ItemMenuDTO> component2() {
        return this.categoriesMenu;
    }

    public final List<BrandsDTO> component3() {
        return this.rowMarcas;
    }

    /* renamed from: component4, reason: from getter */
    public final String getEmptyScreenMessage() {
        return this.emptyScreenMessage;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getProgressBar() {
        return this.progressBar;
    }

    public final CollectionState copy(List<CollectionDTO> collections, List<ItemMenuDTO> categoriesMenu, List<BrandsDTO> rowMarcas, String emptyScreenMessage, boolean progressBar) {
        Intrinsics.checkNotNullParameter(collections, "collections");
        Intrinsics.checkNotNullParameter(categoriesMenu, "categoriesMenu");
        Intrinsics.checkNotNullParameter(rowMarcas, "rowMarcas");
        return new CollectionState(collections, categoriesMenu, rowMarcas, emptyScreenMessage, progressBar);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionState)) {
            return false;
        }
        CollectionState collectionState = (CollectionState) other;
        return Intrinsics.areEqual(this.collections, collectionState.collections) && Intrinsics.areEqual(this.categoriesMenu, collectionState.categoriesMenu) && Intrinsics.areEqual(this.rowMarcas, collectionState.rowMarcas) && Intrinsics.areEqual(this.emptyScreenMessage, collectionState.emptyScreenMessage) && this.progressBar == collectionState.progressBar;
    }

    public int hashCode() {
        int hashCode = ((((this.collections.hashCode() * 31) + this.categoriesMenu.hashCode()) * 31) + this.rowMarcas.hashCode()) * 31;
        String str = this.emptyScreenMessage;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.progressBar);
    }

    public String toString() {
        return "CollectionState(collections=" + this.collections + ", categoriesMenu=" + this.categoriesMenu + ", rowMarcas=" + this.rowMarcas + ", emptyScreenMessage=" + this.emptyScreenMessage + ", progressBar=" + this.progressBar + ")";
    }

    public CollectionState(List<CollectionDTO> collections, List<ItemMenuDTO> categoriesMenu, List<BrandsDTO> rowMarcas, String str, boolean z) {
        Intrinsics.checkNotNullParameter(collections, "collections");
        Intrinsics.checkNotNullParameter(categoriesMenu, "categoriesMenu");
        Intrinsics.checkNotNullParameter(rowMarcas, "rowMarcas");
        this.collections = collections;
        this.categoriesMenu = categoriesMenu;
        this.rowMarcas = rowMarcas;
        this.emptyScreenMessage = str;
        this.progressBar = z;
    }

    public /* synthetic */ CollectionState(List list, List list2, List list3, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? CollectionsKt.emptyList() : list3, (i & 8) != 0 ? null : str, (i & 16) != 0 ? false : z);
    }

    public final List<CollectionDTO> getCollections() {
        return this.collections;
    }

    public final void setCollections(List<CollectionDTO> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.collections = list;
    }

    public final List<ItemMenuDTO> getCategoriesMenu() {
        return this.categoriesMenu;
    }

    public final List<BrandsDTO> getRowMarcas() {
        return this.rowMarcas;
    }

    public final String getEmptyScreenMessage() {
        return this.emptyScreenMessage;
    }

    public final boolean getProgressBar() {
        return this.progressBar;
    }
}
