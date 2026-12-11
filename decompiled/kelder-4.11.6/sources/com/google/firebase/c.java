package com.google.firebase;

import F4.g;
import X2.AbstractC0323t;
import Y2.S4;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.send.DataTransportCrashlyticsReportSender;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import com.google.firebase.perf.v1.PerfMetric;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import io.flutter.Build;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.util.ViewUtils;
import j2.InterfaceC1469e;
import j2.h;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import k3.AbstractC1497j;
import k3.InterfaceC1489b;
import k3.InterfaceC1492e;
import k3.InterfaceC1496i;
import kotlin.jvm.internal.l;
import m3.j;
import x1.C1860g;
import x1.EnumC1855b;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements LibraryVersionComponent.VersionExtractor, InterfaceC1492e, InterfaceC1469e, InterfaceC1489b, InterfaceC1496i, h, j, ViewUtils.ViewVisitor, BasicMessageChannel.MessageHandler {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8042S;

    public /* synthetic */ c(int i5) {
        this.f8042S = i5;
    }

    @Override // j2.h
    public void a(Exception exc) {
    }

    @Override // j2.InterfaceC1469e
    public Object apply(Object obj) {
        byte[] lambda$static$0;
        switch (this.f8042S) {
            case 5:
                lambda$static$0 = DataTransportCrashlyticsReportSender.lambda$static$0((CrashlyticsReport) obj);
                return lambda$static$0;
            case 8:
                return ((MessagingClientEventExtension) obj).toByteArray();
            default:
                return ((PerfMetric) obj).toByteArray();
        }
    }

    @Override // com.google.firebase.platforminfo.LibraryVersionComponent.VersionExtractor
    public String extract(Object obj) {
        String lambda$getComponents$0;
        String lambda$getComponents$1;
        String lambda$getComponents$2;
        String lambda$getComponents$3;
        Context context = (Context) obj;
        switch (this.f8042S) {
            case 0:
                lambda$getComponents$0 = FirebaseCommonRegistrar.lambda$getComponents$0(context);
                return lambda$getComponents$0;
            case 1:
                lambda$getComponents$1 = FirebaseCommonRegistrar.lambda$getComponents$1(context);
                return lambda$getComponents$1;
            case 2:
                lambda$getComponents$2 = FirebaseCommonRegistrar.lambda$getComponents$2(context);
                return lambda$getComponents$2;
            default:
                lambda$getComponents$3 = FirebaseCommonRegistrar.lambda$getComponents$3(context);
                return lambda$getComponents$3;
        }
    }

    @Override // k3.InterfaceC1489b
    public Object g(AbstractC1497j abstractC1497j) {
        Integer lambda$startMessagingService$1;
        Integer lambda$bindToMessagingService$3;
        switch (this.f8042S) {
            case 6:
                lambda$startMessagingService$1 = FcmBroadcastProcessor.lambda$startMessagingService$1(abstractC1497j);
                return lambda$startMessagingService$1;
            default:
                lambda$bindToMessagingService$3 = FcmBroadcastProcessor.lambda$bindToMessagingService$3(abstractC1497j);
                return lambda$bindToMessagingService$3;
        }
    }

    @Override // m3.j
    public Object get() {
        throw new IllegalStateException();
    }

    @Override // k3.InterfaceC1492e
    public void onFailure(Exception exc) {
        FirebaseCrashlytics.lambda$init$0(exc);
    }

    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
    public void onMessage(Object obj, BasicMessageChannel.Reply reply) {
        long longValue;
        Object obj2;
        List a3;
        List a6;
        switch (this.f8042S) {
            case Build.API_LEVELS.API_23 /* 23 */:
                l.f(reply, "reply");
                l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj3 = list.get(0);
                l.d(obj3, "null cannot be cast to non-null type com.apparence.camerawesome.cameraX.AnalysisImageWrapper");
                C1860g c1860g = (C1860g) obj3;
                Object obj4 = list.get(1);
                if (obj4 instanceof Integer) {
                    longValue = ((Number) obj4).intValue();
                } else {
                    l.d(obj4, "null cannot be cast to non-null type kotlin.Long");
                    longValue = ((Long) obj4).longValue();
                }
                BasicMessageChannel.Reply reply2 = new io.flutter.plugins.firebase.analytics.b(reply, 19).f10063T;
                try {
                    int i5 = (int) c1860g.f12524c;
                    int i6 = (int) c1860g.f12525d;
                    Bitmap createBitmap = Bitmap.createBitmap(i5, i6, Bitmap.Config.ARGB_8888);
                    l.e(createBitmap, "createBitmap(...)");
                    ByteBuffer wrap = ByteBuffer.wrap(c1860g.f12523b);
                    int i7 = i5 * i6;
                    int[] iArr = new int[i7];
                    for (int i8 = 0; i8 < i7; i8++) {
                        obj2 = null;
                        try {
                            iArr[i8] = ((wrap.get() & 255) << 24) | ((wrap.get() & 255) << 16) | ((wrap.get() & 255) << 8) | (wrap.get() & 255);
                        } catch (Exception e6) {
                            e = e6;
                            Throwable a7 = F4.j.a(AbstractC0323t.a(e));
                            if (a7 != null) {
                                reply2.reply(S4.a(a7));
                                return;
                            } else {
                                reply2.reply(G4.l.e(obj2));
                                return;
                            }
                        }
                    }
                    createBitmap.setPixels(iArr, 0, i5, 0, 0, i5, i6);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    createBitmap.compress(Bitmap.CompressFormat.JPEG, (int) longValue, byteArrayOutputStream);
                    createBitmap.recycle();
                    C1860g c1860g2 = new C1860g(EnumC1855b.f12505U, byteArrayOutputStream.toByteArray(), c1860g.f12524c, c1860g.f12525d, null, c1860g.f12527f, c1860g.f12528g);
                    Throwable a8 = F4.j.a(c1860g2);
                    if (a8 != null) {
                        reply2.reply(S4.a(a8));
                        break;
                    } else {
                        reply2.reply(G4.l.e(c1860g2));
                        break;
                    }
                } catch (Exception e7) {
                    e = e7;
                    obj2 = null;
                }
            case 24:
                l.f(reply, "reply");
                l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj5 = ((List) obj).get(0);
                l.d(obj5, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                try {
                    throw new Exception("Not implemented on Android");
                } catch (Throwable th) {
                    reply.reply(S4.a(th));
                    return;
                }
            case 25:
                l.f(reply, "reply");
                try {
                    a3 = G4.l.e(null);
                } catch (Throwable th2) {
                    a3 = S4.a(th2);
                }
                reply.reply(a3);
                break;
            case Build.API_LEVELS.API_26 /* 26 */:
                l.f(reply, "reply");
                try {
                    throw new g();
                } catch (Throwable th3) {
                    reply.reply(S4.a(th3));
                    return;
                }
            case Build.API_LEVELS.API_27 /* 27 */:
                l.f(reply, "reply");
                try {
                    throw new g();
                } catch (Throwable th4) {
                    reply.reply(S4.a(th4));
                    return;
                }
            default:
                l.f(reply, "reply");
                try {
                    a6 = G4.l.e(Boolean.TRUE);
                } catch (Throwable th5) {
                    a6 = S4.a(th5);
                }
                reply.reply(a6);
                break;
        }
    }

    @Override // io.flutter.util.ViewUtils.ViewVisitor
    public boolean run(View view) {
        return view.hasFocus();
    }

    @Override // k3.InterfaceC1496i
    public AbstractC1497j then(Object obj) {
        AbstractC1497j lambda$fetch$3;
        AbstractC1497j lambda$setDefaultsWithStringsMapAsync$7;
        AbstractC1497j lambda$fetch$4;
        switch (this.f8042S) {
            case 10:
                lambda$fetch$3 = FirebaseRemoteConfig.lambda$fetch$3((ConfigFetchHandler.FetchResponse) obj);
                return lambda$fetch$3;
            case 11:
                lambda$setDefaultsWithStringsMapAsync$7 = FirebaseRemoteConfig.lambda$setDefaultsWithStringsMapAsync$7((ConfigContainer) obj);
                return lambda$setDefaultsWithStringsMapAsync$7;
            default:
                lambda$fetch$4 = FirebaseRemoteConfig.lambda$fetch$4((ConfigFetchHandler.FetchResponse) obj);
                return lambda$fetch$4;
        }
    }

    public /* synthetic */ c(int i5, Object obj) {
        this.f8042S = i5;
    }
}
