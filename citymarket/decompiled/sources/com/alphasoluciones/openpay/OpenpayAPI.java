package com.alphasoluciones.openpay;

import android.util.Log;
import com.genexus.android.core.externalapi.h;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import mx.openpay.android.OpCountry;
import mx.openpay.android.Openpay;
import mx.openpay.android.OperationCallBack;
import mx.openpay.android.OperationResult;
import mx.openpay.android.exceptions.OpenpayServiceException;
import mx.openpay.android.exceptions.ServiceUnavailableException;
import mx.openpay.android.model.Card;
import mx.openpay.android.model.Token;
import x2.m;
import x2.n0;

/* loaded from: classes.dex */
public class OpenpayAPI extends com.genexus.android.core.externalapi.h {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static String Country = null;
    private static final String EVENT_ON_CREATE_TOKEN = "onCreateToken";
    private static String ErrorDescription = null;
    private static final String METHOD_CREATE_TOKEN = "createToken";
    private static final String METHOD_GET_DEVICE_ID = "getDeviceId";
    private static String Merch_Id = "";
    public static final String NAME = "AlphaCore.Openpay.OpenpayProvider";
    private static final String TAG = "OpenpayProvider";
    private static String apiKey = "";
    private static String createTokenResponse;
    private static String token;
    private final FutureTask<String> futureResult;
    private final FutureTask<Boolean> futureTokenResult;
    private final h.d getApiKey;
    private final h.d getErrorCode;
    private final h.d getErrorDescription;
    private final h.d getMerchantId;
    private final h.d getOpCountry;
    private final h.d getProductionMode;
    private final h.d mCreateToken;
    private final h.d mGetDeviceId;
    private r3.b sdtCard;
    private final h.d setApiKey;
    private final h.d setMerchantId;
    private final h.d setOpCountry;
    private final h.d setProductionMode;
    private static Integer Error_Code = 98;
    private static Boolean productionMode = Boolean.FALSE;
    private static Openpay openpay = null;

    public OpenpayAPI(m mVar) {
        super(mVar);
        h.d dVar = new h.d() { // from class: com.alphasoluciones.openpay.OpenpayAPI.1
            @Override // com.genexus.android.core.externalapi.h.d
            public com.genexus.android.core.externalapi.m invoke(List<Object> list) {
                OpenpayAPI.this.sdtCard = (r3.b) list.get(0);
                try {
                    OpenpayAPI.this.createToken();
                } catch (InterruptedException | ExecutionException e10) {
                    e10.printStackTrace();
                }
                return com.genexus.android.core.externalapi.m.f7136f;
            }
        };
        this.mCreateToken = dVar;
        this.futureTokenResult = new FutureTask<>(new Callable<Boolean>() { // from class: com.alphasoluciones.openpay.OpenpayAPI.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Boolean call() {
                if (!OpenpayAPI.this.InitializeOpenpay().booleanValue()) {
                    return Boolean.FALSE;
                }
                OpenpayAPI.openpay.createToken(OpenpayAPI.this.createCard(), new OperationCallBack<Token>() { // from class: com.alphasoluciones.openpay.OpenpayAPI.2.1
                    @Override // mx.openpay.android.OperationCallBack
                    public void onCommunicationError(ServiceUnavailableException serviceUnavailableException) {
                        OpenpayAPI.Error_Code = 99;
                        OpenpayAPI.ErrorDescription = OpenpayAPI.this.getActivity().getString(R.string.communication_error) + ". " + serviceUnavailableException.getMessage();
                        OpenpayAPI.fireEvent(OpenpayAPI.EVENT_ON_CREATE_TOKEN, "");
                    }

                    @Override // mx.openpay.android.OperationCallBack
                    public void onError(OpenpayServiceException openpayServiceException) {
                        int i10;
                        openpayServiceException.printStackTrace();
                        Log.d(OpenpayAPI.TAG, "Openpay onError: " + openpayServiceException.description);
                        int intValue = openpayServiceException.getErrorCode().intValue();
                        if (intValue != 2002) {
                            switch (intValue) {
                                case AuthApiStatusCodes.AUTH_API_ACCESS_FORBIDDEN /* 3001 */:
                                    i10 = R.string.declined;
                                    break;
                                case AuthApiStatusCodes.AUTH_API_CLIENT_ERROR /* 3002 */:
                                    i10 = R.string.expired;
                                    break;
                                case AuthApiStatusCodes.AUTH_API_SERVER_ERROR /* 3003 */:
                                    i10 = R.string.insufficient_funds;
                                    break;
                                case AuthApiStatusCodes.AUTH_TOKEN_ERROR /* 3004 */:
                                    i10 = R.string.stolen_card;
                                    break;
                                case AuthApiStatusCodes.AUTH_URL_RESOLUTION /* 3005 */:
                                    i10 = R.string.suspected_fraud;
                                    break;
                                default:
                                    i10 = R.string.error_creating_card;
                                    break;
                            }
                        } else {
                            i10 = R.string.already_exists;
                        }
                        OpenpayAPI.Error_Code = 99;
                        OpenpayAPI.ErrorDescription = OpenpayAPI.this.getActivity().getString(i10) + ". " + openpayServiceException.description;
                        OpenpayAPI.fireEvent(OpenpayAPI.EVENT_ON_CREATE_TOKEN, "");
                    }

                    @Override // mx.openpay.android.OperationCallBack
                    public void onSuccess(OperationResult<Token> operationResult) {
                        OpenpayAPI.Error_Code = 0;
                        OpenpayAPI.ErrorDescription = OpenpayAPI.this.getActivity().getString(R.string.card_added);
                        Log.d(OpenpayAPI.TAG, "Openpay onSuccess token: " + operationResult.getResult().getId());
                        OpenpayAPI.createTokenResponse = operationResult.getResult().getId();
                        OpenpayAPI.fireEvent(OpenpayAPI.EVENT_ON_CREATE_TOKEN, OpenpayAPI.createTokenResponse);
                    }
                });
                return Boolean.TRUE;
            }
        });
        h.d dVar2 = new h.d() { // from class: com.alphasoluciones.openpay.OpenpayAPI.3
            @Override // com.genexus.android.core.externalapi.h.d
            public com.genexus.android.core.externalapi.m invoke(List<Object> list) {
                String str;
                try {
                    str = OpenpayAPI.this.getDeviceId();
                } catch (InterruptedException | ExecutionException e10) {
                    e10.printStackTrace();
                    str = "";
                }
                return com.genexus.android.core.externalapi.m.i(str);
            }
        };
        this.mGetDeviceId = dVar2;
        this.futureResult = new FutureTask<>(new Callable<String>() { // from class: com.alphasoluciones.openpay.OpenpayAPI.4
            @Override // java.util.concurrent.Callable
            public String call() {
                String str;
                if (!OpenpayAPI.this.InitializeOpenpay().booleanValue()) {
                    return "";
                }
                String upVar = OpenpayAPI.openpay.getDeviceCollectorDefaultImpl().setup(OpenpayAPI.this.getActivity());
                if (upVar.isEmpty()) {
                    OpenpayAPI.Error_Code = 99;
                    str = "Ocurrio un problema al intentar generar el Device ID.";
                } else {
                    OpenpayAPI.Error_Code = 0;
                    str = "Device ID generado correctamente.";
                }
                OpenpayAPI.ErrorDescription = str;
                return upVar;
            }
        });
        h.d dVar3 = new h.d() { // from class: com.alphasoluciones.openpay.a
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m lambda$new$0;
                lambda$new$0 = OpenpayAPI.lambda$new$0(list);
                return lambda$new$0;
            }
        };
        this.getMerchantId = dVar3;
        h.d dVar4 = new h.d() { // from class: com.alphasoluciones.openpay.b
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m lambda$new$1;
                lambda$new$1 = OpenpayAPI.lambda$new$1(list);
                return lambda$new$1;
            }
        };
        this.setMerchantId = dVar4;
        h.d dVar5 = new h.d() { // from class: com.alphasoluciones.openpay.c
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m lambda$new$2;
                lambda$new$2 = OpenpayAPI.lambda$new$2(list);
                return lambda$new$2;
            }
        };
        this.getApiKey = dVar5;
        h.d dVar6 = new h.d() { // from class: com.alphasoluciones.openpay.d
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m lambda$new$3;
                lambda$new$3 = OpenpayAPI.lambda$new$3(list);
                return lambda$new$3;
            }
        };
        this.setApiKey = dVar6;
        h.d dVar7 = new h.d() { // from class: com.alphasoluciones.openpay.e
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m lambda$new$4;
                lambda$new$4 = OpenpayAPI.lambda$new$4(list);
                return lambda$new$4;
            }
        };
        this.getProductionMode = dVar7;
        h.d dVar8 = new h.d() { // from class: com.alphasoluciones.openpay.f
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m lambda$new$5;
                lambda$new$5 = OpenpayAPI.lambda$new$5(list);
                return lambda$new$5;
            }
        };
        this.setProductionMode = dVar8;
        h.d dVar9 = new h.d() { // from class: com.alphasoluciones.openpay.g
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m lambda$new$6;
                lambda$new$6 = OpenpayAPI.lambda$new$6(list);
                return lambda$new$6;
            }
        };
        this.getOpCountry = dVar9;
        h.d dVar10 = new h.d() { // from class: com.alphasoluciones.openpay.h
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m lambda$new$7;
                lambda$new$7 = OpenpayAPI.lambda$new$7(list);
                return lambda$new$7;
            }
        };
        this.setOpCountry = dVar10;
        h.d dVar11 = new h.d() { // from class: com.alphasoluciones.openpay.i
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m lambda$new$8;
                lambda$new$8 = OpenpayAPI.lambda$new$8(list);
                return lambda$new$8;
            }
        };
        this.getErrorCode = dVar11;
        h.d dVar12 = new h.d() { // from class: com.alphasoluciones.openpay.OpenpayAPI.5
            @Override // com.genexus.android.core.externalapi.h.d
            public com.genexus.android.core.externalapi.m invoke(List<Object> list) {
                return com.genexus.android.core.externalapi.m.i(OpenpayAPI.ErrorDescription);
            }
        };
        this.getErrorDescription = dVar12;
        addPropertyHandler("merchantid", dVar3, dVar4);
        addPropertyHandler("apiKey", dVar5, dVar6);
        addPropertyHandler("productionMode", dVar7, dVar8);
        addPropertyHandler("OpCountry", dVar9, dVar10);
        addReadonlyPropertyHandler("ErrorCode", dVar11);
        addReadonlyPropertyHandler("ErrorDescription", dVar12);
        addMethodHandler(METHOD_GET_DEVICE_ID, 0, dVar2);
        addMethodHandler(METHOD_CREATE_TOKEN, 1, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Boolean InitializeOpenpay() {
        String str;
        String str2;
        if (Merch_Id.isEmpty()) {
            Error_Code = 98;
            str2 = "Merchant ID is empty.";
        } else if (apiKey.isEmpty()) {
            Error_Code = 98;
            str2 = "apiKey is empty.";
        } else {
            if (!Country.isEmpty()) {
                if (openpay == null) {
                    openpay = new Openpay(Merch_Id, apiKey, productionMode, getOpCountryFromString(Country));
                    str = "Openpay initialize with Merchant id: " + Merch_Id + " apiKey: " + apiKey;
                } else {
                    str = "Openpay no null";
                }
                Log.d(TAG, str);
                return Boolean.TRUE;
            }
            Error_Code = 98;
            str2 = "OpCountry is empty.";
        }
        ErrorDescription = str2;
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Card createCard() {
        Card card = new Card();
        card.cardNumber(this.sdtCard.a("cardNumber").toString());
        card.holderName(this.sdtCard.a("holderName").toString());
        card.expirationMonth(Integer.valueOf(this.sdtCard.a("expirationMonth").toString()));
        card.expirationYear(Integer.valueOf(this.sdtCard.a("expirationYear").toString()));
        card.cvv2(this.sdtCard.a("cvv2").toString());
        return card;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createToken() {
        getActivity().runOnUiThread(this.futureTokenResult);
        this.futureTokenResult.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void fireEvent(String str, Object... objArr) {
        new n0(NAME, str).c(Arrays.asList(objArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getDeviceId() {
        getActivity().runOnUiThread(this.futureResult);
        return this.futureResult.get();
    }

    private OpCountry getOpCountryFromString(String str) {
        str.hashCode();
        return !str.equals("PE") ? !str.equals("COL") ? OpCountry.MX : OpCountry.COL : OpCountry.PE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.genexus.android.core.externalapi.m lambda$new$0(List list) {
        Log.d(TAG, "get_MerchantId: " + Merch_Id);
        return com.genexus.android.core.externalapi.m.i(Merch_Id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.genexus.android.core.externalapi.m lambda$new$1(List list) {
        Merch_Id = list.get(0).toString();
        Log.d(TAG, "setMerchantId: " + Merch_Id);
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.genexus.android.core.externalapi.m lambda$new$2(List list) {
        Log.d(TAG, "get_apiKey: " + apiKey);
        return com.genexus.android.core.externalapi.m.i(apiKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.genexus.android.core.externalapi.m lambda$new$3(List list) {
        apiKey = list.get(0).toString();
        Log.d(TAG, "set_apiKey: " + apiKey);
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.genexus.android.core.externalapi.m lambda$new$4(List list) {
        Log.d(TAG, "get_productionMode: " + productionMode);
        return com.genexus.android.core.externalapi.m.i(productionMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.genexus.android.core.externalapi.m lambda$new$5(List list) {
        productionMode = Boolean.valueOf(list.get(0).toString());
        Log.d(TAG, "set_productionMode: " + productionMode);
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.genexus.android.core.externalapi.m lambda$new$6(List list) {
        Log.d(TAG, "getOpCountry: " + Country);
        return com.genexus.android.core.externalapi.m.i(Country);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.genexus.android.core.externalapi.m lambda$new$7(List list) {
        Country = list.get(0).toString();
        Log.d(TAG, "setOpCountry: " + Country);
        return com.genexus.android.core.externalapi.m.f7136f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.genexus.android.core.externalapi.m lambda$new$8(List list) {
        return com.genexus.android.core.externalapi.m.i(Error_Code);
    }
}
