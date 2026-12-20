package p400z3;

import A.C0520e;
import Ie.V;
import Je.j;
import Je.k;
import Je.l;
import android.app.Application;
import android.content.SharedPreferences;
import android.os.Handler;
import com.emarsys.emarsys_sdk.event.EventHandlerFactory;
import io.flutter.plugin.common.BinaryMessenger;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultDependencyContainer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 h2\u00020\u0001:\u0001hB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0017\u001a\u00020\u0018R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR$\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001f\u001a\u00020\u001a8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b \u0010\u001cR\u001b\u0010\"\u001a\u00020#8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b$\u0010%R\u001b\u0010'\u001a\u00020(8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u001e\u001a\u0004\b)\u0010*R\u001b\u0010,\u001a\u00020(8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b.\u0010\u001e\u001a\u0004\b-\u0010*R\u001b\u0010/\u001a\u0002008VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u001e\u001a\u0004\b1\u00102R\u001b\u00104\u001a\u0002058VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b8\u0010\u001e\u001a\u0004\b6\u00107R\u001b\u00109\u001a\u00020:8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b=\u0010\u001e\u001a\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u001b\u0010A\u001a\u00020B8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bE\u0010\u001e\u001a\u0004\bC\u0010DR\u001b\u0010F\u001a\u00020G8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010\u001e\u001a\u0004\bH\u0010IR\u001b\u0010K\u001a\u00020L8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bO\u0010\u001e\u001a\u0004\bM\u0010NR\u001b\u0010P\u001a\u00020Q8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bT\u0010\u001e\u001a\u0004\bR\u0010SR\u001b\u0010U\u001a\u00020V8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bY\u0010\u001e\u001a\u0004\bW\u0010XR\u001b\u0010Z\u001a\u00020[8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b^\u0010\u001e\u001a\u0004\b\\\u0010]R\u0014\u0010_\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b`\u0010aR\u0014\u0010b\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bc\u0010aR\u0014\u0010d\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\be\u0010aR\u0014\u0010f\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bg\u0010a¨\u0006i"}, d2 = {"Lcom/emarsys/emarsys_sdk/di/DefaultDependencyContainer;", "Lcom/emarsys/emarsys_sdk/di/DependencyContainer;", "application", "Landroid/app/Application;", "binaryMessenger", "Lio/flutter/plugin/common/BinaryMessenger;", "<init>", "(Landroid/app/Application;Lio/flutter/plugin/common/BinaryMessenger;)V", "getApplication", "()Landroid/app/Application;", "value", "messenger", "getMessenger", "()Lio/flutter/plugin/common/BinaryMessenger;", "setMessenger", "(Lio/flutter/plugin/common/BinaryMessenger;)V", "preparedEventHandlerFactory", "Lcom/emarsys/emarsys_sdk/event/EventHandlerFactory;", "preparedPushEventHandler", "Lcom/emarsys/mobileengage/api/event/EventHandler;", "preparedSilentPushEventHandler", "preparedGeofenceEventHandler", "preparedInAppEventHandler", "initEventChannels", "", "backgroundHandler", "Landroid/os/Handler;", "getBackgroundHandler", "()Landroid/os/Handler;", "backgroundHandler$delegate", "Lkotlin/Lazy;", "uiHandler", "getUiHandler", "uiHandler$delegate", "emarsysCommandFactory", "Lcom/emarsys/emarsys_sdk/command/EmarsysCommandFactory;", "getEmarsysCommandFactory", "()Lcom/emarsys/emarsys_sdk/command/EmarsysCommandFactory;", "emarsysCommandFactory$delegate", "setupCacheSharedPreferences", "Landroid/content/SharedPreferences;", "getSetupCacheSharedPreferences", "()Landroid/content/SharedPreferences;", "setupCacheSharedPreferences$delegate", "flutterWrapperSharedPreferences", "getFlutterWrapperSharedPreferences", "flutterWrapperSharedPreferences$delegate", "pushTokenStorage", "Lcom/emarsys/emarsys_sdk/storage/PushTokenStorage;", "getPushTokenStorage", "()Lcom/emarsys/emarsys_sdk/storage/PushTokenStorage;", "pushTokenStorage$delegate", "currentActivityHolder", "Lcom/emarsys/emarsys_sdk/storage/CurrentActivityHolder;", "getCurrentActivityHolder", "()Lcom/emarsys/emarsys_sdk/storage/CurrentActivityHolder;", "currentActivityHolder$delegate", "inlineInAppViewFactory", "Lcom/emarsys/emarsys_sdk/flutter/InlineInAppViewFactory;", "getInlineInAppViewFactory", "()Lcom/emarsys/emarsys_sdk/flutter/InlineInAppViewFactory;", "inlineInAppViewFactory$delegate", "eventHandlerFactory", "getEventHandlerFactory", "()Lcom/emarsys/emarsys_sdk/event/EventHandlerFactory;", "notificationChannelFactory", "Lcom/emarsys/emarsys_sdk/notification/NotificationChannelFactory;", "getNotificationChannelFactory", "()Lcom/emarsys/emarsys_sdk/notification/NotificationChannelFactory;", "notificationChannelFactory$delegate", "inboxResultMapper", "Lcom/emarsys/emarsys_sdk/mapper/InboxResultMapper;", "getInboxResultMapper", "()Lcom/emarsys/emarsys_sdk/mapper/InboxResultMapper;", "inboxResultMapper$delegate", "mapToProductMapper", "Lcom/emarsys/emarsys_sdk/mapper/MapToProductMapper;", "getMapToProductMapper", "()Lcom/emarsys/emarsys_sdk/mapper/MapToProductMapper;", "mapToProductMapper$delegate", "recommendationLogicMapper", "Lcom/emarsys/emarsys_sdk/mapper/RecommendationLogicMapper;", "getRecommendationLogicMapper", "()Lcom/emarsys/emarsys_sdk/mapper/RecommendationLogicMapper;", "recommendationLogicMapper$delegate", "recommendationFilterListMapper", "Lcom/emarsys/emarsys_sdk/mapper/RecommendationFilterListMapper;", "getRecommendationFilterListMapper", "()Lcom/emarsys/emarsys_sdk/mapper/RecommendationFilterListMapper;", "recommendationFilterListMapper$delegate", "productMapper", "Lcom/emarsys/emarsys_sdk/mapper/ProductMapper;", "getProductMapper", "()Lcom/emarsys/emarsys_sdk/mapper/ProductMapper;", "productMapper$delegate", "pushEventHandler", "getPushEventHandler", "()Lcom/emarsys/mobileengage/api/event/EventHandler;", "silentPushEventHandler", "getSilentPushEventHandler", "geofenceEventHandler", "getGeofenceEventHandler", "inAppEventHandler", "getInAppEventHandler", "Companion", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class b implements c {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f38223w = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Application f38224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public BinaryMessenger f38225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EventHandlerFactory f38226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.emarsys.emarsys_sdk.event.a f38227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.emarsys.emarsys_sdk.event.a f38228f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.emarsys.emarsys_sdk.event.a f38229g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.emarsys.emarsys_sdk.event.a f38230h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f38231i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f38232j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f38233k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f38234l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f38235m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f38236n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f38237o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f38238p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f38239q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f38240r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f38241s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f38242t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f38243u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f38244v;

    /* JADX INFO: compiled from: DefaultDependencyContainer.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/emarsys/emarsys_sdk/di/DefaultDependencyContainer$Companion;", "", "<init>", "()V", "EMARSYS_SETUP_CACHE_SHARED_PREFERENCES", "", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public b(@NotNull Application application, @NotNull BinaryMessenger binaryMessenger) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(binaryMessenger, "binaryMessenger");
        this.f38224b = application;
        this.f38225c = binaryMessenger;
        i();
        this.f38231i = m.b(new l(18));
        this.f38232j = m.b(new j(26));
        this.f38233k = m.b(new p400z3.a(this, 2));
        this.f38234l = m.b(new V(this, 16));
        this.f38235m = m.b(new C0520e(this, 20));
        this.f38236n = m.b(new p400z3.a(this, 3));
        this.f38237o = m.b(new j(23));
        this.f38238p = m.b(new p400z3.a(this, 0));
        this.f38239q = m.b(new l(19));
        this.f38240r = m.b(new j(24));
        this.f38241s = m.b(new l(20));
        this.f38242t = m.b(new j(25));
        this.f38243u = m.b(new k(16));
        this.f38244v = m.b(new l(21));
    }

    @NotNull
    public final Handler a() {
        return (Handler) this.f38231i.getValue();
    }

    @NotNull
    public final E3.a b() {
        return (E3.a) this.f38237o.getValue();
    }

    @NotNull
    public final SharedPreferences c() {
        Object value = this.f38235m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SharedPreferences) value;
    }

    @NotNull
    public final com.emarsys.emarsys_sdk.event.a d() {
        com.emarsys.emarsys_sdk.event.a aVar = this.f38229g;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("preparedGeofenceEventHandler");
        throw null;
    }

    @NotNull
    public final com.emarsys.emarsys_sdk.event.a e() {
        com.emarsys.emarsys_sdk.event.a aVar = this.f38230h;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("preparedInAppEventHandler");
        throw null;
    }

    @NotNull
    public final com.emarsys.emarsys_sdk.event.a f() {
        com.emarsys.emarsys_sdk.event.a aVar = this.f38227e;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("preparedPushEventHandler");
        throw null;
    }

    @NotNull
    public final E3.b g() {
        return (E3.b) this.f38236n.getValue();
    }

    @NotNull
    public final com.emarsys.emarsys_sdk.event.a h() {
        com.emarsys.emarsys_sdk.event.a aVar = this.f38228f;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("preparedSilentPushEventHandler");
        throw null;
    }

    public final void i() {
        EventHandlerFactory eventHandlerFactory = new EventHandlerFactory(this.f38225c);
        this.f38226d = eventHandlerFactory;
        this.f38227e = eventHandlerFactory.a(EventHandlerFactory.EventChannelName.PUSH);
        EventHandlerFactory eventHandlerFactory2 = this.f38226d;
        if (eventHandlerFactory2 == null) {
            Intrinsics.l("preparedEventHandlerFactory");
            throw null;
        }
        this.f38228f = eventHandlerFactory2.a(EventHandlerFactory.EventChannelName.SILENT_PUSH);
        EventHandlerFactory eventHandlerFactory3 = this.f38226d;
        if (eventHandlerFactory3 == null) {
            Intrinsics.l("preparedEventHandlerFactory");
            throw null;
        }
        this.f38229g = eventHandlerFactory3.a(EventHandlerFactory.EventChannelName.GEOFENCE);
        EventHandlerFactory eventHandlerFactory4 = this.f38226d;
        if (eventHandlerFactory4 != null) {
            this.f38230h = eventHandlerFactory4.a(EventHandlerFactory.EventChannelName.INAPP);
        } else {
            Intrinsics.l("preparedEventHandlerFactory");
            throw null;
        }
    }

    public final void j(@NotNull BinaryMessenger value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f38225c = value;
        i();
    }
}
