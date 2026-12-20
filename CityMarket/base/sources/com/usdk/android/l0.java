package com.usdk.android;

import android.text.TextUtils;
import android.util.Log;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.medallia.digital.mobilesdk.BaseFormCommunicator;
import com.usdk_nimbusds.jose.JWEObject;
import com.usdk_nimbusds.jose.Payload;
import java.security.Security;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import javax.crypto.spec.SecretKeySpec;
import p107gc.AbstractC2722d3;
import p107gc.C2701a0;
import p107gc.C2703a2;
import p107gc.C2757j2;
import p107gc.J2;
import p107gc.V2;

/* JADX INFO: loaded from: classes3.dex */
final class l0 extends g0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("messageExtension")
    List<f0> f26228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("challengeCancel")
    String f26229g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("challengeDataEntry")
    String f26230h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SerializedName("challengeHTMLDataEntry")
    String f26231i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SerializedName("oobContinue")
    Object f26232j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @SerializedName("oobAppStatus")
    String f26233k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @SerializedName("resendChallenge")
    String f26234l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @SerializedName("challengeNoEntry")
    String f26235m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @SerializedName("threeDSRequestorAppURL")
    String f26236n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @SerializedName("whitelistingDataEntry")
    String f26237o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @SerializedName("sdkCounterStoA")
    String f26238p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public transient String f26239q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public transient L f26240r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public transient i0 f26241s;

    private l0() {
        this.f26182d = MessageType.C_REQ.getValue();
    }

    public static l0 a(L l9) {
        Re.b bVar = l9.f26072a;
        l0 l0Var = new l0();
        l0Var.f26240r = l9;
        l0Var.f26180b = bVar.f6640a;
        l0Var.f26183e = l9.f26085n.getValue();
        l0Var.f26239q = l9.f26080i;
        l0Var.f26181c = l9.f26073b;
        l0Var.f26238p = String.format(Locale.US, "%03d", Integer.valueOf(l9.f26077f));
        l0Var.f26179a = bVar.f6643d;
        if (MessageVersion.V2_1_0 != l9.f26085n && !TextUtils.isEmpty(null)) {
            l0Var.f26236n = null;
        }
        if (l9.f26085n.compareTo(MessageVersion.V2_2_0) == 0) {
            l0Var.f26241s = new i0();
        }
        return l0Var;
    }

    public final String b() {
        Log.d("o", "Encryption CReq was started");
        new C2657d();
        if (this.f26241s != null) {
            ArrayList arrayList = new ArrayList();
            this.f26228f = arrayList;
            i0 i0Var = this.f26241s;
            i0Var.getClass();
            f0 f0Var = new f0();
            f0Var.f("A000000802-004");
            f0Var.j("Bridging");
            f0Var.b();
            HashMap map = new HashMap();
            map.put("oobAppURLInd", HiAnalyticsConstant.KeyAndValue.NUMBER_01);
            map.put("oobContinue", i0Var.f26214a);
            map.put("oobAppStatus", i0Var.f26215b);
            HashMap map2 = new HashMap();
            map2.put("version", BaseFormCommunicator.DEFAULT_FONT_SCALE);
            map2.put("challengeData", map);
            f0Var.g(map2);
            arrayList.add(f0Var);
        }
        byte[] bytes = a0.f26128b.toJson(this).getBytes();
        byte[] bytes2 = this.f26240r.f26079h.getBytes();
        byte[] bArr = this.f26240r.f26076e.f26102b;
        String str = this.f26179a;
        try {
            C2701a0 c2701a0 = C2657d.f26166a;
            Security.insertProviderAt(c2701a0, 1);
            SecretKeySpec secretKeySpecF = C2657d.f(((V2) AbstractC2722d3.b(new String(bArr))).i(), ((V2) AbstractC2722d3.b(new String(bytes2))).j());
            byte[] encoded = secretKeySpecF.getEncoded();
            int length = secretKeySpecF.getEncoded().length / 2;
            byte[] bArr2 = new byte[length];
            System.arraycopy(encoded, 0, bArr2, 0, length);
            J2.a aVar = new J2.a(C2757j2.f28284i, C2657d.f26168c);
            aVar.f27800l = str;
            JWEObject jWEObject = new JWEObject(aVar.a(), new Payload(bytes));
            C2703a2 c2703a2 = new C2703a2(bArr2);
            c2703a2.f28875c.f27914d = c2701a0;
            jWEObject.c(c2703a2);
            String strE = jWEObject.e();
            C2657d.g();
            Log.d("o", "CReq was successfully encrypted. Result: " + strE);
            L l9 = this.f26240r;
            l9.f26077f = l9.f26077f + 1;
            return strE;
        } catch (Throwable th) {
            C2657d.g();
            throw th;
        }
    }
}
