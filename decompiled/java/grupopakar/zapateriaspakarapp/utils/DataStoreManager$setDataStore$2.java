package com.grupopakar.zapateriaspakarapp.utils;

import androidx.datastore.preferences.core.MutablePreferences;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: DataStoreManager.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "preferences", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.utils.DataStoreManager$setDataStore$2", f = "DataStoreManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class DataStoreManager$setDataStore$2 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $addressStore;
    final /* synthetic */ Boolean $checketSesion;
    final /* synthetic */ String $colorFav;
    final /* synthetic */ String $correo;
    final /* synthetic */ String $cp;
    final /* synthetic */ String $generalTopic;
    final /* synthetic */ Integer $idAddress;
    final /* synthetic */ String $idCF;
    final /* synthetic */ String $idOrderPurchase;
    final /* synthetic */ String $idOrderPurchaseNow;
    final /* synthetic */ Integer $idOrigin;
    final /* synthetic */ String $idStore;
    final /* synthetic */ String $idUsuario;
    final /* synthetic */ String $inicial;
    final /* synthetic */ String $linkAplazo;
    final /* synthetic */ String $linkKueski;
    final /* synthetic */ String $linkMercadoPago;
    final /* synthetic */ String $linkPayPal;
    final /* synthetic */ String $nombreUsuario;
    final /* synthetic */ String $token;
    final /* synthetic */ String $tokenFirebase;
    final /* synthetic */ Double $totalBagPurchase;
    final /* synthetic */ String $typeSend;
    final /* synthetic */ String $typeSendNow;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DataStoreManager$setDataStore$2(String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, Boolean bool, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Double d, String str15, String str16, String str17, String str18, String str19, Integer num2, String str20, Continuation<? super DataStoreManager$setDataStore$2> continuation) {
        super(2, continuation);
        this.$token = str;
        this.$idUsuario = str2;
        this.$nombreUsuario = str3;
        this.$correo = str4;
        this.$inicial = str5;
        this.$colorFav = str6;
        this.$idCF = str7;
        this.$idAddress = num;
        this.$checketSesion = bool;
        this.$cp = str8;
        this.$idOrderPurchase = str9;
        this.$idOrderPurchaseNow = str10;
        this.$linkMercadoPago = str11;
        this.$linkPayPal = str12;
        this.$linkAplazo = str13;
        this.$linkKueski = str14;
        this.$totalBagPurchase = d;
        this.$typeSend = str15;
        this.$idStore = str16;
        this.$addressStore = str17;
        this.$tokenFirebase = str18;
        this.$generalTopic = str19;
        this.$idOrigin = num2;
        this.$typeSendNow = str20;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DataStoreManager$setDataStore$2 dataStoreManager$setDataStore$2 = new DataStoreManager$setDataStore$2(this.$token, this.$idUsuario, this.$nombreUsuario, this.$correo, this.$inicial, this.$colorFav, this.$idCF, this.$idAddress, this.$checketSesion, this.$cp, this.$idOrderPurchase, this.$idOrderPurchaseNow, this.$linkMercadoPago, this.$linkPayPal, this.$linkAplazo, this.$linkKueski, this.$totalBagPurchase, this.$typeSend, this.$idStore, this.$addressStore, this.$tokenFirebase, this.$generalTopic, this.$idOrigin, this.$typeSendNow, continuation);
        dataStoreManager$setDataStore$2.L$0 = obj;
        return dataStoreManager$setDataStore$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
        return ((DataStoreManager$setDataStore$2) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String str = this.$token;
        if (str != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getTOKEN(), str);
        }
        String str2 = this.$idUsuario;
        if (str2 != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getID_USUARIO(), str2);
        }
        String str3 = this.$nombreUsuario;
        if (str3 != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getNOMBRE_USUARIO(), str3);
        }
        String str4 = this.$correo;
        if (str4 != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getCORREO_USUARIO(), str4);
        }
        String str5 = this.$inicial;
        if (str5 != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getINICIAL(), str5);
        }
        String str6 = this.$colorFav;
        if (str6 != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getCOLOR_FAV(), str6);
        }
        String str7 = this.$idCF;
        if (str7 != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getID_CF(), str7);
        }
        Integer num = this.$idAddress;
        if (num != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getDIRECCION(), Boxing.boxInt(num.intValue()));
        }
        Boolean bool = this.$checketSesion;
        if (bool != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getCHECKED_SESION(), Boxing.boxBoolean(bool.booleanValue()));
        }
        String str8 = this.$cp;
        if (str8 != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getCP(), str8);
        }
        String str9 = this.$idOrderPurchase;
        if (str9 != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getID_ORDER_PURCHASE(), str9);
        }
        String str10 = this.$idOrderPurchaseNow;
        if (str10 != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getID_ORDER_PURCHASE_NOW(), str10);
        }
        String str11 = this.$linkMercadoPago;
        if (str11 != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getLINK_MERCADO_PAGO(), str11);
        }
        String str12 = this.$linkPayPal;
        if (str12 != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getLINK_PAYPAL(), str12);
        }
        String str13 = this.$linkAplazo;
        if (str13 != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getLINK_APLAZO(), str13);
        }
        String str14 = this.$linkKueski;
        if (str14 != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getLINK_KUESKI(), str14);
        }
        Double d = this.$totalBagPurchase;
        if (d != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getTOTAL_BAG_PURCHASE(), Boxing.boxDouble(d.doubleValue()));
        }
        String str15 = this.$typeSend;
        if (str15 != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getTYPE_SEND(), str15);
        }
        String str16 = this.$idStore;
        if (str16 != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getID_STORE(), str16);
        }
        String str17 = this.$addressStore;
        if (str17 != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getADDRESS_STORE(), str17);
        }
        String str18 = this.$tokenFirebase;
        if (str18 != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getTOKEN_FIREBASE(), str18);
        }
        String str19 = this.$generalTopic;
        if (str19 != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getGENERAL_TOPIC(), str19);
        }
        Integer num2 = this.$idOrigin;
        if (num2 != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getID_ORIGEN(), Boxing.boxInt(num2.intValue()));
        }
        String str20 = this.$typeSendNow;
        if (str20 != null) {
            mutablePreferences.set(DataStoreManager.INSTANCE.getTYPE_SEND_NOW(), str20);
        }
        return Unit.INSTANCE;
    }
}
