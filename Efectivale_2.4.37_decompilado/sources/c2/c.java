package c2;

import android.content.Context;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
