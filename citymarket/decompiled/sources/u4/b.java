package u4;

import android.content.Context;
import e3.z;
import l3.l;
import u3.g0;
import u4.e;

/* loaded from: classes.dex */
public class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private final Context f34485a;

    /* renamed from: b, reason: collision with root package name */
    private final e f34486b;

    /* renamed from: c, reason: collision with root package name */
    private final e.a f34487c;

    /* renamed from: d, reason: collision with root package name */
    private final e.b f34488d;

    /* renamed from: e, reason: collision with root package name */
    private final l.a f34489e;

    public b(Context context, e eVar, e.a aVar, e.b bVar, l.a aVar2) {
        this.f34485a = context;
        this.f34486b = eVar;
        this.f34487c = aVar;
        this.f34488d = bVar;
        this.f34489e = aVar2;
    }

    public static boolean b() {
        if (g0.f34456a.o() || g0.f34456a.r()) {
            return true;
        }
        g0.f34465j.d("Reload app metadata from checkAndLoadApplicationResult");
        return d(g0.f34456a.i(), new l3.a(g0.f34456a.get()), null, null).b() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(l3.f fVar) {
        this.f34487c.a(fVar);
    }

    private static l3.f d(Context context, e eVar, e.b bVar, l.a aVar) {
        l3.f a10;
        try {
            a10 = eVar.b(new i2.e(context), context, aVar, bVar);
        } catch (OutOfMemoryError e10) {
            a10 = l3.f.a(e10);
        }
        if (a10.b() == 0) {
            z a11 = eVar.a();
            if (a11.Z()) {
                a11.a();
                throw null;
            }
            g0.f34456a.a();
            g0.f34456a.getLifecycle().m();
        }
        return a10;
    }

    public void e(String str) {
        new Thread(null, this, str).start();
    }

    @Override // java.lang.Runnable
    public void run() {
        final l3.f d10 = d(this.f34485a, this.f34486b, this.f34488d, this.f34489e);
        g0.f34458c.h(new Runnable() { // from class: u4.a
            @Override // java.lang.Runnable
            public final void run() {
                b.this.c(d10);
            }
        });
    }
}
