package U1;

import B0.DialogInterfaceOnCancelListenerC0057u;
import M1.AbstractC0138j;
import M1.T;
import M1.W;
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
import com.github.dart_lang.jni.R;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Date;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import o4.C1501b;
import org.json.JSONObject;
import q2.C1567k;
import t1.AsyncTaskC1694B;
import t1.C1693A;
import t1.C1696b;
import t1.EnumC1700f;
import u1.C1776k;
import y4.EnumC1927a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: U1.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0622l extends DialogInterfaceOnCancelListenerC0057u {

    /* renamed from: d1, reason: collision with root package name */
    public View f4357d1;

    /* renamed from: e1, reason: collision with root package name */
    public TextView f4358e1;

    /* renamed from: f1, reason: collision with root package name */
    public TextView f4359f1;
    public m g1;
    public final AtomicBoolean h1 = new AtomicBoolean();

    /* renamed from: i1, reason: collision with root package name */
    public volatile AsyncTaskC1694B f4360i1;

    /* renamed from: j1, reason: collision with root package name */
    public volatile ScheduledFuture f4361j1;
    public volatile C0620j k1;

    /* renamed from: l1, reason: collision with root package name */
    public boolean f4362l1;

    /* renamed from: m1, reason: collision with root package name */
    public boolean f4363m1;

    /* renamed from: n1, reason: collision with root package name */
    public s f4364n1;

    @Override // B0.C
    public final View A(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        F f2;
        C0620j c0620j;
        G5.i.f("inflater", layoutInflater);
        x xVar = (x) ((FacebookActivity) M()).f6475q0;
        if (xVar != null) {
            f2 = xVar.R().f();
        } else {
            f2 = null;
        }
        this.g1 = (m) f2;
        if (bundle != null && (c0620j = (C0620j) bundle.getParcelable("request_state")) != null) {
            a0(c0620j);
        }
        return null;
    }

    @Override // B0.DialogInterfaceOnCancelListenerC0057u, B0.C
    public final void C() {
        this.f4362l1 = true;
        this.h1.set(true);
        super.C();
        AsyncTaskC1694B asyncTaskC1694B = this.f4360i1;
        if (asyncTaskC1694B != null) {
            asyncTaskC1694B.cancel(true);
        }
        ScheduledFuture scheduledFuture = this.f4361j1;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
    }

    @Override // B0.DialogInterfaceOnCancelListenerC0057u, B0.C
    public final void H(Bundle bundle) {
        super.H(bundle);
        if (this.k1 != null) {
            bundle.putParcelable("request_state", this.k1);
        }
    }

    @Override // B0.DialogInterfaceOnCancelListenerC0057u
    public final Dialog R(Bundle bundle) {
        boolean z3;
        DialogC0621k dialogC0621k = new DialogC0621k(this, M());
        if (L1.b.b() && !this.f4363m1) {
            z3 = true;
        } else {
            z3 = false;
        }
        dialogC0621k.setContentView(U(z3));
        return dialogC0621k;
    }

    public final void T(String str, C1567k c1567k, String str2, Date date, Date date2) {
        m mVar = this.g1;
        if (mVar != null) {
            mVar.d().d(new u(mVar.d().f4404Z, t.SUCCESS, new C1696b(str2, t1.s.b(), str, (ArrayList) c1567k.f12438L, (ArrayList) c1567k.f12439M, (ArrayList) c1567k.f12440Q, EnumC1700f.DEVICE_AUTH, date, null, date2, "facebook"), null, null));
        }
        Dialog dialog = this.f626Y0;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public final View U(boolean z3) {
        int i6;
        LayoutInflater layoutInflater = M().getLayoutInflater();
        G5.i.e("requireActivity().layoutInflater", layoutInflater);
        if (z3) {
            i6 = R.layout.com_facebook_smart_device_dialog_fragment;
        } else {
            i6 = R.layout.com_facebook_device_auth_dialog_fragment;
        }
        View inflate = layoutInflater.inflate(i6, (ViewGroup) null);
        G5.i.e("inflater.inflate(getLayo…esId(isSmartLogin), null)", inflate);
        View findViewById = inflate.findViewById(R.id.progress_bar);
        G5.i.e("view.findViewById(R.id.progress_bar)", findViewById);
        this.f4357d1 = findViewById;
        View findViewById2 = inflate.findViewById(R.id.confirmation_code);
        G5.i.d("null cannot be cast to non-null type android.widget.TextView", findViewById2);
        this.f4358e1 = (TextView) findViewById2;
        View findViewById3 = inflate.findViewById(R.id.cancel_button);
        G5.i.d("null cannot be cast to non-null type android.widget.Button", findViewById3);
        ((Button) findViewById3).setOnClickListener(new W(this, 1));
        View findViewById4 = inflate.findViewById(R.id.com_facebook_device_auth_instructions);
        G5.i.d("null cannot be cast to non-null type android.widget.TextView", findViewById4);
        TextView textView = (TextView) findViewById4;
        this.f4359f1 = textView;
        textView.setText(Html.fromHtml(q().getString(R.string.com_facebook_device_auth_instructions)));
        return inflate;
    }

    public final void V() {
        if (this.h1.compareAndSet(false, true)) {
            C0620j c0620j = this.k1;
            if (c0620j != null) {
                L1.b.a(c0620j.f4352L);
            }
            m mVar = this.g1;
            if (mVar != null) {
                mVar.d().d(new u(mVar.d().f4404Z, t.CANCEL, null, "User canceled log in.", null));
            }
            Dialog dialog = this.f626Y0;
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    public final void W(t1.n nVar) {
        if (this.h1.compareAndSet(false, true)) {
            C0620j c0620j = this.k1;
            if (c0620j != null) {
                L1.b.a(c0620j.f4352L);
            }
            m mVar = this.g1;
            if (mVar != null) {
                s sVar = mVar.d().f4404Z;
                String message = nVar.getMessage();
                ArrayList arrayList = new ArrayList();
                if (message != null) {
                    arrayList.add(message);
                }
                mVar.d().d(new u(sVar, t.ERROR, null, TextUtils.join(": ", arrayList), null));
            }
            Dialog dialog = this.f626Y0;
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    public final void X(String str, long j, Long l4) {
        Date date;
        Bundle bundle = new Bundle();
        bundle.putString("fields", "id,permissions,name");
        Date date2 = null;
        if (j != 0) {
            date = new Date((j * 1000) + new Date().getTime());
        } else {
            date = null;
        }
        if (l4.longValue() != 0) {
            date2 = new Date(l4.longValue() * 1000);
        }
        Date date3 = date2;
        Date date4 = date;
        C1696b c1696b = new C1696b(str, t1.s.b(), "0", null, null, null, null, date4, null, date3, "facebook");
        String str2 = C1693A.j;
        C1693A v6 = C1501b.v(c1696b, "me", new C0617g(this, str, date4, date3, 0));
        v6.k(t1.E.GET);
        v6.f12879d = bundle;
        v6.d();
    }

    public final void Y() {
        String str;
        C0620j c0620j = this.k1;
        if (c0620j != null) {
            c0620j.f4355X = new Date().getTime();
        }
        Bundle bundle = new Bundle();
        C0620j c0620j2 = this.k1;
        if (c0620j2 != null) {
            str = c0620j2.f4353M;
        } else {
            str = null;
        }
        bundle.putString("code", str);
        StringBuilder sb = new StringBuilder();
        sb.append(t1.s.b());
        sb.append('|');
        AbstractC0138j.m();
        String str2 = t1.s.f13001f;
        if (str2 != null) {
            sb.append(str2);
            bundle.putString("access_token", sb.toString());
            String str3 = C1693A.j;
            this.f4360i1 = new C1693A(null, "device/login_status", bundle, t1.E.POST, new C0616f(this, 1)).d();
            return;
        }
        throw new t1.n("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
    }

    public final void Z() {
        Long l4;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
        C0620j c0620j = this.k1;
        if (c0620j != null) {
            l4 = Long.valueOf(c0620j.f4354Q);
        } else {
            l4 = null;
        }
        if (l4 != null) {
            synchronized (m.f4365Q) {
                try {
                    if (m.f4366X == null) {
                        m.f4366X = new ScheduledThreadPoolExecutor(1);
                    }
                    scheduledThreadPoolExecutor = m.f4366X;
                    if (scheduledThreadPoolExecutor == null) {
                        G5.i.i("backgroundExecutor");
                        throw null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f4361j1 = scheduledThreadPoolExecutor.schedule(new A.d(26, this), l4.longValue(), TimeUnit.SECONDS);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x007e  */
    /* JADX WARN: Type inference failed for: r6v2, types: [m4.a, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a0(C0620j c0620j) {
        Bitmap createBitmap;
        int i6;
        TextView textView;
        boolean c6;
        this.k1 = c0620j;
        TextView textView2 = this.f4358e1;
        if (textView2 != null) {
            textView2.setText(c0620j.f4352L);
            String str = c0620j.f4351H;
            L1.b bVar = L1.b.f1869a;
            boolean z3 = false;
            if (!R1.a.b(L1.b.class)) {
                try {
                    EnumMap enumMap = new EnumMap(y4.b.class);
                    enumMap.put((EnumMap) y4.b.MARGIN, (y4.b) 2);
                    try {
                        B4.b i7 = new Object().i(str, EnumC1927a.QR_CODE, enumMap);
                        int i8 = i7.f666L;
                        int i9 = i7.f665H;
                        int[] iArr = new int[i8 * i9];
                        for (int i10 = 0; i10 < i8; i10++) {
                            int i11 = i10 * i9;
                            for (int i12 = 0; i12 < i9; i12++) {
                                int i13 = i11 + i12;
                                if (i7.a(i12, i10)) {
                                    i6 = -16777216;
                                } else {
                                    i6 = -1;
                                }
                                iArr[i13] = i6;
                            }
                        }
                        createBitmap = Bitmap.createBitmap(i9, i8, Bitmap.Config.ARGB_8888);
                        try {
                            createBitmap.setPixels(iArr, 0, i9, 0, 0, i9, i8);
                        } catch (y4.g unused) {
                        }
                    } catch (y4.g unused2) {
                    }
                } catch (Throwable th) {
                    R1.a.a(th, L1.b.class);
                }
                BitmapDrawable bitmapDrawable = new BitmapDrawable(q(), createBitmap);
                textView = this.f4359f1;
                if (textView == null) {
                    textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, bitmapDrawable, (Drawable) null, (Drawable) null);
                    TextView textView3 = this.f4358e1;
                    if (textView3 != null) {
                        textView3.setVisibility(0);
                        View view = this.f4357d1;
                        if (view != null) {
                            view.setVisibility(8);
                            if (!this.f4363m1) {
                                String str2 = c0620j.f4352L;
                                if (!R1.a.b(L1.b.class)) {
                                    try {
                                    } catch (Throwable th2) {
                                        R1.a.a(th2, L1.b.class);
                                    }
                                    if (L1.b.b()) {
                                        c6 = L1.b.f1869a.c(str2);
                                        if (c6) {
                                            C1776k c1776k = new C1776k(n(), (String) null);
                                            t1.s sVar = t1.s.f12996a;
                                            if (t1.J.c()) {
                                                c1776k.g("fb_smart_login_service", null);
                                            }
                                        }
                                    }
                                }
                                c6 = false;
                                if (c6) {
                                }
                            }
                            if (c0620j.f4355X != 0 && (new Date().getTime() - c0620j.f4355X) - (c0620j.f4354Q * 1000) < 0) {
                                z3 = true;
                            }
                            if (z3) {
                                Z();
                                return;
                            } else {
                                Y();
                                return;
                            }
                        }
                        G5.i.i("progressBar");
                        throw null;
                    }
                    G5.i.i("confirmationCode");
                    throw null;
                }
                G5.i.i("instructions");
                throw null;
            }
            createBitmap = null;
            BitmapDrawable bitmapDrawable2 = new BitmapDrawable(q(), createBitmap);
            textView = this.f4359f1;
            if (textView == null) {
            }
        } else {
            G5.i.i("confirmationCode");
            throw null;
        }
    }

    public final void b0(s sVar) {
        G5.i.f(SentryBaseEvent.JsonKeys.REQUEST, sVar);
        this.f4364n1 = sVar;
        Bundle bundle = new Bundle();
        bundle.putString("scope", TextUtils.join(",", sVar.f4374L));
        String str = sVar.f4379Z;
        if (!T.y(str)) {
            bundle.putString("redirect_uri", str);
        }
        String str2 = sVar.f4381b0;
        if (!T.y(str2)) {
            bundle.putString("target_user_id", str2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(t1.s.b());
        sb.append('|');
        AbstractC0138j.m();
        String str3 = t1.s.f13001f;
        if (str3 != null) {
            sb.append(str3);
            bundle.putString("access_token", sb.toString());
            L1.b bVar = L1.b.f1869a;
            String str4 = null;
            if (!R1.a.b(L1.b.class)) {
                try {
                    HashMap hashMap = new HashMap();
                    String str5 = Build.DEVICE;
                    G5.i.e("DEVICE", str5);
                    hashMap.put("device", str5);
                    String str6 = Build.MODEL;
                    G5.i.e("MODEL", str6);
                    hashMap.put("model", str6);
                    String jSONObject = new JSONObject(hashMap).toString();
                    G5.i.e("JSONObject(deviceInfo as Map<*, *>).toString()", jSONObject);
                    str4 = jSONObject;
                } catch (Throwable th) {
                    R1.a.a(th, L1.b.class);
                }
            }
            bundle.putString("device_info", str4);
            String str7 = C1693A.j;
            new C1693A(null, "device/login", bundle, t1.E.POST, new C0616f(this, 0)).d();
            return;
        }
        throw new t1.n("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
    }

    @Override // B0.DialogInterfaceOnCancelListenerC0057u, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        G5.i.f("dialog", dialogInterface);
        super.onDismiss(dialogInterface);
        if (!this.f4362l1) {
            V();
        }
    }
}
