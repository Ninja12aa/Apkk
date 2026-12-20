package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.content.DialogInterface;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.l1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C2560l1 implements A1.f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static C2560l1 f25041k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2572n1 f25042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InviteData f25043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.appcompat.app.e f25044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DialogInterface.OnClickListener f25045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InviteData f25046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DialogInterfaceOnCancelListenerC2501b2 f25047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h f25048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MDAppearanceMode f25049h = MDAppearanceMode.light;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f25050i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private O2 f25051j;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.l1$a */
    public class a extends RunnableC2573n2 {
        public a() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            C2560l1.this.g();
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.l1$b */
    public class b extends RunnableC2573n2 {
        public b() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            C2560l1.this.f();
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.l1$c */
    public class c extends AbstractC2619w {
        public c() {
        }

        @Override // com.medallia.digital.mobilesdk.AbstractC2619w
        public void a() {
            C2560l1.this.a(Boolean.TRUE);
        }

        @Override // com.medallia.digital.mobilesdk.AbstractC2619w
        public void a(DialogInterfaceOnCancelListenerC2501b2 dialogInterfaceOnCancelListenerC2501b2) {
        }

        @Override // com.medallia.digital.mobilesdk.AbstractC2619w
        public void a(C2566m1 c2566m1) {
            C2560l1.this.f25042a.a((C2566m1.b) null);
            C2560l1 c2560l1 = C2560l1.this;
            c2560l1.f25047f = null;
            c2560l1.a(Boolean.FALSE);
        }

        @Override // com.medallia.digital.mobilesdk.AbstractC2619w
        public void b(C2566m1 c2566m1) {
            C2560l1.this.f25042a.a((C2566m1.b) null);
            C2560l1 c2560l1 = C2560l1.this;
            c2560l1.f25047f = null;
            c2560l1.a(Boolean.FALSE);
        }

        @Override // com.medallia.digital.mobilesdk.AbstractC2619w
        public void c(C2566m1 c2566m1) {
            DialogInterface.OnClickListener onClickListener = C2560l1.this.f25045d;
            if (onClickListener != null) {
                onClickListener.onClick(null, 0);
            }
            C2560l1.this.f25042a.a((C2566m1.b) null);
            C2560l1.this.f25047f = null;
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.l1$d */
    public class d implements DialogInterface.OnClickListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            DialogInterface.OnClickListener onClickListener = C2560l1.this.f25045d;
            if (onClickListener != null) {
                onClickListener.onClick(dialogInterface, i10);
            }
            if (dialogInterface != null) {
                dialogInterface.dismiss();
                C2560l1.this.f25044c = null;
            }
            C2560l1.this.f25042a.a((C2566m1.b) null);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.l1$e */
    public class e implements DialogInterface.OnClickListener {
        public e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (dialogInterface != null) {
                dialogInterface.dismiss();
                C2560l1.this.f25044c = null;
            }
            C2560l1.this.f25042a.a((C2566m1.b) null);
            C2560l1.this.a(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.l1$f */
    public class f implements DialogInterface.OnClickListener {
        public f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (dialogInterface != null) {
                dialogInterface.dismiss();
                C2560l1.this.f25044c = null;
            }
            C2560l1.this.f25042a.a((C2566m1.b) null);
            C2560l1.this.a(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.l1$g */
    public class g implements DialogInterface.OnCancelListener {
        public g() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            if (dialogInterface != null) {
                dialogInterface.dismiss();
                C2560l1.this.f25044c = null;
            }
            C2560l1.this.f25042a.a((C2566m1.b) null);
            C2560l1.this.a(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.l1$h */
    public interface h {
        void a(boolean z10);
    }

    private C2560l1() {
        C2572n1 c2572n1 = new C2572n1();
        this.f25042a = c2572n1;
        c2572n1.b(true);
        A1.b().a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Boolean bool) {
        h hVar = this.f25048g;
        if (hVar != null) {
            hVar.a(bool.booleanValue());
        }
    }

    public static C2560l1 d() {
        if (f25041k == null) {
            f25041k = new C2560l1();
        }
        return f25041k;
    }

    private boolean e() {
        return (A1.b().f() || A1.b().a("com.medallia.digital.mobilesdk.MedalliaFullFormActivity") || A1.b().a("com.medallia.digital.mobilesdk.MedalliaModalFormActivity")) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.f25042a.a(false);
        InviteData inviteData = this.f25046e;
        if (inviteData != null) {
            this.f25047f = this.f25042a.a(inviteData.getBannerData(), this.f25051j, new c());
        }
        DialogInterfaceOnCancelListenerC2501b2 dialogInterfaceOnCancelListenerC2501b2 = this.f25047f;
        if (dialogInterfaceOnCancelListenerC2501b2 != null) {
            dialogInterfaceOnCancelListenerC2501b2.B();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        this.f25042a.a(false);
        androidx.appcompat.app.e eVarA = this.f25042a.a(this.f25043b, this.f25049h, this.f25050i, new d(), new e(), new f(), new g());
        this.f25044c = eVarA;
        if (eVarA != null) {
            a(Boolean.TRUE);
            this.f25044c.show();
        }
    }

    private void h() {
        if (e() && this.f25042a.l()) {
            androidx.appcompat.app.e eVar = this.f25044c;
            if (eVar != null) {
                eVar.dismiss();
                this.f25044c = null;
                try {
                    ((Activity) S1.c().d().getBaseContext()).runOnUiThread(new a());
                } catch (Exception e10) {
                    J1.c(e10.getMessage());
                }
            }
            DialogInterfaceOnCancelListenerC2501b2 dialogInterfaceOnCancelListenerC2501b2 = this.f25047f;
            if (dialogInterfaceOnCancelListenerC2501b2 != null) {
                dialogInterfaceOnCancelListenerC2501b2.b();
                this.f25047f = null;
                try {
                    ((Activity) S1.c().d().getBaseContext()).runOnUiThread(new b());
                } catch (Exception e11) {
                    J1.c(e11.getMessage());
                }
            }
        }
    }

    @Override // com.medallia.digital.mobilesdk.A1.f
    public void a() {
        if (this.f25042a.l()) {
            this.f25042a.c();
        }
    }

    public void a(InviteData inviteData, DialogInterface.OnClickListener onClickListener, MDAppearanceMode mDAppearanceMode, boolean z10) {
        this.f25043b = inviteData;
        this.f25045d = onClickListener;
        this.f25049h = mDAppearanceMode;
        this.f25050i = z10;
        g();
    }

    public void a(O0 o10, DialogInterface.OnClickListener onClickListener, O2 o11) {
        if (o10 != null) {
            this.f25051j = o11;
            this.f25046e = o10.getInviteData();
            this.f25045d = onClickListener;
            f();
        }
    }

    public void a(h hVar) {
        this.f25048g = hVar;
    }

    @Override // com.medallia.digital.mobilesdk.A1.f
    public void b() {
        h();
    }

    public void c() {
        if (this.f25047f != null) {
            this.f25042a.a((C2566m1.b) null);
            this.f25047f.b();
            this.f25047f = null;
        }
    }

    public void i() {
        this.f25048g = null;
    }
}
