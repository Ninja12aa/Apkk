package D2;

import J2.C0094v;
import J2.C0097y;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import java.util.concurrent.TimeUnit;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import q2.I;
import q2.s;
import r2.C1196j;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1382a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f1383b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f1384c;

    public /* synthetic */ b(long j9, String str, int i9) {
        this.f1382a = i9;
        this.f1383b = j9;
        this.f1384c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = 1;
        switch (this.f1382a) {
            case 0:
                long j9 = this.f1383b;
                String str = this.f1384c;
                if (d.f1392g == null) {
                    d.f1392g = new n(Long.valueOf(j9), null);
                }
                n nVar = d.f1392g;
                if (nVar != null) {
                    nVar.f1416c = Long.valueOf(j9);
                }
                if (d.f1391f.get() <= 0) {
                    b bVar = new b(j9, str, i9);
                    synchronized (d.f1390e) {
                        d.f1389d = d.f1387b.schedule(bVar, C0097y.b(s.b()) == null ? 60 : r8.f3627b, TimeUnit.SECONDS);
                    }
                }
                long j10 = d.f1395j;
                long j11 = j10 > 0 ? (j9 - j10) / PipesIterator.DEFAULT_QUEUE_SIZE : 0L;
                Y6.f fVar = k.f1410a;
                Context a2 = s.a();
                C0094v k2 = C0097y.k(s.b(), false);
                if (k2 != null && k2.f3629d && j11 > 0) {
                    C1196j c1196j = new C1196j(a2, (String) null);
                    Bundle bundle = new Bundle(1);
                    bundle.putCharSequence("fb_aa_time_spent_view_name", str);
                    double d4 = j11;
                    if (I.c() && !O2.a.b(c1196j)) {
                        try {
                            C1196j.f(c1196j, "fb_aa_time_spent_on_view", Double.valueOf(d4), bundle, false, d.b());
                        } catch (Throwable th) {
                            O2.a.a(th, c1196j);
                        }
                    }
                }
                n nVar2 = d.f1392g;
                if (nVar2 != null) {
                    nVar2.o();
                    return;
                }
                return;
            default:
                long j12 = this.f1383b;
                String str2 = this.f1384c;
                if (d.f1392g == null) {
                    d.f1392g = new n(Long.valueOf(j12), null);
                }
                if (d.f1391f.get() <= 0) {
                    o.d(str2, d.f1392g, d.f1394i);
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
                    d.f1392g = null;
                }
                synchronized (d.f1390e) {
                    d.f1389d = null;
                }
                return;
        }
    }
}
