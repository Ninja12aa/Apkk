package com.mastercard.gateway.android.sdk;

import Re.d;
import Re.j;
import Re.k;
import Te.f;
import android.app.Activity;
import android.app.Application;
import android.util.Log;
import android.webkit.URLUtil;
import com.google.mlkit.common.MlKitException;
import com.usdk.android.B;
import com.usdk.android.UsdkThreeDS2ServiceImpl;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.p;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;
import p316te.C3279g;

/* JADX INFO: compiled from: Authentication.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\n*\u00020\n2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0015\u001a\u00020\b*\u00020\n2\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0015\u001a\u00020\b*\u00020\n2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0018J \u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0080@¢\u0006\u0004\b\u001d\u0010\u001eJ2\u0010\u000f\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000f\u0010!JC\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u000e0\"¢\u0006\u0004\b\u000f\u0010#J\"\u0010&\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0080@¢\u0006\u0004\b$\u0010%J\u0017\u0010+\u001a\u00020(2\u0006\u0010'\u001a\u00020\nH\u0000¢\u0006\u0004\b)\u0010*J2\u0010/\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010,\u001a\u00020(2\u0006\u0010\u000b\u001a\u00020\nH\u0080@¢\u0006\u0004\b-\u0010.J\u0019\u00103\u001a\u0004\u0018\u00010\n2\u0006\u00100\u001a\u00020\nH\u0000¢\u0006\u0004\b1\u00102J*\u00108\u001a\u0004\u0018\u0001052\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010,\u001a\u00020(2\u0006\u00104\u001a\u00020\nH\u0080@¢\u0006\u0004\b6\u00107J,\u0010>\u001a\u00020\u000e*\u0002092\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010;\u001a\u00020:2\u0006\u0010\u001c\u001a\u00020\u001bH\u0080@¢\u0006\u0004\b<\u0010=J.\u0010D\u001a\u0004\u0018\u000105*\u00020(2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020?2\u0006\u0010A\u001a\u00020@H\u0080@¢\u0006\u0004\bB\u0010CJ\u0018\u0010G\u001a\u00020\u000e2\u0006\u00104\u001a\u00020\nH\u0080@¢\u0006\u0004\bE\u0010FR\u0014\u0010H\u001a\u00020@8\u0000X\u0080T¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010J\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010L\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\bL\u0010KR\u0014\u0010M\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\bM\u0010KR\u0014\u0010N\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\bN\u0010KR\u0014\u0010O\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\bO\u0010KR\u0014\u0010P\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\bP\u0010KR\u0014\u0010Q\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\bQ\u0010KR\u0014\u0010R\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\bR\u0010KR\u0014\u0010S\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\bS\u0010KR\u0014\u0010T\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\bT\u0010KR\u0014\u0010U\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\bU\u0010KR\u0014\u0010V\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\bV\u0010KR\u0014\u0010W\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\bW\u0010KR\u0014\u0010X\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\bX\u0010KR\u0014\u0010Y\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\bY\u0010KR\u0014\u0010Z\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\bZ\u0010KR\u0014\u0010[\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b[\u0010KR\u0014\u0010\\\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\\\u0010KR\u0014\u0010]\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b]\u0010KR\u0014\u0010^\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b^\u0010KR\u0014\u0010_\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b_\u0010KR\u0014\u0010`\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b`\u0010KR\u0014\u0010a\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\ba\u0010KR\u0014\u0010b\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\bb\u0010KR\u0014\u0010c\u001a\u00020\b8\u0000X\u0080T¢\u0006\u0006\n\u0004\bc\u0010KR\"\u0010d\u001a\u0002098\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR$\u0010l\u001a\u00020j2\u0006\u0010k\u001a\u00020j8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o¨\u0006p"}, d2 = {"Lcom/mastercard/gateway/android/sdk/AuthenticationHandler;", "", "<init>", "()V", "Landroid/app/Activity;", "activityContext", "Lcom/mastercard/gateway/android/sdk/Session;", "session", "", "txnId", "Lcom/mastercard/gateway/android/sdk/GatewayMap;", "params", "Lcom/mastercard/gateway/android/sdk/AuthenticationCallback;", "callback", "", "authenticate", "(Landroid/app/Activity;Lcom/mastercard/gateway/android/sdk/Session;Ljava/lang/String;Lcom/mastercard/gateway/android/sdk/GatewayMap;Lcom/mastercard/gateway/android/sdk/AuthenticationCallback;)V", Constants.KEY, "from", "copy", "(Lcom/mastercard/gateway/android/sdk/GatewayMap;Ljava/lang/String;Lcom/mastercard/gateway/android/sdk/GatewayMap;)Lcom/mastercard/gateway/android/sdk/GatewayMap;", "getString", "(Lcom/mastercard/gateway/android/sdk/GatewayMap;Ljava/lang/String;)Ljava/lang/String;", "default", "(Lcom/mastercard/gateway/android/sdk/GatewayMap;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/app/Application;", "context", "LTe/f;", "uiCustomization", "initialize$gateway_android_release", "(Landroid/app/Application;LTe/f;Lcd/b;)Ljava/lang/Object;", "initialize", "Lcom/mastercard/gateway/android/sdk/AuthenticationResponse;", "(Landroid/app/Activity;Lcom/mastercard/gateway/android/sdk/Session;Ljava/lang/String;Lcom/mastercard/gateway/android/sdk/GatewayMap;Lcd/b;)Ljava/lang/Object;", "Lkotlin/Function1;", "(Landroid/app/Activity;Lcom/mastercard/gateway/android/sdk/Session;Ljava/lang/String;Lcom/mastercard/gateway/android/sdk/GatewayMap;Lkotlin/jvm/functions/Function1;)V", "initiateAuthentication$gateway_android_release", "(Lcom/mastercard/gateway/android/sdk/Session;Ljava/lang/String;Lcd/b;)Ljava/lang/Object;", "initiateAuthentication", "iaData", "LRe/k;", "build3DSTransaction$gateway_android_release", "(Lcom/mastercard/gateway/android/sdk/GatewayMap;)LRe/k;", "build3DSTransaction", "txn", "authenticatePayer$gateway_android_release", "(Lcom/mastercard/gateway/android/sdk/Session;Ljava/lang/String;LRe/k;Lcom/mastercard/gateway/android/sdk/GatewayMap;Lcd/b;)Ljava/lang/Object;", "authenticatePayer", "response", "handleAPIResponse$gateway_android_release", "(Lcom/mastercard/gateway/android/sdk/GatewayMap;)Lcom/mastercard/gateway/android/sdk/GatewayMap;", "handleAPIResponse", "apData", "LRe/d;", "performChallenge$gateway_android_release", "(Landroid/app/Activity;LRe/k;Lcom/mastercard/gateway/android/sdk/GatewayMap;Lcd/b;)Ljava/lang/Object;", "performChallenge", "LRe/j;", "LRe/e;", "configParams", "suspendInitialize$gateway_android_release", "(LRe/j;Landroid/app/Application;LRe/e;LTe/f;Lcd/b;)Ljava/lang/Object;", "suspendInitialize", "LRe/b;", "", "timeout", "suspendDoChallenge$gateway_android_release", "(LRe/k;Landroid/app/Activity;LRe/b;ILcd/b;)Ljava/lang/Object;", "suspendDoChallenge", "finishChallenge$gateway_android_release", "(Lcom/mastercard/gateway/android/sdk/GatewayMap;Lcd/b;)Ljava/lang/Object;", "finishChallenge", "MIN_API_VERSION", "I", "KEY_AUTHENTICATION_STATUS", "Ljava/lang/String;", "KEY_GATEWAY_RECOMMENDATION", "KEY_AUTHENTICATION_VERSION", "KEY_3DS2_DIRECTORY_SERVER_ID", "KEY_3DS2_MESSAGE_VERSION", "KEY_3DS2_ACS_REFERENCE", "KEY_3DS2_ACS_TRANSACTION_ID", "KEY_3DS2_SERVER_TRANSACTION_ID", "KEY_3DS2_CHALLENGE_SIGNED_CONTENT", "KEY_SDK_APP_ID", "KEY_SDK_ENCRYPTED_DATA", "KEY_SDK_EPHEMERAL_PUBLIC_KEY", "KEY_SDK_REFERENCE_NUMBER", "KEY_SDK_TRANSACTION_ID", "KEY_SDK_CALLBACK_URL", "MI_SANDBOX_DS_ID", "MI_SANDBOX_PUBLIC_KEY", "MI_SANDBOX_CA_CERT", "PROD_EMULATOR_DS_ID", "PROD_EMULATOR_PUBLIC_KEY", "MTF_EMULATOR_DS_ID", "MTF_EMULATOR_PUBLIC_KEY", "QA_EMULATOR_DS_ID", "QA_EMULATOR_PUBLIC_KEY", "EMULATOR_CA_CERT", "service", "LRe/j;", "getService$gateway_android_release", "()LRe/j;", "setService$gateway_android_release", "(LRe/j;)V", "", "<set-?>", "initialized", "Z", "getInitialized$gateway_android_release", "()Z", "gateway-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AuthenticationHandler {

    @NotNull
    public static final String EMULATOR_CA_CERT = "-----BEGIN CERTIFICATE-----\nMIIFDjCCA/agAwIBAgIMDulMwwAAAABR03eFMA0GCSqGSIb3DQEBCwUAMIG+MQsw\nCQYDVQQGEwJVUzEWMBQGA1UEChMNRW50cnVzdCwgSW5jLjEoMCYGA1UECxMfU2Vl\nIHd3dy5lbnRydXN0Lm5ldC9sZWdhbC10ZXJtczE5MDcGA1UECxMwKGMpIDIwMDkg\nRW50cnVzdCwgSW5jLiAtIGZvciBhdXRob3JpemVkIHVzZSBvbmx5MTIwMAYDVQQD\nEylFbnRydXN0IFJvb3QgQ2VydGlmaWNhdGlvbiBBdXRob3JpdHkgLSBHMjAeFw0x\nNTEwMDUxOTEzNTZaFw0zMDEyMDUxOTQzNTZaMIG6MQswCQYDVQQGEwJVUzEWMBQG\nA1UEChMNRW50cnVzdCwgSW5jLjEoMCYGA1UECxMfU2VlIHd3dy5lbnRydXN0Lm5l\ndC9sZWdhbC10ZXJtczE5MDcGA1UECxMwKGMpIDIwMTIgRW50cnVzdCwgSW5jLiAt\nIGZvciBhdXRob3JpemVkIHVzZSBvbmx5MS4wLAYDVQQDEyVFbnRydXN0IENlcnRp\nZmljYXRpb24gQXV0aG9yaXR5IC0gTDFLMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8A\nMIIBCgKCAQEA2j+W0E25L0Tn2zlem1DuXKVh2kFnUwmqAJqOV38pa9vH4SEkqjrQ\njUcj0u1yFvCRIdJdt7hLqIOPt5EyaM/OJZMssn2XyP7BtBe6CZ4DkJN7fEmDImiK\nm95HwzGYei59QAvS7z7Tsoyqj0ip/wDoKVgG97aTWpRzJiatWA7lQrjV6nN5ZGhT\nJbiEz5R6rgZFDKNrTdDGvuoYpDbwkrK6HIiPOlJ/915tgxyd8B/lw9bdpXiSPbBt\nLOrJz5RBGXFEaLpHPATpXbo+8DX3Fbae8i4VHj9HyMg4p3NFXU2wO7GOFyk36t0F\nASK7lDYqjVs1/lMZLwhGwSqzGmIdTivZGwIDAQABo4IBDDCCAQgwDgYDVR0PAQH/\nBAQDAgEGMBIGA1UdEwEB/wQIMAYBAf8CAQAwMwYIKwYBBQUHAQEEJzAlMCMGCCsG\nAQUFBzABhhdodHRwOi8vb2NzcC5lbnRydXN0Lm5ldDAwBgNVHR8EKTAnMCWgI6Ah\nhh9odHRwOi8vY3JsLmVudHJ1c3QubmV0L2cyY2EuY3JsMDsGA1UdIAQ0MDIwMAYE\nVR0gADAoMCYGCCsGAQUFBwIBFhpodHRwOi8vd3d3LmVudHJ1c3QubmV0L3JwYTAd\nBgNVHQ4EFgQUgqJwdN28Uz/Pe9T3zX+nYMYKTL8wHwYDVR0jBBgwFoAUanImetAe\n733nO2lR1GyNn5ASZqswDQYJKoZIhvcNAQELBQADggEBADnVjpiDYcgsY9NwHRkw\ny/YJrMxp1cncN0HyMg/vdMNY9ngnCTQIlZIv19+4o/0OgemknNM/TWgrFTEKFcxS\nBJPok1DD2bHi4Wi3Ogl08TRYCj93mEC45mj/XeTIRsXsgdfJghhcg85x2Ly/rJkC\nk9uUmITSnKa1/ly78EqvIazCP0kkZ9Yujs+szGQVGHLlbHfTUqi53Y2sAEo1GdRv\nc6N172tkw+CNgxKhiucOhk3YtCAbvmqljEtoZuMrx1gL+1YQ1JH7HdMxWBCMRON1\nexCdtTix9qrKgWRs6PLigVWXUX/hwidQosk8WwBD9lu51aX8/wdQQGcHsFXwt35u\nLcw=\n-----END CERTIFICATE-----\n";

    @NotNull
    public static final String KEY_3DS2_ACS_REFERENCE = "authentication.3ds2.acsReference";

    @NotNull
    public static final String KEY_3DS2_ACS_TRANSACTION_ID = "authentication.3ds2.acsTransactionId";

    @NotNull
    public static final String KEY_3DS2_CHALLENGE_SIGNED_CONTENT = "authentication.3ds2.challenge.signedContent";

    @NotNull
    public static final String KEY_3DS2_DIRECTORY_SERVER_ID = "authentication.3ds2.directoryServerId";

    @NotNull
    public static final String KEY_3DS2_MESSAGE_VERSION = "authentication.3ds2.protocolVersion";

    @NotNull
    public static final String KEY_3DS2_SERVER_TRANSACTION_ID = "authentication.3ds2.3dsServerTransactionId";

    @NotNull
    public static final String KEY_AUTHENTICATION_STATUS = "transaction.authenticationStatus";

    @NotNull
    public static final String KEY_AUTHENTICATION_VERSION = "authentication.version";

    @NotNull
    public static final String KEY_GATEWAY_RECOMMENDATION = "response.gatewayRecommendation";

    @NotNull
    public static final String KEY_SDK_APP_ID = "authentication.3ds2.sdk.appId";

    @NotNull
    public static final String KEY_SDK_CALLBACK_URL = "authentication.3ds2.sdk.challengeCompletionCallbackUrl";

    @NotNull
    public static final String KEY_SDK_ENCRYPTED_DATA = "authentication.3ds2.sdk.encryptedData";

    @NotNull
    public static final String KEY_SDK_EPHEMERAL_PUBLIC_KEY = "authentication.3ds2.sdk.ephemeralPublicKey";

    @NotNull
    public static final String KEY_SDK_REFERENCE_NUMBER = "authentication.3ds2.sdk.referenceNumber";

    @NotNull
    public static final String KEY_SDK_TRANSACTION_ID = "authentication.3ds2.sdk.transactionId";
    public static final int MIN_API_VERSION = 61;

    @NotNull
    public static final String MI_SANDBOX_CA_CERT = "\n            -----BEGIN CERTIFICATE-----\n            MIID4zCCAsugAwIBAgIBATANBgkqhkiG9w0BAQsFADB7MQswCQYDVQQGEwJVUzEL\n            MAkGA1UECBMCVE4xEDAOBgNVBAoTB01TSUdOSUExDDAKBgNVBAsTA1JORDEXMBUG\n            A1UEAxMOTVNJR05JQSBSTkQgQ0ExJjAkBgkqhkiG9w0BCQEWF3BhdmxvLmx5c292\n            QG1zaWduaWEuY29tMB4XDTE5MTExMzA3MzYwMFoXDTI5MTExMzA3MzYwMFowezEL\n            MAkGA1UEBhMCVVMxCzAJBgNVBAgTAlROMRAwDgYDVQQKEwdNU0lHTklBMQwwCgYD\n            VQQLEwNSTkQxFzAVBgNVBAMTDk1TSUdOSUEgUk5EIENBMSYwJAYJKoZIhvcNAQkB\n            FhdwYXZsby5seXNvdkBtc2lnbmlhLmNvbTCCASIwDQYJKoZIhvcNAQEBBQADggEP\n            ADCCAQoCggEBAPSn+PdwUVXYq5IQN+vrcxM3WfR5Xpgb3OpIRkka863duH0j3Uh/\n            poaFxnp/j0dGbefYaKaXGZSFX/E3FWaAFGKHV2Lbt4uxYkJx4Fa2gXsBxqdOd4Li\n            aqSRSZXPtYMqoMbCOQj4lqtthBNe5BDX6/1HDJELLo8sxnIyfwxgbome3s9e6Rpz\n            p+M9XgOtfyuSzPhzY0bWeBrHDzPcKkxQgKZeywlgApCPPfoYEvBDfzGbNns4yA+v\n            sqYGDcctplQceUG6EFN68qbmy3CzV8zQMHFkHqIJ/l1V5RlGT9b5QhNVhu4MJo//\n            W8LaA6vdyyqPnS7Hbvp6JklkMVxJJhWl0t8CAwEAAaNyMHAwDwYDVR0TAQH/BAUw\n            AwEB/zAdBgNVHQ4EFgQU443mM7cesLlNiq01jfVfyJ7Rh1gwCwYDVR0PBAQDAgEG\n            MBEGCWCGSAGG+EIBAQQEAwIABzAeBglghkgBhvhCAQ0EERYPeGNhIGNlcnRpZmlj\n            YXRlMA0GCSqGSIb3DQEBCwUAA4IBAQBOY7ETJ0MyrQ44MYNbkGI7fIij5oxM0In0\n            Z4ZT5NCA1p3fJP/PV8oxONE+7ix1GlCw8RR59L2VQGkg4I2vSj0DHqpuPf3u86Fm\n            gZtkhcF41dlWSic1B5oaA610iglITgu/gyZrC+r6RHGIKfyLX+u8YGc6WfI8g/ED\n            aVQcnq/PZAEeZtBGiZdYxnIQhIOxV04nFmtOjSyyMt5NXMHFLHRnewSI6tojcFm2\n            lm6WMZQXFqGyvkxjmPQXFFBCupAAPIkm0lIIvZqtvLOOqmU7et4Oy5pihyaHjg67\n            cdmlv/p990e7YYfzdQSKezWrdwXW4EAGBTyuAZ67a5XCOUi17JZU\n            -----END CERTIFICATE-----\n        ";

    @NotNull
    public static final String MI_SANDBOX_DS_ID = "A999999998";

    @NotNull
    public static final String MI_SANDBOX_PUBLIC_KEY = "{\"kty\":\"RSA\",\"e\":\"AQAB\",\"kid\":\"6cfeb3d3-5a5c-41e9-8ad6-4eae20d81763\",\"n\":\"4Uko-Z2ESFV5IUXunK08ouSziFz_OfuRR9H4woBdMbAeyAq0-V5o36tCtiNVYgF2Oi1jBgmEIxIMH9y-W_Mn0OoiwzV7eQj4tc0q5RM9RzYEMoRCK-0YU4nFzRlDSFQOIPEkEWihPHujyY32qBDyMsl0ctlq5EN-F77u9wCvoxU9OLM3dlAE42dNrbrHWOnpeWg41kk63AUowZlA7QE52Tgd_hyaHAy4oQtgp1_-l-SPIAKIoAF-5Ibiss4Y1Wah1RSvDz69UMgHoqc_cvWG9kTPMtkFoIwW8ta2jhGzvhoNf2X1o2excBLKlWT3hIwGfnw8oYRDlINTZIuTGLc0cw\"}";

    @NotNull
    public static final String MTF_EMULATOR_DS_ID = "A999999997";

    @NotNull
    public static final String MTF_EMULATOR_PUBLIC_KEY = "{\"kty\":\"RSA\",\"e\":\"AQAB\",\"kid\":\"47f78b3b-6c4e-4a46-b233-27abcf50619a\",\"n\":\"xbJTK889qdf7PKBuBeXnLds7at1B9FA6oWOWEOouEqNmuUsDaxZrIQff3x_T1VFCqEYI88yVWAyKmhyX8Bvprx2asPWFMChH4Hq1ncBtnuX_e0vnQv_QXxxo_Vw4H9M98scn2LjOCsIJ7ozXxI6S4OpO9vJoGyGxb63LVlrjXRmF_JtoznXecoJ1QPUZdMn0j2ikXQ-2ufobjQrLK-8Lb_2wjXXKjPxV3mG-YaRibZmRaqLE5o-ZtNIom2NqtIf3e4ZjPYVDbDSRu0vU2Nl_PV3T4G1uonBTkIYWVKAfaBHuI7GRuC-ume6A8tOkc6gErEkoJuXlpJ2GyBLe-8qBRw\"}";

    @NotNull
    public static final String PROD_EMULATOR_DS_ID = "A999999999";

    @NotNull
    public static final String PROD_EMULATOR_PUBLIC_KEY = "{\"kty\":\"RSA\",\"e\":\"AQAB\",\"kid\":\"9aa99ddb-14c2-481b-bbee-f2a84448c367\",\"n\":\"3iPQqIemQQpTtcBPZq9nrObsMa3JiHhPRaGHReHom5LEVwLfOwKBg98BvwHB0PNFpTk-1-PVQQ-LMmgIQFfiPNkbGXfZqREaWrrbjfV-_1m_A7lMSzkrT8ATFpGhGJXc_IgdcbDtls8elms6lGBvfjbx_B5uzDjrvhWNA7A9UNyN2IHXIi-LZChZD-d-DpiLT3gS3WlgVZjbFhMOEbxqFpOc2Ma_bQs4h0DqcY8JNEOFHFx_VF28zy3O-Fw1DM6tujSs6D4U154SpTEPx5UIj6FV6wEDJrCoSK0WiUtQJV3-6YKK1Of6Fgi_ncxKWJyoA2b-C2_f5wCIPD2SvqgTtw\"}";

    @NotNull
    public static final String QA_EMULATOR_DS_ID = "A999999996";

    @NotNull
    public static final String QA_EMULATOR_PUBLIC_KEY = "{\"kty\":\"RSA\",\"e\":\"AQAB\",\"kid\":\"738d6aa3-b998-46b9-ba25-b2d0b59f22ee\",\"n\":\"1-0YdSBpyP0McPs7zqYiIMTELFfYHRT1AtGMqvVyLTO8GozU0trAkBpIZSkW6Wv1nKGHMATm4YauUoyOhLnG4UVYL1b-H5p__YXQ9wNKrFRPHdatl0HgZAF_bPOySwAkMJ2BTJZWiD26wgDkaTC1Qk0wcYV5HcRnxdLmqPEjAwmRPtgf5rYofJ1w6FgoF5y_Ojw91BOYrDGDXOIExjQSTcI4ykbUPWdkBayrhkHLEW6Xx3gWJF4tH9aV4avkCISyncibYpAuDt9DULp1BDASvTCpsR__WfBPW36uuE4EOEflowzbuZe2_l6SWJxTDOnUUhumpyn7ppwdhs_fkDGjOQ\"}";
    private static boolean initialized;

    @NotNull
    public static final AuthenticationHandler INSTANCE = new AuthenticationHandler();

    @NotNull
    private static j service = new UsdkThreeDS2ServiceImpl();

    /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.AuthenticationHandler$authenticate$1, reason: invalid class name */
    /* JADX INFO: compiled from: Authentication.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @e(c = "com.mastercard.gateway.android.sdk.AuthenticationHandler", f = "Authentication.kt", l = {233, 243, 249, 253}, m = "authenticate")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(b<? super AnonymousClass1> bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AuthenticationHandler.this.authenticate((Activity) null, (Session) null, (String) null, (GatewayMap) null, this);
        }
    }

    /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.AuthenticationHandler$authenticate$2, reason: invalid class name */
    /* JADX INFO: compiled from: Authentication.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/mastercard/gateway/android/sdk/AuthenticationResponse;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @e(c = "com.mastercard.gateway.android.sdk.AuthenticationHandler$authenticate$2", f = "Authentication.kt", l = {291}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements Function1<b<? super AuthenticationResponse>, Object> {
        final /* synthetic */ Activity $activityContext;
        final /* synthetic */ GatewayMap $params;
        final /* synthetic */ Session $session;
        final /* synthetic */ String $txnId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Activity activity, Session session, String str, GatewayMap gatewayMap, b<? super AnonymousClass2> bVar) {
            super(1, bVar);
            this.$activityContext = activity;
            this.$session = session;
            this.$txnId = str;
            this.$params = gatewayMap;
        }

        @Override // p077ed.a
        @NotNull
        public final b<Unit> create(@NotNull b<?> bVar) {
            return new AnonymousClass2(this.$activityContext, this.$session, this.$txnId, this.$params, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        @Nullable
        public final Object invoke(@Nullable b<? super AuthenticationResponse> bVar) {
            return ((AnonymousClass2) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                q.b(obj);
                AuthenticationHandler authenticationHandler = AuthenticationHandler.INSTANCE;
                Activity activity = this.$activityContext;
                Session session = this.$session;
                String str = this.$txnId;
                GatewayMap gatewayMap = this.$params;
                this.label = 1;
                obj = authenticationHandler.authenticate(activity, session, str, gatewayMap, (b<? super AuthenticationResponse>) this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.AuthenticationHandler$authenticate$3, reason: invalid class name */
    /* JADX INFO: compiled from: Authentication.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass3 extends C2986p implements Function1<AuthenticationResponse, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, AuthenticationCallback.class, "onComplete", "onComplete(Lcom/mastercard/gateway/android/sdk/AuthenticationResponse;)V", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AuthenticationResponse authenticationResponse) {
            invoke2(authenticationResponse);
            return Unit.f31176a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull AuthenticationResponse p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((AuthenticationCallback) this.receiver).onComplete(p10);
        }
    }

    private AuthenticationHandler() {
    }

    public static final void authenticate(@NotNull Activity activityContext, @NotNull Session session, @NotNull String txnId, @NotNull AuthenticationCallback callback) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        authenticate$default(activityContext, session, txnId, null, callback, 8, null);
    }

    public static final void authenticate(@NotNull Activity activityContext, @NotNull Session session, @NotNull String txnId, @NotNull GatewayMap params, @NotNull AuthenticationCallback callback) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        INSTANCE.authenticate(activityContext, session, txnId, params, new AnonymousClass3(callback));
    }

    public static /* synthetic */ Object authenticate$default(AuthenticationHandler authenticationHandler, Activity activity, Session session, String str, GatewayMap gatewayMap, b bVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            gatewayMap = new GatewayMap();
        }
        return authenticationHandler.authenticate(activity, session, str, gatewayMap, (b<? super AuthenticationResponse>) bVar);
    }

    public static /* synthetic */ void authenticate$default(Activity activity, Session session, String str, GatewayMap gatewayMap, AuthenticationCallback authenticationCallback, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            gatewayMap = new GatewayMap();
        }
        authenticate(activity, session, str, gatewayMap, authenticationCallback);
    }

    public static /* synthetic */ void authenticate$default(AuthenticationHandler authenticationHandler, Activity activity, Session session, String str, GatewayMap gatewayMap, Function1 function1, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            gatewayMap = new GatewayMap();
        }
        authenticationHandler.authenticate(activity, session, str, gatewayMap, (Function1<? super AuthenticationResponse, Unit>) function1);
    }

    private final GatewayMap copy(GatewayMap gatewayMap, String str, GatewayMap gatewayMap2) {
        if (gatewayMap2.containsKey(str)) {
            gatewayMap.set(str, gatewayMap2.get(str));
        }
        return gatewayMap;
    }

    private final String getString(GatewayMap gatewayMap, String str) {
        return getString(gatewayMap, str, "");
    }

    private final String getString(GatewayMap gatewayMap, String str, String str2) {
        String str3;
        return (!gatewayMap.containsKey(str) || (str3 = (String) gatewayMap.get(str)) == null) ? str2 : str3;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x012a A[Catch: Exception -> 0x0044, TryCatch #1 {Exception -> 0x0044, blocks: (B:15:0x003f, B:58:0x0167, B:60:0x016c, B:61:0x0173, B:22:0x005b, B:53:0x014d, B:25:0x0071, B:45:0x0126, B:47:0x012a, B:49:0x012f, B:28:0x0095, B:37:0x00e8, B:39:0x00ec, B:41:0x00f1), top: B:70:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:49:0x012f A[Catch: Exception -> 0x0044, TryCatch #1 {Exception -> 0x0044, blocks: (B:15:0x003f, B:58:0x0167, B:60:0x016c, B:61:0x0173, B:22:0x005b, B:53:0x014d, B:25:0x0071, B:45:0x0126, B:47:0x012a, B:49:0x012f, B:28:0x0095, B:37:0x00e8, B:39:0x00ec, B:41:0x00f1), top: B:70:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0147 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0148  */
    /* JADX WARN: Code duplicated, block: B:55:0x0163 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0164  */
    /* JADX WARN: Code duplicated, block: B:58:0x0167 A[Catch: Exception -> 0x0044, TryCatch #1 {Exception -> 0x0044, blocks: (B:15:0x003f, B:58:0x0167, B:60:0x016c, B:61:0x0173, B:22:0x005b, B:53:0x014d, B:25:0x0071, B:45:0x0126, B:47:0x012a, B:49:0x012f, B:28:0x0095, B:37:0x00e8, B:39:0x00ec, B:41:0x00f1), top: B:70:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:60:0x016c A[Catch: Exception -> 0x0044, TryCatch #1 {Exception -> 0x0044, blocks: (B:15:0x003f, B:58:0x0167, B:60:0x016c, B:61:0x0173, B:22:0x005b, B:53:0x014d, B:25:0x0071, B:45:0x0126, B:47:0x012a, B:49:0x012f, B:28:0x0095, B:37:0x00e8, B:39:0x00ec, B:41:0x00f1), top: B:70:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r24v0, types: [com.mastercard.gateway.android.sdk.AuthenticationHandler, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.mastercard.gateway.android.sdk.AuthenticationResponse] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r5v10, types: [com.mastercard.gateway.android.sdk.AuthenticationHandler] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.mastercard.gateway.android.sdk.AuthenticationHandler] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [com.mastercard.gateway.android.sdk.AuthenticationHandler, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.mastercard.gateway.android.sdk.AuthenticationHandler, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Nullable
    public final Object authenticate(@NotNull Activity activity, @NotNull Session session, @NotNull String str, @NotNull GatewayMap gatewayMap, @NotNull b<? super AuthenticationResponse> bVar) {
        AnonymousClass1 anonymousClass1;
        ?? r10;
        GatewayMap gatewayMap2;
        Session session2;
        Activity activity2;
        ?? r11;
        AuthenticationResponse authenticationResponse;
        Activity activity3;
        k kVar;
        ?? r12;
        GatewayMap gatewayMap3;
        Object objPerformChallenge$gateway_android_release;
        GatewayMap gatewayMap4;
        ?? r13;
        d dVar;
        d dVar2;
        ?? r14 = str;
        if (bVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) bVar;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(bVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(bVar);
        }
        Object obj = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        String str2 = "GatewaySDK";
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    authenticationResponse = (AuthenticationResponse) anonymousClass1.L$5;
                    GatewayMap gatewayMap5 = (GatewayMap) anonymousClass1.L$4;
                    String str3 = (String) anonymousClass1.L$3;
                    session2 = (Session) anonymousClass1.L$2;
                    Activity activity4 = (Activity) anonymousClass1.L$1;
                    AuthenticationHandler authenticationHandler = (AuthenticationHandler) anonymousClass1.L$0;
                    q.b(obj);
                    gatewayMap2 = gatewayMap5;
                    activity2 = activity4;
                    r11 = str3;
                    r10 = authenticationHandler;
                } else if (i11 == 2) {
                    kVar = (k) anonymousClass1.L$3;
                    authenticationResponse = (AuthenticationResponse) anonymousClass1.L$2;
                    Activity activity5 = (Activity) anonymousClass1.L$1;
                    AuthenticationHandler authenticationHandler2 = (AuthenticationHandler) anonymousClass1.L$0;
                    q.b(obj);
                    activity3 = activity5;
                    r12 = authenticationHandler2;
                    gatewayMap3 = (GatewayMap) obj;
                    if (gatewayMap3 == null) {
                        return authenticationResponse.proceed$gateway_android_release();
                    }
                    Log.d(str2, "Performing Challenge");
                    authenticationResponse.setChallengePerformed(true);
                    anonymousClass1.L$0 = r12;
                    anonymousClass1.L$1 = authenticationResponse;
                    anonymousClass1.L$2 = gatewayMap3;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 3;
                    objPerformChallenge$gateway_android_release = r12.performChallenge$gateway_android_release(activity3, kVar, gatewayMap3, anonymousClass1);
                    if (objPerformChallenge$gateway_android_release == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj = objPerformChallenge$gateway_android_release;
                    gatewayMap4 = gatewayMap3;
                    r13 = r12;
                    dVar = (d) obj;
                    Log.d(str2, "Challenge Callback");
                    anonymousClass1.L$0 = authenticationResponse;
                    anonymousClass1.L$1 = dVar;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 4;
                    if (r13.finishChallenge$gateway_android_release(gatewayMap4, anonymousClass1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    dVar2 = dVar;
                } else if (i11 == 3) {
                    gatewayMap4 = (GatewayMap) anonymousClass1.L$2;
                    authenticationResponse = (AuthenticationResponse) anonymousClass1.L$1;
                    AuthenticationHandler authenticationHandler3 = (AuthenticationHandler) anonymousClass1.L$0;
                    q.b(obj);
                    str2 = "GatewaySDK";
                    r13 = authenticationHandler3;
                    dVar = (d) obj;
                    Log.d(str2, "Challenge Callback");
                    anonymousClass1.L$0 = authenticationResponse;
                    anonymousClass1.L$1 = dVar;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.label = 4;
                    if (r13.finishChallenge$gateway_android_release(gatewayMap4, anonymousClass1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    dVar2 = dVar;
                } else {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    dVar2 = (d) anonymousClass1.L$1;
                    authenticationResponse = (AuthenticationResponse) anonymousClass1.L$0;
                    q.b(obj);
                }
                if (dVar2 != null) {
                    return authenticationResponse.proceed$gateway_android_release();
                }
                throw new AuthenticationError.ChallengeCancelledByUser("Challenge cancelled by user");
            }
            q.b(obj);
            if (Integer.parseInt(session.getApiVersion()) < 61) {
                throw new RuntimeException("This method can only be used with API version 61 and higher");
            }
            AuthenticationResponse authenticationResponse2 = new AuthenticationResponse(null, false, false, null, 15, null);
            try {
                Log.d("GatewaySDK", "Initiate Authentication");
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = activity;
                anonymousClass1.L$2 = session;
                anonymousClass1.L$3 = r14;
                anonymousClass1.L$4 = gatewayMap;
                anonymousClass1.L$5 = authenticationResponse2;
                anonymousClass1.label = 1;
                Object objInitiateAuthentication$gateway_android_release = initiateAuthentication$gateway_android_release(session, r14, anonymousClass1);
                if (objInitiateAuthentication$gateway_android_release == coroutineSingletons) {
                    return coroutineSingletons;
                }
                r10 = this;
                gatewayMap2 = gatewayMap;
                session2 = session;
                activity2 = activity;
                r11 = r14;
                authenticationResponse = authenticationResponse2;
                obj = objInitiateAuthentication$gateway_android_release;
            } catch (Exception e10) {
                e = e10;
                r14 = authenticationResponse2;
                return r14.error$gateway_android_release(e);
            }
            GatewayMap gatewayMap6 = (GatewayMap) obj;
            if (gatewayMap6 == null) {
                return authenticationResponse.proceed$gateway_android_release();
            }
            Log.d("GatewaySDK", "Building 3DS2 Transaction");
            k kVarBuild3DSTransaction$gateway_android_release = r10.build3DSTransaction$gateway_android_release(gatewayMap6);
            Log.d("GatewaySDK", "Authenticate Payer");
            authenticationResponse.setAuthenticationPerformed(true);
            anonymousClass1.L$0 = r10;
            anonymousClass1.L$1 = activity2;
            anonymousClass1.L$2 = authenticationResponse;
            anonymousClass1.L$3 = kVarBuild3DSTransaction$gateway_android_release;
            anonymousClass1.L$4 = null;
            anonymousClass1.L$5 = null;
            anonymousClass1.label = 2;
            ?? r17 = r10;
            Object objAuthenticatePayer$gateway_android_release = r10.authenticatePayer$gateway_android_release(session2, r11, kVarBuild3DSTransaction$gateway_android_release, gatewayMap2, anonymousClass1);
            if (objAuthenticatePayer$gateway_android_release == coroutineSingletons) {
                return coroutineSingletons;
            }
            activity3 = activity2;
            kVar = kVarBuild3DSTransaction$gateway_android_release;
            obj = objAuthenticatePayer$gateway_android_release;
            r12 = r17;
            gatewayMap3 = (GatewayMap) obj;
            if (gatewayMap3 == null) {
                return authenticationResponse.proceed$gateway_android_release();
            }
            Log.d(str2, "Performing Challenge");
            authenticationResponse.setChallengePerformed(true);
            anonymousClass1.L$0 = r12;
            anonymousClass1.L$1 = authenticationResponse;
            anonymousClass1.L$2 = gatewayMap3;
            anonymousClass1.L$3 = null;
            anonymousClass1.label = 3;
            objPerformChallenge$gateway_android_release = r12.performChallenge$gateway_android_release(activity3, kVar, gatewayMap3, anonymousClass1);
            if (objPerformChallenge$gateway_android_release == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objPerformChallenge$gateway_android_release;
            gatewayMap4 = gatewayMap3;
            r13 = r12;
            dVar = (d) obj;
            Log.d(str2, "Challenge Callback");
            anonymousClass1.L$0 = authenticationResponse;
            anonymousClass1.L$1 = dVar;
            anonymousClass1.L$2 = null;
            anonymousClass1.label = 4;
            if (r13.finishChallenge$gateway_android_release(gatewayMap4, anonymousClass1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            dVar2 = dVar;
            if (dVar2 != null) {
                return authenticationResponse.proceed$gateway_android_release();
            }
            throw new AuthenticationError.ChallengeCancelledByUser("Challenge cancelled by user");
        } catch (Exception e11) {
            e = e11;
        }
    }

    public final void authenticate(@NotNull Activity activityContext, @NotNull Session session, @NotNull String txnId, @NotNull GatewayMap params, @NotNull Function1<? super AuthenticationResponse, Unit> callback) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        CoroutineWrapper.INSTANCE.io(callback, new AnonymousClass2(activityContext, session, txnId, params, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object authenticatePayer$gateway_android_release(@NotNull Session session, @NotNull String str, @NotNull k kVar, @NotNull GatewayMap gatewayMap, @NotNull b<? super GatewayMap> bVar) {
        AuthenticationHandler$authenticatePayer$1 authenticationHandler$authenticatePayer$1;
        AuthenticationHandler authenticationHandler;
        if (bVar instanceof AuthenticationHandler$authenticatePayer$1) {
            authenticationHandler$authenticatePayer$1 = (AuthenticationHandler$authenticatePayer$1) bVar;
            int i10 = authenticationHandler$authenticatePayer$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                authenticationHandler$authenticatePayer$1.label = i10 - Integer.MIN_VALUE;
            } else {
                authenticationHandler$authenticatePayer$1 = new AuthenticationHandler$authenticatePayer$1(this, bVar);
            }
        } else {
            authenticationHandler$authenticatePayer$1 = new AuthenticationHandler$authenticatePayer$1(this, bVar);
        }
        Object objAuthenticatePayer = authenticationHandler$authenticatePayer$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = authenticationHandler$authenticatePayer$1.label;
        if (i11 == 0) {
            q.b(objAuthenticatePayer);
            GatewayAPI gatewayAPI = GatewayAPI.INSTANCE;
            Re.a aVarB = kVar.b();
            gatewayMap.set(KEY_SDK_APP_ID, aVarB.f6637c);
            gatewayMap.set(KEY_SDK_ENCRYPTED_DATA, aVarB.f6635a);
            gatewayMap.set(KEY_SDK_EPHEMERAL_PUBLIC_KEY, aVarB.f6639e);
            gatewayMap.set(KEY_SDK_REFERENCE_NUMBER, aVarB.f6638d);
            gatewayMap.set(KEY_SDK_TRANSACTION_ID, aVarB.f6636b);
            authenticationHandler$authenticatePayer$1.L$0 = this;
            authenticationHandler$authenticatePayer$1.label = 1;
            objAuthenticatePayer = gatewayAPI.authenticatePayer(session, str, gatewayMap, authenticationHandler$authenticatePayer$1);
            if (objAuthenticatePayer == coroutineSingletons) {
                return coroutineSingletons;
            }
            authenticationHandler = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            authenticationHandler = (AuthenticationHandler) authenticationHandler$authenticatePayer$1.L$0;
            q.b(objAuthenticatePayer);
        }
        return authenticationHandler.handleAPIResponse$gateway_android_release((GatewayMap) objAuthenticatePayer);
    }

    @NotNull
    public final k build3DSTransaction$gateway_android_release(@NotNull GatewayMap iaData) {
        Intrinsics.checkNotNullParameter(iaData, "iaData");
        B b10 = service.b(getString(iaData, KEY_3DS2_DIRECTORY_SERVER_ID), getString(iaData, KEY_3DS2_MESSAGE_VERSION));
        Intrinsics.checkNotNullExpressionValue(b10, "createTransaction(...)");
        return b10;
    }

    @Nullable
    public final Object finishChallenge$gateway_android_release(@NotNull GatewayMap gatewayMap, @NotNull b<? super Unit> bVar) throws AuthenticationError.InvalidChallengeCompletionURL {
        String string = getString(gatewayMap, KEY_SDK_CALLBACK_URL);
        if (!URLUtil.isValidUrl(string)) {
            throw new AuthenticationError.InvalidChallengeCompletionURL(string);
        }
        Object objChallengeComplete$gateway_android_release = GatewayAPI.INSTANCE.challengeComplete$gateway_android_release(string, bVar);
        return objChallengeComplete$gateway_android_release == CoroutineSingletons.COROUTINE_SUSPENDED ? objChallengeComplete$gateway_android_release : Unit.f31176a;
    }

    public final boolean getInitialized$gateway_android_release() {
        return initialized;
    }

    @NotNull
    public final j getService$gateway_android_release() {
        return service;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public final GatewayMap handleAPIResponse$gateway_android_release(@NotNull GatewayMap response) throws AuthenticationError.RecommendationAbandonOrder, AuthenticationError.RecommendationResubmitWithAlternativePaymentDetails, AuthenticationError.RecommendationDoNotProceed, AuthenticationError.RecommendationUnknown {
        Intrinsics.checkNotNullParameter(response, "response");
        String string = getString(response, KEY_AUTHENTICATION_STATUS);
        String string2 = getString(response, KEY_GATEWAY_RECOMMENDATION);
        switch (string2.hashCode()) {
            case -397544557:
                if (string2.equals("DO_NOT_PROCEED_ABANDON_ORDER")) {
                    throw new AuthenticationError.RecommendationAbandonOrder("Authentication Rejected");
                }
                break;
            case 69679570:
                if (string2.equals("RESUBMIT_WITH_ALTERNATIVE_PAYMENT_DETAILS")) {
                    throw new AuthenticationError.RecommendationResubmitWithAlternativePaymentDetails("Transaction filtering rules require 3DS on this transaction. The card does not support 3DS or payer authentication was not successful");
                }
                break;
            case 408463502:
                if (string2.equals("PROCEED")) {
                    String strL = StringsKt.L(string, "AUTHENTICATION_");
                    switch (strL.hashCode()) {
                        case -1863356404:
                            if (strL.equals("ATTEMPTED")) {
                                return null;
                            }
                            return response;
                        case -248539494:
                            if (strL.equals("SUCCESSFUL")) {
                                return null;
                            }
                            return response;
                        case 35394935:
                            strL.equals("PENDING");
                            return response;
                        case 854821378:
                            if (strL.equals("NOT_SUPPORTED")) {
                                return null;
                            }
                            return response;
                        case 2058813407:
                            if (strL.equals("EXEMPT")) {
                                return null;
                            }
                            return response;
                        default:
                            return response;
                    }
                }
                break;
            case 2147092814:
                if (string2.equals("DO_NOT_PROCEED")) {
                    throw new AuthenticationError.RecommendationDoNotProceed("Authentication not supported");
                }
                break;
        }
        throw new AuthenticationError.RecommendationUnknown("Unknown recommendation ".concat(string2));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Nullable
    public final Object initialize$gateway_android_release(@NotNull Application application, @NotNull f fVar, @NotNull b<? super Unit> bVar) {
        AuthenticationHandler$initialize$1 authenticationHandler$initialize$1;
        if (bVar instanceof AuthenticationHandler$initialize$1) {
            authenticationHandler$initialize$1 = (AuthenticationHandler$initialize$1) bVar;
            int i10 = authenticationHandler$initialize$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                authenticationHandler$initialize$1.label = i10 - Integer.MIN_VALUE;
            } else {
                authenticationHandler$initialize$1 = new AuthenticationHandler$initialize$1(this, bVar);
            }
        } else {
            authenticationHandler$initialize$1 = new AuthenticationHandler$initialize$1(this, bVar);
        }
        AuthenticationHandler$initialize$1 authenticationHandler$initialize$2 = authenticationHandler$initialize$1;
        Object obj = authenticationHandler$initialize$2.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = authenticationHandler$initialize$2.label;
        if (i11 == 0) {
            q.b(obj);
            if (initialized) {
                return Unit.f31176a;
            }
            Re.e eVar = new Re.e();
            for (Re.f fVar2 : p.g(new Re.f(QA_EMULATOR_DS_ID, null, QA_EMULATOR_PUBLIC_KEY, EMULATOR_CA_CERT, null), new Re.f(MTF_EMULATOR_DS_ID, null, MTF_EMULATOR_PUBLIC_KEY, EMULATOR_CA_CERT, null), new Re.f(PROD_EMULATOR_DS_ID, null, PROD_EMULATOR_PUBLIC_KEY, EMULATOR_CA_CERT, null), new Re.f(MI_SANDBOX_DS_ID, null, MI_SANDBOX_PUBLIC_KEY, MI_SANDBOX_CA_CERT, null))) {
                eVar.f6645b.put(fVar2.f6646a, fVar2);
            }
            j jVar = service;
            authenticationHandler$initialize$2.L$0 = this;
            authenticationHandler$initialize$2.label = 1;
            if (suspendInitialize$gateway_android_release(jVar, application, eVar, fVar, authenticationHandler$initialize$2) == obj2) {
                return obj2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
        }
        initialized = true;
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public final Object initiateAuthentication$gateway_android_release(@NotNull Session session, @NotNull String str, @NotNull b<? super GatewayMap> bVar) {
        AuthenticationHandler$initiateAuthentication$1 authenticationHandler$initiateAuthentication$1;
        AuthenticationHandler authenticationHandler;
        if (bVar instanceof AuthenticationHandler$initiateAuthentication$1) {
            authenticationHandler$initiateAuthentication$1 = (AuthenticationHandler$initiateAuthentication$1) bVar;
            int i10 = authenticationHandler$initiateAuthentication$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                authenticationHandler$initiateAuthentication$1.label = i10 - Integer.MIN_VALUE;
            } else {
                authenticationHandler$initiateAuthentication$1 = new AuthenticationHandler$initiateAuthentication$1(this, bVar);
            }
        } else {
            authenticationHandler$initiateAuthentication$1 = new AuthenticationHandler$initiateAuthentication$1(this, bVar);
        }
        AuthenticationHandler$initiateAuthentication$1 authenticationHandler$initiateAuthentication$2 = authenticationHandler$initiateAuthentication$1;
        Object objInitiateAuthentication$default = authenticationHandler$initiateAuthentication$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = authenticationHandler$initiateAuthentication$2.label;
        if (i11 == 0) {
            q.b(objInitiateAuthentication$default);
            GatewayAPI gatewayAPI = GatewayAPI.INSTANCE;
            authenticationHandler$initiateAuthentication$2.L$0 = this;
            authenticationHandler$initiateAuthentication$2.label = 1;
            objInitiateAuthentication$default = GatewayAPI.initiateAuthentication$default(gatewayAPI, session, str, null, authenticationHandler$initiateAuthentication$2, 4, null);
            if (objInitiateAuthentication$default == coroutineSingletons) {
                return coroutineSingletons;
            }
            authenticationHandler = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            authenticationHandler = (AuthenticationHandler) authenticationHandler$initiateAuthentication$2.L$0;
            q.b(objInitiateAuthentication$default);
        }
        return authenticationHandler.handleAPIResponse$gateway_android_release((GatewayMap) objInitiateAuthentication$default);
    }

    @Nullable
    public final Object performChallenge$gateway_android_release(@NotNull Activity activity, @NotNull k kVar, @NotNull GatewayMap gatewayMap, @NotNull b<? super d> bVar) {
        Re.b bVar2 = new Re.b();
        AuthenticationHandler authenticationHandler = INSTANCE;
        bVar2.f6641b = authenticationHandler.getString(gatewayMap, KEY_3DS2_ACS_REFERENCE);
        bVar2.f6642c = authenticationHandler.getString(gatewayMap, KEY_3DS2_CHALLENGE_SIGNED_CONTENT);
        bVar2.f6643d = authenticationHandler.getString(gatewayMap, KEY_3DS2_ACS_TRANSACTION_ID);
        bVar2.f6640a = authenticationHandler.getString(gatewayMap, KEY_3DS2_SERVER_TRANSACTION_ID);
        return suspendDoChallenge$gateway_android_release(kVar, activity, bVar2, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, bVar);
    }

    public final void setService$gateway_android_release(@NotNull j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<set-?>");
        service = jVar;
    }

    @Nullable
    public final Object suspendDoChallenge$gateway_android_release(@NotNull k kVar, @NotNull Activity activity, @NotNull Re.b bVar, int i10, @NotNull b<? super d> bVar2) {
        return C3279g.h(CoroutineWrapper.INSTANCE.getDispatchers().main(), new AuthenticationHandler$suspendDoChallenge$2(kVar, activity, bVar, i10, null), bVar2);
    }

    @Nullable
    public final Object suspendInitialize$gateway_android_release(@NotNull j jVar, @NotNull Application application, @NotNull Re.e eVar, @NotNull f fVar, @NotNull b<? super Unit> bVar) {
        Object objH = C3279g.h(CoroutineWrapper.INSTANCE.getDispatchers().main(), new AuthenticationHandler$suspendInitialize$2(application, jVar, eVar, fVar, null), bVar);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f31176a;
    }
}
