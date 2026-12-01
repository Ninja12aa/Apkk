package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.StoreDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoresViewModel.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/StoresState;", "", "stores", "", "Lcom/grupopakar/zapateriaspakarapp/dto/StoreDTO;", "errorScreen", "", "progressBar", "", "<init>", "(Ljava/util/List;Ljava/lang/String;Z)V", "getStores", "()Ljava/util/List;", "getErrorScreen", "()Ljava/lang/String;", "getProgressBar", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class StoresState {
    public static final int $stable = 8;
    private final String errorScreen;
    private final boolean progressBar;
    private final List<StoreDTO> stores;

    public StoresState() {
        this(null, null, false, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoresState copy$default(StoresState storesState, List list, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = storesState.stores;
        }
        if ((i & 2) != 0) {
            str = storesState.errorScreen;
        }
        if ((i & 4) != 0) {
            z = storesState.progressBar;
        }
        return storesState.copy(list, str, z);
    }

    public final List<StoreDTO> component1() {
        return this.stores;
    }

    /* renamed from: component2, reason: from getter */
    public final String getErrorScreen() {
        return this.errorScreen;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getProgressBar() {
        return this.progressBar;
    }

    public final StoresState copy(List<StoreDTO> stores, String errorScreen, boolean progressBar) {
        return new StoresState(stores, errorScreen, progressBar);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoresState)) {
            return false;
        }
        StoresState storesState = (StoresState) other;
        return Intrinsics.areEqual(this.stores, storesState.stores) && Intrinsics.areEqual(this.errorScreen, storesState.errorScreen) && this.progressBar == storesState.progressBar;
    }

    public int hashCode() {
        List<StoreDTO> list = this.stores;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.errorScreen;
        return ((hashCode + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.progressBar);
    }

    public String toString() {
        return "StoresState(stores=" + this.stores + ", errorScreen=" + this.errorScreen + ", progressBar=" + this.progressBar + ")";
    }

    public StoresState(List<StoreDTO> list, String str, boolean z) {
        this.stores = list;
        this.errorScreen = str;
        this.progressBar = z;
    }

    public /* synthetic */ StoresState(List list, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : str, (i & 4) != 0 ? false : z);
    }

    public final List<StoreDTO> getStores() {
        return this.stores;
    }

    public final String getErrorScreen() {
        return this.errorScreen;
    }

    public final boolean getProgressBar() {
        return this.progressBar;
    }
}
