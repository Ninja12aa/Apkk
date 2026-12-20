package com.onesignal.core.internal.gesture;

import Ca.l;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.SystemClock;
import com.onesignal.common.AndroidUtils;
import com.onesignal.features.FeatureFlag;
import com.onesignal.logger.ObservabilityEvent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.collections.u;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p215n9.d;
import p215n9.e;

/* JADX INFO: compiled from: DeviceGestureDetector.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\r\u000eB'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/onesignal/core/internal/gesture/DeviceGestureDetector;", "LM9/b;", "Ln9/d;", "Ln9/e;", "applicationService", "Lt9/b;", "configModelStore", "Lz9/b;", "featureManager", "LCa/l;", "eventRecorder", "<init>", "(Ln9/e;Lt9/b;Lz9/b;LCa/l;)V", "a", "GestureResult", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeviceGestureDetector implements M9.b, d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final a f25789h = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f25790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p311t9.b f25791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p406z9.b f25792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final l f25793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final b f25794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Long f25795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final ArrayList f25796g;

    /* JADX INFO: compiled from: DeviceGestureDetector.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/onesignal/core/internal/gesture/DeviceGestureDetector$GestureResult;", "", "wire", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getWire", "()Ljava/lang/String;", "COPIED", "NO_ID", "DISABLED", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum GestureResult {
        COPIED("copied"),
        NO_ID("no_id"),
        DISABLED("disabled");

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

        @NotNull
        private final String wire;

        GestureResult(String str) {
            this.wire = str;
        }

        @NotNull
        public static p092fd.a<GestureResult> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getWire() {
            return this.wire;
        }
    }

    /* JADX INFO: compiled from: DeviceGestureDetector.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\f\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u000f8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000b8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0012\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/onesignal/core/internal/gesture/DeviceGestureDetector$a;", "", "<init>", "()V", "", "ATTRIBUTE_PUSH_SUBSCRIPTION_ID", "Ljava/lang/String;", "ATTRIBUTE_RESULT", "CLIP_LABEL", "CLIP_PREFIX", "MANIFEST_DISABLED_KEY", "", "MIN_BACKGROUND_DWELL_MS", "J", "NO_SUBSCRIPTION_CLIP_TEXT", "", "REQUIRED_CYCLES", "I", "WINDOW_MS", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: DeviceGestureDetector.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Long;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class b extends Lambda implements Function0<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f25797a = new b();

        public b() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(SystemClock.elapsedRealtime());
        }
    }

    /* JADX INFO: compiled from: DeviceGestureDetector.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "invoke", "(J)Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class c extends Lambda implements Function1<Long, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f25798a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j10) {
            super(1);
            this.f25798a = j10;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Boolean invoke(Long l9) {
            return Boolean.valueOf(this.f25798a - l9.longValue() > 30000);
        }
    }

    public DeviceGestureDetector(@NotNull e applicationService, @NotNull p311t9.b configModelStore, @NotNull p406z9.b featureManager, @NotNull l eventRecorder) {
        Intrinsics.checkNotNullParameter(applicationService, "applicationService");
        Intrinsics.checkNotNullParameter(configModelStore, "configModelStore");
        Intrinsics.checkNotNullParameter(featureManager, "featureManager");
        Intrinsics.checkNotNullParameter(eventRecorder, "eventRecorder");
        this.f25790a = applicationService;
        this.f25791b = configModelStore;
        this.f25792c = featureManager;
        this.f25793d = eventRecorder;
        this.f25794e = b.f25797a;
        this.f25796g = new ArrayList();
    }

    @Override // p215n9.d
    public final void L(boolean z10) {
        boolean z11;
        String str;
        if (z10) {
            return;
        }
        long jLongValue = ((Number) this.f25794e.invoke()).longValue();
        synchronized (this) {
            try {
                Long l9 = this.f25795f;
                this.f25795f = null;
                z11 = false;
                if (l9 == null) {
                    str = null;
                } else if (jLongValue - l9.longValue() < 250) {
                    str = "ignored a " + (jLongValue - l9.longValue()) + "ms background blip (rotation filter)";
                } else {
                    this.f25796g.add(Long.valueOf(jLongValue));
                    u.u(this.f25796g, new c(jLongValue));
                    str = "cycle " + this.f25796g.size() + "/6 within the window (background " + (jLongValue - l9.longValue()) + "ms)";
                    if (this.f25796g.size() >= 6) {
                        this.f25796g.clear();
                        z11 = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (str != null) {
            S9.a.h("DeviceGestureDetector: ".concat(str));
        }
        if (z11) {
            p311t9.a aVarF = this.f25791b.f();
            String subscriptionId = aVarF.getPushSubscriptionId();
            Boolean consentRequired = aVarF.getConsentRequired();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.a(consentRequired, bool) && !Intrinsics.a(aVarF.getConsentGiven(), bool)) {
                S9.a.b("DeviceGestureDetector: gesture detected but privacy consent is not granted");
                return;
            }
            if (this.f25792c.b(FeatureFlag.SDK_DEVICE_GESTURE_DISABLED)) {
                S9.a.b("DeviceGestureDetector: gesture detected but disabled remotely");
                a(GestureResult.DISABLED, null);
                return;
            }
            if (subscriptionId != null && subscriptionId.length() != 0) {
                p041c9.d.f16542a.getClass();
                if (!p041c9.d.b(subscriptionId)) {
                    f25789h.getClass();
                    Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
                    b("os: ".concat(subscriptionId), GestureResult.COPIED, subscriptionId);
                    return;
                }
            }
            b("os: no subscription ID yet", GestureResult.NO_ID, null);
        }
    }

    public final void a(GestureResult gestureResult, String str) {
        LinkedHashMap linkedHashMapI = I.i(new Pair("gesture.result", gestureResult.getWire()));
        if (str != null) {
            linkedHashMapI.put("gesture.push_subscription_id", str);
        }
        this.f25793d.c(ObservabilityEvent.DEVICE_GESTURE, linkedHashMapI);
    }

    public final void b(String str, GestureResult gestureResult, String str2) {
        Object systemService = this.f25790a.f().getSystemService("clipboard");
        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (clipboardManager == null) {
            S9.a.i("DeviceGestureDetector: clipboard service unavailable, nothing copied", null);
            return;
        }
        try {
            clipboardManager.setPrimaryClip(ClipData.newPlainText("OneSignal subscription ID", str));
            S9.a.d("DeviceGestureDetector: clipboard set, gesture result " + gestureResult.getWire(), null);
            a(gestureResult, str2);
        } catch (Exception e10) {
            S9.a.i("DeviceGestureDetector: clipboard write failed, nothing copied", e10);
        }
    }

    @Override // M9.b
    public final void start() {
        AndroidUtils androidUtils = AndroidUtils.f25600a;
        e eVar = this.f25790a;
        Context contextF = eVar.f();
        androidUtils.getClass();
        if (AndroidUtils.b(contextF, "com.onesignal.subscriptionIdCopyDisabled")) {
            S9.a.d("DeviceGestureDetector: disabled by com.onesignal.subscriptionIdCopyDisabled in the manifest, not starting", null);
        } else {
            eVar.d(this);
        }
    }

    @Override // p215n9.d
    public final void u() {
        long jLongValue = ((Number) this.f25794e.invoke()).longValue();
        synchronized (this) {
            this.f25795f = Long.valueOf(jLongValue);
            Unit unit = Unit.f31176a;
        }
    }
}
