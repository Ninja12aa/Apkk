package S5;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.V6;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class I6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1178s3 f6918a;

    public I6(C1178s3 c1178s3) {
        this.f6918a = c1178s3;
    }

    public final void a(Bundle bundle, String str) {
        String string;
        C1178s3 c1178s3 = this.f6918a;
        V6 v10 = c1178s3.f7581g;
        C1178s3.m(v10);
        v10.g();
        if (c1178s3.g()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        C1042a3 c1042a3 = c1178s3.f7579e;
        C1178s3.k(c1042a3);
        c1042a3.f7206u.b(string);
        c1178s3.f7585k.getClass();
        c1042a3.f7207v.b(System.currentTimeMillis());
    }

    public final boolean b() {
        if (!c()) {
            return false;
        }
        C1178s3 c1178s3 = this.f6918a;
        c1178s3.f7585k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1042a3 c1042a3 = c1178s3.f7579e;
        C1178s3.k(c1042a3);
        return jCurrentTimeMillis - c1042a3.f7207v.a() > c1178s3.f7578d.n(null, C1198v2.f7765s0);
    }

    public final boolean c() {
        C1042a3 c1042a3 = this.f6918a.f7579e;
        C1178s3.k(c1042a3);
        return c1042a3.f7207v.a() > 0;
    }
}
