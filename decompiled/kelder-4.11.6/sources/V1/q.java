package V1;

import B.AbstractC0020i;
import B.J;
import C0.p0;
import H1.C0144a;
import U2.C0184d;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.C0650d0;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import g.AbstractC1332c;
import java.util.ArrayList;
import java.util.Date;
import mx.kelder.R;

/* loaded from: classes.dex */
public class q extends H {

    /* renamed from: S, reason: collision with root package name */
    public String f3506S;

    /* renamed from: T, reason: collision with root package name */
    public n f3507T;

    /* renamed from: U, reason: collision with root package name */
    public p f3508U;

    /* renamed from: V, reason: collision with root package name */
    public AbstractC1332c f3509V;

    /* renamed from: W, reason: collision with root package name */
    public View f3510W;

    public final p i() {
        p pVar = this.f3508U;
        if (pVar != null) {
            return pVar;
        }
        kotlin.jvm.internal.l.k("loginClient");
        throw null;
    }

    @Override // androidx.fragment.app.H
    public final void onActivityResult(int i5, int i6, Intent intent) {
        super.onActivityResult(i5, i6, intent);
        i().i(i5, i6, intent);
    }

    @Override // androidx.fragment.app.H
    public final void onCreate(Bundle bundle) {
        Bundle bundleExtra;
        super.onCreate(bundle);
        p pVar = bundle != null ? (p) bundle.getParcelable("loginClient") : null;
        if (pVar == null) {
            pVar = new p();
            pVar.f3495T = -1;
            if (pVar.f3496U != null) {
                throw new H1.q("Can't set fragment once it is already set.");
            }
            pVar.f3496U = this;
        } else {
            if (pVar.f3496U != null) {
                throw new H1.q("Can't set fragment once it is already set.");
            }
            pVar.f3496U = this;
        }
        this.f3508U = pVar;
        i().f3497V = new J(16, this);
        M activity = getActivity();
        if (activity == null) {
            return;
        }
        ComponentName callingActivity = activity.getCallingActivity();
        if (callingActivity != null) {
            this.f3506S = callingActivity.getPackageName();
        }
        Intent intent = activity.getIntent();
        if (intent != null && (bundleExtra = intent.getBundleExtra("com.facebook.LoginFragment:Request")) != null) {
            this.f3507T = (n) bundleExtra.getParcelable("request");
        }
        AbstractC1332c registerForActivityResult = registerForActivityResult(new C0650d0(3), new J(17, new p0(3, this, activity)));
        kotlin.jvm.internal.l.e(registerForActivityResult, "registerForActivityResul…andlerCallback(activity))");
        this.f3509V = registerForActivityResult;
    }

    @Override // androidx.fragment.app.H
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.f(inflater, "inflater");
        View inflate = inflater.inflate(R.layout.com_facebook_login_fragment, viewGroup, false);
        View findViewById = inflate.findViewById(R.id.com_facebook_login_fragment_progress_bar);
        kotlin.jvm.internal.l.e(findViewById, "view.findViewById<View>(…in_fragment_progress_bar)");
        this.f3510W = findViewById;
        i().f3498W = new C0184d(6, this);
        return inflate;
    }

    @Override // androidx.fragment.app.H
    public final void onDestroy() {
        t f6 = i().f();
        if (f6 != null) {
            f6.b();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.H
    public final void onPause() {
        super.onPause();
        View view = getView();
        View findViewById = view != null ? view.findViewById(R.id.com_facebook_login_fragment_progress_bar) : null;
        if (findViewById != null) {
            findViewById.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.H
    public final void onResume() {
        boolean z2;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9 = true;
        super.onResume();
        if (this.f3506S == null) {
            Log.e("LoginFragment", "Cannot call LoginFragment with a null calling package. This can occur if the launchMode of the caller is singleInstance.");
            M activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        p i5 = i();
        n nVar = this.f3507T;
        n nVar2 = i5.f3500Y;
        if ((nVar2 == null || i5.f3495T < 0) && nVar != null) {
            if (nVar2 != null) {
                throw new H1.q("Attempted to authorize while a request is pending.");
            }
            Date date = C0144a.f1892d0;
            if (!X2.H.c() || i5.b()) {
                i5.f3500Y = nVar;
                ArrayList arrayList = new ArrayList();
                int i6 = nVar.f3478f0;
                boolean z10 = i6 == 2;
                int i7 = nVar.f3465S;
                if (!z10) {
                    switch (i7) {
                        case 1:
                        case 2:
                            z2 = true;
                            break;
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                            z2 = false;
                            break;
                        default:
                            throw null;
                    }
                    if (z2) {
                        arrayList.add(new k(i5));
                    }
                    if (!H1.w.f1999n) {
                        switch (i7) {
                            case 1:
                            case 2:
                            case 3:
                            case 5:
                                z6 = true;
                                break;
                            case 4:
                            case 6:
                                z6 = false;
                                break;
                            default:
                                throw null;
                        }
                        if (z6) {
                            arrayList.add(new m(i5));
                        }
                    }
                } else if (!H1.w.f1999n) {
                    switch (i7) {
                        case 1:
                        case 2:
                        case 5:
                            z8 = true;
                            break;
                        case 3:
                        case 4:
                        case 6:
                            z8 = false;
                            break;
                        default:
                            throw null;
                    }
                    if (z8) {
                        arrayList.add(new l(i5));
                    }
                }
                if (AbstractC0020i.c(i7)) {
                    arrayList.add(new a(i5));
                }
                switch (i7) {
                    case 1:
                    case 4:
                    case 5:
                        z7 = true;
                        break;
                    case 2:
                    case 3:
                    case 6:
                        z7 = false;
                        break;
                    default:
                        throw null;
                }
                if (z7) {
                    arrayList.add(new x(i5));
                }
                if (i6 != 2) {
                    switch (i7) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                            z9 = false;
                        case 6:
                            if (z9) {
                                arrayList.add(new i(i5));
                                break;
                            }
                            break;
                        default:
                            throw null;
                    }
                }
                i5.f3494S = (t[]) arrayList.toArray(new t[0]);
                i5.j();
            }
        }
    }

    @Override // androidx.fragment.app.H
    public final void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.l.f(outState, "outState");
        outState.putParcelable("loginClient", i());
    }
}
