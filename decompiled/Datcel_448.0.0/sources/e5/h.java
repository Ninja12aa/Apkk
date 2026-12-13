package e5;

import g5.AbstractC0760c;
import g5.C0771n;
import java.util.Map;

/* loaded from: classes.dex */
public final class h implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f11589a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f11590b;

    public h(s sVar, boolean z8) {
        this.f11590b = sVar;
        this.f11589a = z8;
    }

    @Override // e5.l
    public final void a(Map map) {
        String str = (String) map.get("s");
        boolean equals = str.equals("ok");
        s sVar = this.f11590b;
        if (equals) {
            sVar.f11639h = m.f11605e;
            sVar.f11627C = 0;
            sVar.i(this.f11589a);
            return;
        }
        sVar.f11646q = null;
        sVar.f11647r = true;
        C0771n c0771n = sVar.f11632a;
        c0771n.getClass();
        c0771n.t(AbstractC0760c.f12173c, Boolean.FALSE);
        s3.k kVar = sVar.f11654y;
        kVar.t(B2.v.l("Authentication failed: ", str, " (", (String) map.get("d"), ")"), null, new Object[0]);
        sVar.f11638g.e(2);
        if (str.equals("invalid_token")) {
            int i9 = sVar.f11627C + 1;
            sVar.f11627C = i9;
            if (i9 >= 3) {
                f5.a aVar = sVar.f11655z;
                aVar.f11997i = aVar.f11992d;
                kVar.X("Provided authentication credentials are invalid. This usually indicates your FirebaseApp instance was not initialized correctly. Make sure your google-services.json file has the correct firebase_url and api_key. You can re-download google-services.json from https://console.firebase.google.com/.");
            }
        }
    }
}
