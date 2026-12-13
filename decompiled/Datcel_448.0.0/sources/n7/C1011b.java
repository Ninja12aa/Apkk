package n7;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.AbstractC0404o;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC0408t;
import com.linn.datcel.R;
import l0.AbstractActivityC0918A;
import l0.C0925H;

/* renamed from: n7.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1011b extends D3.c implements Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {

    /* renamed from: C, reason: collision with root package name */
    public C0925H f14388C;

    /* renamed from: t, reason: collision with root package name */
    public final AbstractC0404o f14389t;

    /* renamed from: u, reason: collision with root package name */
    public final AbstractActivityC0918A f14390u;

    /* renamed from: v, reason: collision with root package name */
    public final D0.b f14391v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f14392w;

    /* renamed from: x, reason: collision with root package name */
    public final C1016g f14393x;

    /* renamed from: y, reason: collision with root package name */
    public final L0.d f14394y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f14395z;

    /* renamed from: B, reason: collision with root package name */
    public boolean f14387B = false;

    /* renamed from: A, reason: collision with root package name */
    public final Q.b f14386A = new Q.b(2);

    public C1011b(AbstractC0404o abstractC0404o, AbstractActivityC0918A abstractActivityC0918A, C1014e c1014e, C1016g c1016g, D0.b bVar, boolean z8) {
        String str;
        int i9;
        this.f14389t = abstractC0404o;
        this.f14390u = abstractActivityC0918A;
        this.f14391v = bVar;
        this.f14393x = c1016g;
        this.f14395z = c1014e.f14409c.booleanValue();
        this.f14392w = c1014e.f14410d.booleanValue();
        String str2 = c1016g.f14422a;
        String str3 = c1016g.f14431j;
        String str4 = c1016g.f14423b;
        boolean booleanValue = c1014e.f14408b.booleanValue();
        if (z8) {
            str = null;
            i9 = 33023;
        } else {
            str = c1016g.f14426e;
            i9 = 255;
        }
        String str5 = str;
        if (TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Title must be set and non-empty.");
        }
        if (!D2.e.r(i9)) {
            StringBuilder sb = new StringBuilder("Authenticator combination is unsupported on API ");
            sb.append(Build.VERSION.SDK_INT);
            sb.append(": ");
            sb.append(i9 != 15 ? i9 != 255 ? i9 != 32768 ? i9 != 32783 ? i9 != 33023 ? String.valueOf(i9) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL" : "BIOMETRIC_STRONG | DEVICE_CREDENTIAL" : "DEVICE_CREDENTIAL" : "BIOMETRIC_WEAK" : "BIOMETRIC_STRONG");
            throw new IllegalArgumentException(sb.toString());
        }
        boolean p9 = i9 != 0 ? D2.e.p(i9) : false;
        if (TextUtils.isEmpty(str5) && !p9) {
            throw new IllegalArgumentException("Negative text must be set and non-empty.");
        }
        if (!TextUtils.isEmpty(str5) && p9) {
            throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
        }
        this.f14394y = new L0.d(str3, str4, str2, str5, booleanValue, i9);
    }

    @Override // D3.c
    public final void R(int i9) {
        EnumC1015f enumC1015f = EnumC1015f.ERROR_NOT_AVAILABLE;
        D0.b bVar = this.f14391v;
        if (i9 != 1) {
            if (i9 == 7) {
                bVar.f(EnumC1015f.ERROR_LOCKED_OUT_TEMPORARILY);
            } else if (i9 != 9) {
                C1016g c1016g = this.f14393x;
                boolean z8 = this.f14392w;
                if (i9 != 14) {
                    if (i9 != 4) {
                        EnumC1015f enumC1015f2 = EnumC1015f.FAILURE;
                        if (i9 != 5) {
                            if (i9 != 11) {
                                if (i9 != 12) {
                                    bVar.f(enumC1015f2);
                                }
                            }
                        } else if (this.f14387B && this.f14395z) {
                            return;
                        } else {
                            bVar.f(enumC1015f2);
                        }
                    }
                    if (z8) {
                        d0(c1016g.f14425d, c1016g.f14430i);
                        return;
                    }
                    bVar.f(EnumC1015f.ERROR_NOT_ENROLLED);
                } else {
                    if (z8) {
                        d0(c1016g.f14427f, c1016g.f14428g);
                        return;
                    }
                    bVar.f(enumC1015f);
                }
            } else {
                bVar.f(EnumC1015f.ERROR_LOCKED_OUT_PERMANENTLY);
            }
            e0();
        }
        bVar.f(enumC1015f);
        e0();
    }

    @Override // D3.c
    public final void S() {
        this.f14391v.f(EnumC1015f.SUCCESS);
        e0();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void a(InterfaceC0408t interfaceC0408t) {
        onActivityResumed(null);
    }

    public final void d0(String str, String str2) {
        AbstractActivityC0918A abstractActivityC0918A = this.f14390u;
        View inflate = LayoutInflater.from(abstractActivityC0918A).inflate(R.layout.go_to_setting, (ViewGroup) null, false);
        TextView textView = (TextView) inflate.findViewById(R.id.fingerprint_required);
        TextView textView2 = (TextView) inflate.findViewById(R.id.go_to_setting_description);
        textView.setText(str);
        textView2.setText(str2);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(abstractActivityC0918A, R.style.AlertDialogCustom);
        DialogInterfaceOnClickListenerC1010a dialogInterfaceOnClickListenerC1010a = new DialogInterfaceOnClickListenerC1010a(this, 0);
        DialogInterfaceOnClickListenerC1010a dialogInterfaceOnClickListenerC1010a2 = new DialogInterfaceOnClickListenerC1010a(this, 1);
        AlertDialog.Builder view = new AlertDialog.Builder(contextThemeWrapper).setView(inflate);
        C1016g c1016g = this.f14393x;
        view.setPositiveButton(c1016g.f14429h, dialogInterfaceOnClickListenerC1010a).setNegativeButton(c1016g.f14426e, dialogInterfaceOnClickListenerC1010a2).setCancelable(false).show();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void e(InterfaceC0408t interfaceC0408t) {
        onActivityPaused(null);
    }

    public final void e0() {
        AbstractC0404o abstractC0404o = this.f14389t;
        if (abstractC0404o != null) {
            abstractC0404o.b(this);
        } else {
            this.f14390u.getApplication().unregisterActivityLifecycleCallbacks(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (this.f14395z) {
            this.f14387B = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        if (this.f14395z) {
            this.f14387B = false;
            AbstractActivityC0918A abstractActivityC0918A = this.f14390u;
            Q.b bVar = this.f14386A;
            bVar.f5370b.post(new Z4.d(21, this, new C0925H(abstractActivityC0918A, bVar, this)));
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void b(InterfaceC0408t interfaceC0408t) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void c(InterfaceC0408t interfaceC0408t) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void f(InterfaceC0408t interfaceC0408t) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void g(InterfaceC0408t interfaceC0408t) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
