package e5;

import java.util.Map;

/* loaded from: classes.dex */
public final class g implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11587a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11588b;

    public /* synthetic */ g(Object obj, int i9) {
        this.f11587a = i9;
        this.f11588b = obj;
    }

    @Override // e5.l
    public final void a(Map map) {
        String str;
        switch (this.f11587a) {
            case 0:
                String str2 = (String) map.get("s");
                if (str2.equals("ok")) {
                    str2 = null;
                    str = null;
                } else {
                    str = (String) map.get("d");
                }
                u uVar = (u) this.f11588b;
                if (uVar != null) {
                    uVar.g(str2, str);
                    break;
                }
                break;
            default:
                String str3 = (String) map.get("s");
                if (!str3.equals("ok")) {
                    String str4 = (String) map.get("d");
                    s sVar = (s) this.f11588b;
                    if (sVar.f11654y.N()) {
                        sVar.f11654y.t(B2.v.l("Failed to send stats: ", str3, " (message: ", str4, ")"), null, new Object[0]);
                        break;
                    }
                }
                break;
        }
    }
}
