package y3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.PictureDrawable;
import android.net.Uri;
import android.view.View;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.apache.commons.io.FilenameUtils;
import y3.w1;
import y3.x0;

/* loaded from: classes.dex */
public final class w0 implements u3.m {

    /* renamed from: a, reason: collision with root package name */
    private final ExecutorService f36358a = Executors.newCachedThreadPool();

    private final Drawable A(Context context, String str, boolean z10, a4.h hVar, boolean z11) {
        if (str == null || str.length() == 0) {
            return null;
        }
        Drawable c10 = u3.g0.f34471p.c(context, str);
        if (c10 != null) {
            return c10;
        }
        int a10 = u3.g0.f34471p.a(str);
        if (a10 != 0) {
            return androidx.core.content.a.getDrawable(context, a10);
        }
        Drawable x10 = x(context, str);
        if (x10 != null) {
            return x10;
        }
        if (z10) {
            return y(context, str, z11);
        }
        d(context, str, z11, hVar);
        return null;
    }

    private final boolean B(final g4.k kVar, final int i10, final boolean z10) {
        if (i10 == 0) {
            return false;
        }
        J(kVar, new Runnable() { // from class: y3.u0
            @Override // java.lang.Runnable
            public final void run() {
                w0.C(z10, kVar, i10);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(boolean z10, g4.k kVar, int i10) {
        aa.k.f(kVar, "$imageView");
        if (z10 && (kVar instanceof g4.j)) {
            ((g4.j) kVar).setGifImageResource(i10);
        } else {
            kVar.setImageResource(i10);
        }
    }

    private final boolean D(final g4.k kVar, int i10, Context context) {
        final PictureDrawable pictureDrawable;
        if (i10 == 0) {
            return false;
        }
        try {
            pictureDrawable = new PictureDrawable(e2.g.j(context, i10).n());
        } catch (e2.j e10) {
            u3.g0.f34465j.w(e10);
            pictureDrawable = null;
        }
        J(kVar, new Runnable() { // from class: y3.v0
            @Override // java.lang.Runnable
            public final void run() {
                w0.E(pictureDrawable, kVar);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(PictureDrawable pictureDrawable, g4.k kVar) {
        aa.k.f(kVar, "$imageView");
        if (pictureDrawable != null) {
            kVar.setLayerType(1, null);
            kVar.setImageDrawable(pictureDrawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(w0 w0Var, Context context, String str, boolean z10, a4.h hVar) {
        aa.k.f(w0Var, "this$0");
        aa.k.f(context, "$context");
        aa.k.f(str, "$imageName");
        Drawable y10 = w0Var.y(context, str, z10);
        if (hVar != null) {
            hVar.a(y10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(g4.k kVar, Drawable drawable, boolean z10) {
        aa.k.f(kVar, "$imageView");
        y4.c.f(kVar, drawable, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(g4.k kVar, Drawable drawable) {
        aa.k.f(kVar, "$icon");
        aa.k.f(drawable, "$it");
        kVar.setImageDrawable(drawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(g4.k kVar, Drawable drawable) {
        aa.k.f(kVar, "$icon");
        aa.k.f(drawable, "$it");
        kVar.setImageDrawable(drawable);
    }

    private final void J(g4.k kVar, Runnable runnable) {
        y4.c.h(kVar);
        runnable.run();
    }

    private final Drawable x(Context context, String str) {
        String e10;
        i3.c b10 = u3.g0.f34471p.b(context, str);
        if (b10 == null || (e10 = b10.e()) == null) {
            return null;
        }
        return x0.l(context, e10);
    }

    private final Drawable y(Context context, String str, boolean z10) {
        String e10;
        i3.c b10 = u3.g0.f34471p.b(context, str);
        if (b10 == null || (e10 = b10.e()) == null) {
            return null;
        }
        return x0.n(context, e10, e10, z10);
    }

    private final String z(String str) {
        if (n2.k(str) || ha.q.n(FirebaseAnalytics.Param.CONTENT, Uri.parse(str).getScheme(), true)) {
            return str;
        }
        u3.h0 h0Var = u3.g0.f34456a.get().f27247h;
        if (h0Var != null) {
            return h0Var.i(str);
        }
        return null;
    }

    @Override // u3.m
    public void a(Context context, g4.k kVar, String str, boolean z10, boolean z11) {
        aa.k.f(context, "context");
        aa.k.f(kVar, "imageView");
        aa.k.f(str, "imageUrl");
        if (str.length() == 0) {
            if (z10) {
                kVar.setImageTag(null);
                y4.c.h(kVar);
                y4.c.f(kVar, u3.g0.f34471p.d(context, "imageStub"), true);
                return;
            }
            return;
        }
        y4.c.g(kVar);
        if (!ha.q.B(str, com.medallia.digital.mobilesdk.o2.f23978c, false, 2, null) || n2.k(str)) {
            m(context, kVar, str, z10, z11);
            return;
        }
        String baseName = FilenameUtils.getBaseName(str);
        aa.k.e(baseName, "resourceName");
        j(context, kVar, baseName);
    }

    @Override // u3.m
    public void b() {
        x0.e();
    }

    @Override // u3.m
    public File c(Context context, String str) {
        aa.k.f(context, "context");
        aa.k.f(str, "imageUrl");
        String z10 = z(str);
        if (z10 == null) {
            return null;
        }
        return x0.j(context).r(z10);
    }

    @Override // u3.m
    public void d(final Context context, final String str, final boolean z10, final a4.h hVar) {
        aa.k.f(context, "context");
        aa.k.f(str, "imageName");
        this.f36358a.execute(new Runnable() { // from class: y3.r0
            @Override // java.lang.Runnable
            public final void run() {
                w0.F(w0.this, context, str, z10, hVar);
            }
        });
    }

    @Override // u3.m
    public Drawable e(Context context, String str, boolean z10, a4.h hVar) {
        aa.k.f(context, "context");
        return A(context, str, false, hVar, z10);
    }

    @Override // u3.m
    public void f(g4.k kVar, String str) {
        aa.k.f(kVar, "view");
        aa.k.f(str, "imageName");
        if (str.length() > 0) {
            a4.e eVar = new a4.e(kVar);
            Context context = kVar.getContext();
            aa.k.e(context, "view.context");
            eVar.a(A(context, str, false, eVar, false));
        }
    }

    @Override // u3.m
    public Drawable g(Context context, String str, boolean z10, boolean z11) {
        aa.k.f(context, "context");
        return A(context, str, z11, null, z10);
    }

    @Override // u3.m
    public void h(View view, p3.j jVar, String str) {
        aa.k.f(view, "view");
        aa.k.f(str, "imageName");
        if (str.length() > 0) {
            a4.f fVar = new a4.f(view, jVar);
            Context context = view.getContext();
            aa.k.e(context, "view.context");
            fVar.a(A(context, str, false, fVar, false));
        }
    }

    @Override // u3.m
    public Drawable i(Context context, String str, boolean z10) {
        aa.k.f(context, "context");
        return A(context, str, false, null, z10);
    }

    @Override // u3.m
    public void j(Context context, g4.k kVar, String str) {
        aa.k.f(context, "context");
        aa.k.f(kVar, "icon");
        aa.k.f(str, "imageName");
        n(context, kVar, str, false);
    }

    @Override // u3.m
    public Uri k(Context context, String str) {
        aa.k.f(context, "context");
        aa.k.f(str, "imageName");
        if (str.length() <= 0) {
            return null;
        }
        x0.c q10 = x0.q(context, str);
        aa.k.e(q10, "getImageFile(context, imageName)");
        try {
            if (q10.c()) {
                try {
                    return o2.a.c(context, q10.d());
                } catch (IOException e10) {
                    u3.g0.f34465j.a("Error sharing image", e10);
                }
            }
            return null;
        } finally {
            q10.b();
        }
    }

    @Override // u3.m
    public Bitmap l(Context context, String str) {
        aa.k.f(context, "context");
        aa.k.f(str, "imageUrl");
        return w(context, str, false);
    }

    @Override // u3.m
    public void m(Context context, final g4.k kVar, String str, final boolean z10, boolean z11) {
        boolean G;
        String str2;
        boolean z12;
        String e10;
        aa.k.f(context, "context");
        aa.k.f(kVar, "imageView");
        aa.k.f(str, "imageUri");
        if (str.length() == 0) {
            kVar.setImageTag(null);
            final Drawable d10 = u3.g0.f34471p.d(context, "imageStub");
            J(kVar, new Runnable() { // from class: y3.q0
                @Override // java.lang.Runnable
                public final void run() {
                    w0.G(g4.k.this, d10, z10);
                }
            });
            return;
        }
        w1.a aVar = w1.f36359b;
        if (ha.q.B(str, aVar.a(), false, 2, null)) {
            j(context, kVar, aVar.b(str));
            return;
        }
        if (ha.q.m(str, ".svg", false, 2, null)) {
            if (D(kVar, u3.g0.f34471p.i(str, "raw"), context)) {
                return;
            }
        } else if (B(kVar, u3.g0.f34471p.a(str), ha.q.m(str, ".gif", false, 2, null))) {
            return;
        }
        if (n2.k(str)) {
            str2 = str;
            z12 = false;
        } else {
            G = ha.r.G(str, "://", false, 2, null);
            if (!G) {
                i3.c g10 = u3.g0.f34471p.g(context, str);
                if (g10 == null || (e10 = g10.e()) == null) {
                    u3.h0 h0Var = u3.g0.f34456a.get().f27247h;
                    if (h0Var != null) {
                        str = h0Var.i(str);
                    } else {
                        str2 = null;
                    }
                } else {
                    str2 = e10;
                }
                z12 = true;
            }
            str2 = str;
            z12 = true;
        }
        kVar.setImageTag(str2);
        kVar.setImageBitmap(null);
        x0.j(context).i(str2, kVar, z12, z11, false);
    }

    @Override // u3.m
    public void n(Context context, final g4.k kVar, String str, boolean z10) {
        String e10;
        Runnable runnable;
        aa.k.f(context, "context");
        aa.k.f(kVar, "icon");
        aa.k.f(str, "imageName");
        if (str.length() == 0) {
            return;
        }
        i3.c b10 = u3.g0.f34471p.b(context, str);
        if (b10 != null) {
            int e11 = u3.g0.f34471p.e(str, "raw", false);
            String e12 = b10.e();
            aa.k.e(e12, "file.uri");
            if (ha.q.m(e12, ".gif", false, 2, null) && B(kVar, e11, true)) {
                return;
            }
            String e13 = b10.e();
            aa.k.e(e13, "file.uri");
            if (ha.q.m(e13, ".svg", false, 2, null) && D(kVar, e11, context)) {
                return;
            }
        }
        final Drawable c10 = u3.g0.f34471p.c(context, str);
        if (c10 != null) {
            runnable = new Runnable() { // from class: y3.s0
                @Override // java.lang.Runnable
                public final void run() {
                    w0.H(g4.k.this, c10);
                }
            };
        } else {
            final Drawable x10 = x(context, str);
            if (x10 == null) {
                if (b10 == null || (e10 = b10.e()) == null) {
                    return;
                }
                kVar.setImageTag(e10);
                x0.j(context).i(e10, kVar, false, z10, b10.f());
                return;
            }
            runnable = new Runnable() { // from class: y3.t0
                @Override // java.lang.Runnable
                public final void run() {
                    w0.I(g4.k.this, x10);
                }
            };
        }
        J(kVar, runnable);
    }

    @Override // u3.m
    public Drawable o(Context context, String str) {
        aa.k.f(context, "context");
        return A(context, str, false, null, false);
    }

    @Override // u3.m
    public void p(View view, String str) {
        aa.k.f(view, "view");
        aa.k.f(str, "imageName");
        h(view, null, str);
    }

    public Bitmap w(Context context, String str, boolean z10) {
        aa.k.f(context, "context");
        aa.k.f(str, "imageUrl");
        String z11 = z(str);
        if (z11 == null) {
            return null;
        }
        return x0.j(context).k(z11, z10);
    }
}
