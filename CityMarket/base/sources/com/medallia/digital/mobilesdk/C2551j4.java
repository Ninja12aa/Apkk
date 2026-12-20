package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2551j4 extends J<String> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C2622w2 f24957g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C2617v2 f24958h;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.j4$a */
    public class a implements C2538h3.a {
        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2502b3 c2502b3) {
            C2551j4.this.b(c2502b3);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.medallia.digital.mobilesdk.C2538h3.a
        public void a(C2514d3 c2514d3) {
            J1.b("LivingLens UploadMediaClient - success");
            C2551j4.this.f23865d.onSuccess((T) c2514d3.b());
        }
    }

    public C2551j4(C2538h3 c2538h3, K k10, InterfaceC2532g3<String> interfaceC2532g3, C2617v2 c2617v2, C2622w2 c2622w2) {
        super(c2538h3, k10, interfaceC2532g3);
        this.f24957g = c2622w2;
        this.f24958h = c2617v2;
        a(false);
    }

    @Override // com.medallia.digital.mobilesdk.J
    public R1 a(C2502b3 c2502b3) {
        return new C2620w0(R1.a.f24235S);
    }

    @Override // com.medallia.digital.mobilesdk.J
    public void b() {
        R1 r1D = d();
        if (r1D != null) {
            InterfaceC2532g3<T> interfaceC2532g3 = this.f23865d;
            if (interfaceC2532g3 != 0) {
                interfaceC2532g3.a(r1D);
                return;
            }
            return;
        }
        try {
            this.f23862a.a(this.f24958h.b(), (HashMap<String, String>) null, (HashMap<String, String>) null, (JSONObject) null, this.f24957g.e(), C2555k2.f().i().f().a().intValue(), new a());
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    @Override // com.medallia.digital.mobilesdk.J
    public R1 d() {
        if (TextUtils.isEmpty(this.f24958h.b())) {
            R1.a aVar = R1.a.f24234R;
            J1.c(aVar.toString());
            return new C2620w0(aVar);
        }
        if (this.f24957g != null) {
            return null;
        }
        R1.a aVar2 = R1.a.f24235S;
        J1.c(aVar2.toString());
        return new C2620w0(aVar2);
    }
}
