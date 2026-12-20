package S5;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1202w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7793e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1223z f7795g;

    private C1202w(C1178s3 c1178s3, String str, String str2, String str3, long j10, long j11, long j12, C1223z c1223z) {
        C3247p.e(str2);
        C3247p.e(str3);
        C3247p.h(c1223z);
        this.f7789a = str2;
        this.f7790b = str3;
        this.f7791c = true == TextUtils.isEmpty(str) ? null : str;
        this.f7792d = j10;
        this.f7793e = j11;
        this.f7794f = j12;
        if (j12 != 0 && j12 > j10) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6998i.c(N2.p(str2), N2.p(str3), "Event created with reverse previous/current timestamps. appId, name");
        }
        this.f7795g = c1223z;
    }

    public C1202w(C1178s3 c1178s3, String str, String str2, String str3, long j10, long j11, long j12, Bundle bundle) {
        C1223z c1223z;
        C3247p.e(str2);
        C3247p.e(str3);
        this.f7789a = str2;
        this.f7790b = str3;
        this.f7791c = true == TextUtils.isEmpty(str) ? null : str;
        this.f7792d = j10;
        this.f7793e = j11;
        this.f7794f = j12;
        if (j12 != 0 && j12 > j10) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6998i.b(N2.p(str2), "Event created with reverse previous/current timestamps. appId");
        }
        if (bundle == null || bundle.isEmpty()) {
            c1223z = new C1223z(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    N2 n11 = c1178s3.f7580f;
                    C1178s3.m(n11);
                    n11.f6995f.a("Param name can't be null");
                    it.remove();
                } else {
                    z6 z6Var = c1178s3.f7583i;
                    C1178s3.k(z6Var);
                    Object objS = z6Var.s(bundle2.get(next), next);
                    if (objS == null) {
                        N2 n12 = c1178s3.f7580f;
                        C1178s3.m(n12);
                        n12.f6998i.b(c1178s3.f7584j.b(next), "Param value can't be null");
                        it.remove();
                    } else {
                        z6 z6Var2 = c1178s3.f7583i;
                        C1178s3.k(z6Var2);
                        z6Var2.z(bundle2, objS, next);
                    }
                }
            }
            c1223z = new C1223z(bundle2);
        }
        this.f7795g = c1223z;
    }

    public final C1202w a(C1178s3 c1178s3, long j10) {
        return new C1202w(c1178s3, this.f7791c, this.f7789a, this.f7790b, this.f7792d, this.f7793e, j10, this.f7795g);
    }

    public final String toString() {
        String string = this.f7795g.toString();
        String str = this.f7789a;
        int length = String.valueOf(str).length();
        String str2 = this.f7790b;
        StringBuilder sb2 = new StringBuilder(length + 22 + String.valueOf(str2).length() + 10 + string.length() + 1);
        Dc.a.q(sb2, "Event{appId='", str, "', name='", str2);
        sb2.append("', params=");
        sb2.append(string);
        sb2.append('}');
        return sb2.toString();
    }
}
