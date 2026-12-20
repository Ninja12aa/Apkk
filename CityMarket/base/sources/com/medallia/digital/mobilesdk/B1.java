package com.medallia.digital.mobilesdk;

import android.util.Pair;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
class B1 implements S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private R1 f23188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f23189b;

    public B1() {
        this.f23189b = false;
    }

    public B1(boolean z10, R1 r10) {
        this.f23188a = r10;
        this.f23189b = z10;
    }

    private void a() {
        List<Pair<String, Boolean>> listA = X.a();
        if (listA != null) {
            for (Pair<String, Boolean> pair : listA) {
                if (pair != null) {
                    AnalyticsBridge.getInstance().reportDeleteStorageEvent((String) pair.first, ((Boolean) pair.second).booleanValue());
                }
            }
        }
    }

    private ConfigurationContract b() {
        File fileC = X.c();
        ConfigurationContract configurationContractA = X.a(fileC);
        if (!X.a(fileC, configurationContractA)) {
            if (!this.f23189b) {
                this.f23188a = new C2620w0(R1.a.f24271x);
                a();
            }
            J1.b("Local configuration is not available");
            return null;
        }
        if (this.f23189b) {
            long jA = C2638z3.b().a(C2638z3.a.LOCAL_CONFIGURATION_TIMESTAMP, 0L);
            if (jA == 0) {
                J1.e("Offline: local configuration timestamp: is not available");
                a();
                this.f23188a = new C2620w0(R1.a.f24272y);
                return null;
            }
            if (X.a(configurationContractA)) {
                J1.e(E.z.j(jA, "Offline: local configuration is expired. timestamp: "));
                a();
                this.f23188a = new C2620w0(R1.a.f24273z);
                return null;
            }
            AnalyticsBridge.getInstance().reportInitOfflineMechanismEvent(jA);
        }
        J1.e("Local configuration fetched successfully");
        return configurationContractA;
    }

    @Override // com.medallia.digital.mobilesdk.S
    public void a(InterfaceC2532g3<W> interfaceC2532g3) {
        ConfigurationContract configurationContractB = b();
        if (configurationContractB != null) {
            J1.b("Offline configuration fetched successfully");
            if (interfaceC2532g3 != null) {
                interfaceC2532g3.onSuccess(new W(configurationContractB, false));
                return;
            }
            return;
        }
        J1.b("Offline configuration is not available");
        if (interfaceC2532g3 != null) {
            R1 r10 = this.f23188a;
            if (r10 != null) {
                interfaceC2532g3.a(r10);
            } else {
                interfaceC2532g3.a(new C2620w0(R1.a.f24267t));
            }
        }
    }
}
