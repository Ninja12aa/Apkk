package com.medallia.digital.mobilesdk;

import android.util.Pair;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.a3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2496a3 implements S {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f24517h = "uuid";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2614v f24518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2538h3 f24519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f24520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap<String, String> f24521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<String, String> f24522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f24523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private InterfaceC2532g3<W> f24524g;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.a3$a */
    public class a implements C2538h3.a {
        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2502b3 c2502b3) {
            if (c2502b3 != null && c2502b3.b() == 401) {
                J1.b("Remote configuration auth error");
                C2496a3.this.a(c2502b3);
            } else if (c2502b3 == null || c2502b3.b() != -45) {
                J1.b("Remote configuration error trying to fetch offline");
                C2496a3.this.a(false);
            } else {
                J1.b("Remote configuration no network errortrying to fetch offline");
                C2496a3.this.a(true);
            }
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2514d3 c2514d3) {
            if (c2514d3 == null) {
                J1.c("Configuration response is null");
                C2496a3.this.a(false);
                return;
            }
            String strB = c2514d3.b();
            ConfigurationContract configurationContractCreateConfiguration = ModelFactory.getInstance().createConfiguration(strB);
            if (configurationContractCreateConfiguration == null) {
                J1.b("Remote configuration is broken trying to fetch offline");
                J1.c(R1.a.f24218B.toString());
                C2496a3.this.a(false);
                return;
            }
            List<Pair<String, Boolean>> listA = X.a(strB);
            if (listA != null) {
                for (Pair<String, Boolean> pair : listA) {
                    if (pair != null) {
                        AnalyticsBridge.getInstance().reportDeleteStorageEvent((String) pair.first, ((Boolean) pair.second).booleanValue());
                    }
                }
            }
            if (configurationContractCreateConfiguration.getConfigurationUUID() != null) {
                J1.e("Saving UUID and UUID url");
                C2515d4.a aVar = C2515d4.a.CONFIGURATION_UUID;
                C2515d4.b(aVar, configurationContractCreateConfiguration.getConfigurationUUID().getUuid());
                C2515d4.c(aVar, configurationContractCreateConfiguration.getConfigurationUUID().getUrl());
            }
            J1.e("Configuration fetch finished - using configuration from remote server");
            J1.b("Configuration updated successfully");
            C2496a3.this.f24524g.onSuccess(new W(configurationContractCreateConfiguration, true));
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.a3$b */
    public class b implements InterfaceC2532g3<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2502b3 f24526a;

        public b(C2502b3 c2502b3) {
            this.f24526a = c2502b3;
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
            C2496a3.this.a(this.f24526a);
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            C2496a3 c2496a3 = C2496a3.this;
            c2496a3.a(c2496a3.f24524g);
        }
    }

    public C2496a3(C2538h3 c2538h3, String str, HashMap<String, String> map, HashMap<String, String> map2) {
        this.f24519b = c2538h3;
        this.f24518a = new C2614v(c2538h3);
        this.f24520c = str;
        this.f24521d = map;
        this.f24522e = map2;
    }

    public void a(C2502b3 c2502b3) {
        int i10;
        if (c2502b3.b() == 401 && (i10 = this.f24523f) < 2) {
            this.f24523f = i10 + 1;
            this.f24518a.a(new b(c2502b3));
        } else {
            InterfaceC2532g3<W> interfaceC2532g3 = this.f24524g;
            if (interfaceC2532g3 != null) {
                interfaceC2532g3.a(new R1(R1.a.f24217A));
            }
        }
    }

    @Override // com.medallia.digital.mobilesdk.S
    public void a(InterfaceC2532g3<W> interfaceC2532g3) {
        this.f24524g = interfaceC2532g3;
        C2515d4.a aVar = C2515d4.a.CONFIGURATION_UUID;
        if (C2515d4.b(aVar) != null) {
            try {
                this.f24521d.put(f24517h, URLEncoder.encode(C2515d4.b(aVar), "UTF-8"));
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
        }
        this.f24519b.a(this.f24520c, this.f24521d, this.f24522e, C2555k2.f().i().c().a().intValue(), new a());
    }

    public void a(boolean z10) {
        if (z10) {
            new B1(true, new R1(R1.a.f24233Q)).a(this.f24524g);
        } else {
            new B1().a(this.f24524g);
        }
    }
}
