package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.a0;
import com.medallia.digital.mobilesdk.c7;
import com.medallia.digital.mobilesdk.i8;
import com.medallia.digital.mobilesdk.n6;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class n5 {

    /* renamed from: b, reason: collision with root package name */
    private static n5 f23957b;

    /* renamed from: a, reason: collision with root package name */
    private ArrayList<String> f23958a;

    class a implements m6<e6> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ MDResultCallback f23959a;

        a(MDResultCallback mDResultCallback) {
            this.f23959a = mDResultCallback;
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(e6 e6Var) {
            n5.this.a(e6Var);
            MDResultCallback mDResultCallback = this.f23959a;
            if (mDResultCallback != null) {
                mDResultCallback.onSuccess();
            }
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
            if (f4Var != null) {
                z3.c(f4Var.getMessage());
            }
            MDResultCallback mDResultCallback = this.f23959a;
            if (mDResultCallback != null) {
                mDResultCallback.onSuccess();
            }
        }
    }

    class b implements n6.a {
        b() {
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(h6 h6Var) {
            z3.c((h6Var == null || h6Var.a() == null) ? "Can't fetch Configuration UUID (needed for OCQ UUID)" : h6Var.a().name());
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(j6 j6Var) {
            if (j6Var == null || j6Var.b() == null) {
                z3.b("Response is null - can't fetch OCQ UUID");
                return;
            }
            ConfigurationUUID createUUID = ModelFactory.getInstance().createUUID(j6Var.b());
            t0.c().a(createUUID);
            i8.b(i8.b.OCQ_UUID, createUUID.getOcqUuid());
            z3.e("OCQ UUID saved in storage");
        }
    }

    public static n5 a() {
        if (f23957b == null) {
            f23957b = new n5();
        }
        return f23957b;
    }

    private void b() {
        q4.h().a(new b());
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0118 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean d() {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean b10 = u8.b();
        boolean z13 = r4.f().a(c7.a.OCQ_USER_ID) != null;
        if (t0.c().a() != null) {
            if (t0.c().a().propertyConfiguration != null) {
                z10 = t0.c().a().propertyConfiguration.isOCQEnabled();
                if (z10) {
                    if (t0.c().a().propertyConfiguration.getOmniChannelRulesIds() == null || t0.c().a().propertyConfiguration.getOmniChannelRulesIds().isEmpty()) {
                        e1.a().a(a0.a.QuarantineRule);
                    } else {
                        this.f23958a = t0.c().a().propertyConfiguration.getOmniChannelRulesIds();
                        z11 = true;
                        if (t0.c().a().sdkConfiguration != null && t0.c().a().sdkConfiguration.getMedalliaDigitalBrain() != null) {
                            z12 = t0.c().a().sdkConfiguration.getMedalliaDigitalBrain().isTREV2Enabled();
                            z3.b("isOCQEnabled - isOCQEnabled: " + z10);
                            z3.b("isOCQEnabled - isTREV2: " + z12);
                            z3.b("isOCQEnabled - isUserIDSet: " + z13);
                            z3.b("isOCQEnabled - isOCQRulesExists: " + z11);
                            z3.b("isOCQEnabled - isNetWorkAvailable: " + b10);
                            return !z10 && z12 && z13 && z11 && b10;
                        }
                    }
                }
            } else {
                z10 = false;
            }
            z11 = false;
            if (t0.c().a().sdkConfiguration != null) {
                z12 = t0.c().a().sdkConfiguration.getMedalliaDigitalBrain().isTREV2Enabled();
                z3.b("isOCQEnabled - isOCQEnabled: " + z10);
                z3.b("isOCQEnabled - isTREV2: " + z12);
                z3.b("isOCQEnabled - isUserIDSet: " + z13);
                z3.b("isOCQEnabled - isOCQRulesExists: " + z11);
                z3.b("isOCQEnabled - isNetWorkAvailable: " + b10);
                if (z10) {
                }
            }
        } else {
            z10 = false;
            z11 = false;
        }
        z12 = false;
        z3.b("isOCQEnabled - isOCQEnabled: " + z10);
        z3.b("isOCQEnabled - isTREV2: " + z12);
        z3.b("isOCQEnabled - isUserIDSet: " + z13);
        z3.b("isOCQEnabled - isOCQRulesExists: " + z11);
        z3.b("isOCQEnabled - isNetWorkAvailable: " + b10);
        if (z10) {
        }
    }

    public JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rulesIds", new JSONArray(ModelFactory.getInstance().getStringArrayAsJsonString(this.f23958a)));
            jSONObject.put("cuid", r4.f().a(c7.a.OCQ_USER_ID));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
        return jSONObject;
    }

    void a(MDResultCallback mDResultCallback) {
        q4.h().a(c(), new a(mDResultCallback));
    }

    void b(MDResultCallback mDResultCallback) {
        if (d()) {
            z3.b("OCQ enabled");
            a(mDResultCallback);
        } else {
            z3.b("OCQ not enabled - can't validate rules");
            mDResultCallback.onSuccess();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(e6 e6Var) {
        if (e6Var != null && e6Var.d()) {
            ArrayList<f6> c10 = e6Var.c();
            e1 a10 = e1.a();
            a0.a aVar = a0.a.QuarantineRule;
            if (a10.c(aVar) > 0) {
                e1.a().a(aVar);
            }
            Iterator<f6> it = c10.iterator();
            while (it.hasNext()) {
                e1.a().b(it.next());
            }
            if (e6Var.b() != null) {
                i8.c(i8.b.C_UUID, e6Var.b());
            }
            if (e6Var.a() != null) {
                i8.b(i8.b.C_UUID, e6Var.a());
            }
        }
        if (t0.c() != null && t0.c().b() != null) {
            i8.b(i8.b.OCQ_UUID, t0.c().b().getOcqUuid());
        } else if (i8.b(i8.b.OCQ_UUID) == null && t0.c() != null && t0.c().b() == null) {
            b();
        }
        CollectorsInfrastructure.getInstance().isOCQRulesValidCollector.a(Boolean.TRUE);
    }
}
