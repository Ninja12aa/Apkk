package io.sentry.android.core;

import B.InterfaceC0019j0;
import B0.RunnableC0053p;
import H.InterfaceC0078h0;
import H.InterfaceC0080i0;
import android.app.Activity;
import android.database.Cursor;
import android.location.Location;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import com.google.android.libraries.barhopper.RecognitionOptions;
import g.InterfaceC0998b;
import io.sentry.ILogger;
import io.sentry.IScope;
import io.sentry.ITransaction;
import io.sentry.PropagationContext;
import io.sentry.Scope;
import io.sentry.ScopeCallback;
import io.sentry.SentryFeedbackOptions;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.Y0;
import io.sentry.cache.PersistingScopeObserver;
import io.sentry.protocol.SentryId;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Ref$ObjectRef;
import l5.C1386d;
import m1.EnumC1396b;
import p2.C1540b;
import q2.C1567k;
import q5.InterfaceC1627c;
import u.C1750j;
import u.RunnableC1758s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class Z implements y0, ScopeCallback, InterfaceC0998b, io.sentry.util.f, Scope.IWithPropagationContext, b3.d, b3.f, b3.e, InterfaceC1627c, a0.k, InterfaceC0078h0, w3.c {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9035H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f9036L;

    public /* synthetic */ Z(int i6, Object obj) {
        this.f9035H = i6;
        this.f9036L = obj;
    }

    @Override // b3.e
    public void P(Exception exc) {
        f5.w wVar = (f5.w) this.f9036L;
        Log.e("Geolocator", "Error trying to get last the last known GPS location");
        wVar.b(EnumC1396b.errorWhileAcquiringPosition);
    }

    @Override // io.sentry.android.core.y0
    public void a() {
        Activity activity;
        FeedbackShakeIntegration feedbackShakeIntegration = (FeedbackShakeIntegration) this.f9036L;
        WeakReference weakReference = feedbackShakeIntegration.f8909X;
        if (weakReference != null) {
            activity = (Activity) weakReference.get();
        } else {
            activity = null;
        }
        Boolean bool = J.f8932X.f8936Q;
        if (activity != null && feedbackShakeIntegration.f8907M != null && feedbackShakeIntegration.f8908Q && !feedbackShakeIntegration.a(activity) && !Boolean.TRUE.equals(bool)) {
            activity.runOnUiThread(new U1.y(feedbackShakeIntegration, 11, activity));
        }
    }

    @Override // io.sentry.Scope.IWithPropagationContext
    public void accept(PropagationContext propagationContext) {
        ((IScope) this.f9036L).setPropagationContext(new PropagationContext());
    }

    @Override // H.InterfaceC0078h0
    public void b(InterfaceC0080i0 interfaceC0080i0) {
        C1540b c1540b = (C1540b) this.f9036L;
        c1540b.getClass();
        try {
            InterfaceC0019j0 acquireLatestImage = interfaceC0080i0.acquireLatestImage();
            if (acquireLatestImage != null) {
                ((C1567k) c1540b.f12355f).l(acquireLatestImage);
            }
        } catch (IllegalStateException e5) {
            E1.x.c("ZslControlImpl", "Failed to acquire latest image IllegalStateException = " + e5.getMessage());
        }
    }

    @Override // b3.f
    public void c(Object obj) {
        switch (this.f9035H) {
            case 19:
                n1.e eVar = (n1.e) this.f9036L;
                eVar.h(eVar.f12120f);
                return;
            default:
                ((f5.w) this.f9036L).a((Location) obj);
                return;
        }
    }

    @Override // a0.k
    public Object d(a0.i iVar) {
        switch (this.f9035H) {
            case 25:
                B.n0 n0Var = (B.n0) this.f9036L;
                ((Executor) n0Var.f278g).execute(new RunnableC1758s(n0Var, 1, iVar));
                return "FetchData for CameraAvailability";
            default:
                C1750j c1750j = (C1750j) this.f9036L;
                c1750j.f13259c = iVar;
                return "RequestCompleteListener[" + c1750j + "]";
        }
    }

    @Override // q5.InterfaceC1627c
    public boolean e(View view) {
        for (Class cls : (Class[]) this.f9036L) {
            if (cls.isInstance(view)) {
                return true;
            }
        }
        return false;
    }

    @Override // io.sentry.util.f
    public Object f() {
        io.sentry.cache.tape.h hVar;
        int i6 = this.f9035H;
        Object obj = this.f9036L;
        switch (i6) {
            case 5:
                Y0 y02 = (Y0) obj;
                int i7 = SentryPerformanceProvider.f8984Y;
                return y02;
            case 10:
                return ((io.sentry.cache.a) obj).f9811H.getSerializer();
            case 11:
                PersistingScopeObserver persistingScopeObserver = (PersistingScopeObserver) obj;
                SentryAndroidOptions sentryAndroidOptions = persistingScopeObserver.f9805a;
                File b6 = io.sentry.cache.b.b(".scope-cache", sentryAndroidOptions);
                if (b6 == null) {
                    sentryAndroidOptions.getLogger().r(SentryLevel.INFO, "Cache dir is not set, cannot store in scope cache", new Object[0]);
                    return new Object();
                }
                File file = new File(b6, "breadcrumbs.json");
                try {
                    int maxBreadcrumbs = sentryAndroidOptions.getMaxBreadcrumbs();
                    RandomAccessFile P6 = io.sentry.cache.tape.h.P(file, false);
                    try {
                        try {
                            hVar = new io.sentry.cache.tape.h(file, P6, maxBreadcrumbs, false);
                        } catch (Throwable th) {
                            P6.close();
                            throw th;
                        }
                    } catch (IOException e5) {
                        sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Failed to create breadcrumbs queue", e5);
                        return new Object();
                    }
                } catch (IOException unused) {
                    file.delete();
                    int maxBreadcrumbs2 = sentryAndroidOptions.getMaxBreadcrumbs();
                    RandomAccessFile P7 = io.sentry.cache.tape.h.P(file, false);
                    try {
                        hVar = new io.sentry.cache.tape.h(file, P7, maxBreadcrumbs2, false);
                    } catch (Throwable th2) {
                        P7.close();
                        throw th2;
                    }
                }
                return new io.sentry.cache.tape.c(hVar, new io.flutter.plugins.googlemaps.r(persistingScopeObserver));
            default:
                return Boolean.valueOf(io.sentry.util.g.i("androidx.core.app.FrameMetricsAggregator", (ILogger) obj));
        }
    }

    @Override // b3.d
    public void h(b3.i iVar) {
        boolean z3;
        boolean z4;
        int i6 = this.f9035H;
        Object obj = this.f9036L;
        switch (i6) {
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                io.flutter.plugins.googlemaps.A a6 = (io.flutter.plugins.googlemaps.A) obj;
                HashMap hashMap = C1386d.f11550M;
                if (iVar.g()) {
                    a6.e();
                    return;
                } else {
                    a6.d(iVar.c());
                    return;
                }
            case 17:
                io.flutter.plugins.googlemaps.A a7 = (io.flutter.plugins.googlemaps.A) obj;
                HashMap hashMap2 = C1386d.f11550M;
                if (iVar.g()) {
                    a7.a(iVar.d());
                    return;
                } else {
                    a7.d(iVar.c());
                    return;
                }
            default:
                io.flutter.plugin.common.a aVar = ((n1.b) obj).f12110a;
                if (!iVar.g()) {
                    EnumC1396b enumC1396b = EnumC1396b.locationServicesDisabled;
                    aVar.c(enumC1396b.toString(), enumC1396b.a(), null);
                }
                T2.d dVar = (T2.d) iVar.d();
                if (dVar != null) {
                    T2.f fVar = dVar.f4243a.f4245L;
                    boolean z6 = false;
                    if (fVar != null && fVar.f4246H) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (fVar != null && fVar.f4247L) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z3 || z4) {
                        z6 = true;
                    }
                    aVar.a(Boolean.valueOf(z6));
                    return;
                }
                EnumC1396b enumC1396b2 = EnumC1396b.locationServicesDisabled;
                aVar.c(enumC1396b2.toString(), enumC1396b2.a(), null);
                return;
        }
    }

    @Override // w3.c
    public Object j(l3.q qVar) {
        return this.f9036L;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0099  */
    @Override // g.InterfaceC0998b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void p(Object obj) {
        long j;
        Cursor query;
        int columnIndex;
        C1110e c1110e = (C1110e) this.f9036L;
        Uri uri = (Uri) obj;
        if (uri != null) {
            E0 e02 = (E0) c1110e.f9104H;
            SentryOptions sentryOptions = (SentryOptions) c1110e.f9105L;
            Button button = (Button) c1110e.f9106M;
            SentryFeedbackOptions sentryFeedbackOptions = e02.f8886X;
            try {
                query = e02.getContext().getContentResolver().query(uri, null, null, null, null);
            } catch (Throwable th) {
                io.sentry.util.a.t(th);
                sentryOptions.getLogger().E(SentryLevel.WARNING, "Unable to determine the size of the selected screenshot, the attachment size limit is applied when the feedback is captured.", th);
            }
            if (query != null) {
                try {
                    if (query.moveToFirst() && (columnIndex = query.getColumnIndex("_size")) != -1 && !query.isNull(columnIndex)) {
                        j = query.getLong(columnIndex);
                        query.close();
                        if (j <= sentryOptions.getMaxAttachmentSize()) {
                            sentryOptions.getLogger().r(SentryLevel.WARNING, "Selected screenshot is larger than the maxAttachmentSize of %d bytes, dropping it.", Long.valueOf(sentryOptions.getMaxAttachmentSize()));
                            Toast.makeText(e02.getContext(), sentryFeedbackOptions.f8687v, 0).show();
                            return;
                        } else {
                            e02.f8890b0 = uri;
                            button.setText(sentryFeedbackOptions.f8686u);
                            return;
                        }
                    }
                } finally {
                }
            }
            if (query != null) {
                query.close();
            }
            j = -1;
            if (j <= sentryOptions.getMaxAttachmentSize()) {
            }
        }
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        Session session;
        Date date;
        String str;
        switch (this.f9035H) {
            case 1:
                InternalSentrySdk.f((AtomicReference) this.f9036L, iScope);
                return;
            case 2:
                AtomicLong atomicLong = ((C1113f0) this.f9036L).f9115H;
                if (atomicLong.get() == 0 && (session = iScope.getSession()) != null && (date = session.f8709H) != null) {
                    atomicLong.set(date.getTime());
                    return;
                }
                return;
            case 3:
                SentryAndroid.b((AtomicBoolean) this.f9036L, iScope);
                return;
            case 4:
            case 5:
            case 10:
            case 11:
            default:
                iScope.withPropagationContext(new io.sentry.G0(iScope, (PropagationContext) this.f9036L, 1));
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                iScope.withTransaction(new A.h((io.sentry.android.core.internal.gestures.g) this.f9036L, 24, iScope));
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                ((ITransaction[]) this.f9036L)[0] = iScope.getTransaction();
                return;
            case 8:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.f9036L;
                G5.i.f("scope", iScope);
                ref$ObjectRef.f11428H = new ArrayList(iScope.getBreadcrumbs());
                return;
            case 9:
                io.sentry.android.replay.capture.p pVar = (io.sentry.android.replay.capture.p) this.f9036L;
                G5.i.f("it", iScope);
                iScope.setReplayId(pVar.f());
                String screen = iScope.getScreen();
                if (screen != null) {
                    str = O5.h.s(screen, screen);
                } else {
                    str = null;
                }
                io.sentry.android.replay.capture.b bVar = pVar.f9542m;
                M5.d dVar = io.sentry.android.replay.capture.d.f9530v[2];
                bVar.getClass();
                G5.i.f("property", dVar);
                Object andSet = bVar.f9523a.getAndSet(str);
                if (!G5.i.a(andSet, str)) {
                    io.sentry.android.replay.capture.a aVar = new io.sentry.android.replay.capture.a(andSet, str, bVar.f9525c, 3);
                    io.sentry.android.replay.capture.d dVar2 = bVar.f9524b;
                    SentryOptions sentryOptions = dVar2.f9531a;
                    if (sentryOptions.getThreadChecker().c()) {
                        dVar2.f9535e.submit(new io.sentry.android.replay.util.i(new RunnableC0053p(22, aVar), "CaptureStrategy.runInBackground"));
                        return;
                    }
                    try {
                        aVar.invoke();
                        return;
                    } catch (Throwable th) {
                        sentryOptions.getLogger().E(SentryLevel.ERROR, "Failed to execute task CaptureStrategy.runInBackground", th);
                        return;
                    }
                }
                return;
            case 12:
                G5.o oVar = (G5.o) this.f9036L;
                G5.i.f("scope", iScope);
                oVar.f1130H = G5.i.a(iScope.getReplayId(), SentryId.EMPTY_ID);
                return;
        }
    }

    public /* synthetic */ Z(io.sentry.util.g gVar, ILogger iLogger) {
        this.f9035H = 13;
        this.f9036L = iLogger;
    }
}
