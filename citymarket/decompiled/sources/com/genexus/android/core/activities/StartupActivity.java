package com.genexus.android.core.activities;

import android.R;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.appcompat.app.c;
import com.genexus.android.core.controls.r1;
import com.google.android.material.snackbar.Snackbar;
import i2.g;
import java.util.Arrays;
import x2.h1;

/* loaded from: classes.dex */
public class StartupActivity extends w implements u4.f {

    /* renamed from: t, reason: collision with root package name */
    public static final a f6546t = new a(null);

    /* renamed from: p, reason: collision with root package name */
    private r1.d f6547p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f6548q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f6549r;

    /* renamed from: s, reason: collision with root package name */
    private u4.g f6550s;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    private final String j0(int i10) {
        String string = getString(i10);
        aa.k.e(string, "getString(resId)");
        return (!x3.v.d(string) || ha.q.n(string, "(none)", true)) ? "" : string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(StartupActivity startupActivity) {
        aa.k.f(startupActivity, "this$0");
        r1.d dVar = startupActivity.f6547p;
        if (dVar != null) {
            dVar.f(startupActivity);
        }
        startupActivity.f6547p = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(StartupActivity startupActivity, String str, DialogInterface dialogInterface, int i10) {
        aa.k.f(startupActivity, "this$0");
        u4.g gVar = startupActivity.f6550s;
        if (gVar == null) {
            aa.k.s("presenter");
            gVar = null;
        }
        gVar.p(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(StartupActivity startupActivity, DialogInterface dialogInterface, int i10) {
        aa.k.f(startupActivity, "this$0");
        startupActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n0(StartupActivity startupActivity, DialogInterface dialogInterface, int i10) {
        aa.k.f(startupActivity, "this$0");
        startupActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(StartupActivity startupActivity) {
        u3.q qVar;
        String str;
        aa.k.f(startupActivity, "this$0");
        if (startupActivity.f6548q) {
            qVar = u3.g0.f34465j;
            str = "not show sync progress, already done";
        } else {
            if (!startupActivity.isFinishing() && !startupActivity.isDestroyed()) {
                r1.d dVar = startupActivity.f6547p;
                if (dVar == null || dVar == null) {
                    return;
                }
                dVar.d(startupActivity, u3.g0.f34473r.q(i2.w.J), u3.g0.f34473r.q(i2.w.I));
                return;
            }
            qVar = u3.g0.f34465j;
            str = "not show sync progress, already finished activity";
        }
        qVar.b(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p0(StartupActivity startupActivity, DialogInterface dialogInterface, int i10) {
        aa.k.f(startupActivity, "this$0");
        startupActivity.finish();
    }

    @Override // u4.f
    public void B(Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW");
        u3.g0.f34465j.b("launchApkInstaller apk install " + uri);
        intent.setFlags(268435456);
        intent.addFlags(1);
        intent.setDataAndType(uri, "application/vnd.android.package-archive");
        if (intent.resolveActivity(getPackageManager()) == null) {
            u3.g0.f34468m.a(this, i2.w.D);
            return;
        }
        u3.g0.f34465j.b("Start apk install intent " + intent);
        startActivity(intent);
    }

    @Override // u4.f
    public void C(final String str) {
        new c.a(this).setTitle(i2.w.A).setMessage(i2.w.B).setCancelable(false).setPositiveButton(i2.w.f29173g0, new DialogInterface.OnClickListener() { // from class: com.genexus.android.core.activities.m0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                StartupActivity.l0(StartupActivity.this, str, dialogInterface, i10);
            }
        }).setNegativeButton(i2.w.f29175h0, new DialogInterface.OnClickListener() { // from class: com.genexus.android.core.activities.n0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                StartupActivity.m0(StartupActivity.this, dialogInterface, i10);
            }
        }).show();
    }

    @Override // u4.f
    public void H() {
        View findViewById = getWindow().findViewById(R.id.content);
        String j02 = j0(i2.w.f29163b0);
        if (findViewById == null || j02.length() <= 0) {
            return;
        }
        Snackbar.make(findViewById, j02, -1).show();
    }

    @Override // u4.f
    public void I() {
        r1 r1Var = new r1();
        this.f6547p = r1Var.d();
        p3.j i10 = u3.g0.f34475t.i("AnimationProgressIndicator");
        if (i10 != null) {
            r1Var.i(this, i10);
            r1.d dVar = this.f6547p;
            if (dVar != null) {
                dVar.o(this, i10.getName());
            }
        }
        u3.g0.f34458c.c(new Runnable() { // from class: com.genexus.android.core.activities.k0
            @Override // java.lang.Runnable
            public final void run() {
                StartupActivity.o0(StartupActivity.this);
            }
        }, 2000L);
    }

    @Override // u4.k
    public void M() {
        finish();
    }

    @Override // u4.f
    public void P(e3.h0 h0Var) {
        aa.k.f(h0Var, "mainView");
        ActivityHelper.y(this);
        u3.g0.f34456a.b(h1.a(this, h0Var.h0()), getIntent(), r3.d.e());
        ActivityHelper.w(this);
    }

    @Override // u4.f
    public void R(String str, String str2, int i10) {
        u3.g0.f34469n.k(164251, str, str2, i10, true);
    }

    @Override // u4.f
    public void S() {
        u3.g0.f34469n.e(164251);
    }

    @Override // u4.f
    public void b(String str, int i10) {
        this.f6549r = u3.g0.f34456a.get().T();
        k.n(this, str, true, i10);
    }

    @Override // u4.j.a
    public u4.j g(e3.z zVar, boolean z10) {
        aa.k.f(zVar, "genexusApplication");
        u4.g gVar = new u4.g(zVar, this, z10);
        this.f6550s = gVar;
        return gVar;
    }

    @Override // androidx.fragment.app.e, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.f6549r) {
            u3.g0.f34456a.getDefinition().P(false);
            finish();
        }
    }

    @Override // u4.f
    public void r() {
        new c.a(this).setMessage(i2.w.W).setPositiveButton(i2.w.f29173g0, new DialogInterface.OnClickListener() { // from class: com.genexus.android.core.activities.l0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                StartupActivity.n0(StartupActivity.this, dialogInterface, i10);
            }
        }).show();
    }

    @Override // u4.f
    public void t() {
        this.f6548q = true;
        u3.g0.f34458c.h(new Runnable() { // from class: com.genexus.android.core.activities.o0
            @Override // java.lang.Runnable
            public final void run() {
                StartupActivity.k0(StartupActivity.this);
            }
        });
    }

    @Override // u4.f
    public void u(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        if (intent.resolveActivity(getPackageManager()) == null) {
            u3.g0.f34468m.a(this, i2.w.D);
        } else {
            startActivity(intent);
        }
    }

    @Override // u4.f
    public void w() {
        String j02 = j0(i2.w.f29163b0);
        String j03 = j0(i2.w.f29180k);
        if (j02.length() == 0 && j03.length() == 0) {
            finish();
        }
        c.a aVar = new c.a(this);
        aVar.setPositiveButton(i2.w.f29173g0, new DialogInterface.OnClickListener() { // from class: com.genexus.android.core.activities.j0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                StartupActivity.p0(StartupActivity.this, dialogInterface, i10);
            }
        });
        if (j02.length() > 0) {
            aVar.setTitle(j02);
        }
        if (j03.length() > 0) {
            aVar.setMessage(j03);
        }
        aVar.show();
    }

    @Override // u4.f
    public void x(Uri uri, g.c cVar) {
        i2.g.e(uri, this, cVar);
        View findViewById = getWindow().findViewById(R.id.content);
        if (findViewById != null) {
            Snackbar.make(findViewById, i2.w.f29178j, -2).show();
        }
    }

    @Override // u4.f
    public void y(String str, String str2) {
        aa.x xVar = aa.x.f550a;
        String q10 = u3.g0.f34473r.q(i2.w.f29198t);
        aa.k.e(q10, "Strings.getResource(R.st…g.GXM_InvalidApplication)");
        String format = String.format(q10, Arrays.copyOf(new Object[]{str, str2}, 2));
        aa.k.e(format, "format(format, *args)");
        u3.g0.f34468m.b(this, format);
    }
}
