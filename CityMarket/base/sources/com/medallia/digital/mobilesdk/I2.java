package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class I2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static I2 f23828b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<String> f23829a;

    public class a implements InterfaceC2532g3<Y2> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MDResultCallback f23830a;

        public a(MDResultCallback mDResultCallback) {
            this.f23830a = mDResultCallback;
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
            if (r10 != null) {
                J1.c(r10.getMessage());
            }
            MDResultCallback mDResultCallback = this.f23830a;
            if (mDResultCallback != null) {
                mDResultCallback.onSuccess();
            }
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Y2 y10) {
            I2.this.a(y10);
            MDResultCallback mDResultCallback = this.f23830a;
            if (mDResultCallback != null) {
                mDResultCallback.onSuccess();
            }
        }
    }

    public class b implements C2538h3.a {
        public b() {
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2502b3 c2502b3) {
            if (c2502b3 == null || c2502b3.a() == null) {
                J1.c("Can't fetch Configuration UUID (needed for OCQ UUID)");
            } else {
                J1.c(c2502b3.a().name());
            }
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2514d3 c2514d3) {
            if (c2514d3 == null || c2514d3.b() == null) {
                J1.b("Response is null - can't fetch OCQ UUID");
                return;
            }
            ConfigurationUUID configurationUUIDCreateUUID = ModelFactory.getInstance().createUUID(c2514d3.b());
            V.c().a(configurationUUIDCreateUUID);
            C2515d4.b(C2515d4.a.OCQ_UUID, configurationUUIDCreateUUID.getOcqUuid());
            J1.e("OCQ UUID saved in storage");
        }
    }

    public static I2 a() {
        if (f23828b == null) {
            f23828b = new I2();
        }
        return f23828b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Y2 y10) {
        if (y10 != null && y10.d()) {
            ArrayList<Z2> arrayListC = y10.c();
            C2541i0 c2541i0A = C2541i0.a();
            A.a aVar = A.a.QuarantineRule;
            if (c2541i0A.c(aVar) > 0) {
                C2541i0.a().a(aVar);
            }
            int size = arrayListC.size();
            int i10 = 0;
            while (i10 < size) {
                Z2 z10 = arrayListC.get(i10);
                i10++;
                C2541i0.a().b(z10);
            }
            if (y10.b() != null) {
                C2515d4.c(C2515d4.a.C_UUID, y10.b());
            }
            if (y10.a() != null) {
                C2515d4.b(C2515d4.a.C_UUID, y10.a());
            }
        }
        if (V.c() != null && V.c().b() != null) {
            C2515d4.b(C2515d4.a.OCQ_UUID, V.c().b().getOcqUuid());
        } else if (C2515d4.b(C2515d4.a.OCQ_UUID) == null && V.c() != null && V.c().b() == null) {
            b();
        }
        CollectorsInfrastructure.getInstance().isOCQRulesValidCollector.a(Boolean.TRUE);
    }

    private void b() {
        C2555k2.f().a(new b());
    }

    private boolean d() {
        boolean zIsOCQEnabled;
        boolean z10;
        boolean zB = r4.b();
        boolean z11 = C2561l2.c().a(C2638z3.a.OCQ_USER_ID) != null;
        if (V.c().a() == null || V.c().a().propertyConfiguration == null) {
            zIsOCQEnabled = false;
            z10 = false;
        } else {
            zIsOCQEnabled = V.c().a().propertyConfiguration.isOCQEnabled();
            if (!zIsOCQEnabled) {
                z10 = false;
            } else if (V.c().a().propertyConfiguration.getOmniChannelRulesIds() == null || V.c().a().propertyConfiguration.getOmniChannelRulesIds().isEmpty()) {
                C2541i0.a().a(A.a.QuarantineRule);
                z10 = false;
            } else {
                this.f23829a = V.c().a().propertyConfiguration.getOmniChannelRulesIds();
                z10 = true;
            }
        }
        J1.b("isOCQEnabled - isOCQEnabled: " + zIsOCQEnabled);
        J1.b("isOCQEnabled - isUserIDSet: " + z11);
        J1.b("isOCQEnabled - isOCQRulesExists: " + z10);
        J1.b("isOCQEnabled - isNetWorkAvailable: " + zB);
        return zIsOCQEnabled && z11 && z10 && zB;
    }

    public void a(MDResultCallback mDResultCallback) {
        C2555k2.f().a(c(), new a(mDResultCallback));
    }

    public void b(MDResultCallback mDResultCallback) {
        if (d()) {
            J1.b("OCQ enabled");
            a(mDResultCallback);
        } else {
            J1.b("OCQ not enabled - can't validate rules");
            mDResultCallback.onSuccess();
        }
    }

    public JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rulesIds", new JSONArray(ModelFactory.getInstance().getStringArrayAsJsonString(this.f23829a)));
            jSONObject.put("cuid", C2561l2.c().a(C2638z3.a.OCQ_USER_ID));
            return jSONObject;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return jSONObject;
        }
    }
}
