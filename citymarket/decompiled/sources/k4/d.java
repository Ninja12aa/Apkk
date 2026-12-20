package k4;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.c;
import com.google.firebase.analytics.FirebaseAnalytics;
import d3.j;
import i2.d0;
import i2.w;
import java.io.File;
import n5.f;
import u3.g0;
import y3.f1;

/* loaded from: classes.dex */
public class d implements DialogInterface.OnClickListener, j, f.a {

    /* renamed from: a, reason: collision with root package name */
    private final Context f30130a;

    /* renamed from: b, reason: collision with root package name */
    private final d5.c f30131b;

    /* renamed from: c, reason: collision with root package name */
    private final b f30132c;

    /* renamed from: d, reason: collision with root package name */
    private c6.a[] f30133d;

    /* renamed from: e, reason: collision with root package name */
    private androidx.appcompat.app.c f30134e;

    /* renamed from: f, reason: collision with root package name */
    private Uri f30135f;

    public d(Context context, d5.c cVar, b bVar) {
        this.f30130a = context;
        this.f30131b = cVar;
        this.f30132c = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(int i10, Activity activity) {
        c(this.f30133d[i10], activity);
    }

    @Override // n5.f.a
    public void a(boolean z10, File file) {
        this.f30132c.j(Uri.fromFile(file), z10, true);
    }

    protected void c(c6.a aVar, Activity activity) {
        Intent a10 = aVar.a();
        if (a10.resolveActivity(activity.getPackageManager()) == null) {
            g0.f34468m.c(this.f30130a, g0.f34473r.q(w.D));
        } else {
            this.f30135f = (Uri) f1.g(a10, "output", Uri.class);
            activity.startActivityForResult(a10, aVar.f());
        }
    }

    public void d() {
        androidx.appcompat.app.c cVar = this.f30134e;
        if (cVar != null) {
            cVar.dismiss();
            this.f30134e = null;
        }
    }

    public void f(Uri uri) {
        if (uri == null || !FirebaseAnalytics.Param.CONTENT.equalsIgnoreCase(uri.getScheme())) {
            this.f30132c.j(uri, true, true);
            return;
        }
        Context context = this.f30130a;
        f.c(context, uri, context.getCacheDir(), this);
        this.f30132c.setLoadingForCopying(true);
    }

    public void g() {
        String controlType;
        String[] strArr;
        controlType = this.f30132c.getControlType();
        controlType.hashCode();
        switch (controlType) {
            case "AudioView":
                strArr = new String[]{g0.f34473r.q(w.M), g0.f34473r.q(w.Q)};
                this.f30133d = new c6.a[]{c6.a.f5769f, c6.a.f5772i};
                break;
            case "PhotoEditor":
                strArr = new String[]{g0.f34473r.q(w.X), g0.f34473r.q(w.R)};
                this.f30133d = new c6.a[]{c6.a.f5767d, c6.a.f5770g};
                break;
            case "VideoView":
                strArr = new String[]{g0.f34473r.q(w.N), g0.f34473r.q(w.S)};
                this.f30133d = new c6.a[]{c6.a.f5768e, c6.a.f5771h};
                break;
            default:
                throw new IllegalArgumentException("Invalid control type: " + controlType);
        }
        this.f30134e = new c.a(this.f30130a).setTitle(w.f29199t0).setItems(strArr, this).show();
    }

    @Override // d3.j
    public boolean k(int i10, int i11, Intent intent) {
        if (i11 != -1) {
            return false;
        }
        Uri uri = null;
        if (!b6.b.d(i10)) {
            if (!b6.b.e(i10)) {
                return false;
            }
            Uri uri2 = this.f30135f;
            if (uri2 == null) {
                uri2 = (intent == null || intent.getData() == null) ? null : intent.getData();
            }
            f(uri2);
            this.f30135f = null;
            return true;
        }
        if (intent == null || intent.getData() == null) {
            g0.f34465j.b("Intent or its data was null.");
        } else {
            uri = intent.getData();
            if (uri.getScheme() == null) {
                uri = Uri.parse("file://" + uri.toString());
            }
        }
        f(uri);
        return true;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, final int i10) {
        if (i10 < 0 || i10 >= this.f30133d.length) {
            throw new IllegalArgumentException(String.format("Invalid index '%s'.", Integer.valueOf(i10)));
        }
        com.genexus.android.core.activities.b f10 = this.f30131b.p().f();
        if (f10 != null) {
            f10.T(this);
        }
        final Activity e10 = this.f30131b.p().e();
        if (!g0.f34478w.a("android.permission.CAMERA") || g0.f34478w.e(new String[]{"android.permission.CAMERA"})) {
            c(this.f30133d[i10], e10);
        } else {
            new d0.b(e10).n("android.permission.CAMERA").r(584).c().k(new Runnable() { // from class: k4.c
                @Override // java.lang.Runnable
                public final void run() {
                    d.this.e(i10, e10);
                }
            }).d().l();
        }
    }
}
