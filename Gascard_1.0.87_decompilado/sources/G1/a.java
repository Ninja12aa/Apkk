package G1;

import B0.RunnableC0053p;
import M1.A;
import M1.D;
import android.content.Context;
import android.content.res.Configuration;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.AppComponentsBreadcrumbsIntegration;
import io.sentry.android.replay.ReplayCache;
import io.sentry.rrweb.RRWebEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function2;
import t1.s;
import t5.AbstractC1735n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1046H = 0;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ long f1047L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f1048M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ Object f1049Q;

    public /* synthetic */ a(long j, String str, Context context) {
        this.f1047L = j;
        this.f1048M = str;
        this.f1049Q = context;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [G5.j, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, G5.o, java.io.Serializable] */
    @Override // java.lang.Runnable
    public final void run() {
        Long l4;
        int i6;
        n nVar;
        String str;
        io.sentry.protocol.e eVar = null;
        String str2 = null;
        switch (this.f1046H) {
            case 0:
                long j = this.f1047L;
                String str3 = (String) this.f1048M;
                Context context = (Context) this.f1049Q;
                n nVar2 = d.f1060g;
                if (nVar2 != null) {
                    l4 = (Long) nVar2.f1081c;
                } else {
                    l4 = null;
                }
                if (d.f1060g == null) {
                    d.f1060g = new n(Long.valueOf(j), null);
                    String str4 = d.f1062i;
                    G5.i.e("appContext", context);
                    o.b(context, str3, str4);
                } else if (l4 != null) {
                    long longValue = j - l4.longValue();
                    String str5 = d.f1054a;
                    A b6 = D.b(s.b());
                    if (b6 == null) {
                        i6 = 60;
                    } else {
                        i6 = b6.f1966b;
                    }
                    if (longValue > i6 * 1000) {
                        o.d(str3, d.f1060g, d.f1062i);
                        String str6 = d.f1062i;
                        G5.i.e("appContext", context);
                        o.b(context, str3, str6);
                        d.f1060g = new n(Long.valueOf(j), null);
                    } else if (longValue > 1000 && (nVar = d.f1060g) != null) {
                        nVar.f1079a++;
                    }
                }
                n nVar3 = d.f1060g;
                if (nVar3 != null) {
                    nVar3.f1081c = Long.valueOf(j);
                }
                n nVar4 = d.f1060g;
                if (nVar4 != null) {
                    nVar4.g();
                    return;
                }
                return;
            case 1:
                AppComponentsBreadcrumbsIntegration appComponentsBreadcrumbsIntegration = (AppComponentsBreadcrumbsIntegration) this.f1048M;
                long j6 = this.f1047L;
                Configuration configuration = (Configuration) this.f1049Q;
                if (appComponentsBreadcrumbsIntegration.f8857L != null) {
                    int i7 = appComponentsBreadcrumbsIntegration.f8856H.getResources().getConfiguration().orientation;
                    if (i7 != 1) {
                        if (i7 == 2) {
                            eVar = io.sentry.protocol.e.LANDSCAPE;
                        }
                    } else {
                        eVar = io.sentry.protocol.e.PORTRAIT;
                    }
                    if (eVar != null) {
                        str = eVar.name().toLowerCase(Locale.ROOT);
                    } else {
                        str = "undefined";
                    }
                    Breadcrumb breadcrumb = new Breadcrumb(j6);
                    breadcrumb.setType("navigation");
                    breadcrumb.setCategory("device.orientation");
                    breadcrumb.setData("position", str);
                    breadcrumb.setLevel(SentryLevel.INFO);
                    Hint hint = new Hint();
                    hint.set("android:configuration", configuration);
                    appComponentsBreadcrumbsIntegration.f8857L.addBreadcrumb(breadcrumb, hint);
                    return;
                }
                return;
            default:
                io.sentry.android.replay.capture.g gVar = (io.sentry.android.replay.capture.g) this.f1048M;
                ?? r02 = (G5.j) this.f1049Q;
                long j7 = this.f1047L;
                ReplayCache replayCache = gVar.f9539i;
                if (replayCache != null) {
                    r02.invoke(replayCache, Long.valueOf(j7));
                }
                long b7 = gVar.f9561y.b() - gVar.f9559w.getSessionReplay().getErrorReplayDuration();
                ReplayCache replayCache2 = gVar.f9539i;
                if (replayCache2 != null) {
                    str2 = replayCache2.q(b7);
                }
                io.sentry.android.replay.capture.b bVar = gVar.f9542m;
                M5.d dVar = io.sentry.android.replay.capture.d.f9530v[2];
                bVar.getClass();
                G5.i.f("property", dVar);
                Object andSet = bVar.f9523a.getAndSet(str2);
                if (!G5.i.a(andSet, str2)) {
                    io.sentry.android.replay.capture.a aVar = new io.sentry.android.replay.capture.a(andSet, str2, bVar.f9525c, 3);
                    io.sentry.android.replay.capture.d dVar2 = bVar.f9524b;
                    SentryOptions sentryOptions = dVar2.f9531a;
                    if (sentryOptions.getThreadChecker().c()) {
                        dVar2.f9535e.submit(new io.sentry.android.replay.util.i(new RunnableC0053p(22, aVar), "CaptureStrategy.runInBackground"));
                    } else {
                        try {
                            aVar.invoke();
                        } catch (Throwable th) {
                            sentryOptions.getLogger().E(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                        }
                    }
                }
                ArrayList arrayList = gVar.f9562z;
                ?? obj = new Object();
                AbstractC1735n.i(arrayList, new io.sentry.android.replay.k(b7, gVar, obj, 1));
                if (obj.f1130H) {
                    Iterator it = arrayList.iterator();
                    int i8 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i9 = i8 + 1;
                        if (i8 >= 0) {
                            io.sentry.android.replay.capture.j jVar = (io.sentry.android.replay.capture.j) next;
                            jVar.f9565a.setSegmentId(i8);
                            List<? extends RRWebEvent> payload = jVar.f9566b.getPayload();
                            if (payload != null) {
                                for (RRWebEvent rRWebEvent : payload) {
                                    if (rRWebEvent instanceof io.sentry.rrweb.p) {
                                        ((io.sentry.rrweb.p) rRWebEvent).f10293L = i8;
                                    }
                                }
                            }
                            i8 = i9;
                        } else {
                            throw new ArithmeticException("Index overflow has happened.");
                        }
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ a(AppComponentsBreadcrumbsIntegration appComponentsBreadcrumbsIntegration, long j, Configuration configuration) {
        this.f1048M = appComponentsBreadcrumbsIntegration;
        this.f1047L = j;
        this.f1049Q = configuration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ a(io.sentry.android.replay.capture.g gVar, Function2 function2, long j) {
        this.f1048M = gVar;
        this.f1049Q = (G5.j) function2;
        this.f1047L = j;
    }
}
