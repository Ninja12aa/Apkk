package e5;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class i implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11591a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f11592b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f11593c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f11594d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f11595e;

    public i(s sVar, String str, long j9, q qVar, u uVar) {
        this.f11595e = sVar;
        this.f11591a = str;
        this.f11592b = j9;
        this.f11593c = qVar;
        this.f11594d = uVar;
    }

    @Override // e5.l
    public final void a(Map map) {
        s sVar = this.f11595e;
        boolean N8 = sVar.f11654y.N();
        s3.k kVar = sVar.f11654y;
        if (N8) {
            kVar.t(this.f11591a + " response: " + map, null, new Object[0]);
        }
        HashMap hashMap = sVar.f11643n;
        long j9 = this.f11592b;
        if (((q) hashMap.get(Long.valueOf(j9))) == this.f11593c) {
            sVar.f11643n.remove(Long.valueOf(j9));
            u uVar = this.f11594d;
            String str = (String) map.get("s");
            if (str.equals("ok")) {
                uVar.g(null, null);
            } else {
                uVar.g(str, (String) map.get("d"));
            }
        } else if (kVar.N()) {
            kVar.t("Ignoring on complete for put " + j9 + " because it was removed already.", null, new Object[0]);
        }
        sVar.b();
    }
}
