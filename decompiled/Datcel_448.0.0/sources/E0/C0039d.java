package E0;

import C0.C0030x;
import J2.C0077d;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.util.Objects;
import v0.C1361d;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: E0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0039d {

    /* renamed from: a, reason: collision with root package name */
    public final Context f1904a;

    /* renamed from: b, reason: collision with root package name */
    public final C0030x f1905b;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f1906c;

    /* renamed from: d, reason: collision with root package name */
    public final B6.d f1907d;

    /* renamed from: e, reason: collision with root package name */
    public final C0077d f1908e;

    /* renamed from: f, reason: collision with root package name */
    public final C0038c f1909f;

    /* renamed from: g, reason: collision with root package name */
    public C0037b f1910g;

    /* renamed from: h, reason: collision with root package name */
    public D0.n f1911h;

    /* renamed from: i, reason: collision with root package name */
    public C1361d f1912i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f1913j;

    public C0039d(Context context, C0030x c0030x, C1361d c1361d, D0.n nVar) {
        Context applicationContext = context.getApplicationContext();
        this.f1904a = applicationContext;
        this.f1905b = c0030x;
        this.f1912i = c1361d;
        this.f1911h = nVar;
        String str = AbstractC1527v.f17731a;
        Looper myLooper = Looper.myLooper();
        Handler handler = new Handler(myLooper == null ? Looper.getMainLooper() : myLooper, null);
        this.f1906c = handler;
        this.f1907d = new B6.d(this, 1);
        this.f1908e = new C0077d(this, 2);
        C0037b c0037b = C0037b.f1896c;
        String str2 = Build.MANUFACTURER;
        Uri uriFor = (str2.equals("Amazon") || str2.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.f1909f = uriFor != null ? new C0038c(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    public final void a(C0037b c0037b) {
        V0.p pVar;
        if (!this.f1913j || c0037b.equals(this.f1910g)) {
            return;
        }
        this.f1910g = c0037b;
        A a2 = (A) this.f1905b.f1037b;
        a2.getClass();
        Looper myLooper = Looper.myLooper();
        boolean z8 = a2.f1832h0 == myLooper;
        StringBuilder sb = new StringBuilder("Current looper (");
        sb.append(myLooper == null ? "null" : myLooper.getThread().getName());
        sb.append(") is not the playback looper (");
        Looper looper = a2.f1832h0;
        sb.append(looper == null ? "null" : looper.getThread().getName());
        sb.append(")");
        AbstractC1506a.h(sb.toString(), z8);
        C0037b c0037b2 = a2.f1851x;
        if (c0037b2 == null || c0037b.equals(c0037b2)) {
            return;
        }
        a2.f1851x = c0037b;
        L5.c cVar = a2.f1846s;
        if (cVar != null) {
            C c3 = (C) cVar.f4340a;
            synchronized (c3.f853a) {
                pVar = c3.f852E;
            }
            if (pVar != null) {
                synchronized (pVar.f7007c) {
                    pVar.f7010f.getClass();
                }
            }
        }
    }

    public final void b(AudioDeviceInfo audioDeviceInfo) {
        D0.n nVar = this.f1911h;
        if (Objects.equals(audioDeviceInfo, nVar == null ? null : (AudioDeviceInfo) nVar.f1314b)) {
            return;
        }
        D0.n nVar2 = audioDeviceInfo != null ? new D0.n(audioDeviceInfo, 1) : null;
        this.f1911h = nVar2;
        a(C0037b.c(this.f1904a, this.f1912i, nVar2));
    }
}
