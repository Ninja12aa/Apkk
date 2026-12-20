package S5;

import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class l6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p6 f7434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7435b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f7436c = a();

    public l6(p6 p6Var) {
        this.f7434a = p6Var;
    }

    public final long a() {
        p6 p6Var = this.f7434a;
        C3247p.h(p6Var);
        long jLongValue = ((Long) C1198v2.f7772w.a(null)).longValue();
        long jLongValue2 = ((Long) C1198v2.f7774x.a(null)).longValue();
        for (int i10 = 1; i10 < this.f7435b; i10++) {
            jLongValue += jLongValue;
            if (jLongValue >= jLongValue2 || jLongValue < 0) {
                jLongValue = jLongValue2;
                break;
            }
        }
        p6Var.d().getClass();
        return Math.min(jLongValue, jLongValue2) + System.currentTimeMillis();
    }
}
