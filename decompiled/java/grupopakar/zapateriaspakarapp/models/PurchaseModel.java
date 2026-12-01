package com.grupopakar.zapateriaspakarapp.models;

import androidx.camera.video.AudioStats;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PurchaseModel.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0088\u0001\u0010%\u001a\u00020&2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\u000f2\b\b\u0002\u0010\u0019\u001a\u00020\u000f2\b\b\u0002\u0010\u001b\u001a\u00020\u000f2\b\b\u0002\u0010\u001d\u001a\u00020\u000f2\b\b\u0002\u0010\u001f\u001a\u00020\u000f2\b\b\u0002\u0010!\u001a\u00020\u000f2\b\b\u0002\u0010#\u001a\u00020\u000fR\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u001e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u001e\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u001e\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u001e\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u001e\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012R\u001e\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0012R\u001e\u0010!\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0012R\u001e\u0010#\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0012¨\u0006'"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/models/PurchaseModel;", "", "<init>", "()V", "value", "", "qtyBag", "getQtyBag", "()I", "", "totalBag", "getTotalBag", "()D", "totalBagPurchase", "getTotalBagPurchase", "", "idOrderPurchase", "getIdOrderPurchase", "()Ljava/lang/String;", "idOrderPurchaseNow", "getIdOrderPurchaseNow", "linkMercadoPago", "getLinkMercadoPago", "linkPayPal", "getLinkPayPal", "linkAplazo", "getLinkAplazo", "linkKueski", "getLinkKueski", "typeSend", "getTypeSend", "typeSendNow", "getTypeSendNow", "idStore", "getIdStore", "addressStore", "getAddressStore", "setPurchase", "", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PurchaseModel {
    private static int qtyBag;
    private static double totalBag;
    private static double totalBagPurchase;
    public static final PurchaseModel INSTANCE = new PurchaseModel();
    private static String idOrderPurchase = "";
    private static String idOrderPurchaseNow = "";
    private static String linkMercadoPago = "";
    private static String linkPayPal = "";
    private static String linkAplazo = "";
    private static String linkKueski = "";
    private static String typeSend = "";
    private static String typeSendNow = "";
    private static String idStore = "";
    private static String addressStore = "";
    public static final int $stable = 8;

    private PurchaseModel() {
    }

    public final int getQtyBag() {
        return qtyBag;
    }

    public final double getTotalBag() {
        return totalBag;
    }

    public final double getTotalBagPurchase() {
        return totalBagPurchase;
    }

    public final String getIdOrderPurchase() {
        return idOrderPurchase;
    }

    public final String getIdOrderPurchaseNow() {
        return idOrderPurchaseNow;
    }

    public final String getLinkMercadoPago() {
        return linkMercadoPago;
    }

    public final String getLinkPayPal() {
        return linkPayPal;
    }

    public final String getLinkAplazo() {
        return linkAplazo;
    }

    public final String getLinkKueski() {
        return linkKueski;
    }

    public final String getTypeSend() {
        return typeSend;
    }

    public final String getTypeSendNow() {
        return typeSendNow;
    }

    public final String getIdStore() {
        return idStore;
    }

    public final String getAddressStore() {
        return addressStore;
    }

    public static /* synthetic */ void setPurchase$default(PurchaseModel purchaseModel, int i, double d, double d2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i2, Object obj) {
        int i3 = (i2 & 1) != 0 ? 0 : i;
        int i4 = i2 & 2;
        double d3 = AudioStats.AUDIO_AMPLITUDE_NONE;
        double d4 = i4 != 0 ? 0.0d : d;
        if ((i2 & 4) == 0) {
            d3 = d2;
        }
        purchaseModel.setPurchase(i3, d4, d3, (i2 & 8) != 0 ? "" : str, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? "" : str4, (i2 & 128) != 0 ? "" : str5, (i2 & 256) != 0 ? "" : str6, (i2 & 512) != 0 ? "" : str7, (i2 & 1024) != 0 ? "" : str8, (i2 & 2048) != 0 ? "" : str9, (i2 & 4096) == 0 ? str10 : "");
    }

    public final void setPurchase(int qtyBag2, double totalBag2, double totalBagPurchase2, String idOrderPurchase2, String idOrderPurchaseNow2, String linkMercadoPago2, String linkPayPal2, String linkAplazo2, String linkKueski2, String typeSend2, String typeSendNow2, String idStore2, String addressStore2) {
        Intrinsics.checkNotNullParameter(idOrderPurchase2, "idOrderPurchase");
        Intrinsics.checkNotNullParameter(idOrderPurchaseNow2, "idOrderPurchaseNow");
        Intrinsics.checkNotNullParameter(linkMercadoPago2, "linkMercadoPago");
        Intrinsics.checkNotNullParameter(linkPayPal2, "linkPayPal");
        Intrinsics.checkNotNullParameter(linkAplazo2, "linkAplazo");
        Intrinsics.checkNotNullParameter(linkKueski2, "linkKueski");
        Intrinsics.checkNotNullParameter(typeSend2, "typeSend");
        Intrinsics.checkNotNullParameter(typeSendNow2, "typeSendNow");
        Intrinsics.checkNotNullParameter(idStore2, "idStore");
        Intrinsics.checkNotNullParameter(addressStore2, "addressStore");
        qtyBag = qtyBag2;
        totalBag = totalBag2;
        totalBagPurchase = totalBagPurchase2;
        idOrderPurchase = idOrderPurchase2;
        idOrderPurchaseNow = idOrderPurchaseNow2;
        linkMercadoPago = linkMercadoPago2;
        linkPayPal = linkPayPal2;
        linkAplazo = linkAplazo2;
        linkKueski = linkKueski2;
        typeSend = typeSend2;
        typeSendNow = typeSendNow2;
        idStore = idStore2;
        addressStore = addressStore2;
    }
}
