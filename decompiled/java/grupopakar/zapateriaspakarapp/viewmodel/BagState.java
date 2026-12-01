package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.BagDTO;
import com.grupopakar.zapateriaspakarapp.dto.PaymentHistoryDTO;
import com.grupopakar.zapateriaspakarapp.dto.PaymentMethodDTO;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.dto.PurchaseDTO;
import com.grupopakar.zapateriaspakarapp.dto.PurchaseDetailDTO;
import com.grupopakar.zapateriaspakarapp.enums.TypeMethodPayment;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BagViewModel.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0095\u0002\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003\u0012\u001a\b\u0002\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00030\u0010\u0012\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00030\u0010\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\b\b\u0002\u0010 \u001a\u00020\u001d¢\u0006\u0004\b!\u0010\"J\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003HÆ\u0003J\u001b\u0010E\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00030\u0010HÆ\u0003J\u001b\u0010F\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00030\u0010HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u0010L\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0002\u00107J\u000b\u0010M\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010N\u001a\u00020\u001dHÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u001fHÆ\u0003J\t\u0010P\u001a\u00020\u001dHÆ\u0003J\u009c\u0002\u0010Q\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\u001a\b\u0002\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00030\u00102\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00030\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020\u001dHÆ\u0001¢\u0006\u0002\u0010RJ\u0013\u0010S\u001a\u00020\u001d2\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010U\u001a\u00020VHÖ\u0001J\t\u0010W\u001a\u00020\fHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010$R#\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00030\u0010¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R#\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00030\u0010¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b1\u0010,R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b2\u0010,R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b3\u0010,R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b4\u0010,R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b5\u0010,R\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\n\n\u0002\u00108\u001a\u0004\b6\u00107R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b9\u0010,R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0011\u0010 \u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b \u0010;¨\u0006X"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagState;", "", "paymentMethod", "", "Lcom/grupopakar/zapateriaspakarapp/dto/PaymentMethodDTO;", "bagProducts", "Lcom/grupopakar/zapateriaspakarapp/dto/BagDTO;", "productGeneral", "Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "succesBagAdd", "succesBagAddStore", "successConfirmOrder", "", "purchaseHistorial", "Lcom/grupopakar/zapateriaspakarapp/dto/PurchaseDTO;", "purchaseDetail", "", "Lcom/grupopakar/zapateriaspakarapp/dto/PurchaseDetailDTO;", "paymentHistory", "Lcom/grupopakar/zapateriaspakarapp/dto/PaymentHistoryDTO;", "linkMercadoPago", "linkPayPal", "linkAplazo", "linkKueski", "linkSantander", "totalBag", "", "validateStatusOrder", "progressBar", "", "selectMPayInvoicing", "Lcom/grupopakar/zapateriaspakarapp/enums/TypeMethodPayment;", "isNewLink", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;Lcom/grupopakar/zapateriaspakarapp/dto/BagDTO;Lcom/grupopakar/zapateriaspakarapp/dto/BagDTO;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;ZLcom/grupopakar/zapateriaspakarapp/enums/TypeMethodPayment;Z)V", "getPaymentMethod", "()Ljava/util/List;", "getBagProducts", "getProductGeneral", "()Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;", "getSuccesBagAdd", "()Lcom/grupopakar/zapateriaspakarapp/dto/BagDTO;", "getSuccesBagAddStore", "getSuccessConfirmOrder", "()Ljava/lang/String;", "getPurchaseHistorial", "getPurchaseDetail", "()Ljava/util/Map;", "getPaymentHistory", "getLinkMercadoPago", "getLinkPayPal", "getLinkAplazo", "getLinkKueski", "getLinkSantander", "getTotalBag", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getValidateStatusOrder", "getProgressBar", "()Z", "getSelectMPayInvoicing", "()Lcom/grupopakar/zapateriaspakarapp/enums/TypeMethodPayment;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(Ljava/util/List;Ljava/util/List;Lcom/grupopakar/zapateriaspakarapp/dto/ProductDTO;Lcom/grupopakar/zapateriaspakarapp/dto/BagDTO;Lcom/grupopakar/zapateriaspakarapp/dto/BagDTO;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;ZLcom/grupopakar/zapateriaspakarapp/enums/TypeMethodPayment;Z)Lcom/grupopakar/zapateriaspakarapp/viewmodel/BagState;", "equals", "other", "hashCode", "", "toString", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class BagState {
    public static final int $stable = 8;
    private final List<BagDTO> bagProducts;
    private final boolean isNewLink;
    private final String linkAplazo;
    private final String linkKueski;
    private final String linkMercadoPago;
    private final String linkPayPal;
    private final String linkSantander;
    private final Map<String, List<PaymentHistoryDTO>> paymentHistory;
    private final List<PaymentMethodDTO> paymentMethod;
    private final ProductDTO productGeneral;
    private final boolean progressBar;
    private final Map<String, List<PurchaseDetailDTO>> purchaseDetail;
    private final List<PurchaseDTO> purchaseHistorial;
    private final TypeMethodPayment selectMPayInvoicing;
    private final BagDTO succesBagAdd;
    private final BagDTO succesBagAddStore;
    private final String successConfirmOrder;
    private final Double totalBag;
    private final String validateStatusOrder;

    public BagState() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, 524287, null);
    }

    public final List<PaymentMethodDTO> component1() {
        return this.paymentMethod;
    }

    /* renamed from: component10, reason: from getter */
    public final String getLinkMercadoPago() {
        return this.linkMercadoPago;
    }

    /* renamed from: component11, reason: from getter */
    public final String getLinkPayPal() {
        return this.linkPayPal;
    }

    /* renamed from: component12, reason: from getter */
    public final String getLinkAplazo() {
        return this.linkAplazo;
    }

    /* renamed from: component13, reason: from getter */
    public final String getLinkKueski() {
        return this.linkKueski;
    }

    /* renamed from: component14, reason: from getter */
    public final String getLinkSantander() {
        return this.linkSantander;
    }

    /* renamed from: component15, reason: from getter */
    public final Double getTotalBag() {
        return this.totalBag;
    }

    /* renamed from: component16, reason: from getter */
    public final String getValidateStatusOrder() {
        return this.validateStatusOrder;
    }

    /* renamed from: component17, reason: from getter */
    public final boolean getProgressBar() {
        return this.progressBar;
    }

    /* renamed from: component18, reason: from getter */
    public final TypeMethodPayment getSelectMPayInvoicing() {
        return this.selectMPayInvoicing;
    }

    /* renamed from: component19, reason: from getter */
    public final boolean getIsNewLink() {
        return this.isNewLink;
    }

    public final List<BagDTO> component2() {
        return this.bagProducts;
    }

    /* renamed from: component3, reason: from getter */
    public final ProductDTO getProductGeneral() {
        return this.productGeneral;
    }

    /* renamed from: component4, reason: from getter */
    public final BagDTO getSuccesBagAdd() {
        return this.succesBagAdd;
    }

    /* renamed from: component5, reason: from getter */
    public final BagDTO getSuccesBagAddStore() {
        return this.succesBagAddStore;
    }

    /* renamed from: component6, reason: from getter */
    public final String getSuccessConfirmOrder() {
        return this.successConfirmOrder;
    }

    public final List<PurchaseDTO> component7() {
        return this.purchaseHistorial;
    }

    public final Map<String, List<PurchaseDetailDTO>> component8() {
        return this.purchaseDetail;
    }

    public final Map<String, List<PaymentHistoryDTO>> component9() {
        return this.paymentHistory;
    }

    public final BagState copy(List<PaymentMethodDTO> paymentMethod, List<BagDTO> bagProducts, ProductDTO productGeneral, BagDTO succesBagAdd, BagDTO succesBagAddStore, String successConfirmOrder, List<PurchaseDTO> purchaseHistorial, Map<String, ? extends List<PurchaseDetailDTO>> purchaseDetail, Map<String, ? extends List<PaymentHistoryDTO>> paymentHistory, String linkMercadoPago, String linkPayPal, String linkAplazo, String linkKueski, String linkSantander, Double totalBag, String validateStatusOrder, boolean progressBar, TypeMethodPayment selectMPayInvoicing, boolean isNewLink) {
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(purchaseHistorial, "purchaseHistorial");
        Intrinsics.checkNotNullParameter(purchaseDetail, "purchaseDetail");
        Intrinsics.checkNotNullParameter(paymentHistory, "paymentHistory");
        return new BagState(paymentMethod, bagProducts, productGeneral, succesBagAdd, succesBagAddStore, successConfirmOrder, purchaseHistorial, purchaseDetail, paymentHistory, linkMercadoPago, linkPayPal, linkAplazo, linkKueski, linkSantander, totalBag, validateStatusOrder, progressBar, selectMPayInvoicing, isNewLink);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BagState)) {
            return false;
        }
        BagState bagState = (BagState) other;
        return Intrinsics.areEqual(this.paymentMethod, bagState.paymentMethod) && Intrinsics.areEqual(this.bagProducts, bagState.bagProducts) && Intrinsics.areEqual(this.productGeneral, bagState.productGeneral) && Intrinsics.areEqual(this.succesBagAdd, bagState.succesBagAdd) && Intrinsics.areEqual(this.succesBagAddStore, bagState.succesBagAddStore) && Intrinsics.areEqual(this.successConfirmOrder, bagState.successConfirmOrder) && Intrinsics.areEqual(this.purchaseHistorial, bagState.purchaseHistorial) && Intrinsics.areEqual(this.purchaseDetail, bagState.purchaseDetail) && Intrinsics.areEqual(this.paymentHistory, bagState.paymentHistory) && Intrinsics.areEqual(this.linkMercadoPago, bagState.linkMercadoPago) && Intrinsics.areEqual(this.linkPayPal, bagState.linkPayPal) && Intrinsics.areEqual(this.linkAplazo, bagState.linkAplazo) && Intrinsics.areEqual(this.linkKueski, bagState.linkKueski) && Intrinsics.areEqual(this.linkSantander, bagState.linkSantander) && Intrinsics.areEqual((Object) this.totalBag, (Object) bagState.totalBag) && Intrinsics.areEqual(this.validateStatusOrder, bagState.validateStatusOrder) && this.progressBar == bagState.progressBar && this.selectMPayInvoicing == bagState.selectMPayInvoicing && this.isNewLink == bagState.isNewLink;
    }

    public int hashCode() {
        int hashCode = this.paymentMethod.hashCode() * 31;
        List<BagDTO> list = this.bagProducts;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        ProductDTO productDTO = this.productGeneral;
        int hashCode3 = (hashCode2 + (productDTO == null ? 0 : productDTO.hashCode())) * 31;
        BagDTO bagDTO = this.succesBagAdd;
        int hashCode4 = (hashCode3 + (bagDTO == null ? 0 : bagDTO.hashCode())) * 31;
        BagDTO bagDTO2 = this.succesBagAddStore;
        int hashCode5 = (hashCode4 + (bagDTO2 == null ? 0 : bagDTO2.hashCode())) * 31;
        String str = this.successConfirmOrder;
        int hashCode6 = (((((((hashCode5 + (str == null ? 0 : str.hashCode())) * 31) + this.purchaseHistorial.hashCode()) * 31) + this.purchaseDetail.hashCode()) * 31) + this.paymentHistory.hashCode()) * 31;
        String str2 = this.linkMercadoPago;
        int hashCode7 = (hashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.linkPayPal;
        int hashCode8 = (hashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.linkAplazo;
        int hashCode9 = (hashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.linkKueski;
        int hashCode10 = (hashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.linkSantander;
        int hashCode11 = (hashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Double d = this.totalBag;
        int hashCode12 = (hashCode11 + (d == null ? 0 : d.hashCode())) * 31;
        String str7 = this.validateStatusOrder;
        int hashCode13 = (((hashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31) + Boolean.hashCode(this.progressBar)) * 31;
        TypeMethodPayment typeMethodPayment = this.selectMPayInvoicing;
        return ((hashCode13 + (typeMethodPayment != null ? typeMethodPayment.hashCode() : 0)) * 31) + Boolean.hashCode(this.isNewLink);
    }

    public String toString() {
        return "BagState(paymentMethod=" + this.paymentMethod + ", bagProducts=" + this.bagProducts + ", productGeneral=" + this.productGeneral + ", succesBagAdd=" + this.succesBagAdd + ", succesBagAddStore=" + this.succesBagAddStore + ", successConfirmOrder=" + this.successConfirmOrder + ", purchaseHistorial=" + this.purchaseHistorial + ", purchaseDetail=" + this.purchaseDetail + ", paymentHistory=" + this.paymentHistory + ", linkMercadoPago=" + this.linkMercadoPago + ", linkPayPal=" + this.linkPayPal + ", linkAplazo=" + this.linkAplazo + ", linkKueski=" + this.linkKueski + ", linkSantander=" + this.linkSantander + ", totalBag=" + this.totalBag + ", validateStatusOrder=" + this.validateStatusOrder + ", progressBar=" + this.progressBar + ", selectMPayInvoicing=" + this.selectMPayInvoicing + ", isNewLink=" + this.isNewLink + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BagState(List<PaymentMethodDTO> paymentMethod, List<BagDTO> list, ProductDTO productDTO, BagDTO bagDTO, BagDTO bagDTO2, String str, List<PurchaseDTO> purchaseHistorial, Map<String, ? extends List<PurchaseDetailDTO>> purchaseDetail, Map<String, ? extends List<PaymentHistoryDTO>> paymentHistory, String str2, String str3, String str4, String str5, String str6, Double d, String str7, boolean z, TypeMethodPayment typeMethodPayment, boolean z2) {
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(purchaseHistorial, "purchaseHistorial");
        Intrinsics.checkNotNullParameter(purchaseDetail, "purchaseDetail");
        Intrinsics.checkNotNullParameter(paymentHistory, "paymentHistory");
        this.paymentMethod = paymentMethod;
        this.bagProducts = list;
        this.productGeneral = productDTO;
        this.succesBagAdd = bagDTO;
        this.succesBagAddStore = bagDTO2;
        this.successConfirmOrder = str;
        this.purchaseHistorial = purchaseHistorial;
        this.purchaseDetail = purchaseDetail;
        this.paymentHistory = paymentHistory;
        this.linkMercadoPago = str2;
        this.linkPayPal = str3;
        this.linkAplazo = str4;
        this.linkKueski = str5;
        this.linkSantander = str6;
        this.totalBag = d;
        this.validateStatusOrder = str7;
        this.progressBar = z;
        this.selectMPayInvoicing = typeMethodPayment;
        this.isNewLink = z2;
    }

    public /* synthetic */ BagState(List list, List list2, ProductDTO productDTO, BagDTO bagDTO, BagDTO bagDTO2, String str, List list3, Map map, Map map2, String str2, String str3, String str4, String str5, String str6, Double d, String str7, boolean z, TypeMethodPayment typeMethodPayment, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : list2, (i & 4) != 0 ? null : productDTO, (i & 8) != 0 ? null : bagDTO, (i & 16) != 0 ? null : bagDTO2, (i & 32) != 0 ? null : str, (i & 64) != 0 ? CollectionsKt.emptyList() : list3, (i & 128) != 0 ? MapsKt.emptyMap() : map, (i & 256) != 0 ? MapsKt.emptyMap() : map2, (i & 512) != 0 ? null : str2, (i & 1024) != 0 ? null : str3, (i & 2048) != 0 ? null : str4, (i & 4096) != 0 ? null : str5, (i & 8192) != 0 ? null : str6, (i & 16384) != 0 ? null : d, (i & 32768) != 0 ? null : str7, (i & 65536) != 0 ? false : z, (i & 131072) != 0 ? null : typeMethodPayment, (i & 262144) == 0 ? z2 : false);
    }

    public final List<PaymentMethodDTO> getPaymentMethod() {
        return this.paymentMethod;
    }

    public final List<BagDTO> getBagProducts() {
        return this.bagProducts;
    }

    public final ProductDTO getProductGeneral() {
        return this.productGeneral;
    }

    public final BagDTO getSuccesBagAdd() {
        return this.succesBagAdd;
    }

    public final BagDTO getSuccesBagAddStore() {
        return this.succesBagAddStore;
    }

    public final String getSuccessConfirmOrder() {
        return this.successConfirmOrder;
    }

    public final List<PurchaseDTO> getPurchaseHistorial() {
        return this.purchaseHistorial;
    }

    public final Map<String, List<PurchaseDetailDTO>> getPurchaseDetail() {
        return this.purchaseDetail;
    }

    public final Map<String, List<PaymentHistoryDTO>> getPaymentHistory() {
        return this.paymentHistory;
    }

    public final String getLinkMercadoPago() {
        return this.linkMercadoPago;
    }

    public final String getLinkPayPal() {
        return this.linkPayPal;
    }

    public final String getLinkAplazo() {
        return this.linkAplazo;
    }

    public final String getLinkKueski() {
        return this.linkKueski;
    }

    public final String getLinkSantander() {
        return this.linkSantander;
    }

    public final Double getTotalBag() {
        return this.totalBag;
    }

    public final String getValidateStatusOrder() {
        return this.validateStatusOrder;
    }

    public final boolean getProgressBar() {
        return this.progressBar;
    }

    public final TypeMethodPayment getSelectMPayInvoicing() {
        return this.selectMPayInvoicing;
    }

    public final boolean isNewLink() {
        return this.isNewLink;
    }
}
