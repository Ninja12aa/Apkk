package S5;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.V6;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.medallia.digital.mobilesdk.C2527f4;
import java.util.Objects;

/* JADX INFO: renamed from: S5.g4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1091g4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ R4 f7299a;

    public RunnableC1091g4(R4 r10) {
        Objects.requireNonNull(r10);
        this.f7299a = r10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        I6 i10 = this.f7299a.f7071m;
        C1178s3 c1178s3 = i10.f6918a;
        V6 v10 = c1178s3.f7581g;
        C1178s3.m(v10);
        v10.g();
        if (i10.c()) {
            boolean zB = i10.b();
            R4 r10 = c1178s3.f7587m;
            C1042a3 c1042a3 = c1178s3.f7579e;
            if (zB) {
                C1178s3.k(c1042a3);
                c1042a3.f7206u.b(null);
                Bundle bundle = new Bundle();
                bundle.putString("source", "(not set)");
                bundle.putString("medium", "(not set)");
                bundle.putString("_cis", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
                bundle.putLong("_cc", 1L);
                C1178s3.l(r10);
                r10.r("auto", "_cmpx", bundle);
            } else {
                C1178s3.k(c1042a3);
                Z2 z10 = c1042a3.f7206u;
                String strA = z10.a();
                if (TextUtils.isEmpty(strA)) {
                    N2 n10 = c1178s3.f7580f;
                    C1178s3.m(n10);
                    n10.f6996g.a("Cache still valid but referrer not found");
                } else {
                    long jA = c1042a3.f7207v.a() / C2527f4.b.f24737c;
                    Uri uri = Uri.parse(strA);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(uri.getPath(), bundle2);
                    for (String str : uri.getQueryParameterNames()) {
                        bundle2.putString(str, uri.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", (jA - 1) * C2527f4.b.f24737c);
                    Object obj = pair.first;
                    String str2 = obj == null ? "app" : (String) obj;
                    C1178s3.l(r10);
                    r10.r(str2, "_cmp", (Bundle) pair.second);
                }
                z10.b(null);
            }
            C1178s3.k(c1042a3);
            c1042a3.f7207v.b(0L);
        }
    }
}
