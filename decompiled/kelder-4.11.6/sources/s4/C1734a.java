package s4;

import C.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: s4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1734a implements MethodChannel.MethodCallHandler {

    /* renamed from: S, reason: collision with root package name */
    public final l f11746S;

    /* renamed from: T, reason: collision with root package name */
    public final C1736c f11747T;

    public C1734a(l lVar, C1736c manager) {
        kotlin.jvm.internal.l.f(manager, "manager");
        this.f11746S = lVar;
        this.f11747T = manager;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        kotlin.jvm.internal.l.f(call, "call");
        kotlin.jvm.internal.l.f(result, "result");
        if (!(call.arguments instanceof Map)) {
            throw new IllegalArgumentException("Map arguments expected");
        }
        C1736c c1736c = this.f11747T;
        c1736c.getClass();
        AtomicBoolean atomicBoolean = c1736c.f11752T;
        if (atomicBoolean.compareAndSet(true, false)) {
            SharePlusPendingIntent.f8457a = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            atomicBoolean.set(false);
            c1736c.f11751S = result;
        } else {
            MethodChannel.Result result2 = c1736c.f11751S;
            if (result2 != null) {
                result2.success("dev.fluttercommunity.plus/share/unavailable");
            }
            SharePlusPendingIntent.f8457a = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            atomicBoolean.set(false);
            c1736c.f11751S = result;
        }
        try {
            if (!kotlin.jvm.internal.l.a(call.method, FirebaseAnalytics.Event.SHARE)) {
                result.notImplemented();
                return;
            }
            l lVar = this.f11746S;
            Object arguments = call.arguments();
            kotlin.jvm.internal.l.c(arguments);
            lVar.s((Map) arguments);
        } catch (Throwable th) {
            c1736c.f11752T.set(true);
            c1736c.f11751S = null;
            result.error("Share failed", th.getMessage(), th);
        }
    }
}
