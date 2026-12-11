package s4;

import C.l;
import X2.AbstractC0317s;
import android.content.Context;
import com.google.firebase.analytics.FirebaseAnalytics;
import e.t;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: s4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1735b implements FlutterPlugin, ActivityAware {

    /* renamed from: S, reason: collision with root package name */
    public l f11748S;

    /* renamed from: T, reason: collision with root package name */
    public C1736c f11749T;

    /* renamed from: U, reason: collision with root package name */
    public MethodChannel f11750U;

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onAttachedToActivity(ActivityPluginBinding binding) {
        kotlin.jvm.internal.l.f(binding, "binding");
        C1736c c1736c = this.f11749T;
        if (c1736c == null) {
            kotlin.jvm.internal.l.k("manager");
            throw null;
        }
        binding.addActivityResultListener(c1736c);
        l lVar = this.f11748S;
        if (lVar != null) {
            lVar.f431U = binding.getActivity();
        } else {
            kotlin.jvm.internal.l.k(FirebaseAnalytics.Event.SHARE);
            throw null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.l.f(binding, "binding");
        this.f11750U = new MethodChannel(binding.getBinaryMessenger(), "dev.fluttercommunity.plus/share");
        kotlin.jvm.internal.l.e(binding.getApplicationContext(), "getApplicationContext(...)");
        C1736c c1736c = new C1736c();
        c1736c.f11752T = new AtomicBoolean(true);
        this.f11749T = c1736c;
        Context applicationContext = binding.getApplicationContext();
        kotlin.jvm.internal.l.e(applicationContext, "getApplicationContext(...)");
        C1736c manager = this.f11749T;
        if (manager == null) {
            kotlin.jvm.internal.l.k("manager");
            throw null;
        }
        kotlin.jvm.internal.l.f(manager, "manager");
        l lVar = new l();
        lVar.f430T = applicationContext;
        lVar.f431U = null;
        lVar.f432V = manager;
        lVar.f429S = AbstractC0317s.b(new t(1, lVar));
        lVar.f433W = AbstractC0317s.b(new com.google.firebase.crashlytics.internal.concurrency.b(10));
        this.f11748S = lVar;
        C1736c c1736c2 = this.f11749T;
        if (c1736c2 == null) {
            kotlin.jvm.internal.l.k("manager");
            throw null;
        }
        C1734a c1734a = new C1734a(lVar, c1736c2);
        MethodChannel methodChannel = this.f11750U;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(c1734a);
        } else {
            kotlin.jvm.internal.l.k("methodChannel");
            throw null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivity() {
        l lVar = this.f11748S;
        if (lVar != null) {
            lVar.f431U = null;
        } else {
            kotlin.jvm.internal.l.k(FirebaseAnalytics.Event.SHARE);
            throw null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.l.f(binding, "binding");
        MethodChannel methodChannel = this.f11750U;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        } else {
            kotlin.jvm.internal.l.k("methodChannel");
            throw null;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.l.f(binding, "binding");
        onAttachedToActivity(binding);
    }
}
