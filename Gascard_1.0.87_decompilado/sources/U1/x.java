package U1;

import B.C0036y;
import B0.C0058v;
import B0.C0061y;
import B0.T;
import O2.K7;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.github.dart_lang.jni.R;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.atomic.AtomicReference;
import t1.C1696b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class x extends B0.C {

    /* renamed from: P0, reason: collision with root package name */
    public String f4413P0;

    /* renamed from: Q0, reason: collision with root package name */
    public s f4414Q0;

    /* renamed from: R0, reason: collision with root package name */
    public v f4415R0;

    /* renamed from: S0, reason: collision with root package name */
    public C0058v f4416S0;

    /* renamed from: T0, reason: collision with root package name */
    public View f4417T0;

    @Override // B0.C
    public final View A(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        G5.i.f("inflater", layoutInflater);
        View inflate = layoutInflater.inflate(R.layout.com_facebook_login_fragment, viewGroup, false);
        View findViewById = inflate.findViewById(R.id.com_facebook_login_fragment_progress_bar);
        G5.i.e("view.findViewById<View>(…in_fragment_progress_bar)", findViewById);
        this.f4417T0 = findViewById;
        R().f4402X = new A.j(18, this);
        return inflate;
    }

    @Override // B0.C
    public final void B() {
        F f2 = R().f();
        if (f2 != null) {
            f2.b();
        }
        this.f390x0 = true;
    }

    @Override // B0.C
    public final void F() {
        View view;
        this.f390x0 = true;
        View view2 = this.f392z0;
        if (view2 != null) {
            view = view2.findViewById(R.id.com_facebook_login_fragment_progress_bar);
        } else {
            view = null;
        }
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // B0.C
    public final void G() {
        this.f390x0 = true;
        if (this.f4413P0 == null) {
            Log.e("LoginFragment", "Cannot call LoginFragment with a null calling package. This can occur if the launchMode of the caller is singleInstance.");
            B0.H l4 = l();
            if (l4 != null) {
                l4.finish();
                return;
            }
            return;
        }
        v R3 = R();
        s sVar = this.f4414Q0;
        s sVar2 = R3.f4404Z;
        if ((sVar2 == null || R3.f4399L < 0) && sVar != null) {
            J j = sVar.f4384e0;
            if (sVar2 == null) {
                Date date = C1696b.f12919e0;
                if (K7.c() && !R3.b()) {
                    return;
                }
                R3.f4404Z = sVar;
                ArrayList arrayList = new ArrayList();
                r rVar = sVar.f4373H;
                J j6 = J.INSTAGRAM;
                if (j == j6) {
                    if (!t1.s.f13008n && rVar.d()) {
                        arrayList.add(new p(R3));
                    }
                } else {
                    if (rVar.c()) {
                        arrayList.add(new o(R3));
                    }
                    if (!t1.s.f13008n && rVar.e()) {
                        arrayList.add(new q(R3));
                    }
                }
                if (rVar.a()) {
                    arrayList.add(new C0613c(R3));
                }
                if (rVar.f()) {
                    arrayList.add(new L(R3));
                }
                if (j != j6 && rVar.b()) {
                    arrayList.add(new m(R3));
                }
                R3.f4398H = (F[]) arrayList.toArray(new F[0]);
                R3.j();
                return;
            }
            throw new t1.n("Attempted to authorize while a request is pending.");
        }
    }

    @Override // B0.C
    public final void H(Bundle bundle) {
        bundle.putParcelable("loginClient", R());
    }

    public final v R() {
        v vVar = this.f4415R0;
        if (vVar != null) {
            return vVar;
        }
        G5.i.i("loginClient");
        throw null;
    }

    @Override // B0.C
    public final void x(int i6, int i7, Intent intent) {
        super.x(i6, i7, intent);
        R().i(i6, i7, intent);
    }

    /* JADX WARN: Type inference failed for: r8v3, types: [U1.v, java.lang.Object] */
    @Override // B0.C
    public final void z(Bundle bundle) {
        v vVar;
        v vVar2;
        Bundle bundleExtra;
        super.z(bundle);
        if (bundle != null) {
            vVar = (v) bundle.getParcelable("loginClient");
        } else {
            vVar = null;
        }
        if (vVar != null) {
            if (vVar.f4400M == null) {
                vVar.f4400M = this;
                vVar2 = vVar;
            } else {
                throw new t1.n("Can't set fragment once it is already set.");
            }
        } else {
            ?? obj = new Object();
            obj.f4399L = -1;
            if (obj.f4400M == null) {
                obj.f4400M = this;
                vVar2 = obj;
            } else {
                throw new t1.n("Can't set fragment once it is already set.");
            }
        }
        this.f4415R0 = vVar2;
        R().f4401Q = new C0036y(17, this);
        B0.H l4 = l();
        if (l4 == null) {
            return;
        }
        ComponentName callingActivity = l4.getCallingActivity();
        if (callingActivity != null) {
            this.f4413P0 = callingActivity.getPackageName();
        }
        Intent intent = l4.getIntent();
        if (intent != null && (bundleExtra = intent.getBundleExtra("com.facebook.LoginFragment:Request")) != null) {
            this.f4414Q0 = (s) bundleExtra.getParcelable(SentryBaseEvent.JsonKeys.REQUEST);
        }
        T t6 = new T(3);
        C0036y c0036y = new C0036y(18, new w(this, 0, l4));
        A2.f fVar = new A2.f(2, this);
        if (this.f355H <= 1) {
            AtomicReference atomicReference = new AtomicReference();
            C0061y c0061y = new C0061y(this, fVar, atomicReference, t6, c0036y);
            if (this.f355H >= 0) {
                c0061y.a();
            } else {
                this.f363M0.add(c0061y);
            }
            this.f4416S0 = new C0058v(atomicReference);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).");
    }
}
