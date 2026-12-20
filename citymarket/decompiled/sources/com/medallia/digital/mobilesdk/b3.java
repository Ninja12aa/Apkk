package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.content.DialogInterface;
import com.medallia.digital.mobilesdk.c3;
import com.medallia.digital.mobilesdk.q3;

/* loaded from: classes3.dex */
final class b3 implements q3.f {

    /* renamed from: j, reason: collision with root package name */
    private static b3 f23062j;

    /* renamed from: a, reason: collision with root package name */
    private final d3 f23063a;

    /* renamed from: b, reason: collision with root package name */
    private InviteData f23064b;

    /* renamed from: c, reason: collision with root package name */
    private androidx.appcompat.app.c f23065c;

    /* renamed from: d, reason: collision with root package name */
    private DialogInterface.OnClickListener f23066d;

    /* renamed from: e, reason: collision with root package name */
    private InviteData f23067e;

    /* renamed from: f, reason: collision with root package name */
    private h4 f23068f;

    /* renamed from: g, reason: collision with root package name */
    private h f23069g;

    /* renamed from: h, reason: collision with root package name */
    private MDAppearanceMode f23070h = MDAppearanceMode.light;

    /* renamed from: i, reason: collision with root package name */
    private t5 f23071i;

    class a extends t4 {
        a() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            b3.this.g();
        }
    }

    class b extends t4 {
        b() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            b3.this.f();
        }
    }

    class c extends x {
        c() {
        }

        @Override // com.medallia.digital.mobilesdk.x
        void a() {
            b3.this.a(Boolean.TRUE);
        }

        @Override // com.medallia.digital.mobilesdk.x
        void b(c3 c3Var) {
            b3.this.f23063a.a((c3.b) null);
            b3.this.f23068f = null;
            b3.this.a(Boolean.FALSE);
        }

        @Override // com.medallia.digital.mobilesdk.x
        void c(c3 c3Var) {
            if (b3.this.f23066d != null) {
                b3.this.f23066d.onClick(null, 0);
            }
            b3.this.f23063a.a((c3.b) null);
            b3.this.f23068f = null;
        }

        @Override // com.medallia.digital.mobilesdk.x
        void a(c3 c3Var) {
            b3.this.f23063a.a((c3.b) null);
            b3.this.f23068f = null;
            b3.this.a(Boolean.FALSE);
        }

        @Override // com.medallia.digital.mobilesdk.x
        void a(h4 h4Var) {
        }
    }

    class d implements DialogInterface.OnClickListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (b3.this.f23066d != null) {
                b3.this.f23066d.onClick(dialogInterface, i10);
            }
            if (dialogInterface != null) {
                dialogInterface.dismiss();
                b3.this.f23065c = null;
            }
            b3.this.f23063a.a((c3.b) null);
        }
    }

    class e implements DialogInterface.OnClickListener {
        e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (dialogInterface != null) {
                dialogInterface.dismiss();
                b3.this.f23065c = null;
            }
            b3.this.f23063a.a((c3.b) null);
            b3.this.a(Boolean.FALSE);
        }
    }

    class f implements DialogInterface.OnClickListener {
        f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (dialogInterface != null) {
                dialogInterface.dismiss();
                b3.this.f23065c = null;
            }
            b3.this.f23063a.a((c3.b) null);
            b3.this.a(Boolean.FALSE);
        }
    }

    class g implements DialogInterface.OnCancelListener {
        g() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (dialogInterface != null) {
                dialogInterface.dismiss();
                b3.this.f23065c = null;
            }
            b3.this.f23063a.a((c3.b) null);
            b3.this.a(Boolean.FALSE);
        }
    }

    protected interface h {
        void a(boolean z10);
    }

    private b3() {
        d3 d3Var = new d3();
        this.f23063a = d3Var;
        d3Var.b(true);
        q3.b().a(this);
    }

    protected static b3 d() {
        if (f23062j == null) {
            f23062j = new b3();
        }
        return f23062j;
    }

    private boolean e() {
        return (q3.b().f() || q3.b().a("com.medallia.digital.mobilesdk.MedalliaFullFormActivity") || q3.b().a("com.medallia.digital.mobilesdk.MedalliaModalFormActivity")) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.f23063a.a(false);
        InviteData inviteData = this.f23067e;
        if (inviteData != null) {
            this.f23068f = this.f23063a.a(inviteData.getBannerData(), this.f23071i, new c());
        }
        h4 h4Var = this.f23068f;
        if (h4Var != null) {
            h4Var.B();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        this.f23063a.a(false);
        androidx.appcompat.app.c a10 = this.f23063a.a(this.f23064b, this.f23070h, new d(), new e(), new f(), new g());
        this.f23065c = a10;
        if (a10 != null) {
            a(Boolean.TRUE);
            this.f23065c.show();
        }
    }

    private void h() {
        if (e() && this.f23063a.l()) {
            androidx.appcompat.app.c cVar = this.f23065c;
            if (cVar != null) {
                cVar.dismiss();
                this.f23065c = null;
                try {
                    ((Activity) g4.c().d().getBaseContext()).runOnUiThread(new a());
                } catch (Exception e10) {
                    z3.c(e10.getMessage());
                }
            }
            h4 h4Var = this.f23068f;
            if (h4Var != null) {
                h4Var.b();
                this.f23068f = null;
                try {
                    ((Activity) g4.c().d().getBaseContext()).runOnUiThread(new b());
                } catch (Exception e11) {
                    z3.c(e11.getMessage());
                }
            }
        }
    }

    @Override // com.medallia.digital.mobilesdk.q3.f
    public void b() {
        h();
    }

    public void i() {
        this.f23069g = null;
    }

    public void c() {
        if (this.f23068f != null) {
            this.f23063a.a((c3.b) null);
            this.f23068f.b();
            this.f23068f = null;
        }
    }

    @Override // com.medallia.digital.mobilesdk.q3.f
    public void a() {
        if (this.f23063a.l()) {
            this.f23063a.c();
        }
    }

    public void a(InviteData inviteData, DialogInterface.OnClickListener onClickListener, MDAppearanceMode mDAppearanceMode) {
        this.f23064b = inviteData;
        this.f23066d = onClickListener;
        this.f23070h = mDAppearanceMode;
        g();
    }

    public void a(h hVar) {
        this.f23069g = hVar;
    }

    public void a(h2 h2Var, DialogInterface.OnClickListener onClickListener, t5 t5Var) {
        if (h2Var != null) {
            this.f23071i = t5Var;
            this.f23067e = h2Var.getInviteData();
            this.f23066d = onClickListener;
            f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Boolean bool) {
        h hVar = this.f23069g;
        if (hVar != null) {
            hVar.a(bool.booleanValue());
        }
    }
}
