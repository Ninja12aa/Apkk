package u4;

import android.content.Context;
import com.genexus.android.core.controls.k1;
import e3.z;
import u4.e;

/* loaded from: classes.dex */
public abstract class d implements j, i {

    /* renamed from: a, reason: collision with root package name */
    private final z f34491a;

    /* renamed from: b, reason: collision with root package name */
    private final k f34492b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f34493c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f34494d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f34495e;

    /* renamed from: f, reason: collision with root package name */
    private final a f34496f;

    /* renamed from: g, reason: collision with root package name */
    private final k1.a f34497g;

    public static final class a implements e.a {
        a() {
        }

        @Override // u4.e.a
        public void a(l3.f fVar) {
            aa.k.f(fVar, "loadResult");
            int b10 = fVar.b();
            if (b10 == 0) {
                d.this.m();
                return;
            }
            if (b10 == 1) {
                d.this.n(fVar.c());
                return;
            }
            if (b10 == 2) {
                d dVar = d.this;
                String d10 = fVar.d();
                aa.k.e(d10, "loadResult.errorMessage");
                dVar.k(d10);
                return;
            }
            if (b10 == 3) {
                d.this.l();
                return;
            }
            throw new IllegalArgumentException("Invalid LoadResult '" + fVar.b() + '\'');
        }
    }

    public d(z zVar, k kVar, boolean z10) {
        aa.k.f(zVar, "genexusApplication");
        aa.k.f(kVar, "view");
        this.f34491a = zVar;
        this.f34492b = kVar;
        this.f34493c = z10;
        this.f34496f = new a();
        this.f34497g = new k1.a() { // from class: u4.c
            @Override // com.genexus.android.core.controls.k1.a
            public final void onFinish() {
                d.i(d.this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(d dVar) {
        aa.k.f(dVar, "this$0");
        dVar.f34494d = true;
        if (dVar.f34495e) {
            dVar.d();
        }
    }

    @Override // u4.j
    public void a(Context context, String str) {
        aa.k.f(context, "context");
        e c10 = c(this.f34491a);
        aa.k.e(c10, "getLoader(genexusApplication)");
        c10.c(context);
        if (this.f34492b.J()) {
            return;
        }
        this.f34495e = false;
        this.f34494d = false;
        this.f34492b.T(this.f34497g);
        b bVar = new b(context, c10, this.f34496f, e(), b());
        j();
        bVar.e("AppInitialization");
    }

    protected final z g() {
        return this.f34491a;
    }

    protected final boolean h() {
        return this.f34493c;
    }

    public abstract void j();

    protected void k(String str) {
        aa.k.f(str, "errorMessage");
        this.f34491a.g0();
        this.f34492b.d(str);
    }

    public abstract void l();

    protected void m() {
        this.f34495e = true;
        if (this.f34494d) {
            d();
        }
    }

    public abstract void n(String str);
}
