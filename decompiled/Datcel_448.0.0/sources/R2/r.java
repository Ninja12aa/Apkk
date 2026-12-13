package R2;

import C0.C0030x;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.G;
import com.linn.datcel.R;
import i.C0794g;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.atomic.AtomicReference;
import l0.AbstractActivityC0918A;
import l0.AbstractComponentCallbacksC0965x;
import l0.C0959r;
import l0.C0962u;
import q2.C1156a;

/* loaded from: classes.dex */
public class r extends AbstractComponentCallbacksC0965x {

    /* renamed from: k0, reason: collision with root package name */
    public String f5809k0;

    /* renamed from: l0, reason: collision with root package name */
    public o f5810l0;

    /* renamed from: m0, reason: collision with root package name */
    public q f5811m0;

    /* renamed from: n0, reason: collision with root package name */
    public C0959r f5812n0;

    /* renamed from: o0, reason: collision with root package name */
    public View f5813o0;

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void B(int i9, int i10, Intent intent) {
        super.B(i9, i10, intent);
        Z().i(i9, i10, intent);
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void D(Bundle bundle) {
        Bundle bundleExtra;
        super.D(bundle);
        q qVar = bundle != null ? (q) bundle.getParcelable("loginClient") : null;
        if (qVar == null) {
            qVar = new q();
            qVar.f5798b = -1;
            if (qVar.f5799c != null) {
                throw new q2.m("Can't set fragment once it is already set.");
            }
            qVar.f5799c = this;
        } else {
            if (qVar.f5799c != null) {
                throw new q2.m("Can't set fragment once it is already set.");
            }
            qVar.f5799c = this;
        }
        this.f5811m0 = qVar;
        Z().f5800d = new C0030x(this, 18);
        AbstractActivityC0918A o8 = o();
        if (o8 == null) {
            return;
        }
        ComponentName callingActivity = o8.getCallingActivity();
        if (callingActivity != null) {
            this.f5809k0 = callingActivity.getPackageName();
        }
        Intent intent = o8.getIntent();
        if (intent != null && (bundleExtra = intent.getBundleExtra("com.facebook.LoginFragment:Request")) != null) {
            this.f5810l0 = (o) bundleExtra.getParcelable("request");
        }
        C0794g c0794g = new C0794g(2);
        C0030x c0030x = new C0030x(new R7.d(1, this, o8), 19);
        G g2 = new G(this, 18);
        if (this.f13990a <= 1) {
            AtomicReference atomicReference = new AtomicReference();
            S(new C0962u(this, g2, atomicReference, c0794g, c0030x));
            this.f5812n0 = new C0959r(atomicReference);
        } else {
            throw new IllegalStateException("Fragment " + this + " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).");
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final View E(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.k.f(inflater, "inflater");
        View inflate = inflater.inflate(R.layout.com_facebook_login_fragment, viewGroup, false);
        View findViewById = inflate.findViewById(R.id.com_facebook_login_fragment_progress_bar);
        kotlin.jvm.internal.k.e(findViewById, "view.findViewById<View>(…in_fragment_progress_bar)");
        this.f5813o0 = findViewById;
        Z().f5801e = new L5.c(this);
        return inflate;
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void F() {
        y f9 = Z().f();
        if (f9 != null) {
            f9.b();
        }
        this.f13982S = true;
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void J() {
        this.f13982S = true;
        View view = this.f13984U;
        View findViewById = view != null ? view.findViewById(R.id.com_facebook_login_fragment_progress_bar) : null;
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void L() {
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12 = true;
        this.f13982S = true;
        if (this.f5809k0 == null) {
            Log.e("LoginFragment", "Cannot call LoginFragment with a null calling package. This can occur if the launchMode of the caller is singleInstance.");
            AbstractActivityC0918A o8 = o();
            if (o8 != null) {
                o8.finish();
                return;
            }
            return;
        }
        q Z8 = Z();
        o oVar = this.f5810l0;
        o oVar2 = Z8.f5803t;
        if ((oVar2 == null || Z8.f5798b < 0) && oVar != null) {
            if (oVar2 != null) {
                throw new q2.m("Attempted to authorize while a request is pending.");
            }
            Date date = C1156a.f15477y;
            if (!E2.e.r() || Z8.b()) {
                Z8.f5803t = oVar;
                ArrayList arrayList = new ArrayList();
                int i9 = oVar.f5787y;
                boolean z13 = i9 == 2;
                int i10 = oVar.f5776a;
                if (!z13) {
                    switch (i10) {
                        case 1:
                        case 2:
                            z8 = true;
                            break;
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            z8 = false;
                            break;
                        default:
                            throw null;
                    }
                    if (z8) {
                        arrayList.add(new l(Z8));
                    }
                    if (!q2.s.f15576n) {
                        switch (i10) {
                            case 1:
                            case 2:
                            case 3:
                            case 5:
                                z9 = true;
                                break;
                            case 4:
                            case 6:
                                z9 = false;
                                break;
                            default:
                                throw null;
                        }
                        if (z9) {
                            arrayList.add(new n(Z8));
                        }
                    }
                } else if (!q2.s.f15576n) {
                    switch (i10) {
                        case 1:
                        case 2:
                        case 5:
                            z11 = true;
                            break;
                        case 3:
                        case 4:
                        case 6:
                            z11 = false;
                            break;
                        default:
                            throw null;
                    }
                    if (z11) {
                        arrayList.add(new m(Z8));
                    }
                }
                if (B2.v.f(i10)) {
                    arrayList.add(new C0248b(Z8));
                }
                switch (i10) {
                    case 1:
                    case 4:
                    case 5:
                        z10 = true;
                        break;
                    case 2:
                    case 3:
                    case 6:
                        z10 = false;
                        break;
                    default:
                        throw null;
                }
                if (z10) {
                    arrayList.add(new D(Z8));
                }
                if (i9 != 2) {
                    switch (i10) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                            z12 = false;
                        case 6:
                            if (z12) {
                                arrayList.add(new j(Z8));
                                break;
                            }
                            break;
                        default:
                            throw null;
                    }
                }
                Z8.f5797a = (y[]) arrayList.toArray(new y[0]);
                Z8.j();
            }
        }
    }

    @Override // l0.AbstractComponentCallbacksC0965x
    public final void M(Bundle bundle) {
        bundle.putParcelable("loginClient", Z());
    }

    public final q Z() {
        q qVar = this.f5811m0;
        if (qVar != null) {
            return qVar;
        }
        kotlin.jvm.internal.k.k("loginClient");
        throw null;
    }
}
