package S5;

/* JADX INFO: renamed from: S5.d3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1066d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1178s3 f7256a;

    public C1066d3(p6 p6Var) {
        this.f7256a = p6Var.f7517m;
    }

    public final boolean a() {
        C1178s3 c1178s3 = this.f7256a;
        try {
            p402z5.c cVarA = p402z5.d.a(c1178s3.f7575a);
            if (cVarA != null) {
                return cVarA.b(128, "com.android.vending").versionCode >= 80837300;
            }
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f7003n.a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e10) {
            N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f7003n.b(e10, "Failed to retrieve Play Store version for Install Referrer");
            return false;
        }
    }
}
