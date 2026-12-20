package u4;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import e3.h0;
import e3.z;
import ha.q;
import i2.g;
import i2.s;
import i2.w;
import java.io.File;
import java.io.IOException;
import l3.l;
import u3.g0;
import u4.e;
import u4.g;

/* loaded from: classes.dex */
public class g extends d {

    /* renamed from: h, reason: collision with root package name */
    private final f f34499h;

    /* renamed from: i, reason: collision with root package name */
    private final g.c f34500i;

    public static final class a implements g.c {
        a() {
        }

        @Override // i2.g.c
        public void a() {
            g0.f34465j.b("OnDownload Error ");
            g.this.f34499h.w();
            g.this.f34499h.M();
        }

        @Override // i2.g.c
        public void b(int i10) {
        }

        @Override // i2.g.c
        public void c(Uri uri, String str) {
            aa.k.f(uri, "fileUri");
            aa.k.f(str, "fileName");
            g0.f34465j.b("OnDownload Successful " + uri);
            if (Build.VERSION.SDK_INT < 24) {
                try {
                    File b10 = n5.f.b(g0.f34456a.i(), uri, new File(g0.f34456a.i().getExternalCacheDir(), "temp"));
                    aa.k.e(b10, "copyDataToFile(Services.…ontext, fileUri, tempDir)");
                    Uri fromFile = Uri.fromFile(b10);
                    aa.k.e(fromFile, "fromFile(file)");
                    uri = fromFile;
                } catch (IOException unused) {
                    g.this.f34499h.w();
                }
            }
            g.this.f34499h.B(uri);
            g.this.f34499h.M();
        }
    }

    public static final class b implements e.b {
        b() {
        }

        @Override // u4.e.b
        public void a() {
            g.this.f34499h.H();
        }
    }

    public static final class c implements l.a {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(g gVar) {
            aa.k.f(gVar, "this$0");
            gVar.f34499h.S();
        }

        @Override // l3.l.a
        public void a() {
            String q10 = g0.f34473r.q(w.J);
            int i10 = s.L;
            g.this.f34499h.I();
            g.this.f34499h.R(q10, "", i10);
        }

        @Override // l3.l.a
        public void b(boolean z10, boolean z11) {
            g.this.f34499h.t();
            if (!z11) {
                g.this.f34499h.S();
                return;
            }
            g.this.f34499h.R(g0.f34473r.q(w.J), g0.f34473r.q(z10 ? w.L : w.K), z10 ? s.M : s.N);
            int i10 = z10 ? ModuleDescriptor.MODULE_VERSION : 5000;
            u3.f fVar = g0.f34458c;
            final g gVar = g.this;
            fVar.c(new Runnable() { // from class: u4.h
                @Override // java.lang.Runnable
                public final void run() {
                    g.c.d(g.this);
                }
            }, i10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(z zVar, f fVar, boolean z10) {
        super(zVar, fVar, z10);
        aa.k.f(zVar, "genexusApplication");
        aa.k.f(fVar, "view");
        this.f34499h = fVar;
        this.f34500i = new a();
    }

    @Override // u4.d, u4.j
    public void a(Context context, String str) {
        aa.k.f(context, "context");
        if (g().T()) {
            String string = g0.f34470o.c("DynamicUrlPreference").getString("dynamicUrl");
            if (string.length() > 0) {
                g().j0(string);
            }
            if (str != null) {
                if (str.length() == 0) {
                    this.f34499h.b(g().d(), w.V);
                    return;
                }
                g().j0(str);
            }
        }
        super.a(context, str);
    }

    @Override // u4.i
    public l.a b() {
        return new c();
    }

    @Override // u4.i
    public e c(z zVar) {
        aa.k.f(zVar, "application");
        return new l3.a(zVar);
    }

    @Override // u4.j
    public void d() {
        h0 m10 = g().m();
        if (m10 == null) {
            this.f34499h.y(g().d(), g().e());
            return;
        }
        if (h()) {
            this.f34499h.P(m10);
        } else {
            this.f34499h.c(m10);
        }
        q();
    }

    @Override // u4.i
    public e.b e() {
        return new b();
    }

    @Override // u4.d
    public void j() {
    }

    @Override // u4.d
    public void l() {
        if (g().Y()) {
            g0.f34465j.c("Incorrect LoadResult for MiniApp, closing StartupActivity");
            this.f34499h.M();
        } else if (g().T()) {
            this.f34499h.b(g().d(), w.W);
        } else {
            this.f34499h.r();
        }
    }

    @Override // u4.d
    public void n(String str) {
        if (str == null || str.length() == 0) {
            this.f34499h.r();
        } else {
            this.f34499h.C(str);
        }
    }

    public void p(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        if (!q.m(str, ".apk", false, 2, null)) {
            this.f34499h.u(str);
            this.f34499h.M();
            return;
        }
        g0.f34465j.b("Download apk from server " + str);
        this.f34499h.x(Uri.parse(str), this.f34500i);
    }

    protected void q() {
        this.f34499h.M();
    }
}
