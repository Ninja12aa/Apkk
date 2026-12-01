package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.dto.SizeDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductViewModel.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010 \u001a\u00020\u000bHÆ\u0003JO\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\"\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\bHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006'"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/ProductState;", "", "productGeneral", "Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "productSizes", "", "Lcom/grupopakar/zapateriaspakarapp/dto/SizeDTO;", "productShots", "", "success", "progressBar", "", "<init>", "(Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V", "getProductGeneral", "()Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "setProductGeneral", "(Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;)V", "getProductSizes", "()Ljava/util/List;", "setProductSizes", "(Ljava/util/List;)V", "getProductShots", "setProductShots", "getSuccess", "()Ljava/lang/String;", "getProgressBar", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ProductState {
    public static final int $stable = 8;
    private ProductDTO productGeneral;
    private List<String> productShots;
    private List<SizeDTO> productSizes;
    private final boolean progressBar;
    private final String success;

    public ProductState() {
        this(null, null, null, null, false, 31, null);
    }

    public static /* synthetic */ ProductState copy$default(ProductState productState, ProductDTO productDTO, List list, List list2, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            productDTO = productState.productGeneral;
        }
        if ((i & 2) != 0) {
            list = productState.productSizes;
        }
        List list3 = list;
        if ((i & 4) != 0) {
            list2 = productState.productShots;
        }
        List list4 = list2;
        if ((i & 8) != 0) {
            str = productState.success;
        }
        String str2 = str;
        if ((i & 16) != 0) {
            z = productState.progressBar;
        }
        return productState.copy(productDTO, list3, list4, str2, z);
    }

    /* renamed from: component1, reason: from getter */
    public final ProductDTO getProductGeneral() {
        return this.productGeneral;
    }

    public final List<SizeDTO> component2() {
        return this.productSizes;
    }

    public final List<String> component3() {
        return this.productShots;
    }

    /* renamed from: component4, reason: from getter */
    public final String getSuccess() {
        return this.success;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getProgressBar() {
        return this.progressBar;
    }

    public final ProductState copy(ProductDTO productGeneral, List<SizeDTO> productSizes, List<String> productShots, String success, boolean progressBar) {
        return new ProductState(productGeneral, productSizes, productShots, success, progressBar);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductState)) {
            return false;
        }
        ProductState productState = (ProductState) other;
        return Intrinsics.areEqual(this.productGeneral, productState.productGeneral) && Intrinsics.areEqual(this.productSizes, productState.productSizes) && Intrinsics.areEqual(this.productShots, productState.productShots) && Intrinsics.areEqual(this.success, productState.success) && this.progressBar == productState.progressBar;
    }

    public int hashCode() {
        ProductDTO productDTO = this.productGeneral;
        int hashCode = (productDTO == null ? 0 : productDTO.hashCode()) * 31;
        List<SizeDTO> list = this.productSizes;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.productShots;
        int hashCode3 = (hashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.success;
        return ((hashCode3 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.progressBar);
    }

    public String toString() {
        return "ProductState(productGeneral=" + this.productGeneral + ", productSizes=" + this.productSizes + ", productShots=" + this.productShots + ", success=" + this.success + ", progressBar=" + this.progressBar + ")";
    }

    public ProductState(ProductDTO productDTO, List<SizeDTO> list, List<String> list2, String str, boolean z) {
        this.productGeneral = productDTO;
        this.productSizes = list;
        this.productShots = list2;
        this.success = str;
        this.progressBar = z;
    }

    public /* synthetic */ ProductState(ProductDTO productDTO, List list, List list2, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : productDTO, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : list2, (i & 8) == 0 ? str : null, (i & 16) != 0 ? false : z);
    }

    public final ProductDTO getProductGeneral() {
        return this.productGeneral;
    }

    public final void setProductGeneral(ProductDTO productDTO) {
        this.productGeneral = productDTO;
    }

    public final List<SizeDTO> getProductSizes() {
        return this.productSizes;
    }

    public final void setProductSizes(List<SizeDTO> list) {
        this.productSizes = list;
    }

    public final List<String> getProductShots() {
        return this.productShots;
    }

    public final void setProductShots(List<String> list) {
        this.productShots = list;
    }

    public final String getSuccess() {
        return this.success;
    }

    public final boolean getProgressBar() {
        return this.progressBar;
    }
}
