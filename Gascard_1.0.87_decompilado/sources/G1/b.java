package G1;

import M1.A;
import M1.D;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import io.flutter.plugins.googlemaps.r;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import t1.J;
import t1.s;
import u1.C1776k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1050H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ long f1051L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ String f1052M;

    public /* synthetic */ b(long j, String str, int i6) {
        this.f1050H = i6;
        this.f1051L = j;
        this.f1052M = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        int i6;
        int i7 = this.f1050H;
        long j6 = this.f1051L;
        switch (i7) {
            case 0:
                String str = this.f1052M;
                if (d.f1060g == null) {
                    d.f1060g = new n(Long.valueOf(j6), null);
                }
                n nVar = d.f1060g;
                if (nVar != null) {
                    nVar.f1081c = Long.valueOf(j6);
                }
                int i8 = 1;
                if (d.f1059f.get() <= 0) {
                    b bVar = new b(j6, str, i8);
                    synchronized (d.f1058e) {
                        ScheduledExecutorService scheduledExecutorService = d.f1055b;
                        A b6 = D.b(s.b());
                        if (b6 == null) {
                            i6 = 60;
                        } else {
                            i6 = b6.f1966b;
                        }
                        d.f1057d = scheduledExecutorService.schedule(bVar, i6, TimeUnit.SECONDS);
                    }
                }
                long j7 = d.j;
                if (j7 > 0) {
                    j = (j6 - j7) / 1000;
                } else {
                    j = 0;
                }
                r rVar = k.f1075a;
                Context a6 = s.a();
                A k6 = D.k(s.b(), false);
                if (k6 != null && k6.f1968d && j > 0) {
                    C1776k c1776k = new C1776k(a6, (String) null);
                    Bundle bundle = new Bundle(1);
                    bundle.putCharSequence("fb_aa_time_spent_view_name", str);
                    double d6 = j;
                    if (J.c() && !R1.a.b(c1776k)) {
                        try {
                            C1776k.f(c1776k, "fb_aa_time_spent_on_view", Double.valueOf(d6), bundle, false, d.b());
                        } catch (Throwable th) {
                            R1.a.a(th, c1776k);
                        }
                    }
                }
                n nVar2 = d.f1060g;
                if (nVar2 != null) {
                    nVar2.g();
                    return;
                }
                return;
            default:
                String str2 = this.f1052M;
                if (d.f1060g == null) {
                    d.f1060g = new n(Long.valueOf(j6), null);
                }
                if (d.f1059f.get() <= 0) {
                    o.d(str2, d.f1060g, d.f1062i);
                    SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(s.a()).edit();
                    edit.remove("com.facebook.appevents.SessionInfo.sessionStartTime");
                    edit.remove("com.facebook.appevents.SessionInfo.sessionEndTime");
                    edit.remove("com.facebook.appevents.SessionInfo.interruptionCount");
                    edit.remove("com.facebook.appevents.SessionInfo.sessionId");
                    edit.apply();
                    SharedPreferences.Editor edit2 = PreferenceManager.getDefaultSharedPreferences(s.a()).edit();
                    edit2.remove("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage");
                    edit2.remove("com.facebook.appevents.SourceApplicationInfo.openedByApplink");
                    edit2.apply();
                    d.f1060g = null;
                }
                synchronized (d.f1058e) {
                    d.f1057d = null;
                }
                return;
        }
    }
}
