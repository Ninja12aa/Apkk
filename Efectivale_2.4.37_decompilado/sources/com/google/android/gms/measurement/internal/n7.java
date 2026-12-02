package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.os.Bundle;
import com.onesignal.outcomes.OSOutcomeConstants;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class n7 extends x3 {

    /* renamed from: c, reason: collision with root package name */
    private volatile f7 f8478c;

    /* renamed from: d, reason: collision with root package name */
    private volatile f7 f8479d;

    /* renamed from: e, reason: collision with root package name */
    protected f7 f8480e;

    /* renamed from: f, reason: collision with root package name */
    private final Map f8481f;

    /* renamed from: g, reason: collision with root package name */
    private Activity f8482g;

    /* renamed from: h, reason: collision with root package name */
    private volatile boolean f8483h;

    /* renamed from: i, reason: collision with root package name */
    private volatile f7 f8484i;

    /* renamed from: j, reason: collision with root package name */
    private f7 f8485j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f8486k;

    /* renamed from: l, reason: collision with root package name */
    private final Object f8487l;

    public n7(v4 v4Var) {
        super(v4Var);
        this.f8487l = new Object();
        this.f8481f = new ConcurrentHashMap();
    }

    private final f7 F(Activity activity) {
        t1.e.m(activity);
        f7 f7Var = (f7) this.f8481f.get(activity);
        if (f7Var == null) {
            f7 f7Var2 = new f7(null, t(activity.getClass(), "Activity"), this.f8546a.N().r0());
            this.f8481f.put(activity, f7Var2);
            f7Var = f7Var2;
        }
        if (this.f8484i != null) {
            return this.f8484i;
        }
        return f7Var;
    }

    private final void G(Activity activity, f7 f7Var, boolean z6) {
        f7 f7Var2;
        f7 f7Var3;
        String str;
        if (this.f8478c == null) {
            f7Var2 = this.f8479d;
        } else {
            f7Var2 = this.f8478c;
        }
        f7 f7Var4 = f7Var2;
        if (f7Var.f8256b == null) {
            if (activity != null) {
                str = t(activity.getClass(), "Activity");
            } else {
                str = null;
            }
            f7Var3 = new f7(f7Var.f8255a, str, f7Var.f8257c, f7Var.f8259e, f7Var.f8260f);
        } else {
            f7Var3 = f7Var;
        }
        this.f8479d = this.f8478c;
        this.f8478c = f7Var3;
        this.f8546a.a().z(new i7(this, f7Var3, f7Var4, this.f8546a.c().b(), z6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(f7 f7Var, f7 f7Var2, long j6, boolean z6, Bundle bundle) {
        boolean z7;
        Bundle bundle2;
        String str;
        long j7;
        h();
        boolean z8 = false;
        if (f7Var2 == null || f7Var2.f8257c != f7Var.f8257c || !g7.a(f7Var2.f8256b, f7Var.f8256b) || !g7.a(f7Var2.f8255a, f7Var.f8255a)) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z6 && this.f8480e != null) {
            z8 = true;
        }
        if (z7) {
            if (bundle != null) {
                bundle2 = new Bundle(bundle);
            } else {
                bundle2 = new Bundle();
            }
            Bundle bundle3 = bundle2;
            ba.y(f7Var, bundle3, true);
            if (f7Var2 != null) {
                String str2 = f7Var2.f8255a;
                if (str2 != null) {
                    bundle3.putString("_pn", str2);
                }
                String str3 = f7Var2.f8256b;
                if (str3 != null) {
                    bundle3.putString("_pc", str3);
                }
                bundle3.putLong("_pi", f7Var2.f8257c);
            }
            if (z8) {
                b9 b9Var = this.f8546a.M().f8196e;
                long j8 = j6 - b9Var.f8148b;
                b9Var.f8148b = j6;
                if (j8 > 0) {
                    this.f8546a.N().w(bundle3, j8);
                }
            }
            if (!this.f8546a.z().D()) {
                bundle3.putLong("_mst", 1L);
            }
            if (true != f7Var.f8259e) {
                str = "auto";
            } else {
                str = "app";
            }
            String str4 = str;
            long a7 = this.f8546a.c().a();
            if (f7Var.f8259e) {
                long j9 = f7Var.f8260f;
                if (j9 != 0) {
                    j7 = j9;
                    this.f8546a.I().v(str4, "_vs", j7, bundle3);
                }
            }
            j7 = a7;
            this.f8546a.I().v(str4, "_vs", j7, bundle3);
        }
        if (z8) {
            p(this.f8480e, true, j6);
        }
        this.f8480e = f7Var;
        if (f7Var.f8259e) {
            this.f8485j = f7Var;
        }
        this.f8546a.L().u(f7Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(f7 f7Var, boolean z6, long j6) {
        boolean z7;
        this.f8546a.y().n(this.f8546a.c().b());
        if (f7Var != null && f7Var.f8258d) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (this.f8546a.M().f8196e.d(z7, z6, j6) && f7Var != null) {
            f7Var.f8258d = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void w(n7 n7Var, Bundle bundle, f7 f7Var, f7 f7Var2, long j6) {
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        n7Var.o(f7Var, f7Var2, j6, true, n7Var.f8546a.N().v0(null, "screen_view", bundle, null, false));
    }

    public final void A(Activity activity) {
        synchronized (this.f8487l) {
            this.f8486k = false;
            this.f8483h = true;
        }
        long b7 = this.f8546a.c().b();
        if (!this.f8546a.z().D()) {
            this.f8478c = null;
            this.f8546a.a().z(new k7(this, b7));
        } else {
            f7 F = F(activity);
            this.f8479d = this.f8478c;
            this.f8478c = null;
            this.f8546a.a().z(new l7(this, F, b7));
        }
    }

    public final void B(Activity activity) {
        synchronized (this.f8487l) {
            this.f8486k = true;
            if (activity != this.f8482g) {
                synchronized (this.f8487l) {
                    this.f8482g = activity;
                    this.f8483h = false;
                }
                if (this.f8546a.z().D()) {
                    this.f8484i = null;
                    this.f8546a.a().z(new m7(this));
                }
            }
        }
        if (!this.f8546a.z().D()) {
            this.f8478c = this.f8484i;
            this.f8546a.a().z(new j7(this));
        } else {
            G(activity, F(activity), false);
            z1 y6 = this.f8546a.y();
            y6.f8546a.a().z(new y0(y6, y6.f8546a.c().b()));
        }
    }

    public final void C(Activity activity, Bundle bundle) {
        f7 f7Var;
        if (!this.f8546a.z().D() || bundle == null || (f7Var = (f7) this.f8481f.get(activity)) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong(OSOutcomeConstants.OUTCOME_ID, f7Var.f8257c);
        bundle2.putString("name", f7Var.f8255a);
        bundle2.putString("referrer_name", f7Var.f8256b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0088, code lost:
    
        if (r5.length() <= 100) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b4, code lost:
    
        if (r6.length() <= 100) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(Activity activity, String str, String str2) {
        String str3;
        if (!this.f8546a.z().D()) {
            this.f8546a.b().x().a("setCurrentScreen cannot be called while screen reporting is disabled.");
            return;
        }
        f7 f7Var = this.f8478c;
        if (f7Var == null) {
            this.f8546a.b().x().a("setCurrentScreen cannot be called while no activity active");
            return;
        }
        if (this.f8481f.get(activity) == null) {
            this.f8546a.b().x().a("setCurrentScreen must be called with an activity in the activity lifecycle");
            return;
        }
        if (str2 == null) {
            str2 = t(activity.getClass(), "Activity");
        }
        boolean a7 = g7.a(f7Var.f8256b, str2);
        boolean a8 = g7.a(f7Var.f8255a, str);
        if (a7 && a8) {
            this.f8546a.b().x().a("setCurrentScreen cannot be called with the same class and name");
            return;
        }
        if (str != null) {
            if (str.length() > 0) {
                this.f8546a.z();
            }
            this.f8546a.b().x().b("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            return;
        }
        if (str2 != null) {
            if (str2.length() > 0) {
                this.f8546a.z();
            }
            this.f8546a.b().x().b("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            return;
        }
        k3 v6 = this.f8546a.b().v();
        if (str == null) {
            str3 = "null";
        } else {
            str3 = str;
        }
        v6.c("Setting current screen to name, class", str3, str2);
        f7 f7Var2 = new f7(str, str2, this.f8546a.N().r0());
        this.f8481f.put(activity, f7Var2);
        G(activity, f7Var2, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        if (r2 > 100) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0067, code lost:
    
        if (r4 > 100) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(Bundle bundle, long j6) {
        String str;
        String str2;
        f7 f7Var;
        synchronized (this.f8487l) {
            try {
                if (!this.f8486k) {
                    this.f8546a.b().x().a("Cannot log screen view event when the app is in the background.");
                    return;
                }
                String string = bundle.getString("screen_name");
                if (string != null) {
                    if (string.length() > 0) {
                        int length = string.length();
                        this.f8546a.z();
                    }
                    this.f8546a.b().x().b("Invalid screen name length for screen view. Length", Integer.valueOf(string.length()));
                    return;
                }
                String string2 = bundle.getString("screen_class");
                if (string2 != null) {
                    if (string2.length() > 0) {
                        int length2 = string2.length();
                        this.f8546a.z();
                    }
                    this.f8546a.b().x().b("Invalid screen class length for screen view. Length", Integer.valueOf(string2.length()));
                    return;
                }
                if (string2 == null) {
                    Activity activity = this.f8482g;
                    if (activity != null) {
                        string2 = t(activity.getClass(), "Activity");
                    } else {
                        string2 = "Activity";
                    }
                }
                String str3 = string2;
                f7 f7Var2 = this.f8478c;
                if (this.f8483h && f7Var2 != null) {
                    this.f8483h = false;
                    boolean a7 = g7.a(f7Var2.f8256b, str3);
                    boolean a8 = g7.a(f7Var2.f8255a, string);
                    if (a7 && a8) {
                        this.f8546a.b().x().a("Ignoring call to log screen view event with duplicate parameters.");
                        return;
                    }
                }
                k3 v6 = this.f8546a.b().v();
                if (string == null) {
                    str = "null";
                } else {
                    str = string;
                }
                if (str3 == null) {
                    str2 = "null";
                } else {
                    str2 = str3;
                }
                v6.c("Logging screen view with name, class", str, str2);
                if (this.f8478c == null) {
                    f7Var = this.f8479d;
                } else {
                    f7Var = this.f8478c;
                }
                f7 f7Var3 = new f7(string, str3, this.f8546a.N().r0(), true, j6);
                this.f8478c = f7Var3;
                this.f8479d = f7Var;
                this.f8484i = f7Var3;
                this.f8546a.a().z(new h7(this, bundle, f7Var3, f7Var, this.f8546a.c().b()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.x3
    protected final boolean n() {
        return false;
    }

    public final f7 r() {
        return this.f8478c;
    }

    public final f7 s(boolean z6) {
        i();
        h();
        if (!z6) {
            return this.f8480e;
        }
        f7 f7Var = this.f8480e;
        if (f7Var != null) {
            return f7Var;
        }
        return this.f8485j;
    }

    final String t(Class cls, String str) {
        String str2;
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return "Activity";
        }
        String[] split = canonicalName.split("\\.");
        int length = split.length;
        if (length > 0) {
            str2 = split[length - 1];
        } else {
            str2 = "";
        }
        int length2 = str2.length();
        this.f8546a.z();
        if (length2 > 100) {
            this.f8546a.z();
            return str2.substring(0, 100);
        }
        return str2;
    }

    public final void y(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!this.f8546a.z().D() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f8481f.put(activity, new f7(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong(OSOutcomeConstants.OUTCOME_ID)));
    }

    public final void z(Activity activity) {
        synchronized (this.f8487l) {
            try {
                if (activity == this.f8482g) {
                    this.f8482g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!this.f8546a.z().D()) {
            return;
        }
        this.f8481f.remove(activity);
    }
}
