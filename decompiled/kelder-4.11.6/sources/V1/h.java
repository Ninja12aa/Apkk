package V1;

import B.B0;
import H1.C0144a;
import H1.C0147d;
import H1.EnumC0154k;
import H1.F;
import H1.G;
import H1.J;
import N1.AbstractC0166g;
import N1.K;
import N1.N;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0671v;
import androidx.fragment.app.M;
import com.facebook.FacebookActivity;
import com.facebook.appevents.AppEventsConstants;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import mx.kelder.R;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class h extends DialogInterfaceOnCancelListenerC0671v {

    /* renamed from: g0, reason: collision with root package name */
    public View f3439g0;

    /* renamed from: h0, reason: collision with root package name */
    public TextView f3440h0;

    /* renamed from: i0, reason: collision with root package name */
    public TextView f3441i0;

    /* renamed from: j0, reason: collision with root package name */
    public i f3442j0;

    /* renamed from: k0, reason: collision with root package name */
    public final AtomicBoolean f3443k0 = new AtomicBoolean();

    /* renamed from: l0, reason: collision with root package name */
    public volatile G f3444l0;
    public volatile ScheduledFuture m0;

    /* renamed from: n0, reason: collision with root package name */
    public volatile f f3445n0;

    /* renamed from: o0, reason: collision with root package name */
    public boolean f3446o0;
    public boolean p0;
    public n q0;

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0671v
    public final Dialog i(Bundle bundle) {
        g gVar = new g(this, requireActivity());
        gVar.setContentView(l(M1.b.b() && !this.p0));
        return gVar;
    }

    public final void k(String str, B0 b02, String str2, Date date, Date date2) {
        i iVar = this.f3442j0;
        if (iVar != null) {
            iVar.d().d(new o(iVar.d().f3500Y, 1, new C0144a(str2, H1.w.b(), str, (ArrayList) b02.f63T, (ArrayList) b02.f64U, (ArrayList) b02.f65V, EnumC0154k.f1936X, date, null, date2, "facebook"), null, null));
        }
        Dialog dialog = this.f6090b0;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public final View l(boolean z2) {
        LayoutInflater layoutInflater = requireActivity().getLayoutInflater();
        kotlin.jvm.internal.l.e(layoutInflater, "requireActivity().layoutInflater");
        View inflate = layoutInflater.inflate(z2 ? R.layout.com_facebook_smart_device_dialog_fragment : R.layout.com_facebook_device_auth_dialog_fragment, (ViewGroup) null);
        kotlin.jvm.internal.l.e(inflate, "inflater.inflate(getLayo…esId(isSmartLogin), null)");
        View findViewById = inflate.findViewById(R.id.progress_bar);
        kotlin.jvm.internal.l.e(findViewById, "view.findViewById(R.id.progress_bar)");
        this.f3439g0 = findViewById;
        View findViewById2 = inflate.findViewById(R.id.confirmation_code);
        kotlin.jvm.internal.l.d(findViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.f3440h0 = (TextView) findViewById2;
        View findViewById3 = inflate.findViewById(R.id.cancel_button);
        kotlin.jvm.internal.l.d(findViewById3, "null cannot be cast to non-null type android.widget.Button");
        ((Button) findViewById3).setOnClickListener(new N(this, 1));
        View findViewById4 = inflate.findViewById(R.id.com_facebook_device_auth_instructions);
        kotlin.jvm.internal.l.d(findViewById4, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) findViewById4;
        this.f3441i0 = textView;
        textView.setText(Html.fromHtml(getString(R.string.com_facebook_device_auth_instructions)));
        return inflate;
    }

    public final void m() {
        if (this.f3443k0.compareAndSet(false, true)) {
            f fVar = this.f3445n0;
            if (fVar != null) {
                M1.b.a(fVar.f3434T);
            }
            i iVar = this.f3442j0;
            if (iVar != null) {
                iVar.d().d(new o(iVar.d().f3500Y, 2, null, "User canceled log in.", null));
            }
            Dialog dialog = this.f6090b0;
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    public final void n(H1.q qVar) {
        if (this.f3443k0.compareAndSet(false, true)) {
            f fVar = this.f3445n0;
            if (fVar != null) {
                M1.b.a(fVar.f3434T);
            }
            i iVar = this.f3442j0;
            if (iVar != null) {
                n nVar = iVar.d().f3500Y;
                String message = qVar.getMessage();
                ArrayList arrayList = new ArrayList();
                if (message != null) {
                    arrayList.add(message);
                }
                iVar.d().d(new o(nVar, 3, null, TextUtils.join(": ", arrayList), null));
            }
            Dialog dialog = this.f6090b0;
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    public final void o(String str, long j, Long l6) {
        J j6 = J.f1858S;
        Bundle bundle = new Bundle();
        bundle.putString("fields", "id,permissions,name");
        Date date = j != 0 ? new Date((j * 1000) + new Date().getTime()) : null;
        Date date2 = l6.longValue() != 0 ? new Date(l6.longValue() * 1000) : null;
        Date date3 = date;
        C0144a c0144a = new C0144a(str, H1.w.b(), AppEventsConstants.EVENT_PARAM_VALUE_NO, null, null, null, null, date3, null, date2, "facebook");
        String str2 = F.j;
        F p6 = W2.u.p(c0144a, "me", new C0147d(this, str, date3, date2, 1));
        p6.f1844h = j6;
        p6.f1840d = bundle;
        p6.d();
    }

    @Override // androidx.fragment.app.H
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        f fVar;
        kotlin.jvm.internal.l.f(inflater, "inflater");
        View onCreateView = super.onCreateView(inflater, viewGroup, bundle);
        M requireActivity = requireActivity();
        kotlin.jvm.internal.l.d(requireActivity, "null cannot be cast to non-null type com.facebook.FacebookActivity");
        q qVar = (q) ((FacebookActivity) requireActivity).f6670S;
        this.f3442j0 = (i) (qVar != null ? qVar.i().f() : null);
        if (bundle != null && (fVar = (f) bundle.getParcelable("request_state")) != null) {
            r(fVar);
        }
        return onCreateView;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0671v, androidx.fragment.app.H
    public final void onDestroyView() {
        this.f3446o0 = true;
        this.f3443k0.set(true);
        super.onDestroyView();
        G g2 = this.f3444l0;
        if (g2 != null) {
            g2.cancel(true);
        }
        ScheduledFuture scheduledFuture = this.m0;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0671v, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        kotlin.jvm.internal.l.f(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.f3446o0) {
            return;
        }
        m();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0671v, androidx.fragment.app.H
    public final void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.l.f(outState, "outState");
        super.onSaveInstanceState(outState);
        if (this.f3445n0 != null) {
            outState.putParcelable("request_state", this.f3445n0);
        }
    }

    public final void p() {
        f fVar = this.f3445n0;
        if (fVar != null) {
            fVar.f3437W = new Date().getTime();
        }
        Bundle bundle = new Bundle();
        f fVar2 = this.f3445n0;
        bundle.putString("code", fVar2 != null ? fVar2.f3435U : null);
        StringBuilder sb = new StringBuilder();
        sb.append(H1.w.b());
        sb.append('|');
        AbstractC0166g.o();
        String str = H1.w.f1992f;
        if (str == null) {
            throw new H1.q("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
        }
        sb.append(str);
        bundle.putString("access_token", sb.toString());
        String str2 = F.j;
        this.f3444l0 = new F(null, "device/login_status", bundle, J.f1859T, new c(this, 1)).d();
    }

    public final void q() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
        f fVar = this.f3445n0;
        Long valueOf = fVar != null ? Long.valueOf(fVar.f3436V) : null;
        if (valueOf != null) {
            synchronized (i.f3447V) {
                try {
                    if (i.f3448W == null) {
                        i.f3448W = new ScheduledThreadPoolExecutor(1);
                    }
                    scheduledThreadPoolExecutor = i.f3448W;
                    if (scheduledThreadPoolExecutor == null) {
                        kotlin.jvm.internal.l.k("backgroundExecutor");
                        throw null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.m0 = scheduledThreadPoolExecutor.schedule(new A.b(24, this), valueOf.longValue(), TimeUnit.SECONDS);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r(V1.f r18) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: V1.h.r(V1.f):void");
    }

    public final void s(n request) {
        kotlin.jvm.internal.l.f(request, "request");
        this.q0 = request;
        Bundle bundle = new Bundle();
        bundle.putString("scope", TextUtils.join(",", request.f3466T));
        String str = request.f3473a0;
        if (!K.y(str)) {
            bundle.putString("redirect_uri", str);
        }
        String str2 = request.f3475c0;
        if (!K.y(str2)) {
            bundle.putString("target_user_id", str2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(H1.w.b());
        sb.append('|');
        AbstractC0166g.o();
        String str3 = H1.w.f1992f;
        if (str3 == null) {
            throw new H1.q("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
        }
        sb.append(str3);
        bundle.putString("access_token", sb.toString());
        M1.b bVar = M1.b.f2469a;
        String str4 = null;
        if (!S1.a.b(M1.b.class)) {
            try {
                HashMap hashMap = new HashMap();
                String DEVICE = Build.DEVICE;
                kotlin.jvm.internal.l.e(DEVICE, "DEVICE");
                hashMap.put("device", DEVICE);
                String MODEL = Build.MODEL;
                kotlin.jvm.internal.l.e(MODEL, "MODEL");
                hashMap.put("model", MODEL);
                String jSONObject = new JSONObject(hashMap).toString();
                kotlin.jvm.internal.l.e(jSONObject, "JSONObject(deviceInfo as Map<*, *>).toString()");
                str4 = jSONObject;
            } catch (Throwable th) {
                S1.a.a(M1.b.class, th);
            }
        }
        bundle.putString("device_info", str4);
        String str5 = F.j;
        new F(null, "device/login", bundle, J.f1859T, new c(this, 0)).d();
    }
}
