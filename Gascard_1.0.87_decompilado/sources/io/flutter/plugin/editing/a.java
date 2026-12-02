package io.flutter.plugin.editing;

import H.C0111y0;
import O2.RunnableC0402y8;
import U1.B;
import W2.C0643b;
import android.content.SharedPreferences;
import android.hardware.camera2.CameraCaptureSession;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.view.MenuItem;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import io.flutter.plugins.googlemaps.InterfaceC1089p;
import io.sentry.C1174q;
import io.sentry.C1184v0;
import io.sentry.I0;
import io.sentry.IScopes;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.C1129q;
import io.sentry.android.replay.util.m;
import io.sentry.protocol.t;
import io.sentry.transport.n;
import io.sentry.util.q;
import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import n.InterfaceC1418e0;
import n.InterfaceC1432m;
import o5.u;
import s5.C1686n;
import t1.s;
import u2.C1811j;
import u2.o;
import v2.v;
import w5.EnumC1877a;
import x.AbstractC1880a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements InterfaceC1089p, W4.l, I0, m, InterfaceC1418e0, InterfaceC1432m, S5.d, r3.i {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f7822H;

    /* renamed from: L, reason: collision with root package name */
    public final Object f7823L;

    public /* synthetic */ a(int i6, Object obj) {
        this.f7822H = i6;
        this.f7823L = obj;
    }

    public static boolean s(int i6) {
        if ((48 > i6 || i6 > 57) && i6 != 35 && i6 != 42) {
            return false;
        }
        return true;
    }

    @Override // r3.i
    public Object B(String str) {
        return ((r3.k) this.f7823L).c(str, null);
    }

    @Override // io.sentry.I0
    public B J(IScopes iScopes, SentryOptions sentryOptions) {
        io.sentry.util.a.s("Scopes are required", iScopes);
        io.sentry.util.a.s("SentryOptions is required", sentryOptions);
        String outboxPath = ((C1129q) this.f7823L).f9395L.getOutboxPath();
        if (outboxPath != null && I0.G(outboxPath, sentryOptions.getLogger())) {
            return new B(sentryOptions.getLogger(), outboxPath, new C1184v0(iScopes, sentryOptions.getEnvelopeReader(), sentryOptions.getSerializer(), sentryOptions.getLogger(), sentryOptions.getFlushTimeoutMillis(), sentryOptions.getMaxQueueSize()), new File(outboxPath));
        }
        sentryOptions.getLogger().r(SentryLevel.ERROR, "No outbox dir path is defined in options.", new Object[0]);
        return null;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1089p
    public void a(float f2) {
        ((W2.k) this.f7823L).f4855Z = f2;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1089p
    public void b(float f2) {
        W2.k kVar = (W2.k) this.f7823L;
        boolean z3 = false;
        if (f2 >= 0.0f && f2 <= 1.0f) {
            z3 = true;
        }
        v.a("Transparency must be in the range [0..1]", z3);
        kVar.f4857b0 = f2;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1089p
    public void c(float f2, float f6) {
        W2.k kVar = (W2.k) this.f7823L;
        kVar.f4858c0 = f2;
        kVar.f4859d0 = f6;
    }

    @Override // io.sentry.android.replay.util.m
    public int d() {
        return ((Layout) this.f7823L).getLineCount();
    }

    @Override // io.sentry.android.replay.util.m
    public float e(int i6) {
        Layout layout = (Layout) this.f7823L;
        if (layout.getEllipsizedWidth() > 0 && layout.getEllipsizedWidth() < layout.getWidth()) {
            return layout.getEllipsizedWidth();
        }
        return layout.getLineRight(i6);
    }

    @Override // n.InterfaceC1418e0
    public void f(m.h hVar, m.i iVar) {
        m.e eVar = (m.e) this.f7823L;
        Handler handler = eVar.f11597Y;
        m.d dVar = null;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = eVar.f11599a0;
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            if (i6 < size) {
                if (hVar == ((m.d) arrayList.get(i6)).f11591b) {
                    break;
                } else {
                    i6++;
                }
            } else {
                i6 = -1;
                break;
            }
        }
        if (i6 == -1) {
            return;
        }
        int i7 = i6 + 1;
        if (i7 < arrayList.size()) {
            dVar = (m.d) arrayList.get(i7);
        }
        handler.postAtTime(new RunnableC0402y8(this, dVar, iVar, hVar), hVar, SystemClock.uptimeMillis() + 200);
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1089p
    public void g(boolean z3) {
        ((W2.k) this.f7823L).f4860e0 = z3;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1089p
    public void h(LatLng latLng, Float f2, Float f6) {
        boolean z3;
        boolean z4;
        boolean z6;
        W2.k kVar = (W2.k) this.f7823L;
        boolean z7 = true;
        if (f6 != null) {
            float floatValue = f2.floatValue();
            float floatValue2 = f6.floatValue();
            if (kVar.f4853X == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            v.i("Position has already been set using positionFromBounds", z4);
            if (floatValue >= 0.0f) {
                z6 = true;
            } else {
                z6 = false;
            }
            v.a("Width must be non-negative", z6);
            if (floatValue2 < 0.0f) {
                z7 = false;
            }
            v.a("Height must be non-negative", z7);
            kVar.f4850L = latLng;
            kVar.f4851M = floatValue;
            kVar.f4852Q = floatValue2;
            return;
        }
        float floatValue3 = f2.floatValue();
        if (kVar.f4853X == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        v.i("Position has already been set using positionFromBounds", z3);
        if (floatValue3 < 0.0f) {
            z7 = false;
        }
        v.a("Width must be non-negative", z7);
        kVar.f4850L = latLng;
        kVar.f4851M = floatValue3;
        kVar.f4852Q = -1.0f;
    }

    @Override // io.sentry.android.replay.util.m
    public Integer i() {
        int i6;
        Layout layout = (Layout) this.f7823L;
        if (!(layout.getText() instanceof Spanned)) {
            return null;
        }
        CharSequence text = layout.getText();
        G5.i.d("null cannot be cast to non-null type android.text.Spanned", text);
        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) ((Spanned) text).getSpans(0, layout.getText().length(), ForegroundColorSpan.class);
        G5.i.c(foregroundColorSpanArr);
        int i7 = Integer.MIN_VALUE;
        Integer num = null;
        for (ForegroundColorSpan foregroundColorSpan : foregroundColorSpanArr) {
            CharSequence text2 = layout.getText();
            G5.i.d("null cannot be cast to non-null type android.text.Spanned", text2);
            int spanStart = ((Spanned) text2).getSpanStart(foregroundColorSpan);
            CharSequence text3 = layout.getText();
            G5.i.d("null cannot be cast to non-null type android.text.Spanned", text3);
            int spanEnd = ((Spanned) text3).getSpanEnd(foregroundColorSpan);
            if (spanStart != -1 && spanEnd != -1 && (i6 = spanEnd - spanStart) > i7) {
                num = Integer.valueOf(foregroundColorSpan.getForegroundColor());
                i7 = i6;
            }
        }
        if (num == null) {
            return null;
        }
        return Integer.valueOf(num.intValue() | (-16777216));
    }

    @Override // io.sentry.android.replay.util.m
    public int j(int i6) {
        return ((Layout) this.f7823L).getLineTop(i6);
    }

    @Override // S5.d
    public Object k(S5.e eVar, v5.e eVar2) {
        switch (this.f7822H) {
            case 10:
                Object k6 = ((S5.d) this.f7823L).k(new u(eVar, 0), eVar2);
                if (k6 != EnumC1877a.COROUTINE_SUSPENDED) {
                    return C1686n.f12852a;
                }
                return k6;
            default:
                Object k7 = ((io.sentry.internal.debugmeta.b) this.f7823L).k(new u(eVar, 1), eVar2);
                if (k7 != EnumC1877a.COROUTINE_SUSPENDED) {
                    return C1686n.f12852a;
                }
                return k7;
        }
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1089p
    public void l(LatLngBounds latLngBounds) {
        boolean z3;
        W2.k kVar = (W2.k) this.f7823L;
        LatLng latLng = kVar.f4850L;
        String valueOf = String.valueOf(latLng);
        if (latLng == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        v.i("Position has already been set using position: ".concat(valueOf), z3);
        kVar.f4853X = latLngBounds;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1089p
    public void m(C0643b c0643b) {
        ((W2.k) this.f7823L).f4849H = c0643b;
    }

    @Override // n.InterfaceC1418e0
    public void n(m.h hVar, MenuItem menuItem) {
        ((m.e) this.f7823L).f11597Y.removeCallbacksAndMessages(hVar);
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1089p
    public void o(float f2) {
        ((W2.k) this.f7823L).f4854Y = ((f2 % 360.0f) + 360.0f) % 360.0f;
    }

    @Override // io.sentry.android.replay.util.m
    public int p(int i6) {
        return ((Layout) this.f7823L).getLineBottom(i6);
    }

    @Override // io.sentry.android.replay.util.m
    public float q(int i6) {
        Layout layout = (Layout) this.f7823L;
        if (layout.getEllipsizedWidth() > 0 && layout.getEllipsizedWidth() < layout.getWidth()) {
            return 0.0f;
        }
        return layout.getLineLeft(i6);
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [io.sentry.protocol.u, java.lang.Object] */
    public ArrayList r(Map map, ArrayList arrayList, boolean z3, boolean z4) {
        boolean z6;
        ArrayList Q6;
        Thread currentThread = Thread.currentThread();
        if (!map.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            if (!map.containsKey(currentThread)) {
                map.put(currentThread, currentThread.getStackTrace());
            }
            for (Map.Entry entry : map.entrySet()) {
                Thread thread = (Thread) entry.getKey();
                if ((thread == currentThread && !z3) || (arrayList != null && arrayList.contains(Long.valueOf(thread.getId())) && !z3)) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) entry.getValue();
                Thread thread2 = (Thread) entry.getKey();
                ?? obj = new Object();
                obj.f10215M = thread2.getName();
                obj.f10214L = Integer.valueOf(thread2.getPriority());
                obj.f10213H = Long.valueOf(thread2.getId());
                obj.f10219Z = Boolean.valueOf(thread2.isDaemon());
                obj.f10216Q = thread2.getState().name();
                obj.f10217X = Boolean.valueOf(z6);
                if (z4 && (Q6 = ((C1174q) this.f7823L).Q(stackTraceElementArr, false)) != null && !Q6.isEmpty()) {
                    t tVar = new t(Q6);
                    tVar.f10210M = Boolean.TRUE;
                    obj.f10221b0 = tVar;
                }
                arrayList2.add(obj);
            }
            return arrayList2;
        }
        return null;
    }

    @Override // io.flutter.plugins.googlemaps.InterfaceC1089p
    public void setVisible(boolean z3) {
        ((W2.k) this.f7823L).f4856a0 = z3;
    }

    public a(o oVar, C1811j c1811j) {
        this.f7822H = 16;
        this.f7823L = oVar;
    }

    /* JADX WARN: Type inference failed for: r3v10, types: [W2.k, java.lang.Object] */
    public a(int i6) {
        this.f7822H = i6;
        switch (i6) {
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                this.f7823L = new n();
                return;
            case 14:
                SharedPreferences sharedPreferences = s.a().getSharedPreferences("com.facebook.AuthenticationTokenManager.SharedPreferences", 0);
                G5.i.e("getApplicationContext()\n…ME, Context.MODE_PRIVATE)", sharedPreferences);
                this.f7823L = sharedPreferences;
                return;
            case 22:
                this.f7823L = (SmallDisplaySizeQuirk) AbstractC1880a.f13997a.b(SmallDisplaySizeQuirk.class);
                return;
            case 24:
                this.f7823L = (ExtraCroppingQuirk) AbstractC1880a.f13997a.b(ExtraCroppingQuirk.class);
                return;
            default:
                ?? obj = new Object();
                obj.f4856a0 = true;
                obj.f4857b0 = 0.0f;
                obj.f4858c0 = 0.5f;
                obj.f4859d0 = 0.5f;
                obj.f4860e0 = false;
                this.f7823L = obj;
                return;
        }
    }

    public a(C0111y0 c0111y0) {
        this.f7822H = 23;
        this.f7823L = (CaptureSessionOnClosedNotCalledQuirk) c0111y0.b(CaptureSessionOnClosedNotCalledQuirk.class);
    }

    public a(CameraCaptureSession cameraCaptureSession, Handler handler) {
        this.f7822H = 18;
        if (Build.VERSION.SDK_INT >= 28) {
            this.f7823L = new q(cameraCaptureSession, (v.g) null);
        } else {
            this.f7823L = new q(cameraCaptureSession, new v.g(handler));
        }
    }
}
