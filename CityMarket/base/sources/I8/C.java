package I8;

/* JADX INFO: loaded from: classes3.dex */
public class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public P f2955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public P f2956b;

    public C(String str) {
    }

    public final P a(String str) {
        if (str.equals("oper")) {
            return this.f2956b;
        }
        if (str.equals("maint")) {
            return this.f2955a;
        }
        if (str.equals("diffprivacy") || str.equals("preins")) {
            return null;
        }
        W.f("hmsSdk", "HiAnalyticsInstData.getConfig(type): wrong type: ".concat(str));
        return null;
    }
}
