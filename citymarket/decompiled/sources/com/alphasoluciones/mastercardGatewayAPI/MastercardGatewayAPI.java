package com.alphasoluciones.mastercardGatewayAPI;

import android.content.Intent;
import android.util.Log;
import com.genexus.android.core.externalapi.h;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.mastercard.gateway.android.sdk.Gateway;
import com.mastercard.gateway.android.sdk.Gateway3DSecureActivity;
import com.mastercard.gateway.android.sdk.f;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import x2.m;
import x2.n0;

/* loaded from: classes.dex */
public class MastercardGatewayAPI extends h {
    private static final String EVENT_ONUPDATESESSION = "onUpdateSession";
    private static final String EVENT_ONWEBVIEW3DS = "onWebView3DS";
    private static String ErrorDescription = null;
    private static Integer Error_Code = 98;
    private static final String METHOD_UPDATESESSION = "updateSession";
    private static final String METHOD_WEBVIEW3DS = "WebView3DS";
    public static final String NAME = "AlphaCore.Evopay.MastercardGatewayProvider";
    private static String Region = "";
    public static final String TAG = "MastercardGatewayAPI";
    private static String apiVersion = null;
    private static String merchantId = "";
    private static String sessionId;
    private static String webViewHTML;
    private static String webViewTitle;
    private String LOG_TAG;
    private final int REQUEST_3D_SECURE;
    private r3.b card;
    FutureTask<Boolean> futureResult;
    private Gateway gateway;
    private final h.d get_ErrorCode;
    private final h.d get_ErrorDescription;
    private final h.d get_Region;
    private final h.d get_merchantid;
    private final h.d m3DSecureWebView;
    private final h.d mUpdateSession;
    private final h.d set_Region;
    private final h.d set_merchantid;
    private Boolean updateSessionResult;
    private Boolean webView3DSResult;

    class Gateway3DSCallback implements com.mastercard.gateway.android.sdk.e {
        Gateway3DSCallback() {
        }

        @Override // com.mastercard.gateway.android.sdk.e
        public void on3DSecureCancel() {
            MastercardGatewayAPI.this.webView3DSResult = Boolean.FALSE;
            MastercardGatewayAPI.Error_Code = 91;
            MastercardGatewayAPI.ErrorDescription = "3DS Authentication Cancelled";
            Log.e(MastercardGatewayAPI.TAG, MastercardGatewayAPI.ErrorDescription);
            MastercardGatewayAPI.fireEvent(MastercardGatewayAPI.EVENT_ONWEBVIEW3DS, MastercardGatewayAPI.this.webView3DSResult);
        }

        @Override // com.mastercard.gateway.android.sdk.e
        public void on3DSecureComplete(com.mastercard.gateway.android.sdk.h hVar) {
            MastercardGatewayAPI.this.webView3DSResult = Boolean.TRUE;
            MastercardGatewayAPI.Error_Code = 0;
            MastercardGatewayAPI.ErrorDescription = "3DS Process Complete";
            Log.d(MastercardGatewayAPI.TAG, "on3DSecureComplete: " + hVar.toString());
            MastercardGatewayAPI.fireEvent(MastercardGatewayAPI.EVENT_ONWEBVIEW3DS, MastercardGatewayAPI.this.webView3DSResult, hVar);
        }
    }

    class UpdateSessionCallback implements f {
        UpdateSessionCallback() {
        }

        @Override // com.mastercard.gateway.android.sdk.f
        public void onError(Throwable th) {
            MastercardGatewayAPI.this.updateSessionResult = Boolean.FALSE;
            MastercardGatewayAPI.Error_Code = 99;
            MastercardGatewayAPI.ErrorDescription = "No fue posible actualizar la sesión. (" + th.getMessage() + ")";
            Log.e(MastercardGatewayAPI.TAG, th.getMessage(), th);
            MastercardGatewayAPI.fireEvent(MastercardGatewayAPI.EVENT_ONUPDATESESSION, MastercardGatewayAPI.this.updateSessionResult);
        }

        @Override // com.mastercard.gateway.android.sdk.f
        public void onSuccess(com.mastercard.gateway.android.sdk.h hVar) {
            MastercardGatewayAPI.this.updateSessionResult = Boolean.TRUE;
            MastercardGatewayAPI.Error_Code = 0;
            MastercardGatewayAPI.ErrorDescription = "La sesión fue actualizada correctamente";
            Log.d(MastercardGatewayAPI.TAG, "updateSession onSuccess: " + hVar.toString());
            MastercardGatewayAPI.fireEvent(MastercardGatewayAPI.EVENT_ONUPDATESESSION, MastercardGatewayAPI.this.updateSessionResult);
        }
    }

    public MastercardGatewayAPI(m mVar) {
        super(mVar);
        this.LOG_TAG = TAG;
        this.gateway = null;
        this.REQUEST_3D_SECURE = ModuleDescriptor.MODULE_VERSION;
        h.d dVar = new h.d() { // from class: com.alphasoluciones.mastercardGatewayAPI.MastercardGatewayAPI.1
            @Override // com.genexus.android.core.externalapi.h.d
            public com.genexus.android.core.externalapi.m invoke(List<Object> list) {
                MastercardGatewayAPI.sessionId = list.get(0).toString();
                MastercardGatewayAPI.apiVersion = list.get(1).toString();
                MastercardGatewayAPI.this.card = (r3.b) list.get(2);
                Log.d(MastercardGatewayAPI.TAG, "Request updateSession with session: " + MastercardGatewayAPI.sessionId);
                try {
                    MastercardGatewayAPI.this.updateSession();
                } catch (InterruptedException | ExecutionException e10) {
                    e10.printStackTrace();
                    MastercardGatewayAPI.Error_Code = 99;
                    MastercardGatewayAPI.ErrorDescription = "No fue posible actualizar la sesión. (" + e10.getMessage() + ")";
                    MastercardGatewayAPI.fireEvent(MastercardGatewayAPI.EVENT_ONUPDATESESSION, Boolean.FALSE);
                }
                return com.genexus.android.core.externalapi.m.f7136f;
            }
        };
        this.mUpdateSession = dVar;
        this.futureResult = new FutureTask<>(new Callable<Boolean>() { // from class: com.alphasoluciones.mastercardGatewayAPI.MastercardGatewayAPI.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Boolean call() {
                if (MastercardGatewayAPI.this.InitializeGateway().booleanValue()) {
                    MastercardGatewayAPI.this.gateway.r(MastercardGatewayAPI.sessionId, MastercardGatewayAPI.apiVersion, new com.mastercard.gateway.android.sdk.h().f("sourceOfFunds.provided.card.nameOnCard", MastercardGatewayAPI.this.card.a("holderName")).f("sourceOfFunds.provided.card.number", MastercardGatewayAPI.this.card.a("cardNumber")).f("sourceOfFunds.provided.card.securityCode", MastercardGatewayAPI.this.card.a("cvv2")).f("sourceOfFunds.provided.card.expiry.month", MastercardGatewayAPI.this.card.a("expirationMonth")).f("sourceOfFunds.provided.card.expiry.year", MastercardGatewayAPI.this.card.a("expirationYear")), MastercardGatewayAPI.this.new UpdateSessionCallback());
                    return Boolean.TRUE;
                }
                Boolean bool = Boolean.FALSE;
                MastercardGatewayAPI.fireEvent(MastercardGatewayAPI.EVENT_ONUPDATESESSION, bool);
                return bool;
            }
        });
        h.d dVar2 = new h.d() { // from class: com.alphasoluciones.mastercardGatewayAPI.MastercardGatewayAPI.3
            @Override // com.genexus.android.core.externalapi.h.d
            public com.genexus.android.core.externalapi.m invoke(List<Object> list) {
                MastercardGatewayAPI.webViewTitle = list.get(0).toString();
                MastercardGatewayAPI.webViewHTML = list.get(2).toString();
                Log.d(MastercardGatewayAPI.TAG, "WebViewTitlte: " + MastercardGatewayAPI.webViewTitle);
                Log.d(MastercardGatewayAPI.TAG, "WebViewHTML: " + MastercardGatewayAPI.webViewHTML);
                if (MastercardGatewayAPI.webViewHTML != null || !MastercardGatewayAPI.webViewHTML.isEmpty()) {
                    Intent intent = new Intent(MastercardGatewayAPI.this.getActivity().getApplicationContext(), (Class<?>) Gateway3DSecureActivity.class);
                    intent.putExtra("com.mastercard.gateway.android.HTML", MastercardGatewayAPI.webViewHTML);
                    intent.putExtra("com.mastercard.gateway.android.TITLE", MastercardGatewayAPI.webViewTitle);
                    MastercardGatewayAPI.this.startActivityForResult(intent, ModuleDescriptor.MODULE_VERSION);
                }
                return com.genexus.android.core.externalapi.m.f7137g;
            }
        };
        this.m3DSecureWebView = dVar2;
        h.d dVar3 = new h.d() { // from class: com.alphasoluciones.mastercardGatewayAPI.a
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m lambda$new$0;
                lambda$new$0 = MastercardGatewayAPI.lambda$new$0(list);
                return lambda$new$0;
            }
        };
        this.get_merchantid = dVar3;
        h.d dVar4 = new h.d() { // from class: com.alphasoluciones.mastercardGatewayAPI.b
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m lambda$new$1;
                lambda$new$1 = MastercardGatewayAPI.lambda$new$1(list);
                return lambda$new$1;
            }
        };
        this.set_merchantid = dVar4;
        h.d dVar5 = new h.d() { // from class: com.alphasoluciones.mastercardGatewayAPI.c
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m lambda$new$2;
                lambda$new$2 = MastercardGatewayAPI.lambda$new$2(list);
                return lambda$new$2;
            }
        };
        this.get_Region = dVar5;
        h.d dVar6 = new h.d() { // from class: com.alphasoluciones.mastercardGatewayAPI.d
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m lambda$new$3;
                lambda$new$3 = MastercardGatewayAPI.lambda$new$3(list);
                return lambda$new$3;
            }
        };
        this.set_Region = dVar6;
        h.d dVar7 = new h.d() { // from class: com.alphasoluciones.mastercardGatewayAPI.e
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m lambda$new$4;
                lambda$new$4 = MastercardGatewayAPI.lambda$new$4(list);
                return lambda$new$4;
            }
        };
        this.get_ErrorCode = dVar7;
        h.d dVar8 = new h.d() { // from class: com.alphasoluciones.mastercardGatewayAPI.MastercardGatewayAPI.4
            @Override // com.genexus.android.core.externalapi.h.d
            public com.genexus.android.core.externalapi.m invoke(List<Object> list) {
                return com.genexus.android.core.externalapi.m.i(MastercardGatewayAPI.ErrorDescription);
            }
        };
        this.get_ErrorDescription = dVar8;
        addPropertyHandler("MerchantId", dVar3, dVar4);
        addPropertyHandler("Region", dVar5, dVar6);
        addReadonlyPropertyHandler("ErrorCode", dVar7);
        addReadonlyPropertyHandler("ErrorDescription", dVar8);
        addMethodHandler(METHOD_UPDATESESSION, 3, dVar);
        addMethodHandler(METHOD_WEBVIEW3DS, 3, dVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Boolean InitializeGateway() {
        String str;
        if (merchantId.isEmpty()) {
            Error_Code = 98;
            str = "Merchant ID vacío.";
        } else if (Region.isEmpty()) {
            Error_Code = 97;
            str = "Region vacía.";
        } else if (sessionId.isEmpty()) {
            Error_Code = 96;
            str = "sesión vacía.";
        } else {
            if (!apiVersion.isEmpty()) {
                if (this.gateway == null) {
                    String validateRegion = validateRegion(Region);
                    Log.d(TAG, "Gateway inicializando con Merchantid: " + merchantId + " Region: " + validateRegion);
                    Gateway gateway = new Gateway();
                    this.gateway = gateway;
                    gateway.p(merchantId);
                    try {
                        this.gateway.q(Gateway.Region.valueOf(validateRegion));
                    } catch (Exception e10) {
                        Error_Code = 97;
                        ErrorDescription = "Region proporcionada no valida.";
                        Log.e(TAG, "Invalid Gateway region value provided", e10);
                    }
                } else {
                    Log.d(TAG, "Gateway no null");
                }
                return Boolean.TRUE;
            }
            Error_Code = 95;
            str = "apiVersion vacía.";
        }
        ErrorDescription = str;
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void fireEvent(String str, Object... objArr) {
        new n0(NAME, str).c(Arrays.asList(objArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.genexus.android.core.externalapi.m lambda$new$0(List list) {
        Log.d(TAG, "get_merchantid: " + merchantId);
        return com.genexus.android.core.externalapi.m.i(merchantId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.genexus.android.core.externalapi.m lambda$new$1(List list) {
        merchantId = list.get(0).toString();
        Log.d(TAG, "set_merchantid: " + merchantId);
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.genexus.android.core.externalapi.m lambda$new$2(List list) {
        Log.d(TAG, "get_apiKey: " + Region);
        return com.genexus.android.core.externalapi.m.i(Region);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.genexus.android.core.externalapi.m lambda$new$3(List list) {
        Region = list.get(0).toString();
        Log.d(TAG, "set_apiKey: " + Region);
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.genexus.android.core.externalapi.m lambda$new$4(List list) {
        return com.genexus.android.core.externalapi.m.i(Error_Code);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSession() {
        getActivity().runOnUiThread(this.futureResult);
        this.futureResult.get();
    }

    private static String validateRegion(String str) {
        str.hashCode();
        switch (str) {
            case "1":
                return "ASIA_PACIFIC";
            case "2":
                return "EUROPE";
            case "3":
                return "NORTH_AMERICA";
            default:
                return "MTF";
        }
    }

    @Override // com.genexus.android.core.externalapi.h
    public com.genexus.android.core.externalapi.m afterActivityResult(int i10, int i11, Intent intent, String str, List<Object> list) {
        Log.d(this.LOG_TAG, "afterActivityResult method: " + str);
        if (!METHOD_WEBVIEW3DS.equalsIgnoreCase(str) || intent == null) {
            return null;
        }
        Gateway.j(i10, i11, intent, new Gateway3DSCallback());
        return null;
    }
}
