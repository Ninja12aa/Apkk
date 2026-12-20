package a3;

import android.content.Context;
import java.util.UUID;
import u3.g0;

/* loaded from: classes.dex */
class e {

    /* renamed from: a, reason: collision with root package name */
    private static UUID f464a;

    /* renamed from: b, reason: collision with root package name */
    private static u3.a f465b;

    public e(Context context) {
        synchronized (e.class) {
            try {
                if (f464a == null) {
                    String d10 = b().d("app_storage_data_value", null);
                    if (d10 != null) {
                        f464a = UUID.fromString(d10);
                    } else {
                        f464a = UUID.randomUUID();
                        b().e("app_storage_data_value", f464a.toString());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static synchronized u3.a b() {
        u3.a aVar;
        synchronized (e.class) {
            try {
                if (f465b == null) {
                    f465b = g0.f34456a.d("AppStorageData");
                }
                aVar = f465b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public String a() {
        return f464a.toString();
    }
}
