package com.medallia.digital.mobilesdk;

import android.util.Pair;
import com.medallia.digital.mobilesdk.f4;
import com.medallia.digital.mobilesdk.i8;
import com.medallia.digital.mobilesdk.n6;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes3.dex */
class g6 implements q0 {

    /* renamed from: h, reason: collision with root package name */
    private static final String f23470h = "uuid";

    /* renamed from: a, reason: collision with root package name */
    private final w f23471a;

    /* renamed from: b, reason: collision with root package name */
    private final n6 f23472b;

    /* renamed from: c, reason: collision with root package name */
    private final String f23473c;

    /* renamed from: d, reason: collision with root package name */
    private final HashMap<String, String> f23474d;

    /* renamed from: e, reason: collision with root package name */
    private final HashMap<String, String> f23475e;

    /* renamed from: f, reason: collision with root package name */
    private int f23476f;

    /* renamed from: g, reason: collision with root package name */
    private m6<u0> f23477g;

    class a implements n6.a {
        a() {
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(h6 h6Var) {
            g6 g6Var;
            boolean z10;
            if (h6Var != null && h6Var.b() == 401) {
                z3.b("Remote configuration auth error");
                g6.this.a(h6Var);
                return;
            }
            if (h6Var == null || h6Var.b() != -45) {
                z3.b("Remote configuration error trying to fetch offline");
                g6Var = g6.this;
                z10 = false;
            } else {
                z3.b("Remote configuration no network errortrying to fetch offline");
                g6Var = g6.this;
                z10 = true;
            }
            g6Var.a(z10);
        }

        @Override // com.medallia.digital.mobilesdk.n6.a
        public void a(j6 j6Var) {
            if (j6Var == null) {
                z3.c("Configuration response is null");
                g6.this.a(false);
                return;
            }
            String b10 = j6Var.b();
            ConfigurationContract createConfiguration = ModelFactory.getInstance().createConfiguration(b10);
            if (createConfiguration == null) {
                z3.b("Remote configuration is broken trying to fetch offline");
                z3.c(f4.a.E.toString());
                g6.this.a(false);
                return;
            }
            List<Pair<String, Boolean>> a10 = v0.a(b10);
            if (a10 != null) {
                for (Pair<String, Boolean> pair : a10) {
                    if (pair != null) {
                        AnalyticsBridge.getInstance().reportDeleteStorageEvent((String) pair.first, ((Boolean) pair.second).booleanValue());
                    }
                }
            }
            if (createConfiguration.getConfigurationUUID() != null) {
                z3.e("Saving UUID and UUID url");
                i8.b bVar = i8.b.CONFIGURATION_UUID;
                i8.b(bVar, createConfiguration.getConfigurationUUID().getUuid());
                i8.c(bVar, createConfiguration.getConfigurationUUID().getUrl());
            }
            z3.e("Configuration fetch finished - using configuration from remote server");
            z3.b("Configuration updated successfully");
            g6.this.f23477g.a((m6) new u0(createConfiguration, true));
        }
    }

    g6(n6 n6Var, String str, HashMap<String, String> hashMap, HashMap<String, String> hashMap2) {
        this.f23472b = n6Var;
        this.f23471a = new w(n6Var);
        this.f23473c = str;
        this.f23474d = hashMap;
        this.f23475e = hashMap2;
    }

    class b implements m6<Void> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ h6 f23479a;

        b(h6 h6Var) {
            this.f23479a = h6Var;
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(f4 f4Var) {
            g6.this.a(this.f23479a);
        }

        @Override // com.medallia.digital.mobilesdk.m6
        public void a(Void r22) {
            g6 g6Var = g6.this;
            g6Var.a(g6Var.f23477g);
        }
    }

    public void a(h6 h6Var) {
        int i10;
        if (h6Var.b() == 401 && (i10 = this.f23476f) < 2) {
            this.f23476f = i10 + 1;
            this.f23471a.a(new b(h6Var));
        } else {
            m6<u0> m6Var = this.f23477g;
            if (m6Var != null) {
                m6Var.a(new f4(f4.a.D));
            }
        }
    }

    @Override // com.medallia.digital.mobilesdk.q0
    public void a(m6<u0> m6Var) {
        this.f23477g = m6Var;
        i8.b bVar = i8.b.CONFIGURATION_UUID;
        if (i8.b(bVar) != null) {
            try {
                this.f23474d.put(f23470h, URLEncoder.encode(i8.b(bVar), "UTF-8"));
            } catch (Exception e10) {
                z3.c(e10.getMessage());
            }
        }
        this.f23472b.a(this.f23473c, this.f23474d, this.f23475e, q4.h().k().c().a().intValue(), new a());
    }

    public void a(boolean z10) {
        (z10 ? new r3(true, new f4(f4.a.R)) : new r3()).a(this.f23477g);
    }
}
