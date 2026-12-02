package o4;

import android.content.Context;
import java.util.UUID;
import p4.C1546a;
import w3.C1870a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: b, reason: collision with root package name */
    public static final C1870a f12210b;

    /* renamed from: a, reason: collision with root package name */
    public final Context f12211a;

    static {
        M4.i a6 = C1870a.a(i.class);
        a6.d(w3.h.a(f.class));
        a6.d(w3.h.a(Context.class));
        a6.f2149f = new C1546a(13);
        f12210b = a6.e();
    }

    public i(Context context) {
        this.f12211a = context;
    }

    public final synchronized String a() {
        String string = this.f12211a.getSharedPreferences("com.google.mlkit.internal", 0).getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String uuid = UUID.randomUUID().toString();
        this.f12211a.getSharedPreferences("com.google.mlkit.internal", 0).edit().putString("ml_sdk_instance_id", uuid).apply();
        return uuid;
    }
}
