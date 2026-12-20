package f1;

import android.content.Context;

/* loaded from: classes.dex */
public class i {

    /* renamed from: e, reason: collision with root package name */
    private static i f27773e;

    /* renamed from: a, reason: collision with root package name */
    private a f27774a;

    /* renamed from: b, reason: collision with root package name */
    private b f27775b;

    /* renamed from: c, reason: collision with root package name */
    private g f27776c;

    /* renamed from: d, reason: collision with root package name */
    private h f27777d;

    private i(Context context, j1.a aVar) {
        Context applicationContext = context.getApplicationContext();
        this.f27774a = new a(applicationContext, aVar);
        this.f27775b = new b(applicationContext, aVar);
        this.f27776c = new g(applicationContext, aVar);
        this.f27777d = new h(applicationContext, aVar);
    }

    public static synchronized i c(Context context, j1.a aVar) {
        i iVar;
        synchronized (i.class) {
            try {
                if (f27773e == null) {
                    f27773e = new i(context, aVar);
                }
                iVar = f27773e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }

    public a a() {
        return this.f27774a;
    }

    public b b() {
        return this.f27775b;
    }

    public g d() {
        return this.f27776c;
    }

    public h e() {
        return this.f27777d;
    }
}
