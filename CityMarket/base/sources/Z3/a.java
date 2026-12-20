package Z3;

import A.C0521f;
import N5.InterfaceC0920a;
import N5.InterfaceC0922c;
import W5.K;
import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import android.os.Build;
import com.emarsys.mobileengage.api.geofence.TriggerType;
import com.google.android.gms.location.LocationRequest;
import com.medallia.digital.mobilesdk.C2527f4;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.SynchronizedLazyImpl;
import kotlin.Triple;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p051d3.l;
import p098g3.k;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.EmptyMap;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.collections.q;
import p174kotlin.collections.u;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultGeofenceInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0017\u0018\u0000 e2\u00020\u0001:\u0001eB}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105H\u0016J\u0012\u00106\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105H\u0016J\b\u00107\u001a\u000203H\u0016J\b\u00108\u001a\u00020\u0016H\u0016J\b\u00109\u001a\u000203H\u0013J\u0012\u0010:\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105H\u0013J\u000e\u0010;\u001a\b\u0012\u0004\u0012\u00020=0<H\u0012J\n\u0010>\u001a\u0004\u0018\u00010?H\u0012J\u0018\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u0016H\u0012J\u0016\u0010C\u001a\u00020\"2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0$H\u0012J\u0016\u0010D\u001a\u0002032\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\"0$H\u0016J\b\u0010F\u001a\u00020GH\u0012J\u0016\u0010H\u001a\u0002032\f\u0010I\u001a\b\u0012\u0004\u0012\u00020J0$H\u0016J\u0016\u0010K\u001a\u0002032\f\u0010I\u001a\b\u0012\u0004\u0012\u00020J0$H\u0012J\u0016\u0010L\u001a\u0002032\f\u0010I\u001a\b\u0012\u0004\u0012\u00020J0$H\u0012J\u001e\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010N0$2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020J0$H\u0012J\u0018\u0010P\u001a\u0002032\u000e\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010N0$H\u0012J(\u0010R\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020U0S0$2\u0006\u0010V\u001a\u00020JH\u0012J\u0010\u0010W\u001a\u0002032\u0006\u0010X\u001a\u00020YH\u0016J\u0010\u0010Z\u001a\u0002032\u0006\u0010[\u001a\u00020\u0016H\u0016J(\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010N0$2\u0006\u0010]\u001a\u00020\"2\u0006\u0010^\u001a\u00020T2\u0006\u0010_\u001a\u00020UH\u0012J:\u0010`\u001a\u0002032\u0018\b\u0002\u0010a\u001a\u0012\u0012\u0004\u0012\u00020?\u0012\u0006\u0012\u0004\u0018\u00010c\u0018\u00010b2\u0016\b\u0002\u0010d\u001a\u0010\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020c\u0018\u00010bH\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0092\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015X\u0092\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0092\u000e¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!X\u0092\u000e¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0092\u000e¢\u0006\u0002\n\u0000R\u001b\u0010)\u001a\u00020*8RX\u0092\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b+\u0010,R\u000e\u0010/\u001a\u00020\u0016X\u0092\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0016X\u0092\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0016X\u0092\u000e¢\u0006\u0002\n\u0000¨\u0006f"}, d2 = {"Lcom/emarsys/mobileengage/geofence/DefaultGeofenceInternal;", "Lcom/emarsys/mobileengage/geofence/GeofenceInternal;", "requestModelFactory", "Lcom/emarsys/mobileengage/request/MobileEngageRequestModelFactory;", "requestManager", "Lcom/emarsys/core/request/RequestManager;", "geofenceResponseMapper", "Lcom/emarsys/mobileengage/geofence/GeofenceResponseMapper;", "permissionChecker", "Lcom/emarsys/core/permission/PermissionChecker;", "fusedLocationProviderClient", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "geofenceFilter", "Lcom/emarsys/mobileengage/geofence/GeofenceFilter;", "geofencingClient", "Lcom/google/android/gms/location/GeofencingClient;", "actionCommandFactory", "Lcom/emarsys/mobileengage/notification/ActionCommandFactory;", "geofenceCacheableEventHandler", "Lcom/emarsys/mobileengage/event/CacheableEventHandler;", "geofenceEnabledStorage", "Lcom/emarsys/core/storage/Storage;", "", "geofencePendingIntentProvider", "Lcom/emarsys/mobileengage/geofence/GeofencePendingIntentProvider;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "initialEnterTriggerEnabledStorage", "<init>", "(Lcom/emarsys/mobileengage/request/MobileEngageRequestModelFactory;Lcom/emarsys/core/request/RequestManager;Lcom/emarsys/mobileengage/geofence/GeofenceResponseMapper;Lcom/emarsys/core/permission/PermissionChecker;Lcom/google/android/gms/location/FusedLocationProviderClient;Lcom/emarsys/mobileengage/geofence/GeofenceFilter;Lcom/google/android/gms/location/GeofencingClient;Lcom/emarsys/mobileengage/notification/ActionCommandFactory;Lcom/emarsys/mobileengage/event/CacheableEventHandler;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/mobileengage/geofence/GeofencePendingIntentProvider;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;Lcom/emarsys/core/storage/Storage;)V", "geofenceResponse", "Lcom/emarsys/mobileengage/geofence/model/GeofenceResponse;", "nearestGeofences", "", "Lcom/emarsys/mobileengage/api/geofence/Geofence;", "registeredGeofences", "", "getRegisteredGeofences", "()Ljava/util/List;", "currentLocation", "Landroid/location/Location;", "geofencePendingIntent", "Landroid/app/PendingIntent;", "getGeofencePendingIntent", "()Landroid/app/PendingIntent;", "geofencePendingIntent$delegate", "Lkotlin/Lazy;", "initialEnterTriggerEnabled", "initialDwellingTriggerEnabled", "initialExitTriggerEnabled", "fetchGeofences", "", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "enable", "disable", "isEnabled", "validateBackgroundPermission", "registerNearestGeofences", "requestLocationUpdate", "Lcom/google/android/gms/tasks/Task;", "Ljava/lang/Void;", "findMissingPermissions", "", "missingPermissionName", "locationPermissionGranted", "backgroundLocationPermissionGranted", "createRefreshAreaGeofence", "registerGeofences", "geofences", "calcInitialTrigger", "", "onGeofenceTriggered", "triggeringEmarsysGeofences", "Lcom/emarsys/mobileengage/geofence/model/TriggeringEmarsysGeofence;", "handleActions", "reRegisterNearestGeofences", "extractActions", "Ljava/lang/Runnable;", "triggeringGeofences", "executeActions", "actions", "collectTriggeredGeofencesWithTriggerType", "Lkotlin/Triple;", "Lcom/emarsys/mobileengage/api/geofence/TriggerType;", "", "triggeringGeofence", "setEventHandler", "eventHandler", "Lcom/emarsys/mobileengage/api/event/EventHandler;", "setInitialEnterTriggerEnabled", "enabled", "createActionsFromTriggers", "geofence", "triggerType", "triggerTimestamp", "sendStatusLog", Constants.PARAMETERS, "", "", "statusMap", "Companion", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a implements f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f10177s = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p242p4.a f10178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final U2.b f10179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final h f10180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final L2.a f10181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final InterfaceC0920a f10182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final e f10183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final InterfaceC0922c f10184g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final p194m4.a f10185h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final Y3.a f10186i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final com.emarsys.core.storage.i<Boolean> f10187j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final g f10188k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public final J2.a f10189l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final com.emarsys.core.storage.i<Boolean> f10190m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public p004a4.b f10191n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public ArrayList f10192o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public Location f10193p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f10194q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f10195r;

    /* JADX INFO: renamed from: Z3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultGeofenceInternal.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/emarsys/mobileengage/geofence/DefaultGeofenceInternal$Companion;", "", "<init>", "()V", "FASTEST_INTERNAL", "", "INTERVAL", "MAX_WAIT_TIME", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0141a {
        private C0141a() {
        }

        public /* synthetic */ C0141a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: DefaultGeofenceInternal.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001c\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\u0010\t\u001a\u00060\nj\u0002`\u000bH\u0016¨\u0006\f"}, d2 = {"com/emarsys/mobileengage/geofence/DefaultGeofenceInternal$fetchGeofences$1", "Lcom/emarsys/core/CoreCompletionHandler;", "onSuccess", "", "id", "", "responseModel", "Lcom/emarsys/core/response/ResponseModel;", "onError", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements p224o2.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p304t2.a f10197b;

        public b(p304t2.a aVar) {
            this.f10197b = aVar;
        }

        @Override // p224o2.a
        public final void a(String id2, Exception cause) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(cause, "cause");
        }

        @Override // p224o2.a
        public final void b(String id2, Z2.c responseModel) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        }

        @Override // p224o2.a
        public final void d(String id2, Z2.c responseModel) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(responseModel, "responseModel");
            a aVar = a.this;
            aVar.f10180c.getClass();
            aVar.f10191n = h.c(responseModel);
            aVar.g(this.f10197b);
        }
    }

    static {
        new C0141a(null);
    }

    public a(@NotNull p242p4.a requestModelFactory, @NotNull U2.b requestManager, @NotNull h geofenceResponseMapper, @NotNull L2.a permissionChecker, @NotNull InterfaceC0920a fusedLocationProviderClient, @NotNull e geofenceFilter, @NotNull InterfaceC0922c geofencingClient, @NotNull p194m4.a actionCommandFactory, @NotNull Y3.a geofenceCacheableEventHandler, @NotNull com.emarsys.core.storage.i<Boolean> geofenceEnabledStorage, @NotNull g geofencePendingIntentProvider, @NotNull J2.a concurrentHandlerHolder, @NotNull com.emarsys.core.storage.i<Boolean> initialEnterTriggerEnabledStorage) {
        Intrinsics.checkNotNullParameter(requestModelFactory, "requestModelFactory");
        Intrinsics.checkNotNullParameter(requestManager, "requestManager");
        Intrinsics.checkNotNullParameter(geofenceResponseMapper, "geofenceResponseMapper");
        Intrinsics.checkNotNullParameter(permissionChecker, "permissionChecker");
        Intrinsics.checkNotNullParameter(fusedLocationProviderClient, "fusedLocationProviderClient");
        Intrinsics.checkNotNullParameter(geofenceFilter, "geofenceFilter");
        Intrinsics.checkNotNullParameter(geofencingClient, "geofencingClient");
        Intrinsics.checkNotNullParameter(actionCommandFactory, "actionCommandFactory");
        Intrinsics.checkNotNullParameter(geofenceCacheableEventHandler, "geofenceCacheableEventHandler");
        Intrinsics.checkNotNullParameter(geofenceEnabledStorage, "geofenceEnabledStorage");
        Intrinsics.checkNotNullParameter(geofencePendingIntentProvider, "geofencePendingIntentProvider");
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        Intrinsics.checkNotNullParameter(initialEnterTriggerEnabledStorage, "initialEnterTriggerEnabledStorage");
        this.f10178a = requestModelFactory;
        this.f10179b = requestManager;
        this.f10180c = geofenceResponseMapper;
        this.f10181d = permissionChecker;
        this.f10182e = fusedLocationProviderClient;
        this.f10183f = geofenceFilter;
        this.f10184g = geofencingClient;
        this.f10185h = actionCommandFactory;
        this.f10186i = geofenceCacheableEventHandler;
        this.f10187j = geofenceEnabledStorage;
        this.f10188k = geofencePendingIntentProvider;
        this.f10189l = concurrentHandlerHolder;
        this.f10190m = initialEnterTriggerEnabledStorage;
        this.f10192o = new ArrayList();
        this.f10194q = m.b(new C0521f(this, 6));
        Boolean bool = initialEnterTriggerEnabledStorage.get();
        this.f10195r = bool != null ? bool.booleanValue() : false;
    }

    public static void k(a aVar, Map map) {
        EmptyMap emptyMapF = I.f();
        aVar.getClass();
        f3.d.a aVar2 = p083f3.d.f27256h;
        String strA = l.a();
        Intrinsics.checkNotNullExpressionValue(strA, "getCallerMethodName(...)");
        k kVar = new k(a.class, strA, emptyMapF, map);
        aVar2.getClass();
        f3.d.a.a(kVar, false);
    }

    @Override // Z3.f
    public final void a(@NotNull P3.a eventHandler) {
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        this.f10186i.b(eventHandler);
    }

    @Override // Z3.f
    public final void b(boolean z10) {
        this.f10195r = z10;
        this.f10190m.set(Boolean.valueOf(z10));
    }

    @Override // Z3.f
    @NotNull
    public final List<Q3.a> c() {
        return this.f10192o;
    }

    @Override // Z3.f
    public final void d() {
        com.emarsys.core.storage.i<Boolean> iVar = this.f10187j;
        if (iVar.get().booleanValue()) {
            try {
                Intrinsics.c(this.f10182e.c((PendingIntent) this.f10194q.getValue()));
            } catch (IllegalArgumentException unused) {
            }
            Boolean bool = Boolean.FALSE;
            iVar.set(bool);
            k(this, H.d(new Pair("geofenceEnabled", bool)));
        }
    }

    @Override // Z3.f
    public final void e(@NotNull List<p004a4.c> triggeringEmarsysGeofences) {
        Intrinsics.checkNotNullParameter(triggeringEmarsysGeofences, "triggeringEmarsysGeofences");
        if (isEnabled()) {
            if (this.f10192o.isEmpty()) {
                f(new N3.a(1, this, triggeringEmarsysGeofences));
            } else {
                i(triggeringEmarsysGeofences);
            }
        }
    }

    @Override // Z3.f
    public final void f(@Nullable p304t2.a aVar) {
        if (this.f10187j.get().booleanValue()) {
            try {
                this.f10179b.c(this.f10178a.b(), new b(aVar));
            } catch (IllegalArgumentException e10) {
                if (aVar != null) {
                    aVar.a(e10);
                }
            }
        }
    }

    @Override // Z3.f
    public final void g(@Nullable p304t2.a aVar) {
        String strH = h();
        if (strH != null) {
            if (aVar != null) {
                aVar.a(new p256q2.e("Couldn't acquire permission for ".concat(strH)));
                return;
            }
            return;
        }
        com.emarsys.core.storage.i<Boolean> iVar = this.f10187j;
        if (!iVar.get().booleanValue()) {
            Boolean bool = Boolean.TRUE;
            iVar.set(bool);
            Map mapD = H.d(new Pair("completionListener", Boolean.valueOf(aVar != null)));
            Map mapD2 = H.d(new Pair("geofenceEnabled", bool));
            f3.d.a aVar2 = p083f3.d.f27256h;
            String strA = l.a();
            Intrinsics.checkNotNullExpressionValue(strA, "getCallerMethodName(...)");
            k kVar = new k(a.class, strA, mapD, mapD2);
            aVar2.getClass();
            f3.d.a.a(kVar, false);
            if (this.f10191n == null) {
                f(aVar);
                return;
            }
        }
        j(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0030  */
    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    public final String h() {
        boolean z10;
        boolean z11;
        L2.a aVar = this.f10181d;
        aVar.getClass();
        Intrinsics.checkNotNullParameter("android.permission.ACCESS_FINE_LOCATION", "permission");
        Context context = aVar.f4538a;
        if (p270r0.a.a(context, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            Intrinsics.checkNotNullParameter("android.permission.ACCESS_COARSE_LOCATION", "permission");
            if (p270r0.a.a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = true;
        }
        p051d3.a.f26437a.getClass();
        if (Build.VERSION.SDK_INT >= 29) {
            Intrinsics.checkNotNullParameter("android.permission.ACCESS_BACKGROUND_LOCATION", "permission");
            z11 = p270r0.a.a(context, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0;
        }
        if (z10 && z11) {
            return null;
        }
        if (z10 || !z11) {
            return (z11 || !z10) ? "ACCESS_FINE_LOCATION or ACCESS_COARSE_LOCATION and ACCESS_BACKGROUND_LOCATION" : "ACCESS_BACKGROUND_LOCATION";
        }
        return "ACCESS_FINE_LOCATION or ACCESS_COARSE_LOCATION";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i(List<p004a4.c> list) {
        Object next;
        List<p004a4.c> list2 = list;
        ArrayList<Triple> arrayList = new ArrayList();
        for (p004a4.c cVar : list2) {
            ArrayList arrayList2 = this.f10192o;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                Q3.a aVar = (Q3.a) obj;
                if (Intrinsics.a(aVar.f6111a, cVar.f10507a)) {
                    List<Q3.b> list3 = aVar.f6116f;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator<T> it = list3.iterator();
                        while (it.hasNext()) {
                            if (((Q3.b) it.next()).f6118b == cVar.f10508b) {
                                arrayList3.add(obj);
                                break;
                            }
                        }
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList(q.m(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(new Triple((Q3.a) it2.next(), cVar.f10508b, Long.valueOf(cVar.f10509c)));
            }
            u.q(arrayList4, arrayList);
        }
        ArrayList arrayList5 = new ArrayList();
        for (Triple triple : arrayList) {
            Q3.a aVar2 = (Q3.a) triple.f10360a;
            TriggerType triggerType = (TriggerType) triple.f10361b;
            long jLongValue = ((Number) triple.f10362c).longValue();
            List<Q3.b> list4 = aVar2.f6116f;
            ArrayList arrayList6 = new ArrayList();
            for (Object obj2 : list4) {
                if (((Q3.b) obj2).f6118b == triggerType) {
                    arrayList6.add(obj2);
                }
            }
            ArrayList arrayList7 = new ArrayList();
            Iterator it3 = arrayList6.iterator();
            while (it3.hasNext()) {
                JSONObject jSONObject = ((Q3.b) it3.next()).f6120d;
                Long lValueOf = Long.valueOf(jLongValue);
                if (jLongValue == 0) {
                    lValueOf = null;
                }
                Runnable runnableA = this.f10185h.a(jSONObject, lValueOf);
                if (runnableA != null) {
                    arrayList7.add(runnableA);
                }
            }
            u.q(arrayList7, arrayList5);
        }
        Iterator it4 = arrayList5.iterator();
        while (it4.hasNext()) {
            this.f10189l.b(new C6.h((Runnable) it4.next(), 10));
        }
        Iterator<T> it5 = list2.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next = null;
                break;
            }
            next = it5.next();
            p004a4.c cVar2 = (p004a4.c) next;
            if (Intrinsics.a(cVar2.f10507a, "refreshArea")) {
                if (cVar2.f10508b == TriggerType.EXIT) {
                    break;
                }
            }
        }
        if (((p004a4.c) next) == null || h() != null) {
            return;
        }
        j(null);
    }

    @Override // Z3.f
    public final boolean isEnabled() {
        Boolean bool = this.f10187j.get();
        Intrinsics.checkNotNullExpressionValue(bool, "get(...)");
        return bool.booleanValue();
    }

    public final void j(p304t2.a aVar) {
        p051d3.a.f26437a.getClass();
        LocationRequest.a aVar2 = new LocationRequest.a(100, 15000L);
        aVar2.d(C2527f4.b.f24736b);
        aVar2.c(30000L);
        aVar2.e(5.0f);
        aVar2.b(2);
        aVar2.f19408h = true;
        LocationRequest locationRequestA = aVar2.a();
        Intrinsics.checkNotNullExpressionValue(locationRequestA, "build(...)");
        K kD = this.f10182e.d((PendingIntent) this.f10194q.getValue(), locationRequestA);
        Intrinsics.checkNotNullExpressionValue(kD, "requestLocationUpdates(...)");
        kD.addOnCompleteListener(new W7.e(1, this, aVar));
        kD.c(new I9.a(aVar, 3));
    }
}
