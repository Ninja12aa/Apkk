package com.emarsys.mobileengage.geofence;

import Je.j;
import Je.l;
import N5.C0923d;
import Q2.a;
import Z3.c;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.huawei.hms.support.api.entity.core.CommonCode;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeofenceBroadcastReceiver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016*\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0016\u0010\u001f\u001a\u00020\u00102\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006!"}, d2 = {"Lcom/emarsys/mobileengage/geofence/GeofenceBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "getConcurrentHandlerHolder", "()Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "concurrentHandlerHolder$delegate", "Lkotlin/Lazy;", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "getTimestampProvider", "()Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "timestampProvider$delegate", "onReceive", "", "context", "Landroid/content/Context;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "convertToTriggeringEmarsysGeofences", "", "Lcom/emarsys/mobileengage/geofence/model/TriggeringEmarsysGeofence;", "Lcom/google/android/gms/location/GeofencingEvent;", "triggerTimestamp", "", "convertTransitionToTriggerType", "Lcom/emarsys/mobileengage/api/geofence/TriggerType;", "transition", "", "logTriggeringGeofences", "triggeringEmarsysGeofences", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GeofenceBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f17005c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f17006a = m.b(new l(3));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f17007b = m.b(new j(3));

    @Override // android.content.BroadcastReceiver
    public final void onReceive(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        C0923d c0923dA = C0923d.a(intent);
        if ((c0923dA != null ? c0923dA.f5020b : null) != null) {
            ((a) this.f17007b.getValue()).getClass();
            ((J2.a) this.f17006a.getValue()).f3391a.a(new c(this, c0923dA, System.currentTimeMillis(), 0));
        }
    }
}
