package h6;

import aa.k;
import android.content.Context;
import e3.z;
import u3.g0;
import u3.v;

/* loaded from: classes.dex */
public abstract class b implements d {

    /* renamed from: a, reason: collision with root package name */
    private Context f28704a;

    /* renamed from: b, reason: collision with root package name */
    private z f28705b;

    private final boolean j(String str) {
        return k.a(str, g0.f34469n.l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(String str, String str2, b bVar) {
        k.f(bVar, "this$0");
        c cVar = c.f28706a;
        String id2 = bVar.getId();
        k.e(id2, "id");
        d6.b.b(bVar.g(), cVar.a(str, str2, id2));
    }

    @Override // h6.d
    public void a(Context context, z zVar) {
        k.f(context, "context");
        k.f(zVar, "genexusApplication");
        this.f28704a = context;
        this.f28705b = zVar;
    }

    @Override // i2.n
    public boolean b(String str) {
        k.f(str, "permission");
        if (!j(str)) {
            return false;
        }
        d();
        return true;
    }

    @Override // h6.d
    public void c() {
        v vVar = g0.f34478w;
        String l10 = g0.f34469n.l();
        k.e(l10, "Notifications.permission");
        vVar.f(l10, this);
    }

    @Override // i2.n
    public boolean e(String str) {
        k.f(str, "permission");
        return j(str);
    }

    protected final z g() {
        z zVar = this.f28705b;
        if (zVar != null) {
            return zVar;
        }
        k.s("application");
        return null;
    }

    protected abstract String h();

    protected abstract String i();

    protected final void k() {
        final String h10 = h();
        final String i10 = i();
        if (h10 == null || i10 == null) {
            return;
        }
        new Thread(null, new Runnable() { // from class: h6.a
            @Override // java.lang.Runnable
            public final void run() {
                b.l(h10, i10, this);
            }
        }, "RegisterServerInBackground").start();
    }
}
