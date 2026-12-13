package R2;

import J2.AbstractC0082i;
import J2.N;
import J2.Q;
import a1.C0355g;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.facebook.FacebookActivity;
import com.linn.datcel.R;
import java.util.ArrayList;
import java.util.Date;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import l0.DialogInterfaceOnCancelListenerC0958q;
import org.json.JSONObject;
import p7.C1073K;
import q2.AsyncTaskC1155A;
import q2.C1156a;
import q2.EnumC1160e;
import q2.I;
import r2.C1196j;

/* loaded from: classes.dex */
public class i extends DialogInterfaceOnCancelListenerC0958q {

    /* renamed from: A0, reason: collision with root package name */
    public View f5752A0;

    /* renamed from: B0, reason: collision with root package name */
    public TextView f5753B0;

    /* renamed from: C0, reason: collision with root package name */
    public TextView f5754C0;

    /* renamed from: D0, reason: collision with root package name */
    public j f5755D0;

    /* renamed from: E0, reason: collision with root package name */
    public final AtomicBoolean f5756E0 = new AtomicBoolean();

    /* renamed from: F0, reason: collision with root package name */
    public volatile AsyncTaskC1155A f5757F0;

    /* renamed from: G0, reason: collision with root package name */
    public volatile ScheduledFuture f5758G0;

    /* renamed from: H0, reason: collision with root package name */
    public volatile g f5759H0;

    /* renamed from: I0, reason: collision with root package name */
    public boolean f5760I0;

    /* renamed from: J0, reason: collision with root package name */
    public boolean f5761J0;

    /* renamed from: K0, reason: collision with root package name */
    public o f5762K0;

    @Override // l0.AbstractComponentCallbacksC0965x
    public final View E(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        g gVar;
        kotlin.jvm.internal.k.f(inflater, "inflater");
        r rVar = (r) ((FacebookActivity) T()).f9905K;
        this.f5755D0 = (j) (rVar != null ? rVar.Z().f() : null);
        if (bundle != null && (gVar = (g) bundle.getParcelable("request_state")) != null) {
            k0(gVar);
        }
        return null;
    }

    @Override // l0.DialogInterfaceOnCancelListenerC0958q, l0.AbstractComponentCallbacksC0965x
    public final void G() {
        this.f5760I0 = true;
        this.f5756E0.set(true);
        super.G();
        AsyncTaskC1155A asyncTaskC1155A = this.f5757F0;
        if (asyncTaskC1155A != null) {
            asyncTaskC1155A.cancel(true);
        }
        ScheduledFuture scheduledFuture = this.f5758G0;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
    }

    @Override // l0.DialogInterfaceOnCancelListenerC0958q, l0.AbstractComponentCallbacksC0965x
    public final void M(Bundle bundle) {
        super.M(bundle);
        if (this.f5759H0 != null) {
            bundle.putParcelable("request_state", this.f5759H0);
        }
    }

    @Override // l0.DialogInterfaceOnCancelListenerC0958q
    public final Dialog a0(Bundle bundle) {
        h hVar = new h(this, T());
        hVar.setContentView(e0(I2.b.b() && !this.f5761J0));
        return hVar;
    }

    public final void d0(String str, p2.b bVar, String str2, Date date, Date date2) {
        j jVar = this.f5755D0;
        if (jVar != null) {
            jVar.d().d(new p(jVar.d().f5803t, 1, new C1156a(str2, q2.s.b(), str, (ArrayList) bVar.f14912b, (ArrayList) bVar.f14913c, (ArrayList) bVar.f14914d, EnumC1160e.DEVICE_AUTH, date, null, date2, "facebook"), null, null));
        }
        Dialog dialog = this.f13940v0;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public final View e0(boolean z8) {
        LayoutInflater layoutInflater = T().getLayoutInflater();
        kotlin.jvm.internal.k.e(layoutInflater, "requireActivity().layoutInflater");
        View inflate = layoutInflater.inflate(z8 ? R.layout.com_facebook_smart_device_dialog_fragment : R.layout.com_facebook_device_auth_dialog_fragment, (ViewGroup) null);
        kotlin.jvm.internal.k.e(inflate, "inflater.inflate(getLayo…esId(isSmartLogin), null)");
        View findViewById = inflate.findViewById(R.id.progress_bar);
        kotlin.jvm.internal.k.e(findViewById, "view.findViewById(R.id.progress_bar)");
        this.f5752A0 = findViewById;
        View findViewById2 = inflate.findViewById(R.id.confirmation_code);
        kotlin.jvm.internal.k.d(findViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.f5753B0 = (TextView) findViewById2;
        View findViewById3 = inflate.findViewById(R.id.cancel_button);
        kotlin.jvm.internal.k.d(findViewById3, "null cannot be cast to non-null type android.widget.Button");
        ((Button) findViewById3).setOnClickListener(new Q(this, 1));
        View findViewById4 = inflate.findViewById(R.id.com_facebook_device_auth_instructions);
        kotlin.jvm.internal.k.d(findViewById4, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) findViewById4;
        this.f5754C0 = textView;
        textView.setText(Html.fromHtml(u(R.string.com_facebook_device_auth_instructions)));
        return inflate;
    }

    public final void f0() {
        if (this.f5756E0.compareAndSet(false, true)) {
            g gVar = this.f5759H0;
            if (gVar != null) {
                I2.b.a(gVar.f5747b);
            }
            j jVar = this.f5755D0;
            if (jVar != null) {
                jVar.d().d(new p(jVar.d().f5803t, 2, null, "User canceled log in.", null));
            }
            Dialog dialog = this.f13940v0;
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    public final void g0(q2.m mVar) {
        if (this.f5756E0.compareAndSet(false, true)) {
            g gVar = this.f5759H0;
            if (gVar != null) {
                I2.b.a(gVar.f5747b);
            }
            j jVar = this.f5755D0;
            if (jVar != null) {
                o oVar = jVar.d().f5803t;
                String message = mVar.getMessage();
                ArrayList arrayList = new ArrayList();
                if (message != null) {
                    arrayList.add(message);
                }
                jVar.d().d(new p(oVar, 3, null, TextUtils.join(": ", arrayList), null));
            }
            Dialog dialog = this.f13940v0;
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    public final void h0(String str, long j9, Long l) {
        q2.D d4 = q2.D.f15447a;
        Bundle bundle = new Bundle();
        bundle.putString("fields", "id,permissions,name");
        Date date = j9 != 0 ? new Date((j9 * 1000) + new Date().getTime()) : null;
        Date date2 = l.longValue() != 0 ? new Date(l.longValue() * 1000) : null;
        Date date3 = date;
        C1156a c1156a = new C1156a(str, q2.s.b(), "0", null, null, null, null, date3, null, date2, "facebook");
        String str2 = q2.z.f15587j;
        q2.z u6 = C1073K.u(c1156a, "me", new e(this, str, date3, date2, 0));
        u6.f15596h = d4;
        u6.f15592d = bundle;
        u6.d();
    }

    public final void i0() {
        g gVar = this.f5759H0;
        if (gVar != null) {
            gVar.f5750e = new Date().getTime();
        }
        Bundle bundle = new Bundle();
        g gVar2 = this.f5759H0;
        bundle.putString("code", gVar2 != null ? gVar2.f5748c : null);
        StringBuilder sb = new StringBuilder();
        sb.append(q2.s.b());
        sb.append('|');
        AbstractC0082i.k();
        String str = q2.s.f15570f;
        if (str == null) {
            throw new q2.m("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
        }
        sb.append(str);
        bundle.putString("access_token", sb.toString());
        String str2 = q2.z.f15587j;
        this.f5757F0 = new q2.z(null, "device/login_status", bundle, q2.D.f15448b, new C0250d(this, 1)).d();
    }

    public final void j0() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
        g gVar = this.f5759H0;
        Long valueOf = gVar != null ? Long.valueOf(gVar.f5749d) : null;
        if (valueOf != null) {
            synchronized (j.f5763d) {
                try {
                    if (j.f5764e == null) {
                        j.f5764e = new ScheduledThreadPoolExecutor(1);
                    }
                    scheduledThreadPoolExecutor = j.f5764e;
                    if (scheduledThreadPoolExecutor == null) {
                        kotlin.jvm.internal.k.k("backgroundExecutor");
                        throw null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f5758G0 = scheduledThreadPoolExecutor.schedule(new A6.m(this, 21), valueOf.longValue(), TimeUnit.SECONDS);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k0(g gVar) {
        Bitmap createBitmap;
        TextView textView;
        boolean c3;
        this.f5759H0 = gVar;
        TextView textView2 = this.f5753B0;
        if (textView2 == null) {
            kotlin.jvm.internal.k.k("confirmationCode");
            throw null;
        }
        textView2.setText(gVar.f5747b);
        String str = gVar.f5746a;
        I2.b bVar = I2.b.f3245a;
        if (!O2.a.b(I2.b.class)) {
            try {
                EnumMap enumMap = new EnumMap(V5.d.class);
                enumMap.put((EnumMap) V5.d.f7070c, (V5.d) 2);
                try {
                    Z5.b b9 = new C0355g(28).b(str, V5.a.f7054y, enumMap);
                    int i9 = b9.f8178b;
                    int i10 = b9.f8177a;
                    int[] iArr = new int[i9 * i10];
                    for (int i11 = 0; i11 < i9; i11++) {
                        int i12 = i11 * i10;
                        for (int i13 = 0; i13 < i10; i13++) {
                            iArr[i12 + i13] = b9.b(i13, i11) ? -16777216 : -1;
                        }
                    }
                    createBitmap = Bitmap.createBitmap(i10, i9, Bitmap.Config.ARGB_8888);
                    try {
                        createBitmap.setPixels(iArr, 0, i10, 0, 0, i10, i9);
                    } catch (V5.p unused) {
                    }
                } catch (V5.p unused2) {
                }
            } catch (Throwable th) {
                O2.a.a(th, I2.b.class);
            }
            BitmapDrawable bitmapDrawable = new BitmapDrawable(t(), createBitmap);
            textView = this.f5754C0;
            if (textView != null) {
                kotlin.jvm.internal.k.k("instructions");
                throw null;
            }
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, bitmapDrawable, (Drawable) null, (Drawable) null);
            TextView textView3 = this.f5753B0;
            if (textView3 == null) {
                kotlin.jvm.internal.k.k("confirmationCode");
                throw null;
            }
            textView3.setVisibility(0);
            View view = this.f5752A0;
            if (view == null) {
                kotlin.jvm.internal.k.k("progressBar");
                throw null;
            }
            view.setVisibility(8);
            if (!this.f5761J0) {
                String str2 = gVar.f5747b;
                if (!O2.a.b(I2.b.class)) {
                    try {
                    } catch (Throwable th2) {
                        O2.a.a(th2, I2.b.class);
                    }
                    if (I2.b.b()) {
                        c3 = I2.b.f3245a.c(str2);
                        if (c3) {
                            C1196j c1196j = new C1196j(q(), (String) null);
                            q2.s sVar = q2.s.f15565a;
                            if (I.c()) {
                                c1196j.g("fb_smart_login_service", null);
                            }
                        }
                    }
                }
                c3 = false;
                if (c3) {
                }
            }
            if (gVar.f5750e != 0 && (new Date().getTime() - gVar.f5750e) - (gVar.f5749d * 1000) < 0) {
                j0();
                return;
            } else {
                i0();
                return;
            }
        }
        createBitmap = null;
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(t(), createBitmap);
        textView = this.f5754C0;
        if (textView != null) {
        }
    }

    public final void l0(o request) {
        kotlin.jvm.internal.k.f(request, "request");
        this.f5762K0 = request;
        Bundle bundle = new Bundle();
        bundle.putString("scope", TextUtils.join(",", request.f5777b));
        String str = request.f5782t;
        if (!N.C(str)) {
            bundle.putString("redirect_uri", str);
        }
        String str2 = request.f5784v;
        if (!N.C(str2)) {
            bundle.putString("target_user_id", str2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(q2.s.b());
        sb.append('|');
        AbstractC0082i.k();
        String str3 = q2.s.f15570f;
        if (str3 == null) {
            throw new q2.m("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
        }
        sb.append(str3);
        bundle.putString("access_token", sb.toString());
        I2.b bVar = I2.b.f3245a;
        String str4 = null;
        if (!O2.a.b(I2.b.class)) {
            try {
                HashMap hashMap = new HashMap();
                String DEVICE = Build.DEVICE;
                kotlin.jvm.internal.k.e(DEVICE, "DEVICE");
                hashMap.put("device", DEVICE);
                String MODEL = Build.MODEL;
                kotlin.jvm.internal.k.e(MODEL, "MODEL");
                hashMap.put("model", MODEL);
                String jSONObject = new JSONObject(hashMap).toString();
                kotlin.jvm.internal.k.e(jSONObject, "JSONObject(deviceInfo as Map<*, *>).toString()");
                str4 = jSONObject;
            } catch (Throwable th) {
                O2.a.a(th, I2.b.class);
            }
        }
        bundle.putString("device_info", str4);
        String str5 = q2.z.f15587j;
        new q2.z(null, "device/login", bundle, q2.D.f15448b, new C0250d(this, 0)).d();
    }

    @Override // l0.DialogInterfaceOnCancelListenerC0958q, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialog) {
        kotlin.jvm.internal.k.f(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.f5760I0) {
            return;
        }
        f0();
    }
}
