package com.usdk.android;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import com.citymarket.nuevaapp.R;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.mastercard.gateway.android.sdk.AuthenticationHandler$suspendDoChallenge$2$1$1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class B implements Re.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f26025a = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Re.f f26026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MessageVersion f26027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public UsdkThreeDS2ServiceImpl f26028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public P f26029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public O f26030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o0 f26031g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C2673u f26032h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Context f26033i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f26034j;

    public class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Re.c f26035a;

        public a(Re.c cVar) {
            this.f26035a = cVar;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Re.d dVar;
            if ("checkState".equals(intent.getAction())) {
                return;
            }
            TransactionResult transactionResultValueOf = TransactionResult.valueOf(intent.getStringExtra("result"));
            TransactionResult transactionResult = TransactionResult.AUTHENTICATED;
            Re.c cVar = this.f26035a;
            B b10 = B.this;
            if (transactionResultValueOf != transactionResult) {
                if (transactionResultValueOf == TransactionResult.NOT_AUTHENTICATED) {
                    dVar = new Re.d(b10.f26025a, TransactionStatus.NOT_AUTHENTICATED.getValue());
                } else if (transactionResultValueOf == TransactionResult.CANCELLED) {
                    cVar.cancelled();
                } else if (transactionResultValueOf == TransactionResult.PROTOCOL_ERROR) {
                    String stringExtra = intent.getStringExtra("error_code");
                    String stringExtra2 = intent.getStringExtra("error_component");
                    String stringExtra3 = intent.getStringExtra("msg");
                    String stringExtra4 = intent.getStringExtra("detail");
                    cVar.protocolError(new Re.h(b10.f26025a, MessageVersion.V2_1_0.equals(b10.f26027c) ? new Re.g(b10.f26025a, stringExtra, stringExtra3, stringExtra4) : new Re.g(stringExtra, stringExtra2, stringExtra3, stringExtra4, intent.getStringExtra("error_message_type"), b10.f26027c.getValue())));
                } else if (transactionResultValueOf == TransactionResult.RUNTIME_ERROR) {
                    cVar.runtimeError(new Re.i(intent.getStringExtra("error_code"), intent.getStringExtra("msg")));
                } else if (transactionResultValueOf == TransactionResult.TIMEOUT) {
                    cVar.timedout();
                }
                C2661h.j();
                p112h1.a.a(context).d(this);
                b10.f26033i = null;
                b10.f26025a = null;
                b10.f26026b = null;
                b10.f26028d = null;
                b10.f26029e = null;
                b10.f26030f = null;
                b10.f26027c = null;
                b10.f26031g = null;
                b10.f26032h = null;
            }
            dVar = new Re.d(b10.f26025a, TransactionStatus.AUTHENTICATED.getValue());
            cVar.completed(dVar);
            C2661h.j();
            p112h1.a.a(context).d(this);
            b10.f26033i = null;
            b10.f26025a = null;
            b10.f26026b = null;
            b10.f26028d = null;
            b10.f26029e = null;
            b10.f26030f = null;
            b10.f26027c = null;
            b10.f26031g = null;
            b10.f26032h = null;
        }
    }

    public B(Re.f fVar, UsdkThreeDS2ServiceImpl usdkThreeDS2ServiceImpl, String str, boolean z10) {
        this.f26033i = usdkThreeDS2ServiceImpl.f26118f;
        this.f26034j = z10;
        this.f26026b = fVar;
        this.f26028d = usdkThreeDS2ServiceImpl;
        try {
            new C2657d();
            this.f26029e = C2657d.i();
            this.f26027c = (MessageVersion) r0.a(MessageVersion.class, str);
            ((Attribute) usdkThreeDS2ServiceImpl.f26116d.f26122a.get("C018")).f26020d = new Attribute.Value(this.f26025a);
            o0.b bVar = new o0.b(usdkThreeDS2ServiceImpl.f26116d);
            bVar.f26256b = new ArrayList();
            bVar.f26257c = new ArrayList();
            ArrayList arrayList = bVar.f26256b;
            X x10 = bVar.f26255a;
            arrayList.addAll(x10.f26122a.values());
            bVar.f26257c.addAll(x10.f26123b.values());
            this.f26031g = new o0(bVar.f26256b, bVar.f26257c);
            if (z10) {
                return;
            }
            final UsdkUsageCounter usdkUsageCounter = new UsdkUsageCounter();
            UsdkUsageCounter.a(this.f26033i, "createTransactionMethod", new UsdkUsageCounter.CreateTransactionEvent(System.currentTimeMillis(), fVar.f6646a, str, this.f26025a), new TypeToken<List<UsdkUsageCounter.CreateTransactionEvent>>() { // from class: com.usdk.android.UsdkUsageCounter.3
                public AnonymousClass3() {
                }
            });
        } catch (Exception e10) {
            Error error = Error.DEVICE_INFORMATION_ENCRYPTION_FAILURE;
            throw new Se.d(error.getDescription(), error.getCode(), e10);
        }
    }

    @Override // Re.k
    public final void a(Activity activity, Re.b bVar, AuthenticationHandler$suspendDoChallenge$2$1$1 authenticationHandler$suspendDoChallenge$2$1$1, int i10) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        int i11;
        String str = a0.f26127a;
        try {
            TypedValue typedValue = new TypedValue();
            activity.getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true);
            numValueOf = Integer.valueOf(r0.a.b.a(activity, typedValue.resourceId));
        } catch (Exception unused) {
            Log.w("h0", "Can't get default colorPrimary");
            numValueOf = null;
        }
        try {
            TypedValue typedValue2 = new TypedValue();
            if (activity instanceof p158k.d) {
                ((p158k.d) activity).getSupportActionBar().e().getTheme().resolveAttribute(android.R.attr.textColorPrimary, typedValue2, true);
                i11 = typedValue2.resourceId;
            } else {
                activity.getActionBar().getThemedContext().getTheme().resolveAttribute(android.R.attr.textColorPrimary, typedValue2, true);
                i11 = typedValue2.resourceId;
            }
            numValueOf2 = Integer.valueOf(r0.a.b.a(activity, i11));
        } catch (Exception unused2) {
            Log.w("h0", "Can't get default actionBarTitleTextColor");
            numValueOf2 = null;
        }
        try {
            TypedValue typedValue3 = new TypedValue();
            activity.getTheme().resolveAttribute(android.R.attr.statusBarColor, typedValue3, true);
            numValueOf3 = Integer.valueOf(r0.a.b.a(activity, typedValue3.resourceId));
        } catch (Exception unused3) {
            Log.w("h0", "Can't get default statusBarColor");
            numValueOf3 = null;
        }
        MessageVersion messageVersion = this.f26027c;
        if (messageVersion == MessageVersion.V2_2_0 && this.f26025a == null) {
            throw new Se.d("Transaction has been closed", Error.GENERIC_SDK_ERROR.getCode(), null);
        }
        if (activity == null) {
            throw new Se.a("'currentActivity' parameter can not be null", null);
        }
        if (bVar == null) {
            throw new Se.a("'challengeParameters' parameter can not be null", null);
        }
        if (MessageVersion.V2_1_0 != messageVersion && !TextUtils.isEmpty(null)) {
            try {
                Uri.parse(null);
            } catch (Exception e10) {
                throw new Se.a("'threeDSRequestorAppURL' challenge parameter is in invalid format", e10);
            }
        }
        if (TextUtils.isEmpty(bVar.f6640a)) {
            throw new Se.a("'threeDSServerTransactionID' challenge parameter can not be null", null);
        }
        if (TextUtils.isEmpty(bVar.f6641b)) {
            throw new Se.a("'acsRefNumber' challenge parameter can not be null", null);
        }
        if (TextUtils.isEmpty(bVar.f6642c)) {
            throw new Se.a("'acsSignedContent' challenge parameter can not be null", null);
        }
        if (TextUtils.isEmpty(bVar.f6643d)) {
            throw new Se.a("'acsTransactionID' challenge parameter can not be null", null);
        }
        if (i10 < 5) {
            throw new Se.a("Timeout interval of less than 5 minutes", null);
        }
        long millis = TimeUnit.MINUTES.toMillis(i10) + System.currentTimeMillis();
        try {
            this.f26028d.f26114b.a("com.usdk.demo.demo_group", "acs_signed_content_verifying_key");
            O oA = O.a(activity, new C2657d().b(bVar.f6642c, this.f26026b.f6649d.getBytes()));
            this.f26030f = oA;
            String str2 = oA.f26099b;
            String str3 = new String(this.f26029e.f26101a);
            Gson gson = a0.f26128b;
            if (!((Map) gson.fromJson(str2, new TypeToken<Map<String, String>>(this) { // from class: com.usdk.android.TransactionImpl$b
            }.getType())).equals((Map) gson.fromJson(str3, new TypeToken<Map<String, String>>(this) { // from class: com.usdk.android.TransactionImpl$c
            }.getType()))) {
                Log.d("TransactionImpl", "Incorrect SdkEphemPubKey received: " + this.f26030f.f26099b);
                Log.d("TransactionImpl", "Incorrect Public Key received: ".concat(new String(this.f26029e.f26101a)));
                authenticationHandler$suspendDoChallenge$2$1$1.runtimeError(new Re.i(Error.GENERIC_SDK_ERROR.getCode(), activity.getString(R.string.invlid_payload_parameter, "sdkEphemPubKey")));
                return;
            }
            if (!this.f26034j) {
                final UsdkUsageCounter usdkUsageCounter = new UsdkUsageCounter();
                UsdkUsageCounter.a(this.f26033i, "doChallengeMethod", new UsdkUsageCounter.DoChallengeEvent(System.currentTimeMillis(), this.f26025a, bVar.f6641b, bVar.f6643d, bVar.f6640a, this.f26030f.f26100c), new TypeToken<List<UsdkUsageCounter.DoChallengeEvent>>() { // from class: com.usdk.android.UsdkUsageCounter.5
                    public AnonymousClass5() {
                    }
                });
            }
            a aVar = new a(authenticationHandler$suspendDoChallenge$2$1$1);
            p112h1.a.a(activity).b(aVar, new IntentFilter("challengesFinished"));
            p112h1.a.a(activity).b(aVar, new IntentFilter("checkState"));
            L l9 = new L();
            l9.f26072a = bVar;
            l9.f26073b = this.f26025a;
            UsdkThreeDS2ServiceImpl usdkThreeDS2ServiceImpl = this.f26028d;
            l9.f26074c = usdkThreeDS2ServiceImpl.f26115c;
            l9.f26075d = millis;
            l9.f26076e = this.f26029e;
            O o10 = this.f26030f;
            l9.f26079h = o10.f26098a;
            l9.f26080i = o10.f26100c;
            l9.f26085n = this.f26027c;
            l9.f26087p = numValueOf;
            l9.f26088q = numValueOf2;
            l9.f26089r = numValueOf3;
            usdkThreeDS2ServiceImpl.f26114b.a("com.usdk.demo.demo_group", "screen_protection_key");
            l9.f26084m = true;
            k0 k0Var = new k0(activity, l9);
            Log.d("h", "Challenging has been started");
            k0Var.f26185b.runOnUiThread(new Z(k0Var));
            C2661h.j();
            C2670q.a(l0.a(k0Var.f26189f), k0Var.f26188e);
        } catch (Exception e11) {
            Log.e("TransactionImpl", "AcsSignedContent#verifyAndBuild failed", e11);
            authenticationHandler$suspendDoChallenge$2$1$1.runtimeError(new Re.i(Error.GENERIC_SDK_ERROR.getCode(), e11.getMessage()));
        }
    }

    @Override // Re.k
    public final Re.a b() {
        ScaData scaDataA;
        ScaDeviceInfo scaDeviceInfo;
        if (this.f26027c == MessageVersion.V2_2_0 && this.f26025a == null) {
            throw new Se.d("Transaction has been closed", Error.GENERIC_SDK_ERROR.getCode(), null);
        }
        C2673u c2673u = this.f26032h;
        if (c2673u != null && (scaDataA = c2673u.a()) != null) {
            if (scaDataA.getMethods().contains("DEVICE_COOKIE")) {
                scaDeviceInfo = new ScaDeviceInfo();
                scaDeviceInfo.setDeviceCookie(scaDataA.getDeviceCookie());
                final UsdkUsageCounter usdkUsageCounter = new UsdkUsageCounter();
                UsdkUsageCounter.a(this.f26033i, "sca.deviceCookieSent", new UsdkUsageCounter.DeviceCookieEvent(System.currentTimeMillis(), this.f26025a, scaDataA.getIssuerId(), scaDataA.getAcsReferenceNumber()), new TypeToken<List<UsdkUsageCounter.DeviceCookieEvent>>() { // from class: com.usdk.android.UsdkUsageCounter.8
                    public AnonymousClass8() {
                    }
                });
            } else {
                scaDeviceInfo = null;
            }
            if (scaDataA.getMethods().contains("USDK_PROMPT_TEXT")) {
                if (scaDeviceInfo == null) {
                    scaDeviceInfo = new ScaDeviceInfo();
                }
                this.f26032h.getClass();
                this.f26032h.getClass();
                scaDeviceInfo.setUsdkPrompt(null, null);
            }
            if (scaDataA.getMethods().contains("USDK_PROMPT_LOCAL_BIO_AUTH")) {
                if (scaDeviceInfo == null) {
                    scaDeviceInfo = new ScaDeviceInfo();
                }
                this.f26032h.getClass();
                scaDeviceInfo.setLocalBioAuth(null);
            }
            if (scaDeviceInfo != null) {
                this.f26031g.f26254c = scaDeviceInfo;
            }
        }
        try {
            String string = this.f26031g.toString();
            if (!this.f26034j) {
                final UsdkUsageCounter usdkUsageCounter2 = new UsdkUsageCounter();
                UsdkUsageCounter.a(this.f26033i, "getAuthenticationRequestParametersMethod", new UsdkUsageCounter.GetAuthenticationRequestParametersEvent(System.currentTimeMillis(), this.f26025a), new TypeToken<List<UsdkUsageCounter.GetAuthenticationRequestParametersEvent>>() { // from class: com.usdk.android.UsdkUsageCounter.4
                    public AnonymousClass4() {
                    }
                });
            }
            try {
                String str = this.f26025a;
                C2657d c2657d = new C2657d();
                Re.f fVar = this.f26026b;
                return new Re.a(str, c2657d.a(string, fVar.f6646a, fVar.f6647b, fVar.f6648c.getBytes(), this.f26029e.f26102b), new String(this.f26029e.f26101a), this.f26028d.f26113a, "3DS_LOA_SDK_MSIG_020200_00790", this.f26027c.getValue());
            } catch (Exception e10) {
                Log.e("TransactionImpl", "Failed to encrypt device info!", e10);
                throw new Se.d(this.f26028d.f26118f.getString(R.string.encrypting_device_data_error_msg), Error.DEVICE_INFORMATION_ENCRYPTION_FAILURE.getCode(), null);
            }
        } catch (Exception unused) {
            throw new Se.d(this.f26028d.f26118f.getString(R.string.formatting_device_data_error_msg), Error.GENERIC_SDK_ERROR.getCode(), null);
        }
    }
}
