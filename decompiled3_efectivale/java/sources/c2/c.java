package c2;

import android.content.Context;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class c {

    /* renamed from: b, reason: collision with root package name */
    private static final c f5703b = new c();

    /* renamed from: a, reason: collision with root package name */
    private b f5704a = null;

    public static b a(Context context) {
        return f5703b.b(context);
    }

    public final synchronized b b(Context context) {
        try {
            if (this.f5704a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.f5704a = new b(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f5704a;
    }
}
