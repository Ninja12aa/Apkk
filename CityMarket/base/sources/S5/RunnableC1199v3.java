package S5;

import com.google.android.gms.internal.measurement.C1574b7;
import java.util.Objects;

/* JADX INFO: renamed from: S5.v3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1199v3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f7780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f7782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f7783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ U3 f7784e;

    public RunnableC1199v3(U3 u10, String str, String str2, String str3, long j10) {
        this.f7780a = str;
        this.f7781b = str2;
        this.f7782c = str3;
        this.f7783d = j10;
        Objects.requireNonNull(u10);
        this.f7784e = u10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f7781b;
        U3 u10 = this.f7784e;
        String str2 = this.f7780a;
        if (str2 == null) {
            p6 p6Var = u10.f7108e;
            p6Var.e().g();
            String str3 = p6Var.f7501H;
            if (str3 == null || str3.equals(str)) {
                p6Var.f7501H = str;
                p6Var.f7500G = null;
                return;
            }
            return;
        }
        C1574b7 c1574b7 = new C1574b7(this.f7782c, str2, this.f7783d, false, 0L, 0L);
        p6 p6Var2 = u10.f7108e;
        p6Var2.e().g();
        String str4 = p6Var2.f7501H;
        if (str4 != null) {
            str4.equals(str);
        }
        p6Var2.f7501H = str;
        p6Var2.f7500G = c1574b7;
    }
}
