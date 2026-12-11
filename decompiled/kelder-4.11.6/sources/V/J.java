package V;

import B.AbstractC0020i;
import B.E0;
import D.InterfaceC0105s0;
import D.M0;
import X2.AbstractC0299o4;
import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import c0.C0721j;
import c0.C0732u;
import c0.C0734w;
import c0.C0736y;
import c0.C0737z;
import c0.InterfaceC0724m;
import c2.AbstractC0740a;
import c5.C0754h;
import com.facebook.appevents.AccessTokenAppIdPair;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.AppEventQueue;
import com.facebook.appevents.AppEventsLoggerImpl;
import com.facebook.appevents.SessionEventsState;
import com.facebook.appevents.codeless.CodelessLoggingEventListener;
import com.facebook.appevents.codeless.ViewIndexer;
import com.facebook.appevents.codeless.ViewIndexer$schedule$indexingTask$1;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.perf.config.DeviceCacheManager;
import com.google.firebase.perf.metrics.AppStartTrace;
import com.google.firebase.perf.v1.TraceMetric;
import com.google.firebase.remoteconfig.ConfigUpdate;
import com.google.firebase.remoteconfig.RemoteConfigKt$configUpdates$1$registration$1;
import d2.InterfaceC1273a;
import io.flutter.Build;
import io.flutter.plugin.common.MethodChannel;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final /* synthetic */ class J implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f3285S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f3286T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f3287U;

    public /* synthetic */ J(int i5, Object obj, Object obj2) {
        this.f3285S = i5;
        this.f3286T = obj;
        this.f3287U = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v33, types: [byte[], java.io.Serializable] */
    @Override // java.lang.Runnable
    public final void run() {
        int i5;
        InterfaceC0724m interfaceC0724m;
        Executor executor;
        G.k kVar;
        switch (this.f3285S) {
            case 0:
                K k6 = (K) this.f3286T;
                k6.getClass();
                M0 m0 = (M0) this.f3287U;
                ((ArrayList) m0.f932b.f945f).remove(k6);
                m0.f935e.remove(k6);
                return;
            case 1:
                ((C0202s) ((M.h) this.f3286T).j).f3399S.B((Surface) this.f3287U);
                return;
            case 2:
                U.g gVar = (U.g) this.f3286T;
                gVar.getClass();
                Throwable th = (Throwable) this.f3287U;
                B5.a.d("Recorder", "Error occurred after audio source started.", th);
                if (th instanceof Y.d) {
                    ((I.d) gVar.f3121T).accept(th);
                    return;
                }
                return;
            case 3:
                Y.c cVar = (Y.c) this.f3286T;
                int j = AbstractC1781v.j(cVar.f4061g);
                if (j != 0 && j != 1) {
                    if (j == 2) {
                        throw new AssertionError("AudioSource is released");
                    }
                    return;
                }
                C0732u c0732u = cVar.f4065l;
                C0732u c0732u2 = (C0732u) this.f3287U;
                if (c0732u != c0732u2) {
                    cVar.b(c0732u2);
                    return;
                }
                return;
            case 4:
                androidx.concurrent.futures.k kVar2 = (androidx.concurrent.futures.k) this.f3287U;
                Y.c cVar2 = (Y.c) this.f3286T;
                cVar2.getClass();
                try {
                    int j6 = AbstractC1781v.j(cVar2.f4061g);
                    if (j6 == 0 || j6 == 1) {
                        cVar2.b(null);
                        cVar2.f4059e.f4115b.getAndSet(true);
                        Y.m mVar = cVar2.f4058d;
                        if (!mVar.f4104b.getAndSet(true)) {
                            mVar.f4106d.execute(new Y.k(mVar, 3));
                        }
                        cVar2.e();
                        cVar2.d(3);
                    }
                    kVar2.b(null);
                    return;
                } catch (Throwable th2) {
                    kVar2.d(th2);
                    return;
                }
            case 5:
                ((E) ((U.g) this.f3287U).f3122U).f3246Z = ((Y.c) this.f3286T).f4073t;
                return;
            case 6:
                Context context = (Context) this.f3287U;
                Z1.c cVar3 = (Z1.c) this.f3286T;
                Object obj = cVar3.f5066e.arguments;
                kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                int i6 = 0;
                Object obj2 = list.get(0);
                kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
                byte[] bArr = (byte[]) obj2;
                Object obj3 = list.get(1);
                kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) obj3).intValue();
                Object obj4 = list.get(2);
                kotlin.jvm.internal.l.d(obj4, "null cannot be cast to non-null type kotlin.Int");
                int intValue2 = ((Integer) obj4).intValue();
                Object obj5 = list.get(3);
                kotlin.jvm.internal.l.d(obj5, "null cannot be cast to non-null type kotlin.Int");
                int intValue3 = ((Integer) obj5).intValue();
                Object obj6 = list.get(4);
                kotlin.jvm.internal.l.d(obj6, "null cannot be cast to non-null type kotlin.Int");
                int intValue4 = ((Integer) obj6).intValue();
                Object obj7 = list.get(5);
                kotlin.jvm.internal.l.d(obj7, "null cannot be cast to non-null type kotlin.Boolean");
                boolean booleanValue = ((Boolean) obj7).booleanValue();
                Object obj8 = list.get(6);
                kotlin.jvm.internal.l.d(obj8, "null cannot be cast to non-null type kotlin.Int");
                int intValue5 = ((Integer) obj8).intValue();
                Object obj9 = list.get(7);
                kotlin.jvm.internal.l.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
                boolean booleanValue2 = ((Boolean) obj9).booleanValue();
                Object obj10 = list.get(8);
                kotlin.jvm.internal.l.d(obj10, "null cannot be cast to non-null type kotlin.Int");
                int intValue6 = ((Integer) obj10).intValue();
                if (booleanValue) {
                    try {
                        i6 = new K0.g(new ByteArrayInputStream(bArr)).n();
                    } catch (Exception unused) {
                    }
                }
                if (i6 == 90 || i6 == 270) {
                    i5 = intValue2;
                    intValue2 = intValue;
                } else {
                    i5 = intValue;
                }
                InterfaceC1273a interfaceC1273a = (InterfaceC1273a) AbstractC0740a.f6533a.get(intValue5);
                if (interfaceC1273a == null) {
                    AbstractC0299o4.a("No support format.");
                    cVar3.a(null);
                    return;
                }
                int i7 = intValue4 + i6;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        interfaceC1273a.b(context, bArr, byteArrayOutputStream, i5, intValue2, intValue3, i7, booleanValue2, intValue6);
                        cVar3.a(byteArrayOutputStream.toByteArray());
                    } catch (Exception e6) {
                        if (Y1.a.f4164U) {
                            e6.printStackTrace();
                        }
                        cVar3.a(null);
                    }
                    return;
                } finally {
                    byteArrayOutputStream.close();
                }
            case 7:
                MethodChannel.Result result = (MethodChannel.Result) this.f3286T;
                if (result != null) {
                    result.success((Serializable) this.f3287U);
                    return;
                }
                return;
            case 8:
                ((C0736y) this.f3286T).f6506m.remove((C0737z) this.f3287U);
                return;
            case 9:
                C0734w c0734w = (C0734w) this.f3287U;
                Objects.requireNonNull(c0734w);
                ((G.k) this.f3286T).execute(new A.b(29, c0734w));
                return;
            case 10:
                ((C0736y) this.f3286T).f6505l.remove((androidx.concurrent.futures.k) this.f3287U);
                return;
            case 11:
                ((InterfaceC0105s0) ((Map.Entry) this.f3286T).getKey()).a((X.b) this.f3287U);
                return;
            case 12:
                LinkedHashMap linkedHashMap = ((C0732u) this.f3286T).f6468S;
                InterfaceC0105s0 interfaceC0105s0 = (InterfaceC0105s0) this.f3287U;
                interfaceC0105s0.getClass();
                linkedHashMap.remove(interfaceC0105s0);
                return;
            case 13:
                ((InterfaceC0105s0) this.f3286T).a((X.b) this.f3287U);
                return;
            case 14:
                C0736y c0736y = ((C0734w) this.f3286T).f6483k;
                switch (AbstractC1781v.j(c0736y.f6494D)) {
                    case 0:
                    case 7:
                    case 8:
                        return;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        MediaCodec.CodecException codecException = (MediaCodec.CodecException) this.f3287U;
                        c0736y.b(1, codecException.getMessage(), codecException);
                        return;
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(android.support.v4.media.session.a.B(c0736y.f6494D)));
                }
            case 15:
                C0734w c0734w2 = (C0734w) this.f3286T;
                MediaFormat mediaFormat = (MediaFormat) this.f3287U;
                if (c0734w2.j) {
                    B5.a.h(c0734w2.f6483k.f6495a, "Receives onOutputFormatChanged after codec is reset.");
                    return;
                }
                switch (AbstractC1781v.j(c0734w2.f6483k.f6494D)) {
                    case 0:
                    case 7:
                    case 8:
                        return;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        synchronized (c0734w2.f6483k.f6496b) {
                            C0736y c0736y2 = c0734w2.f6483k;
                            interfaceC0724m = c0736y2.f6511r;
                            executor = c0736y2.f6512s;
                        }
                        try {
                            executor.execute(new J(16, interfaceC0724m, mediaFormat));
                            return;
                        } catch (RejectedExecutionException e7) {
                            B5.a.d(c0734w2.f6483k.f6495a, "Unable to post to the supplied executor.", e7);
                            return;
                        }
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(android.support.v4.media.session.a.B(c0734w2.f6483k.f6494D)));
                }
            case 16:
                ((InterfaceC0724m) this.f3286T).g(new B.J(19, (MediaFormat) this.f3287U));
                return;
            case 17:
                ((InterfaceC0724m) this.f3286T).h((C0721j) this.f3287U);
                return;
            case IWLAN_VALUE:
                D.Y y6 = (D.Y) this.f3286T;
                Surface surface = (Surface) this.f3287U;
                M.h hVar = (M.h) y6.f1027T;
                int j7 = AbstractC1781v.j(hVar.f2402c);
                androidx.concurrent.futures.k kVar3 = (androidx.concurrent.futures.k) y6.f1028U;
                if (j7 != 0) {
                    if (j7 == 1) {
                        E0 e02 = (E0) y6.f1029V;
                        if (e02.a()) {
                            B5.a.b("VideoEncoderSession", "Not provide surface, " + Objects.toString(e02, "EMPTY") + " is already serviced.");
                            kVar3.b(null);
                            hVar.a();
                            return;
                        }
                        hVar.f2401b = surface;
                        B5.a.b("VideoEncoderSession", "provide surface: " + surface);
                        e02.b(surface, (G.k) hVar.f2404e, new M.p(2, hVar));
                        hVar.f2402c = 4;
                        kVar3.b((C0736y) hVar.f2406g);
                        return;
                    }
                    if (j7 != 2) {
                        if (j7 == 3) {
                            if (((C0202s) hVar.j) != null && (kVar = (G.k) hVar.f2408i) != null) {
                                kVar.execute(new J(1, hVar, surface));
                            }
                            B5.a.h("VideoEncoderSession", "Surface is updated in READY state: " + surface);
                            return;
                        }
                        if (j7 != 4) {
                            throw new IllegalStateException("State " + AbstractC0020i.v(hVar.f2402c) + " is not handled");
                        }
                    }
                }
                B5.a.b("VideoEncoderSession", "Not provide surface in ".concat(AbstractC0020i.v(hVar.f2402c)));
                kVar3.b(null);
                return;
            case LTE_CA_VALUE:
                AppEventQueue.add$lambda$3((AccessTokenAppIdPair) this.f3286T, (AppEvent) this.f3287U);
                return;
            case 20:
                AppEventQueue.handleResponse$lambda$5((AccessTokenAppIdPair) this.f3286T, (SessionEventsState) this.f3287U);
                return;
            case Build.API_LEVELS.API_21 /* 21 */:
                AppEventsLoggerImpl.Companion.initializeLib$lambda$4((Context) this.f3286T, (AppEventsLoggerImpl) this.f3287U);
                return;
            case Build.API_LEVELS.API_22 /* 22 */:
                CodelessLoggingEventListener.logEvent$lambda$0((String) this.f3286T, (Bundle) this.f3287U);
                return;
            case Build.API_LEVELS.API_23 /* 23 */:
                ViewIndexer.schedule$lambda$0((ViewIndexer) this.f3286T, (ViewIndexer$schedule$indexingTask$1) this.f3287U);
                return;
            case 24:
                ViewIndexer.sendToServer$lambda$1((String) this.f3286T, (ViewIndexer) this.f3287U);
                return;
            case 25:
                ((UserMetadata) this.f3286T).lambda$updateRolloutsState$1((List) this.f3287U);
                return;
            case Build.API_LEVELS.API_26 /* 26 */:
                ((DeviceCacheManager) this.f3286T).lambda$setContext$0((Context) this.f3287U);
                return;
            case Build.API_LEVELS.API_27 /* 27 */:
                ((AppStartTrace) this.f3286T).lambda$logExperimentTrace$0((TraceMetric.Builder) this.f3287U);
                return;
            case Build.API_LEVELS.API_28 /* 28 */:
                RemoteConfigKt$configUpdates$1$registration$1.onUpdate$lambda$0((e5.r) this.f3286T, (ConfigUpdate) this.f3287U);
                return;
            default:
                ((C0754h) this.f3286T).A((d5.d) this.f3287U);
                return;
        }
    }
}
