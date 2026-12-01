package com.grupopakar.zapateriaspakarapp.utils;

import androidx.autofill.HintConstants;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.datastore.preferences.core.PreferencesKt;
import androidx.exifinterface.media.ExifInterface;
import com.grupopakar.zapateriaspakarapp.enums.DataStoreKeys;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import okhttp3.HttpUrl;

/* compiled from: DataStoreManager.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0011\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001FB\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J®\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0002\u0010$J2\u0010%\u001a\u00020\u00042\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010)J-\u0010*\u001a\b\u0012\u0004\u0012\u0002H,0+\"\u0004\b\u0000\u0010,2\f\u0010-\u001a\b\u0012\u0004\u0012\u0002H,0.2\u0006\u0010/\u001a\u0002H,¢\u0006\u0002\u00100J\u0016\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\tH\u0086@¢\u0006\u0002\u00104J\u0014\u00105\u001a\b\u0012\u0004\u0012\u00020\t06H\u0086@¢\u0006\u0002\u00107J\u0016\u00108\u001a\u0002022\u0006\u00103\u001a\u00020\tH\u0086@¢\u0006\u0002\u00104J\u000e\u00109\u001a\u000202H\u0086@¢\u0006\u0002\u00107J\u000e\u0010:\u001a\u000202H\u0086@¢\u0006\u0002\u00107J\u000e\u0010;\u001a\u000202H\u0086@¢\u0006\u0002\u00107J\u000e\u0010<\u001a\u000202H\u0086@¢\u0006\u0002\u00107J\u000e\u0010=\u001a\u000202H\u0086@¢\u0006\u0002\u00107J\u000e\u0010>\u001a\u000202H\u0086@¢\u0006\u0002\u00107J\u0016\u0010?\u001a\u0002022\u0006\u0010@\u001a\u00020\tH\u0086@¢\u0006\u0002\u00104J\u000e\u0010A\u001a\u000202H\u0086@¢\u0006\u0002\u00107R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0+¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0017\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00130+¢\u0006\b\n\u0000\u001a\u0004\bE\u0010D¨\u0006G"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "", "dataStore", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "<init>", "(Landroidx/datastore/core/DataStore;)V", "setDataStore", "token", "", "idUsuario", "nombreUsuario", "correo", "inicial", "colorFav", "idCF", "idAddress", "", "checketSesion", "", "cp", "idOrderPurchase", "idOrderPurchaseNow", "linkMercadoPago", "linkPayPal", "linkAplazo", "linkKueski", "totalBagPurchase", "", "typeSend", "typeSendNow", "idStore", "addressStore", "tokenFirebase", "generalTopic", "idOrigin", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setDataBag", "qtyBag", "totalBag", "operador", "(Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataUser", "Lkotlinx/coroutines/flow/Flow;", ExifInterface.GPS_DIRECTION_TRUE, "key", "Landroidx/datastore/preferences/core/Preferences$Key;", "defaultValue", "(Landroidx/datastore/preferences/core/Preferences$Key;Ljava/lang/Object;)Lkotlinx/coroutines/flow/Flow;", "saveSearchHistory", "", "word", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSearchHistory", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteSearchHistory", "resetDataPurchase", "resetDataSendStore", "resetDataSendStoreNow", "cleanSendStore", "setDataSesion", "getToken", "savePhone", HintConstants.AUTOFILL_HINT_PHONE, "clearPhone", "phoneFlow", "getPhoneFlow", "()Lkotlinx/coroutines/flow/Flow;", "isMemberFlow", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DataStoreManager {
    private final DataStore<Preferences> dataStore;
    private final Flow<Boolean> isMemberFlow;
    private final Flow<String> phoneFlow;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Preferences.Key<String> ID_USUARIO = PreferencesKeys.stringKey(DataStoreKeys.KEY_USUARIO.getKey());
    private static final Preferences.Key<String> TOKEN = PreferencesKeys.stringKey(DataStoreKeys.KEY_TOKEN.getKey());
    private static final Preferences.Key<String> CORREO_USUARIO = PreferencesKeys.stringKey(DataStoreKeys.KEY_CORREO.getKey());
    private static final Preferences.Key<Boolean> CHECKED_SESION = PreferencesKeys.booleanKey(DataStoreKeys.KEY_CHECKED.getKey());
    private static final Preferences.Key<Integer> DIRECCION = PreferencesKeys.intKey(DataStoreKeys.KEY_DIRECCION.getKey());
    private static final Preferences.Key<String> NOMBRE_USUARIO = PreferencesKeys.stringKey(DataStoreKeys.KEY_NOMBRE_USUARIO.getKey());
    private static final Preferences.Key<String> COLOR_FAV = PreferencesKeys.stringKey(DataStoreKeys.KEY_COLOR_FAV.getKey());
    private static final Preferences.Key<String> INICIAL = PreferencesKeys.stringKey(DataStoreKeys.KEY_INICIAL.getKey());
    private static final Preferences.Key<String> ID_CF = PreferencesKeys.stringKey(DataStoreKeys.KEY_ID_CF.getKey());
    private static final Preferences.Key<String> CP = PreferencesKeys.stringKey(DataStoreKeys.KEY_CP.getKey());
    private static final Preferences.Key<Integer> QTY_BAG = PreferencesKeys.intKey(DataStoreKeys.KEY_QTY_BAG.getKey());
    private static final Preferences.Key<Double> TOTAL_BAG = PreferencesKeys.doubleKey(DataStoreKeys.KEY_TOTAL_BAG.getKey());
    private static final Preferences.Key<Double> TOTAL_BAG_PURCHASE = PreferencesKeys.doubleKey(DataStoreKeys.KEY_TOTAL_BAG_PURCHASE.getKey());
    private static final Preferences.Key<String> ID_ORDER_PURCHASE = PreferencesKeys.stringKey(DataStoreKeys.KEY_ID_ORDER_PURCHASE.getKey());
    private static final Preferences.Key<String> ID_ORDER_PURCHASE_NOW = PreferencesKeys.stringKey(DataStoreKeys.KEY_ID_ORDER_PURCHASE_NOW.getKey());
    private static final Preferences.Key<String> LINK_MERCADO_PAGO = PreferencesKeys.stringKey(DataStoreKeys.KEY_LINK_MERCADO_PAGO.getKey());
    private static final Preferences.Key<String> LINK_PAYPAL = PreferencesKeys.stringKey(DataStoreKeys.KEY_LINK_PAYPAL.getKey());
    private static final Preferences.Key<String> LINK_APLAZO = PreferencesKeys.stringKey(DataStoreKeys.KEY_LINK_APLAZO.getKey());
    private static final Preferences.Key<String> LINK_KUESKI = PreferencesKeys.stringKey(DataStoreKeys.KEY_LINK_KUESKI.getKey());
    private static final Preferences.Key<String> SEARCH_HISTORY = PreferencesKeys.stringKey(DataStoreKeys.KEY_SEARCH_HISTORY.getKey());
    private static final Preferences.Key<String> TYPE_SEND = PreferencesKeys.stringKey(DataStoreKeys.KEY_TYPE_SEND.getKey());
    private static final Preferences.Key<String> TYPE_SEND_NOW = PreferencesKeys.stringKey(DataStoreKeys.KEY_TYPE_SEND_NOW.getKey());
    private static final Preferences.Key<String> ID_STORE = PreferencesKeys.stringKey(DataStoreKeys.KEY_ID_STORE.getKey());
    private static final Preferences.Key<String> ADDRESS_STORE = PreferencesKeys.stringKey(DataStoreKeys.KEY_ADDRESS_STORE.getKey());
    private static final Preferences.Key<String> TOKEN_FIREBASE = PreferencesKeys.stringKey(DataStoreKeys.KEY_TOKEN_FIREBASE.getKey());
    private static final Preferences.Key<String> GENERAL_TOPIC = PreferencesKeys.stringKey(DataStoreKeys.KEY_GENERAL_TOPIC.getKey());
    private static final Preferences.Key<Integer> ID_ORIGEN = PreferencesKeys.intKey(DataStoreKeys.KEY_ID_ORIGEN.getKey());
    private static final Preferences.Key<String> PHONE_KEY = PreferencesKeys.stringKey(DataStoreKeys.KEY_PHONE_KEY.getKey());
    private static final Preferences.Key<Boolean> MEMBER_KEY = PreferencesKeys.booleanKey(DataStoreKeys.KEY_MEMBER_KEY.getKey());

    /* compiled from: DataStoreManager.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0006\n\u0002\b$\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\bR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\bR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\bR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\bR\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\bR\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\bR\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\bR\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\bR\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\bR\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\bR\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\bR\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\bR\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\bR\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\bR\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\bR\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\bR\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\bR\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\bR\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\bR\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\b¨\u0006D"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager$Companion;", "", "<init>", "()V", "ID_USUARIO", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "getID_USUARIO", "()Landroidx/datastore/preferences/core/Preferences$Key;", "TOKEN", "getTOKEN", "CORREO_USUARIO", "getCORREO_USUARIO", "CHECKED_SESION", "", "getCHECKED_SESION", "DIRECCION", "", "getDIRECCION", "NOMBRE_USUARIO", "getNOMBRE_USUARIO", "COLOR_FAV", "getCOLOR_FAV", "INICIAL", "getINICIAL", "ID_CF", "getID_CF", "CP", "getCP", "QTY_BAG", "getQTY_BAG", "TOTAL_BAG", "", "getTOTAL_BAG", "TOTAL_BAG_PURCHASE", "getTOTAL_BAG_PURCHASE", "ID_ORDER_PURCHASE", "getID_ORDER_PURCHASE", "ID_ORDER_PURCHASE_NOW", "getID_ORDER_PURCHASE_NOW", "LINK_MERCADO_PAGO", "getLINK_MERCADO_PAGO", "LINK_PAYPAL", "getLINK_PAYPAL", "LINK_APLAZO", "getLINK_APLAZO", "LINK_KUESKI", "getLINK_KUESKI", "SEARCH_HISTORY", "getSEARCH_HISTORY", "TYPE_SEND", "getTYPE_SEND", "TYPE_SEND_NOW", "getTYPE_SEND_NOW", "ID_STORE", "getID_STORE", "ADDRESS_STORE", "getADDRESS_STORE", "TOKEN_FIREBASE", "getTOKEN_FIREBASE", "GENERAL_TOPIC", "getGENERAL_TOPIC", "ID_ORIGEN", "getID_ORIGEN", "PHONE_KEY", "getPHONE_KEY", "MEMBER_KEY", "getMEMBER_KEY", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Preferences.Key<String> getID_USUARIO() {
            return DataStoreManager.ID_USUARIO;
        }

        public final Preferences.Key<String> getTOKEN() {
            return DataStoreManager.TOKEN;
        }

        public final Preferences.Key<String> getCORREO_USUARIO() {
            return DataStoreManager.CORREO_USUARIO;
        }

        public final Preferences.Key<Boolean> getCHECKED_SESION() {
            return DataStoreManager.CHECKED_SESION;
        }

        public final Preferences.Key<Integer> getDIRECCION() {
            return DataStoreManager.DIRECCION;
        }

        public final Preferences.Key<String> getNOMBRE_USUARIO() {
            return DataStoreManager.NOMBRE_USUARIO;
        }

        public final Preferences.Key<String> getCOLOR_FAV() {
            return DataStoreManager.COLOR_FAV;
        }

        public final Preferences.Key<String> getINICIAL() {
            return DataStoreManager.INICIAL;
        }

        public final Preferences.Key<String> getID_CF() {
            return DataStoreManager.ID_CF;
        }

        public final Preferences.Key<String> getCP() {
            return DataStoreManager.CP;
        }

        public final Preferences.Key<Integer> getQTY_BAG() {
            return DataStoreManager.QTY_BAG;
        }

        public final Preferences.Key<Double> getTOTAL_BAG() {
            return DataStoreManager.TOTAL_BAG;
        }

        public final Preferences.Key<Double> getTOTAL_BAG_PURCHASE() {
            return DataStoreManager.TOTAL_BAG_PURCHASE;
        }

        public final Preferences.Key<String> getID_ORDER_PURCHASE() {
            return DataStoreManager.ID_ORDER_PURCHASE;
        }

        public final Preferences.Key<String> getID_ORDER_PURCHASE_NOW() {
            return DataStoreManager.ID_ORDER_PURCHASE_NOW;
        }

        public final Preferences.Key<String> getLINK_MERCADO_PAGO() {
            return DataStoreManager.LINK_MERCADO_PAGO;
        }

        public final Preferences.Key<String> getLINK_PAYPAL() {
            return DataStoreManager.LINK_PAYPAL;
        }

        public final Preferences.Key<String> getLINK_APLAZO() {
            return DataStoreManager.LINK_APLAZO;
        }

        public final Preferences.Key<String> getLINK_KUESKI() {
            return DataStoreManager.LINK_KUESKI;
        }

        public final Preferences.Key<String> getSEARCH_HISTORY() {
            return DataStoreManager.SEARCH_HISTORY;
        }

        public final Preferences.Key<String> getTYPE_SEND() {
            return DataStoreManager.TYPE_SEND;
        }

        public final Preferences.Key<String> getTYPE_SEND_NOW() {
            return DataStoreManager.TYPE_SEND_NOW;
        }

        public final Preferences.Key<String> getID_STORE() {
            return DataStoreManager.ID_STORE;
        }

        public final Preferences.Key<String> getADDRESS_STORE() {
            return DataStoreManager.ADDRESS_STORE;
        }

        public final Preferences.Key<String> getTOKEN_FIREBASE() {
            return DataStoreManager.TOKEN_FIREBASE;
        }

        public final Preferences.Key<String> getGENERAL_TOPIC() {
            return DataStoreManager.GENERAL_TOPIC;
        }

        public final Preferences.Key<Integer> getID_ORIGEN() {
            return DataStoreManager.ID_ORIGEN;
        }

        public final Preferences.Key<String> getPHONE_KEY() {
            return DataStoreManager.PHONE_KEY;
        }

        public final Preferences.Key<Boolean> getMEMBER_KEY() {
            return DataStoreManager.MEMBER_KEY;
        }
    }

    public DataStoreManager(DataStore<Preferences> dataStore) {
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.dataStore = dataStore;
        final Flow<Preferences> data = dataStore.getData();
        this.phoneFlow = new Flow<String>() { // from class: com.grupopakar.zapateriaspakarapp.utils.DataStoreManager$special$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super String> flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }

            /* compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.grupopakar.zapateriaspakarapp.utils.DataStoreManager$special$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.utils.DataStoreManager$special$$inlined$map$1$2", f = "DataStoreManager.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.grupopakar.zapateriaspakarapp.utils.DataStoreManager$special$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    int i;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            i = anonymousClass1.label;
                            if (i != 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                Object obj3 = ((Preferences) obj).get(DataStoreManager.PHONE_KEY);
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(obj3, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                int i2 = anonymousClass1.I$0;
                                Object obj4 = anonymousClass1.L$2;
                                Object obj5 = anonymousClass1.L$0;
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    anonymousClass1 = new AnonymousClass1(continuation);
                    Object obj22 = anonymousClass1.result;
                    Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = anonymousClass1.label;
                    if (i != 0) {
                    }
                    return Unit.INSTANCE;
                }
            }
        };
        final Flow<Preferences> data2 = dataStore.getData();
        this.isMemberFlow = new Flow<Boolean>() { // from class: com.grupopakar.zapateriaspakarapp.utils.DataStoreManager$special$$inlined$map$2
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }

            /* compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.grupopakar.zapateriaspakarapp.utils.DataStoreManager$special$$inlined$map$2$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.utils.DataStoreManager$special$$inlined$map$2$2", f = "DataStoreManager.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.grupopakar.zapateriaspakarapp.utils.DataStoreManager$special$$inlined$map$2$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    int i;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            i = anonymousClass1.label;
                            if (i != 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                Boolean bool = (Boolean) ((Preferences) obj).get(DataStoreManager.MEMBER_KEY);
                                Boolean boxBoolean = Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(boxBoolean, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                int i2 = anonymousClass1.I$0;
                                Object obj3 = anonymousClass1.L$2;
                                Object obj4 = anonymousClass1.L$0;
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    anonymousClass1 = new AnonymousClass1(continuation);
                    Object obj22 = anonymousClass1.result;
                    Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = anonymousClass1.label;
                    if (i != 0) {
                    }
                    return Unit.INSTANCE;
                }
            }
        };
    }

    public static /* synthetic */ Object setDataStore$default(DataStoreManager dataStoreManager, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, Boolean bool, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Double d, String str15, String str16, String str17, String str18, String str19, String str20, Integer num2, Continuation continuation, int i, Object obj) {
        return dataStoreManager.setDataStore((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : num, (i & 256) != 0 ? null : bool, (i & 512) != 0 ? null : str8, (i & 1024) != 0 ? null : str9, (i & 2048) != 0 ? null : str10, (i & 4096) != 0 ? null : str11, (i & 8192) != 0 ? null : str12, (i & 16384) != 0 ? null : str13, (32768 & i) != 0 ? null : str14, (65536 & i) != 0 ? null : d, (131072 & i) != 0 ? null : str15, (262144 & i) != 0 ? null : str16, (524288 & i) != 0 ? null : str17, (1048576 & i) != 0 ? null : str18, (2097152 & i) != 0 ? null : str19, (4194304 & i) != 0 ? null : str20, (i & 8388608) != 0 ? null : num2, continuation);
    }

    public final Object setDataStore(String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, Boolean bool, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Double d, String str15, String str16, String str17, String str18, String str19, String str20, Integer num2, Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(this.dataStore, new DataStoreManager$setDataStore$2(str, str2, str3, str4, str5, str6, str7, num, bool, str8, str9, str10, str11, str12, str13, str14, d, str15, str17, str18, str19, str20, num2, str16, null), continuation);
    }

    public static /* synthetic */ Object setDataBag$default(DataStoreManager dataStoreManager, Integer num, Double d, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            d = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        return dataStoreManager.setDataBag(num, d, str, continuation);
    }

    public final Object setDataBag(Integer num, Double d, String str, Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(this.dataStore, new DataStoreManager$setDataBag$2(str, num, d, null), continuation);
    }

    public final <T> Flow<T> getDataUser(final Preferences.Key<T> key, final T defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        final Flow<Preferences> data = this.dataStore.getData();
        return new Flow<T>() { // from class: com.grupopakar.zapateriaspakarapp.utils.DataStoreManager$getDataUser$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, key, defaultValue), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }

            /* compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            /* renamed from: com.grupopakar.zapateriaspakarapp.utils.DataStoreManager$getDataUser$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ Object $defaultValue$inlined;
                final /* synthetic */ Preferences.Key $key$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.utils.DataStoreManager$getDataUser$$inlined$map$1$2", f = "DataStoreManager.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.grupopakar.zapateriaspakarapp.utils.DataStoreManager$getDataUser$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, Preferences.Key key, Object obj) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$key$inlined = key;
                    this.$defaultValue$inlined = obj;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    int i;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            i = anonymousClass1.label;
                            if (i != 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                Object obj3 = ((Preferences) obj).get(this.$key$inlined);
                                if (obj3 == null) {
                                    obj3 = this.$defaultValue$inlined;
                                }
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(obj3, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                int i2 = anonymousClass1.I$0;
                                Object obj4 = anonymousClass1.L$2;
                                Object obj5 = anonymousClass1.L$0;
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    anonymousClass1 = new AnonymousClass1(continuation);
                    Object obj22 = anonymousClass1.result;
                    Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = anonymousClass1.label;
                    if (i != 0) {
                    }
                    return Unit.INSTANCE;
                }
            }
        };
    }

    public final Object saveSearchHistory(String str, Continuation<? super Unit> continuation) {
        Object edit = PreferencesKt.edit(this.dataStore, new DataStoreManager$saveSearchHistory$2(str, null), continuation);
        return edit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? edit : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getSearchHistory(Continuation<? super List<String>> continuation) {
        DataStoreManager$getSearchHistory$1 dataStoreManager$getSearchHistory$1;
        int i;
        String str;
        if (continuation instanceof DataStoreManager$getSearchHistory$1) {
            dataStoreManager$getSearchHistory$1 = (DataStoreManager$getSearchHistory$1) continuation;
            if ((dataStoreManager$getSearchHistory$1.label & Integer.MIN_VALUE) != 0) {
                dataStoreManager$getSearchHistory$1.label -= Integer.MIN_VALUE;
                Object obj = dataStoreManager$getSearchHistory$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = dataStoreManager$getSearchHistory$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    final Flow<Preferences> data = this.dataStore.getData();
                    Flow<String> flow = new Flow<String>() { // from class: com.grupopakar.zapateriaspakarapp.utils.DataStoreManager$getSearchHistory$$inlined$map$1
                        @Override // kotlinx.coroutines.flow.Flow
                        public Object collect(FlowCollector<? super String> flowCollector, Continuation continuation2) {
                            Object collect = Flow.this.collect(new AnonymousClass2(flowCollector), continuation2);
                            return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
                        }

                        /* compiled from: Emitters.kt */
                        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                        /* renamed from: com.grupopakar.zapateriaspakarapp.utils.DataStoreManager$getSearchHistory$$inlined$map$1$2, reason: invalid class name */
                        public static final class AnonymousClass2<T> implements FlowCollector {
                            final /* synthetic */ FlowCollector $this_unsafeFlow;

                            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                            @DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.utils.DataStoreManager$getSearchHistory$$inlined$map$1$2", f = "DataStoreManager.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                            /* renamed from: com.grupopakar.zapateriaspakarapp.utils.DataStoreManager$getSearchHistory$$inlined$map$1$2$1, reason: invalid class name */
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                int I$0;
                                Object L$0;
                                Object L$1;
                                Object L$2;
                                Object L$3;
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector) {
                                this.$this_unsafeFlow = flowCollector;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
                            /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object emit(Object obj, Continuation continuation) {
                                AnonymousClass1 anonymousClass1;
                                int i;
                                if (continuation instanceof AnonymousClass1) {
                                    anonymousClass1 = (AnonymousClass1) continuation;
                                    if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                        anonymousClass1.label -= Integer.MIN_VALUE;
                                        Object obj2 = anonymousClass1.result;
                                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        i = anonymousClass1.label;
                                        if (i != 0) {
                                            ResultKt.throwOnFailure(obj2);
                                            FlowCollector flowCollector = this.$this_unsafeFlow;
                                            Object obj3 = ((Preferences) obj).get(DataStoreManager.SEARCH_HISTORY);
                                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                            anonymousClass1.I$0 = 0;
                                            anonymousClass1.label = 1;
                                            if (flowCollector.emit(obj3, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        } else {
                                            if (i != 1) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            int i2 = anonymousClass1.I$0;
                                            Object obj4 = anonymousClass1.L$2;
                                            Object obj5 = anonymousClass1.L$0;
                                            ResultKt.throwOnFailure(obj2);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                                anonymousClass1 = new AnonymousClass1(continuation);
                                Object obj22 = anonymousClass1.result;
                                Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                i = anonymousClass1.label;
                                if (i != 0) {
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    };
                    dataStoreManager$getSearchHistory$1.L$0 = SpillingKt.nullOutSpilledVariable(flow);
                    dataStoreManager$getSearchHistory$1.label = 1;
                    obj = FlowKt.first(flow, dataStoreManager$getSearchHistory$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                str = (String) obj;
                if (str == null) {
                    str = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
                }
                Json.Companion companion = Json.INSTANCE;
                companion.getSerializersModule();
                return companion.decodeFromString(new ArrayListSerializer(StringSerializer.INSTANCE), str);
            }
        }
        dataStoreManager$getSearchHistory$1 = new DataStoreManager$getSearchHistory$1(this, continuation);
        Object obj2 = dataStoreManager$getSearchHistory$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = dataStoreManager$getSearchHistory$1.label;
        if (i != 0) {
        }
        str = (String) obj2;
        if (str == null) {
        }
        Json.Companion companion2 = Json.INSTANCE;
        companion2.getSerializersModule();
        return companion2.decodeFromString(new ArrayListSerializer(StringSerializer.INSTANCE), str);
    }

    public final Object deleteSearchHistory(String str, Continuation<? super Unit> continuation) {
        Object edit = PreferencesKt.edit(this.dataStore, new DataStoreManager$deleteSearchHistory$2(StringsKt.trim((CharSequence) str).toString(), null), continuation);
        return edit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? edit : Unit.INSTANCE;
    }

    public final Object resetDataPurchase(Continuation<? super Unit> continuation) {
        Object edit = PreferencesKt.edit(this.dataStore, new DataStoreManager$resetDataPurchase$2(null), continuation);
        return edit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? edit : Unit.INSTANCE;
    }

    public final Object resetDataSendStore(Continuation<? super Unit> continuation) {
        Object edit = PreferencesKt.edit(this.dataStore, new DataStoreManager$resetDataSendStore$2(null), continuation);
        return edit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? edit : Unit.INSTANCE;
    }

    public final Object resetDataSendStoreNow(Continuation<? super Unit> continuation) {
        Object edit = PreferencesKt.edit(this.dataStore, new DataStoreManager$resetDataSendStoreNow$2(null), continuation);
        return edit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? edit : Unit.INSTANCE;
    }

    public final Object cleanSendStore(Continuation<? super Unit> continuation) {
        Object edit = PreferencesKt.edit(this.dataStore, new DataStoreManager$cleanSendStore$2(null), continuation);
        return edit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? edit : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x024e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x021f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01fc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01d4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01b2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0188 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x016e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object setDataSesion(Continuation<? super Unit> continuation) {
        DataStoreManager$setDataSesion$1 dataStoreManager$setDataSesion$1;
        UserModel userModel;
        Object first;
        UserModel userModel2;
        String str;
        String str2;
        Object first2;
        UserModel userModel3;
        String str3;
        String str4;
        String str5;
        String str6;
        Object first3;
        UserModel userModel4;
        String str7;
        String str8;
        int i;
        String str9;
        String str10;
        String str11;
        Object first4;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        Object first5;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        int i2;
        String str23;
        String str24;
        UserModel userModel5;
        if (continuation instanceof DataStoreManager$setDataSesion$1) {
            dataStoreManager$setDataSesion$1 = (DataStoreManager$setDataSesion$1) continuation;
            if ((dataStoreManager$setDataSesion$1.label & Integer.MIN_VALUE) != 0) {
                dataStoreManager$setDataSesion$1.label -= Integer.MIN_VALUE;
                Object obj = dataStoreManager$setDataSesion$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (dataStoreManager$setDataSesion$1.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        userModel = UserModel.INSTANCE;
                        Flow dataUser = getDataUser(TOKEN, "");
                        dataStoreManager$setDataSesion$1.L$0 = userModel;
                        dataStoreManager$setDataSesion$1.label = 1;
                        obj = FlowKt.first(dataUser, dataStoreManager$setDataSesion$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        String str25 = (String) obj;
                        Flow dataUser2 = getDataUser(ID_USUARIO, "");
                        dataStoreManager$setDataSesion$1.L$0 = userModel;
                        dataStoreManager$setDataSesion$1.L$1 = str25;
                        dataStoreManager$setDataSesion$1.label = 2;
                        first = FlowKt.first(dataUser2, dataStoreManager$setDataSesion$1);
                        if (first != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        userModel2 = userModel;
                        str = str25;
                        obj = first;
                        str2 = (String) obj;
                        Flow dataUser3 = getDataUser(NOMBRE_USUARIO, "");
                        dataStoreManager$setDataSesion$1.L$0 = userModel2;
                        dataStoreManager$setDataSesion$1.L$1 = str;
                        dataStoreManager$setDataSesion$1.L$2 = str2;
                        dataStoreManager$setDataSesion$1.label = 3;
                        obj = FlowKt.first(dataUser3, dataStoreManager$setDataSesion$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        String str26 = (String) obj;
                        Flow dataUser4 = getDataUser(CORREO_USUARIO, "");
                        dataStoreManager$setDataSesion$1.L$0 = userModel2;
                        dataStoreManager$setDataSesion$1.L$1 = str;
                        dataStoreManager$setDataSesion$1.L$2 = str2;
                        dataStoreManager$setDataSesion$1.L$3 = str26;
                        dataStoreManager$setDataSesion$1.label = 4;
                        first2 = FlowKt.first(dataUser4, dataStoreManager$setDataSesion$1);
                        if (first2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        userModel3 = userModel2;
                        str3 = str2;
                        String str27 = str;
                        str4 = str26;
                        obj = first2;
                        str5 = str27;
                        str6 = (String) obj;
                        Flow dataUser5 = getDataUser(DIRECCION, Boxing.boxInt(0));
                        dataStoreManager$setDataSesion$1.L$0 = userModel3;
                        dataStoreManager$setDataSesion$1.L$1 = str5;
                        dataStoreManager$setDataSesion$1.L$2 = str3;
                        dataStoreManager$setDataSesion$1.L$3 = str4;
                        dataStoreManager$setDataSesion$1.L$4 = str6;
                        dataStoreManager$setDataSesion$1.label = 5;
                        obj = FlowKt.first(dataUser5, dataStoreManager$setDataSesion$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        int intValue = ((Number) obj).intValue();
                        Flow dataUser6 = getDataUser(COLOR_FAV, "");
                        dataStoreManager$setDataSesion$1.L$0 = userModel3;
                        dataStoreManager$setDataSesion$1.L$1 = str5;
                        dataStoreManager$setDataSesion$1.L$2 = str3;
                        dataStoreManager$setDataSesion$1.L$3 = str4;
                        dataStoreManager$setDataSesion$1.L$4 = str6;
                        dataStoreManager$setDataSesion$1.I$0 = intValue;
                        dataStoreManager$setDataSesion$1.label = 6;
                        first3 = FlowKt.first(dataUser6, dataStoreManager$setDataSesion$1);
                        if (first3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        userModel4 = userModel3;
                        str7 = str3;
                        str8 = str6;
                        i = intValue;
                        obj = first3;
                        str9 = str5;
                        str10 = str4;
                        str11 = (String) obj;
                        Flow dataUser7 = getDataUser(INICIAL, "");
                        dataStoreManager$setDataSesion$1.L$0 = userModel4;
                        dataStoreManager$setDataSesion$1.L$1 = str9;
                        dataStoreManager$setDataSesion$1.L$2 = str7;
                        dataStoreManager$setDataSesion$1.L$3 = str10;
                        dataStoreManager$setDataSesion$1.L$4 = str8;
                        dataStoreManager$setDataSesion$1.L$5 = str11;
                        dataStoreManager$setDataSesion$1.I$0 = i;
                        dataStoreManager$setDataSesion$1.label = 7;
                        obj = FlowKt.first(dataUser7, dataStoreManager$setDataSesion$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        String str28 = (String) obj;
                        Flow dataUser8 = getDataUser(ID_CF, "");
                        dataStoreManager$setDataSesion$1.L$0 = userModel4;
                        dataStoreManager$setDataSesion$1.L$1 = str9;
                        dataStoreManager$setDataSesion$1.L$2 = str7;
                        dataStoreManager$setDataSesion$1.L$3 = str10;
                        dataStoreManager$setDataSesion$1.L$4 = str8;
                        dataStoreManager$setDataSesion$1.L$5 = str11;
                        dataStoreManager$setDataSesion$1.L$6 = str28;
                        dataStoreManager$setDataSesion$1.I$0 = i;
                        dataStoreManager$setDataSesion$1.label = 8;
                        first4 = FlowKt.first(dataUser8, dataStoreManager$setDataSesion$1);
                        if (first4 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        String str29 = str11;
                        str12 = str28;
                        obj = first4;
                        str13 = str9;
                        str14 = str7;
                        str15 = str10;
                        str16 = str8;
                        str17 = str29;
                        String str30 = (String) obj;
                        Flow dataUser9 = getDataUser(CP, "");
                        dataStoreManager$setDataSesion$1.L$0 = userModel4;
                        dataStoreManager$setDataSesion$1.L$1 = str13;
                        dataStoreManager$setDataSesion$1.L$2 = str14;
                        dataStoreManager$setDataSesion$1.L$3 = str15;
                        dataStoreManager$setDataSesion$1.L$4 = str16;
                        dataStoreManager$setDataSesion$1.L$5 = str17;
                        dataStoreManager$setDataSesion$1.L$6 = str12;
                        dataStoreManager$setDataSesion$1.L$7 = str30;
                        dataStoreManager$setDataSesion$1.I$0 = i;
                        dataStoreManager$setDataSesion$1.label = 9;
                        first5 = FlowKt.first(dataUser9, dataStoreManager$setDataSesion$1);
                        if (first5 != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str18 = str15;
                        str19 = str13;
                        str20 = str12;
                        str21 = str16;
                        str22 = str17;
                        i2 = i;
                        str23 = str14;
                        str24 = str30;
                        obj = first5;
                        userModel5 = userModel4;
                        UserModel.setUser$default(userModel5, str19, str23, str18, str21, i2, str22, str20, str24, (String) obj, null, null, 1536, null);
                        return Unit.INSTANCE;
                    case 1:
                        userModel = (UserModel) dataStoreManager$setDataSesion$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        String str252 = (String) obj;
                        Flow dataUser22 = getDataUser(ID_USUARIO, "");
                        dataStoreManager$setDataSesion$1.L$0 = userModel;
                        dataStoreManager$setDataSesion$1.L$1 = str252;
                        dataStoreManager$setDataSesion$1.label = 2;
                        first = FlowKt.first(dataUser22, dataStoreManager$setDataSesion$1);
                        if (first != coroutine_suspended) {
                        }
                        break;
                    case 2:
                        String str31 = (String) dataStoreManager$setDataSesion$1.L$1;
                        UserModel userModel6 = (UserModel) dataStoreManager$setDataSesion$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        userModel2 = userModel6;
                        str = str31;
                        str2 = (String) obj;
                        Flow dataUser32 = getDataUser(NOMBRE_USUARIO, "");
                        dataStoreManager$setDataSesion$1.L$0 = userModel2;
                        dataStoreManager$setDataSesion$1.L$1 = str;
                        dataStoreManager$setDataSesion$1.L$2 = str2;
                        dataStoreManager$setDataSesion$1.label = 3;
                        obj = FlowKt.first(dataUser32, dataStoreManager$setDataSesion$1);
                        if (obj == coroutine_suspended) {
                        }
                        String str262 = (String) obj;
                        Flow dataUser42 = getDataUser(CORREO_USUARIO, "");
                        dataStoreManager$setDataSesion$1.L$0 = userModel2;
                        dataStoreManager$setDataSesion$1.L$1 = str;
                        dataStoreManager$setDataSesion$1.L$2 = str2;
                        dataStoreManager$setDataSesion$1.L$3 = str262;
                        dataStoreManager$setDataSesion$1.label = 4;
                        first2 = FlowKt.first(dataUser42, dataStoreManager$setDataSesion$1);
                        if (first2 == coroutine_suspended) {
                        }
                        break;
                    case 3:
                        str2 = (String) dataStoreManager$setDataSesion$1.L$2;
                        str = (String) dataStoreManager$setDataSesion$1.L$1;
                        userModel2 = (UserModel) dataStoreManager$setDataSesion$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        String str2622 = (String) obj;
                        Flow dataUser422 = getDataUser(CORREO_USUARIO, "");
                        dataStoreManager$setDataSesion$1.L$0 = userModel2;
                        dataStoreManager$setDataSesion$1.L$1 = str;
                        dataStoreManager$setDataSesion$1.L$2 = str2;
                        dataStoreManager$setDataSesion$1.L$3 = str2622;
                        dataStoreManager$setDataSesion$1.label = 4;
                        first2 = FlowKt.first(dataUser422, dataStoreManager$setDataSesion$1);
                        if (first2 == coroutine_suspended) {
                        }
                        break;
                    case 4:
                        String str32 = (String) dataStoreManager$setDataSesion$1.L$3;
                        String str33 = (String) dataStoreManager$setDataSesion$1.L$2;
                        String str34 = (String) dataStoreManager$setDataSesion$1.L$1;
                        UserModel userModel7 = (UserModel) dataStoreManager$setDataSesion$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        userModel3 = userModel7;
                        str5 = str34;
                        str3 = str33;
                        str4 = str32;
                        str6 = (String) obj;
                        Flow dataUser52 = getDataUser(DIRECCION, Boxing.boxInt(0));
                        dataStoreManager$setDataSesion$1.L$0 = userModel3;
                        dataStoreManager$setDataSesion$1.L$1 = str5;
                        dataStoreManager$setDataSesion$1.L$2 = str3;
                        dataStoreManager$setDataSesion$1.L$3 = str4;
                        dataStoreManager$setDataSesion$1.L$4 = str6;
                        dataStoreManager$setDataSesion$1.label = 5;
                        obj = FlowKt.first(dataUser52, dataStoreManager$setDataSesion$1);
                        if (obj == coroutine_suspended) {
                        }
                        int intValue2 = ((Number) obj).intValue();
                        Flow dataUser62 = getDataUser(COLOR_FAV, "");
                        dataStoreManager$setDataSesion$1.L$0 = userModel3;
                        dataStoreManager$setDataSesion$1.L$1 = str5;
                        dataStoreManager$setDataSesion$1.L$2 = str3;
                        dataStoreManager$setDataSesion$1.L$3 = str4;
                        dataStoreManager$setDataSesion$1.L$4 = str6;
                        dataStoreManager$setDataSesion$1.I$0 = intValue2;
                        dataStoreManager$setDataSesion$1.label = 6;
                        first3 = FlowKt.first(dataUser62, dataStoreManager$setDataSesion$1);
                        if (first3 == coroutine_suspended) {
                        }
                        break;
                    case 5:
                        str6 = (String) dataStoreManager$setDataSesion$1.L$4;
                        str4 = (String) dataStoreManager$setDataSesion$1.L$3;
                        str3 = (String) dataStoreManager$setDataSesion$1.L$2;
                        str5 = (String) dataStoreManager$setDataSesion$1.L$1;
                        userModel3 = (UserModel) dataStoreManager$setDataSesion$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        int intValue22 = ((Number) obj).intValue();
                        Flow dataUser622 = getDataUser(COLOR_FAV, "");
                        dataStoreManager$setDataSesion$1.L$0 = userModel3;
                        dataStoreManager$setDataSesion$1.L$1 = str5;
                        dataStoreManager$setDataSesion$1.L$2 = str3;
                        dataStoreManager$setDataSesion$1.L$3 = str4;
                        dataStoreManager$setDataSesion$1.L$4 = str6;
                        dataStoreManager$setDataSesion$1.I$0 = intValue22;
                        dataStoreManager$setDataSesion$1.label = 6;
                        first3 = FlowKt.first(dataUser622, dataStoreManager$setDataSesion$1);
                        if (first3 == coroutine_suspended) {
                        }
                        break;
                    case 6:
                        i = dataStoreManager$setDataSesion$1.I$0;
                        String str35 = (String) dataStoreManager$setDataSesion$1.L$4;
                        String str36 = (String) dataStoreManager$setDataSesion$1.L$3;
                        String str37 = (String) dataStoreManager$setDataSesion$1.L$2;
                        String str38 = (String) dataStoreManager$setDataSesion$1.L$1;
                        UserModel userModel8 = (UserModel) dataStoreManager$setDataSesion$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        userModel4 = userModel8;
                        str9 = str38;
                        str7 = str37;
                        str10 = str36;
                        str8 = str35;
                        str11 = (String) obj;
                        Flow dataUser72 = getDataUser(INICIAL, "");
                        dataStoreManager$setDataSesion$1.L$0 = userModel4;
                        dataStoreManager$setDataSesion$1.L$1 = str9;
                        dataStoreManager$setDataSesion$1.L$2 = str7;
                        dataStoreManager$setDataSesion$1.L$3 = str10;
                        dataStoreManager$setDataSesion$1.L$4 = str8;
                        dataStoreManager$setDataSesion$1.L$5 = str11;
                        dataStoreManager$setDataSesion$1.I$0 = i;
                        dataStoreManager$setDataSesion$1.label = 7;
                        obj = FlowKt.first(dataUser72, dataStoreManager$setDataSesion$1);
                        if (obj == coroutine_suspended) {
                        }
                        String str282 = (String) obj;
                        Flow dataUser82 = getDataUser(ID_CF, "");
                        dataStoreManager$setDataSesion$1.L$0 = userModel4;
                        dataStoreManager$setDataSesion$1.L$1 = str9;
                        dataStoreManager$setDataSesion$1.L$2 = str7;
                        dataStoreManager$setDataSesion$1.L$3 = str10;
                        dataStoreManager$setDataSesion$1.L$4 = str8;
                        dataStoreManager$setDataSesion$1.L$5 = str11;
                        dataStoreManager$setDataSesion$1.L$6 = str282;
                        dataStoreManager$setDataSesion$1.I$0 = i;
                        dataStoreManager$setDataSesion$1.label = 8;
                        first4 = FlowKt.first(dataUser82, dataStoreManager$setDataSesion$1);
                        if (first4 == coroutine_suspended) {
                        }
                        break;
                    case 7:
                        i = dataStoreManager$setDataSesion$1.I$0;
                        str11 = (String) dataStoreManager$setDataSesion$1.L$5;
                        str8 = (String) dataStoreManager$setDataSesion$1.L$4;
                        str10 = (String) dataStoreManager$setDataSesion$1.L$3;
                        str7 = (String) dataStoreManager$setDataSesion$1.L$2;
                        str9 = (String) dataStoreManager$setDataSesion$1.L$1;
                        userModel4 = (UserModel) dataStoreManager$setDataSesion$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        String str2822 = (String) obj;
                        Flow dataUser822 = getDataUser(ID_CF, "");
                        dataStoreManager$setDataSesion$1.L$0 = userModel4;
                        dataStoreManager$setDataSesion$1.L$1 = str9;
                        dataStoreManager$setDataSesion$1.L$2 = str7;
                        dataStoreManager$setDataSesion$1.L$3 = str10;
                        dataStoreManager$setDataSesion$1.L$4 = str8;
                        dataStoreManager$setDataSesion$1.L$5 = str11;
                        dataStoreManager$setDataSesion$1.L$6 = str2822;
                        dataStoreManager$setDataSesion$1.I$0 = i;
                        dataStoreManager$setDataSesion$1.label = 8;
                        first4 = FlowKt.first(dataUser822, dataStoreManager$setDataSesion$1);
                        if (first4 == coroutine_suspended) {
                        }
                        break;
                    case 8:
                        i = dataStoreManager$setDataSesion$1.I$0;
                        str12 = (String) dataStoreManager$setDataSesion$1.L$6;
                        str17 = (String) dataStoreManager$setDataSesion$1.L$5;
                        str16 = (String) dataStoreManager$setDataSesion$1.L$4;
                        str15 = (String) dataStoreManager$setDataSesion$1.L$3;
                        str14 = (String) dataStoreManager$setDataSesion$1.L$2;
                        String str39 = (String) dataStoreManager$setDataSesion$1.L$1;
                        UserModel userModel9 = (UserModel) dataStoreManager$setDataSesion$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        str13 = str39;
                        userModel4 = userModel9;
                        String str302 = (String) obj;
                        Flow dataUser92 = getDataUser(CP, "");
                        dataStoreManager$setDataSesion$1.L$0 = userModel4;
                        dataStoreManager$setDataSesion$1.L$1 = str13;
                        dataStoreManager$setDataSesion$1.L$2 = str14;
                        dataStoreManager$setDataSesion$1.L$3 = str15;
                        dataStoreManager$setDataSesion$1.L$4 = str16;
                        dataStoreManager$setDataSesion$1.L$5 = str17;
                        dataStoreManager$setDataSesion$1.L$6 = str12;
                        dataStoreManager$setDataSesion$1.L$7 = str302;
                        dataStoreManager$setDataSesion$1.I$0 = i;
                        dataStoreManager$setDataSesion$1.label = 9;
                        first5 = FlowKt.first(dataUser92, dataStoreManager$setDataSesion$1);
                        if (first5 != coroutine_suspended) {
                        }
                        break;
                    case 9:
                        int i3 = dataStoreManager$setDataSesion$1.I$0;
                        String str40 = (String) dataStoreManager$setDataSesion$1.L$7;
                        String str41 = (String) dataStoreManager$setDataSesion$1.L$6;
                        String str42 = (String) dataStoreManager$setDataSesion$1.L$5;
                        String str43 = (String) dataStoreManager$setDataSesion$1.L$4;
                        String str44 = (String) dataStoreManager$setDataSesion$1.L$3;
                        String str45 = (String) dataStoreManager$setDataSesion$1.L$2;
                        String str46 = (String) dataStoreManager$setDataSesion$1.L$1;
                        userModel5 = (UserModel) dataStoreManager$setDataSesion$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        i2 = i3;
                        str19 = str46;
                        str24 = str40;
                        str23 = str45;
                        str20 = str41;
                        str18 = str44;
                        str22 = str42;
                        str21 = str43;
                        UserModel.setUser$default(userModel5, str19, str23, str18, str21, i2, str22, str20, str24, (String) obj, null, null, 1536, null);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        dataStoreManager$setDataSesion$1 = new DataStoreManager$setDataSesion$1(this, continuation);
        Object obj2 = dataStoreManager$setDataSesion$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (dataStoreManager$setDataSesion$1.label) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getToken(Continuation<? super Unit> continuation) {
        DataStoreManager$getToken$1 dataStoreManager$getToken$1;
        int i;
        String str;
        if (continuation instanceof DataStoreManager$getToken$1) {
            dataStoreManager$getToken$1 = (DataStoreManager$getToken$1) continuation;
            if ((dataStoreManager$getToken$1.label & Integer.MIN_VALUE) != 0) {
                dataStoreManager$getToken$1.label -= Integer.MIN_VALUE;
                Object obj = dataStoreManager$getToken$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = dataStoreManager$getToken$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    String generateToken = Util.INSTANCE.generateToken();
                    dataStoreManager$getToken$1.L$0 = generateToken;
                    dataStoreManager$getToken$1.label = 1;
                    if (setDataStore$default(this, generateToken, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, dataStoreManager$getToken$1, 16777214, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = generateToken;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str2 = (String) dataStoreManager$getToken$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    str = str2;
                }
                UserModel.setUser$default(UserModel.INSTANCE, str, null, null, null, 0, null, null, null, null, null, null, 2046, null);
                return Unit.INSTANCE;
            }
        }
        dataStoreManager$getToken$1 = new DataStoreManager$getToken$1(this, continuation);
        Object obj2 = dataStoreManager$getToken$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = dataStoreManager$getToken$1.label;
        if (i != 0) {
        }
        UserModel.setUser$default(UserModel.INSTANCE, str, null, null, null, 0, null, null, null, null, null, null, 2046, null);
        return Unit.INSTANCE;
    }

    public final Object savePhone(String str, Continuation<? super Unit> continuation) {
        Object edit = PreferencesKt.edit(this.dataStore, new DataStoreManager$savePhone$2(str, null), continuation);
        return edit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? edit : Unit.INSTANCE;
    }

    public final Object clearPhone(Continuation<? super Unit> continuation) {
        Object edit = PreferencesKt.edit(this.dataStore, new DataStoreManager$clearPhone$2(null), continuation);
        return edit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? edit : Unit.INSTANCE;
    }

    public final Flow<String> getPhoneFlow() {
        return this.phoneFlow;
    }

    public final Flow<Boolean> isMemberFlow() {
        return this.isMemberFlow;
    }
}
