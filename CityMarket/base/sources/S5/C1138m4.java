package S5;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.C1739l3;
import com.google.android.gms.internal.measurement.C1928w6;
import com.google.android.gms.internal.measurement.C1945x6;
import com.google.android.gms.internal.measurement.V6;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.net.URL;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.m4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1138m4 extends AbstractC1174s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ R4 f7446e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1138m4(R4 r10, X3 x10) {
        super(x10);
        Objects.requireNonNull(r10);
        this.f7446e = r10;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x019a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0314  */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    @Override // S5.AbstractC1174s
    public final void a() {
        R4 r10;
        boolean z10;
        final C1161q c1161q;
        R4 r11;
        boolean z11;
        R4 r12 = this.f7446e;
        boolean zQ = r12.f7124a.f7578d.q(null, C1198v2.m1);
        final C1178s3 c1178s3 = r12.f7124a;
        if (zQ && (c1161q = c1178s3.f7596v) != null) {
            C3247p.h(c1161q);
            c1161q.g();
            C1178s3 c1178s4 = c1161q.f7124a;
            String strM = c1178s4.s().m();
            Boolean boolS = c1178s4.f7578d.s("google_analytics_adid_collection_enabled");
            boolean z12 = boolS == null || boolS.booleanValue();
            N2 n10 = c1178s4.f7580f;
            if (z12) {
                C1042a3 c1042a3 = c1178s4.f7579e;
                C1178s3.k(c1042a3);
                Pair pairK = c1042a3.k(strM);
                r11 = r12;
                if (((Boolean) pairK.second).booleanValue() || TextUtils.isEmpty((CharSequence) pairK.first)) {
                    C1178s3.m(n10);
                    n10.f7003n.a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
                } else {
                    W4 w10 = c1178s4.f7589o;
                    C1178s3.m(w10);
                    if (w10.k()) {
                        StringBuilder sb2 = new StringBuilder();
                        if (c1178s4.q().q()) {
                            R4 r13 = c1178s4.f7587m;
                            C1178s3.l(r13);
                            C1140n c1140nM = r13.m();
                            Bundle bundle = c1140nM != null ? c1140nM.f7449a : null;
                            if (bundle == null) {
                                int i10 = c1161q.f7531b;
                                c1161q.f7531b = i10 + 1;
                                z11 = i10 < 10;
                                C1178s3.m(n10);
                                StringBuilder sb3 = new StringBuilder(69);
                                sb3.append("Failed to retrieve DMA consent from the service, ");
                                n10.f7002m.b(Integer.valueOf(c1161q.f7531b), p246p8.a.h(i10 < 10 ? "Retrying." : "Skipping.", " retryCount", sb3));
                            } else {
                                C1945x6 c1945x6C = C1945x6.c(100, bundle);
                                sb2.append("&gcs=");
                                sb2.append(c1945x6C.g());
                                C1928w6 c1928w6D = C1928w6.d(100, bundle);
                                sb2.append("&dma=");
                                sb2.append(!Objects.equals(c1928w6D.f18444c, Boolean.FALSE) ? 1 : 0);
                                String str = c1928w6D.f18445d;
                                if (!TextUtils.isEmpty(str)) {
                                    sb2.append("&dma_cps=");
                                    sb2.append(str);
                                }
                                int i11 = !Objects.equals(C1928w6.e(bundle), Boolean.TRUE) ? 1 : 0;
                                sb2.append("&npa=");
                                sb2.append(i11);
                                C1178s3.m(n10);
                                n10.f7003n.b(sb2, "Consent query parameters to Bow");
                            }
                            if (z11) {
                                r11.f7073o.b(2000L);
                                return;
                            }
                            return;
                        }
                        z6 z6Var = c1178s4.f7583i;
                        C1178s3.k(z6Var);
                        c1178s4.s().f7124a.f7578d.m();
                        URL urlE0 = z6Var.e0(c1042a3.f7204s.a() - 1, strM, (String) pairK.first, sb2.toString());
                        if (urlE0 != null) {
                            C1178s3.m(w10);
                            T4 t10 = new T4() { // from class: S5.p
                                /* JADX WARN: Code duplicated, block: B:10:0x0021  */
                                @Override // S5.T4
                                public final void a(int i12, Throwable th, byte[] bArr) {
                                    N2 n11;
                                    int i13 = i12;
                                    C1161q c1161q2 = c1161q;
                                    if (i13 == 200 || i13 == 204) {
                                        if (th == null) {
                                            C1178s3 c1178s5 = c1161q2.f7124a;
                                            C1042a3 c1042a4 = c1178s5.f7579e;
                                            z6 z6Var2 = c1178s5.f7583i;
                                            C1178s3.k(c1042a4);
                                            c1042a4.f7203r.a(true);
                                            n11 = c1178s5.f7580f;
                                            if (bArr != null || bArr.length == 0) {
                                                C1178s3.m(n11);
                                                n11.f7002m.a("Deferred Deep Link response empty.");
                                                return;
                                            }
                                            try {
                                                JSONObject jSONObject = new JSONObject(new String(bArr));
                                                String strOptString = jSONObject.optString("deeplink", "");
                                                if (TextUtils.isEmpty(strOptString)) {
                                                    C1178s3.m(n11);
                                                    n11.f7002m.a("Deferred Deep Link is empty.");
                                                    return;
                                                }
                                                String strOptString2 = jSONObject.optString("gclid", "");
                                                String strOptString3 = jSONObject.optString("gbraid", "");
                                                String strOptString4 = jSONObject.optString("gad_source", "");
                                                double dOptDouble = jSONObject.optDouble(Constants.TIMESTAMP, 0.0d);
                                                Bundle bundle2 = new Bundle();
                                                C1178s3.k(z6Var2);
                                                boolean zF0 = z6Var2.f0(strOptString);
                                                C1133m c1133m = c1178s5.f7578d;
                                                if (!zF0) {
                                                    C1178s3.m(n11);
                                                    n11.f6998i.d("Deferred Deep Link validation failed. gclid, gbraid, deep link", strOptString2, strOptString3, strOptString);
                                                    C1739l3.a();
                                                    if (c1133m.q(null, C1198v2.f7671E0) && z6.E(c1178s5.s().m())) {
                                                        z6Var2.m0(bundle2, Uri.parse(strOptString), false);
                                                        bundle2.putString("_cis", "ddp");
                                                        R4 r14 = c1178s5.f7587m;
                                                        C1178s3.l(r14);
                                                        r14.r("auto", "_cmp", bundle2);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                if (!TextUtils.isEmpty(strOptString3)) {
                                                    bundle2.putString("gbraid", strOptString3);
                                                }
                                                if (!TextUtils.isEmpty(strOptString4)) {
                                                    bundle2.putString("gad_source", strOptString4);
                                                }
                                                bundle2.putString("gclid", strOptString2);
                                                bundle2.putString("_cis", "ddp");
                                                C1739l3.a();
                                                if (c1133m.q(null, C1198v2.f7671E0) && z6.E(c1178s5.s().m())) {
                                                    z6Var2.m0(bundle2, Uri.parse(strOptString), true);
                                                }
                                                R4 r15 = c1178s5.f7587m;
                                                C1178s3.l(r15);
                                                r15.r("auto", "_cmp", bundle2);
                                                z6Var2.g0(strOptString, dOptDouble);
                                                return;
                                            } catch (JSONException e10) {
                                                N2 n12 = c1178s5.f7580f;
                                                C1178s3.m(n12);
                                                n12.f6995f.b(e10, "Failed to parse the Deferred Deep Link response. exception");
                                                return;
                                            }
                                        }
                                    } else if (i13 == 304) {
                                        i13 = 304;
                                        if (th == null) {
                                            C1178s3 c1178s6 = c1161q2.f7124a;
                                            C1042a3 c1042a5 = c1178s6.f7579e;
                                            z6 z6Var3 = c1178s6.f7583i;
                                            C1178s3.k(c1042a5);
                                            c1042a5.f7203r.a(true);
                                            n11 = c1178s6.f7580f;
                                            if (bArr != null) {
                                            }
                                            C1178s3.m(n11);
                                            n11.f7002m.a("Deferred Deep Link response empty.");
                                            return;
                                        }
                                    }
                                    N2 n13 = c1161q2.f7124a.f7580f;
                                    C1178s3.m(n13);
                                    n13.f6998i.c(Integer.valueOf(i13), th, "Network Request for Deferred Deep Link failed. response, exception");
                                }
                            };
                            w10.i();
                            V6 v10 = w10.f7124a.f7581g;
                            C1178s3.m(v10);
                            v10.t(new V4(w10, strM, urlE0, null, null, t10));
                        }
                    } else {
                        C1178s3.m(n10);
                        n10.f6998i.a("Network is not available for Deferred Deep Link request. Skipping");
                    }
                }
            } else {
                r11 = r12;
                C1178s3.m(n10);
                n10.f7003n.a("ADID collection is disabled from Manifest. Skipping");
            }
            z11 = false;
            if (z11) {
                r11.f7073o.b(2000L);
                return;
            }
            return;
        }
        V6 v11 = c1178s3.f7581g;
        C1178s3.m(v11);
        v11.g();
        W4 w11 = c1178s3.f7589o;
        C1178s3.m(w11);
        C1178s3.m(w11);
        String strM2 = c1178s3.s().m();
        Boolean boolS2 = c1178s3.f7578d.s("google_analytics_adid_collection_enabled");
        boolean z13 = boolS2 == null || boolS2.booleanValue();
        N2 n11 = c1178s3.f7580f;
        if (z13) {
            C1042a3 c1042a4 = c1178s3.f7579e;
            C1178s3.k(c1042a4);
            Pair pairK2 = c1042a4.k(strM2);
            r10 = r12;
            if (((Boolean) pairK2.second).booleanValue() || TextUtils.isEmpty((CharSequence) pairK2.first)) {
                C1178s3.m(n11);
                n11.f7003n.a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            } else {
                C1178s3.m(w11);
                if (w11.k()) {
                    StringBuilder sb4 = new StringBuilder();
                    if (c1178s3.q().q()) {
                        R4 r14 = c1178s3.f7587m;
                        C1178s3.l(r14);
                        C1140n c1140nM2 = r14.m();
                        Bundle bundle2 = c1140nM2 != null ? c1140nM2.f7449a : null;
                        if (bundle2 == null) {
                            int i12 = c1178s3.f7571C;
                            c1178s3.f7571C = i12 + 1;
                            z10 = i12 < 10;
                            C1178s3.m(n11);
                            StringBuilder sb5 = new StringBuilder(69);
                            sb5.append("Failed to retrieve DMA consent from the service, ");
                            n11.f7002m.b(Integer.valueOf(c1178s3.f7571C), p246p8.a.h(i12 < 10 ? "Retrying." : "Skipping.", " retryCount", sb5));
                        } else {
                            C1945x6 c1945x6C2 = C1945x6.c(100, bundle2);
                            sb4.append("&gcs=");
                            sb4.append(c1945x6C2.g());
                            C1928w6 c1928w6D2 = C1928w6.d(100, bundle2);
                            sb4.append("&dma=");
                            sb4.append(!Objects.equals(c1928w6D2.f18444c, Boolean.FALSE) ? 1 : 0);
                            String str2 = c1928w6D2.f18445d;
                            if (!TextUtils.isEmpty(str2)) {
                                sb4.append("&dma_cps=");
                                sb4.append(str2);
                            }
                            int i13 = !Objects.equals(C1928w6.e(bundle2), Boolean.TRUE) ? 1 : 0;
                            sb4.append("&npa=");
                            sb4.append(i13);
                            C1178s3.m(n11);
                            n11.f7003n.b(sb4, "Consent query parameters to Bow");
                        }
                        if (z10) {
                            r10.f7073o.b(2000L);
                        }
                    }
                    z6 z6Var2 = c1178s3.f7583i;
                    C1178s3.k(z6Var2);
                    c1178s3.s().f7124a.f7578d.m();
                    URL urlE1 = z6Var2.e0(c1042a4.f7204s.a() - 1, strM2, (String) pairK2.first, sb4.toString());
                    if (urlE1 != null) {
                        C1178s3.m(w11);
                        T4 t11 = new T4() { // from class: S5.r3
                            /* JADX WARN: Code duplicated, block: B:10:0x0023  */
                            @Override // S5.T4
                            public final void a(int i14, Throwable th, byte[] bArr) {
                                int i15 = i14;
                                C1178s3 c1178s5 = c1178s3;
                                N2 n12 = c1178s5.f7580f;
                                if (i15 == 200 || i15 == 204) {
                                    if (th == null) {
                                        C1042a3 c1042a5 = c1178s5.f7579e;
                                        C1178s3.k(c1042a5);
                                        c1042a5.f7203r.a(true);
                                        if (bArr != null || bArr.length == 0) {
                                            C1178s3.m(n12);
                                            n12.f7002m.a("Deferred Deep Link response empty.");
                                            return;
                                        }
                                        try {
                                            JSONObject jSONObject = new JSONObject(new String(bArr));
                                            String strOptString = jSONObject.optString("deeplink", "");
                                            if (TextUtils.isEmpty(strOptString)) {
                                                C1178s3.m(n12);
                                                n12.f7002m.a("Deferred Deep Link is empty.");
                                                return;
                                            }
                                            String strOptString2 = jSONObject.optString("gclid", "");
                                            String strOptString3 = jSONObject.optString("gbraid", "");
                                            String strOptString4 = jSONObject.optString("gad_source", "");
                                            double dOptDouble = jSONObject.optDouble(Constants.TIMESTAMP, 0.0d);
                                            Bundle bundle3 = new Bundle();
                                            z6 z6Var3 = c1178s5.f7583i;
                                            C1178s3.k(z6Var3);
                                            boolean zF0 = z6Var3.f0(strOptString);
                                            R4 r15 = c1178s5.f7587m;
                                            C1133m c1133m = c1178s5.f7578d;
                                            if (!zF0) {
                                                C1178s3.m(n12);
                                                n12.f6998i.d("Deferred Deep Link validation failed. gclid, gbraid, deep link", strOptString2, strOptString3, strOptString);
                                                C1739l3.a();
                                                if (c1133m.q(null, C1198v2.f7671E0) && z6.E(c1178s5.s().m())) {
                                                    z6Var3.m0(bundle3, Uri.parse(strOptString), false);
                                                    bundle3.putString("_cis", "ddp");
                                                    r15.r("auto", "_cmp", bundle3);
                                                    return;
                                                }
                                                return;
                                            }
                                            if (!TextUtils.isEmpty(strOptString3)) {
                                                bundle3.putString("gbraid", strOptString3);
                                            }
                                            if (!TextUtils.isEmpty(strOptString4)) {
                                                bundle3.putString("gad_source", strOptString4);
                                            }
                                            bundle3.putString("gclid", strOptString2);
                                            bundle3.putString("_cis", "ddp");
                                            C1739l3.a();
                                            if (c1133m.q(null, C1198v2.f7671E0) && z6.E(c1178s5.s().m())) {
                                                z6Var3.m0(bundle3, Uri.parse(strOptString), true);
                                            }
                                            r15.r("auto", "_cmp", bundle3);
                                            z6Var3.g0(strOptString, dOptDouble);
                                            return;
                                        } catch (JSONException e10) {
                                            C1178s3.m(n12);
                                            n12.f6995f.b(e10, "Failed to parse the Deferred Deep Link response. exception");
                                            return;
                                        }
                                    }
                                } else if (i15 == 304) {
                                    i15 = 304;
                                    if (th == null) {
                                        C1042a3 c1042a6 = c1178s5.f7579e;
                                        C1178s3.k(c1042a6);
                                        c1042a6.f7203r.a(true);
                                        if (bArr != null) {
                                        }
                                        C1178s3.m(n12);
                                        n12.f7002m.a("Deferred Deep Link response empty.");
                                        return;
                                    }
                                }
                                C1178s3.m(n12);
                                n12.f6998i.c(Integer.valueOf(i15), th, "Network Request for Deferred Deep Link failed. response, exception");
                            }
                        };
                        w11.i();
                        V6 v12 = w11.f7124a.f7581g;
                        C1178s3.m(v12);
                        v12.t(new V4(w11, strM2, urlE1, null, null, t11));
                    }
                } else {
                    C1178s3.m(n11);
                    n11.f6998i.a("Network is not available for Deferred Deep Link request. Skipping");
                }
            }
        } else {
            r10 = r12;
            C1178s3.m(n11);
            n11.f7003n.a("ADID collection is disabled from Manifest. Skipping");
        }
        z10 = false;
        if (z10) {
            r10.f7073o.b(2000L);
        }
    }
}
