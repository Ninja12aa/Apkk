package F;

import N.Q;
import N.S;
import W5.C1246k;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.os.Trace;
import android.speech.SpeechRecognizer;
import android.text.TextUtils;
import androidx.camera.core.l0;
import androidx.camera.core.w0;
import androidx.camera.core.y0;
import androidx.work.CoroutineWorker;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFa1uSDK;
import com.appsflyer.internal.AFd1nSDK;
import com.appsflyer.internal.AFd1uSDK;
import com.appsflyer.internal.AFd1zSDK;
import com.appsflyer.internal.AFg1gSDK;
import com.appsflyer.internal.AFj1nSDK;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.messaging.FirebaseMessaging;
import com.huawei.hms.api.ConnectionResult;
import com.onesignal.NotificationOpenedActivityHMS;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.threading.Lane;
import com.onesignal.common.threading.r.f;
import com.onesignal.common.threading.r.g;
import com.onesignal.common.threading.r.h;
import com.onesignal.common.threading.r.i;
import io.flutter.Build;
import io.flutter.plugin.platform.PlatformViewsController;
import io.flutter.plugins.firebase.analytics.FlutterFirebaseAnalyticsPlugin;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3305t0;
import p316te.InterfaceC3301r0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1819b;

    public /* synthetic */ E(S s10, int i10) {
        this.f1818a = 2;
        this.f1819b = s10;
    }

    public /* synthetic */ E(Object obj, int i10) {
        this.f1818a = i10;
        this.f1819b = obj;
    }

    private final void a() {
        androidx.emoji2.text.g.b bVar = (androidx.emoji2.text.g.b) this.f1819b;
        synchronized (bVar.f14885d) {
            try {
                if (bVar.f14889h == null) {
                    return;
                }
                try {
                    B0.l lVarC = bVar.c();
                    int i10 = lVarC.f348e;
                    if (i10 == 2) {
                        synchronized (bVar.f14885d) {
                        }
                    }
                    if (i10 != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + i10 + ")");
                    }
                    try {
                        int i11 = A0.l.f77a;
                        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        androidx.emoji2.text.g.a aVar = bVar.f14884c;
                        Context context = bVar.f14882a;
                        aVar.getClass();
                        Typeface typefaceB = p318u0.e.f36484a.b(context, new B0.l[]{lVarC}, 0);
                        MappedByteBuffer mappedByteBufferE = p318u0.m.e(bVar.f14882a, lVarC.f344a);
                        if (mappedByteBufferE == null || typefaceB == null) {
                            throw new RuntimeException("Unable to open file.");
                        }
                        androidx.emoji2.text.h hVarA = androidx.emoji2.text.h.a(typefaceB, mappedByteBufferE);
                        Trace.endSection();
                        synchronized (bVar.f14885d) {
                            try {
                                androidx.emoji2.text.d.i iVar = bVar.f14889h;
                                if (iVar != null) {
                                    iVar.b(hVarA);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        bVar.b();
                    } catch (Throwable th2) {
                        int i12 = A0.l.f77a;
                        Trace.endSection();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    synchronized (bVar.f14885d) {
                        try {
                            androidx.emoji2.text.d.i iVar2 = bVar.f14889h;
                            if (iVar2 != null) {
                                iVar2.a(th3);
                            }
                            bVar.b();
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    private final void b() {
        com.google.firebase.messaging.D d10 = (com.google.firebase.messaging.D) this.f1819b;
        synchronized (d10.f22218d) {
            SharedPreferences.Editor editorEdit = d10.f22215a.edit();
            String str = d10.f22216b;
            StringBuilder sb2 = new StringBuilder();
            Iterator<String> it = d10.f22218d.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append(d10.f22217c);
            }
            editorEdit.putString(str, sb2.toString()).apply();
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException, IOException {
        com.google.firebase.installations.local.b bVarC;
        com.google.firebase.installations.local.b bVarI;
        switch (this.f1818a) {
            case 0:
                ExecutorService executorService = (ExecutorService) this.f1819b;
                executorService.shutdownNow();
                executorService.awaitTermination(1L, TimeUnit.SECONDS);
                return;
            case 1:
                ((Q) this.f1819b).c();
                return;
            case 2:
                S s10 = (S) this.f1819b;
                s10.f();
                if (s10.d() != null) {
                    s10.d().getClass();
                    return;
                }
                return;
            case 3:
                com.google.firebase.installations.a aVar = (com.google.firebase.installations.a) this.f1819b;
                Object obj = com.google.firebase.installations.a.f22153m;
                aVar.getClass();
                Object obj2 = com.google.firebase.installations.a.f22153m;
                synchronized (obj2) {
                    try {
                        p183l7.f fVar = aVar.f22154a;
                        fVar.a();
                        O7.b bVarA = O7.b.a(fVar.f33069a);
                        try {
                            bVarC = aVar.f22156c.c();
                            if (bVarA != null) {
                                bVarA.b();
                            }
                        } catch (Throwable th) {
                            if (bVarA != null) {
                                bVarA.b();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                try {
                    if (bVarC.f() == PersistedInstallation.RegistrationStatus.REGISTER_ERROR) {
                        bVarI = aVar.i(bVarC);
                    } else if (bVarC.f() == PersistedInstallation.RegistrationStatus.UNREGISTERED) {
                        bVarI = aVar.i(bVarC);
                    } else if (!aVar.f22157d.b(bVarC)) {
                        return;
                    } else {
                        bVarI = aVar.e(bVarC);
                    }
                    synchronized (obj2) {
                        try {
                            p183l7.f fVar2 = aVar.f22154a;
                            fVar2.a();
                            O7.b bVarA2 = O7.b.a(fVar2.f33069a);
                            try {
                                aVar.f22156c.b(bVarI);
                                if (bVarA2 != null) {
                                    bVarA2.b();
                                }
                            } catch (Throwable th3) {
                                if (bVarA2 != null) {
                                    bVarA2.b();
                                }
                                throw th3;
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                    synchronized (aVar) {
                        if ((!bVarI.h() || TextUtils.isEmpty(((com.google.firebase.installations.local.a) bVarI).f22171b)) ? false : !TextUtils.equals(((com.google.firebase.installations.local.a) bVarC).f22171b, ((com.google.firebase.installations.local.a) bVarI).f22171b) ? true : !bVarC.h()) {
                            Iterator it = aVar.f22164k.iterator();
                            while (it.hasNext()) {
                                ((P7.a) it.next()).a();
                            }
                        }
                        break;
                    }
                    if (bVarI.h()) {
                        String str = ((com.google.firebase.installations.local.a) bVarI).f22171b;
                        synchronized (aVar) {
                            aVar.f22163j = str;
                        }
                    }
                    if (bVarI.f() == PersistedInstallation.RegistrationStatus.REGISTER_ERROR) {
                        aVar.j(new FirebaseInstallationsException(FirebaseInstallationsException.Status.BAD_CONFIG));
                        return;
                    }
                    if (bVarI.f() == PersistedInstallation.RegistrationStatus.NOT_GENERATED || bVarI.f() == PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION) {
                        aVar.j(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                        return;
                    } else {
                        aVar.k(bVarI);
                        return;
                    }
                } catch (FirebaseInstallationsException e10) {
                    aVar.j(e10);
                    return;
                }
            case 4:
                P1.d.b((P1.d) this.f1819b);
                return;
            case 5:
                int i10 = T9.a.f7967k;
                T9.a this$0 = (T9.a) this.f1819b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                R9.a aVar2 = this$0.f7974g;
                aVar2.f6504j.set(true);
                try {
                    AtomicLong atomicLong = aVar2.f6501g;
                    ((E.z) aVar2.f6500f).getClass();
                    atomicLong.set(SystemClock.uptimeMillis());
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 6:
                a();
                return;
            case 7:
                ((w0) this.f1819b).close();
                return;
            case 8:
                W.h hVar = (W.h) this.f1819b;
                hVar.f8648j = true;
                hVar.d();
                return;
            case 9:
                X.j.c cVar = ((X.j) this.f1819b).f9242d;
                if (cVar != null) {
                    Iterator<W.s> it2 = cVar.values().iterator();
                    while (it2.hasNext()) {
                        it2.next().c();
                    }
                    return;
                }
                return;
            case 10:
                ((p009a9.h) this.f1819b).f10646a.notImplemented();
                return;
            case 11:
                ((l0) this.f1819b).t();
                return;
            case 12:
                ((y0) this.f1819b).f13983f.cancel(true);
                return;
            case 13:
                CoroutineWorker this$1 = (CoroutineWorker) this.f1819b;
                Intrinsics.checkNotNullParameter(this$1, "this$0");
                if (this$1.f16017g.f16131a instanceof androidx.work.impl.utils.futures.a.c) {
                    C3305t0 c3305t0 = this$1.f16016f;
                    InterfaceC3301r0.a aVar3 = InterfaceC3301r0.f36340i3;
                    c3305t0.b(null);
                    return;
                }
                return;
            case 14:
                ((p020b4.i) this.f1819b).f16253e = false;
                return;
            case 15:
                AndroidUtils.f25600a.getClass();
                NotificationOpenedActivityHMS activity = (NotificationOpenedActivityHMS) this.f1819b;
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (activity.isDestroyed() || activity.isFinishing()) {
                    return;
                }
                activity.finish();
                return;
            case 16:
                p032c0.d dVar = (p032c0.d) this.f1819b;
                if (dVar.f16429e != null) {
                    dVar.h();
                    p032c0.g gVar = dVar.f16430f;
                    Intrinsics.c(gVar);
                    Set<c0.g.a> setKeySet = dVar.f16433i;
                    synchronized (gVar.f16437a) {
                        if (setKeySet == null) {
                            try {
                                setKeySet = gVar.f16438b.keySet();
                            } catch (Throwable th5) {
                                throw th5;
                            }
                        }
                        for (c0.g.a aVar4 : setKeySet) {
                            if (gVar.f16438b.containsKey(aVar4)) {
                                gVar.k((p032c0.b) gVar.f16438b.get(aVar4));
                            }
                        }
                        break;
                    }
                    return;
                }
                return;
            case 17:
                AFLogger.getMonetizationNetwork((AFg1gSDK[]) this.f1819b);
                return;
            case 18:
                ((AFa1uSDK) this.f1819b).component2();
                return;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                AFa1uSDK.getCurrencyIso4217Code((AFd1zSDK) this.f1819b);
                return;
            case 20:
                ((AFd1nSDK) this.f1819b).AFAdRevenueData();
                return;
            case 21:
                AFd1uSDK.AFAdRevenueData((AFd1uSDK) this.f1819b);
                return;
            case Build.API_LEVELS.API_22 /* 22 */:
                ((AFj1nSDK) this.f1819b).component4();
                return;
            case Build.API_LEVELS.API_23 /* 23 */:
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f1819b;
                if (firebaseMessaging.f22241g.a() && firebaseMessaging.j(firebaseMessaging.e())) {
                    synchronized (firebaseMessaging) {
                        if (!firebaseMessaging.f22246l) {
                            firebaseMessaging.i(0L);
                        }
                        break;
                    }
                    return;
                }
                return;
            case 24:
                b();
                return;
            case 25:
                int i11 = com.onesignal.common.threading.r.f25708l;
                com.onesignal.common.threading.r this$2 = (com.onesignal.common.threading.r) this.f1819b;
                Intrinsics.checkNotNullParameter(this$2, "this$0");
                Lane lane = Lane.IO;
                this$2.h(this$2.new f());
                this$2.h(this$2.new g());
                this$2.h(this$2.new h());
                this$2.h(this$2.new i());
                return;
            case 26:
                p053d5.f fVar3 = (p053d5.f) this.f1819b;
                fVar3.getClass();
                fVar3.f26481d.b(new I9.a(fVar3, 14));
                return;
            case 27:
                SpeechRecognizer speechRecognizer = ((p097g2.g) this.f1819b).f27476p;
                if (speechRecognizer != null) {
                    speechRecognizer.stopListening();
                    return;
                }
                return;
            case 28:
                ((PlatformViewsController) this.f1819b).lambda$onEndFrame$3();
                return;
            default:
                FlutterFirebaseAnalyticsPlugin.didReinitializeFirebaseCore$lambda$0((C1246k) this.f1819b);
                return;
        }
    }
}
