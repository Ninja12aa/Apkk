package k1;

import android.content.Context;
import java.io.File;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f29948a = false;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f29949b = false;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f29950c = true;

    /* renamed from: d, reason: collision with root package name */
    private static boolean f29951d = true;

    /* renamed from: e, reason: collision with root package name */
    private static t1.f f29952e;

    /* renamed from: f, reason: collision with root package name */
    private static t1.e f29953f;

    /* renamed from: g, reason: collision with root package name */
    private static volatile t1.h f29954g;

    /* renamed from: h, reason: collision with root package name */
    private static volatile t1.g f29955h;

    /* renamed from: i, reason: collision with root package name */
    private static ThreadLocal f29956i;

    public static void b(String str) {
        if (f29949b) {
            e().a(str);
        }
    }

    public static float c(String str) {
        if (f29949b) {
            return e().b(str);
        }
        return 0.0f;
    }

    public static boolean d() {
        return f29951d;
    }

    private static w1.h e() {
        w1.h hVar = (w1.h) f29956i.get();
        if (hVar != null) {
            return hVar;
        }
        w1.h hVar2 = new w1.h();
        f29956i.set(hVar2);
        return hVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ File f(Context context) {
        return new File(context.getCacheDir(), "lottie_network_cache");
    }

    public static t1.g g(Context context) {
        if (!f29950c) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        t1.g gVar = f29955h;
        if (gVar == null) {
            synchronized (t1.g.class) {
                try {
                    gVar = f29955h;
                    if (gVar == null) {
                        t1.e eVar = f29953f;
                        if (eVar == null) {
                            eVar = new t1.e() { // from class: k1.d
                                @Override // t1.e
                                public final File a() {
                                    File f10;
                                    f10 = e.f(applicationContext);
                                    return f10;
                                }
                            };
                        }
                        gVar = new t1.g(eVar);
                        f29955h = gVar;
                    }
                } finally {
                }
            }
        }
        return gVar;
    }

    public static t1.h h(Context context) {
        t1.h hVar = f29954g;
        if (hVar == null) {
            synchronized (t1.h.class) {
                try {
                    hVar = f29954g;
                    if (hVar == null) {
                        t1.g g10 = g(context);
                        t1.f fVar = f29952e;
                        if (fVar == null) {
                            fVar = new t1.b();
                        }
                        hVar = new t1.h(g10, fVar);
                        f29954g = hVar;
                    }
                } finally {
                }
            }
        }
        return hVar;
    }
}
