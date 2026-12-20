package p241p3;

import B3.c;
import B3.d;
import B3.e;
import B3.f;
import C3.a;
import android.app.Application;
import android.content.SharedPreferences;
import android.os.Handler;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EmarsysCommandFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/emarsys/emarsys_sdk/command/EmarsysCommandFactory;", "", "application", "Landroid/app/Application;", "pushTokenStorage", "Lcom/emarsys/emarsys_sdk/storage/PushTokenStorage;", "setupCacheSharedPreferences", "Landroid/content/SharedPreferences;", "flutterWrapperSharedPreferences", "notificationChannelFactory", "Lcom/emarsys/emarsys_sdk/notification/NotificationChannelFactory;", "inboxResultMapper", "Lcom/emarsys/emarsys_sdk/mapper/InboxResultMapper;", "backgroundHandler", "Landroid/os/Handler;", "geofenceMapper", "Lcom/emarsys/emarsys_sdk/mapper/GeofenceMapper;", "mapToProductMapper", "Lcom/emarsys/emarsys_sdk/mapper/MapToProductMapper;", "recommendationLogicMapper", "Lcom/emarsys/emarsys_sdk/mapper/RecommendationLogicMapper;", "recommendationFilterListMapper", "Lcom/emarsys/emarsys_sdk/mapper/RecommendationFilterListMapper;", "productMapper", "Lcom/emarsys/emarsys_sdk/mapper/ProductMapper;", "<init>", "(Landroid/app/Application;Lcom/emarsys/emarsys_sdk/storage/PushTokenStorage;Landroid/content/SharedPreferences;Landroid/content/SharedPreferences;Lcom/emarsys/emarsys_sdk/notification/NotificationChannelFactory;Lcom/emarsys/emarsys_sdk/mapper/InboxResultMapper;Landroid/os/Handler;Lcom/emarsys/emarsys_sdk/mapper/GeofenceMapper;Lcom/emarsys/emarsys_sdk/mapper/MapToProductMapper;Lcom/emarsys/emarsys_sdk/mapper/RecommendationLogicMapper;Lcom/emarsys/emarsys_sdk/mapper/RecommendationFilterListMapper;Lcom/emarsys/emarsys_sdk/mapper/ProductMapper;)V", "create", "Lcom/emarsys/emarsys_sdk/command/EmarsysCommand;", "methodName", "", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Application f34387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final E3.b f34388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f34389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f34390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final a f34391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final B3.b f34392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Handler f34393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final B3.a f34394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final c f34395i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final f f34396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final e f34397k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final d f34398l;

    public b(@NotNull Application application, @NotNull E3.b pushTokenStorage, @NotNull SharedPreferences setupCacheSharedPreferences, @NotNull SharedPreferences flutterWrapperSharedPreferences, @NotNull a notificationChannelFactory, @NotNull B3.b inboxResultMapper, @NotNull Handler backgroundHandler, @NotNull B3.a geofenceMapper, @NotNull c mapToProductMapper, @NotNull f recommendationLogicMapper, @NotNull e recommendationFilterListMapper, @NotNull d productMapper) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(pushTokenStorage, "pushTokenStorage");
        Intrinsics.checkNotNullParameter(setupCacheSharedPreferences, "setupCacheSharedPreferences");
        Intrinsics.checkNotNullParameter(flutterWrapperSharedPreferences, "flutterWrapperSharedPreferences");
        Intrinsics.checkNotNullParameter(notificationChannelFactory, "notificationChannelFactory");
        Intrinsics.checkNotNullParameter(inboxResultMapper, "inboxResultMapper");
        Intrinsics.checkNotNullParameter(backgroundHandler, "backgroundHandler");
        Intrinsics.checkNotNullParameter(geofenceMapper, "geofenceMapper");
        Intrinsics.checkNotNullParameter(mapToProductMapper, "mapToProductMapper");
        Intrinsics.checkNotNullParameter(recommendationLogicMapper, "recommendationLogicMapper");
        Intrinsics.checkNotNullParameter(recommendationFilterListMapper, "recommendationFilterListMapper");
        Intrinsics.checkNotNullParameter(productMapper, "productMapper");
        this.f34387a = application;
        this.f34388b = pushTokenStorage;
        this.f34389c = setupCacheSharedPreferences;
        this.f34390d = flutterWrapperSharedPreferences;
        this.f34391e = notificationChannelFactory;
        this.f34392f = inboxResultMapper;
        this.f34393g = backgroundHandler;
        this.f34394h = geofenceMapper;
        this.f34395i = mapToProductMapper;
        this.f34396j = recommendationLogicMapper;
        this.f34397k = recommendationFilterListMapper;
        this.f34398l = productMapper;
    }
}
