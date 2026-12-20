package Z3;

import android.app.Activity;
import com.emarsys.core.activity.ActivityLifecycleAction;
import java.lang.reflect.Proxy;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p193m3.j;

/* JADX INFO: compiled from: FetchGeofencesAction.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/emarsys/mobileengage/geofence/FetchGeofencesAction;", "Lcom/emarsys/core/activity/ActivityLifecycleAction;", "geofenceInternal", "Lcom/emarsys/mobileengage/geofence/GeofenceInternal;", "priority", "", "repeatable", "", "triggeringLifecycle", "Lcom/emarsys/core/activity/ActivityLifecycleAction$ActivityLifecycle;", "<init>", "(Lcom/emarsys/mobileengage/geofence/GeofenceInternal;IZLcom/emarsys/core/activity/ActivityLifecycleAction$ActivityLifecycle;)V", "getPriority", "()I", "getRepeatable", "()Z", "getTriggeringLifecycle", "()Lcom/emarsys/core/activity/ActivityLifecycleAction$ActivityLifecycle;", "execute", "", "activity", "Landroid/app/Activity;", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements ActivityLifecycleAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final f f10198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ActivityLifecycleAction.ActivityLifecycle f10201d;

    public b(@NotNull f geofenceInternal, int i10, boolean z10, @NotNull ActivityLifecycleAction.ActivityLifecycle triggeringLifecycle) {
        Intrinsics.checkNotNullParameter(geofenceInternal, "geofenceInternal");
        Intrinsics.checkNotNullParameter(triggeringLifecycle, "triggeringLifecycle");
        this.f10198a = geofenceInternal;
        this.f10199b = i10;
        this.f10200c = z10;
        this.f10201d = triggeringLifecycle;
    }

    public /* synthetic */ b(f fVar, int i10, boolean z10, ActivityLifecycleAction.ActivityLifecycle activityLifecycle, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? false : z10, (i11 & 8) != 0 ? ActivityLifecycleAction.ActivityLifecycle.CREATE : activityLifecycle);
    }

    @Override // com.emarsys.core.activity.ActivityLifecycleAction
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getF10199b() {
        return this.f10199b;
    }

    @Override // com.emarsys.core.activity.ActivityLifecycleAction
    public final void b(@Nullable Activity activity) {
        j jVar = (j) W3.b.a();
        f fVar = this.f10198a;
        Object objNewProxyInstance = Proxy.newProxyInstance(fVar.getClass().getClassLoader(), fVar.getClass().getInterfaces(), new p256q2.d(fVar));
        if (objNewProxyInstance == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.mobileengage.geofence.GeofenceInternal");
        }
        f fVar2 = (f) objNewProxyInstance;
        Object objNewProxyInstance2 = Proxy.newProxyInstance(fVar2.getClass().getClassLoader(), fVar2.getClass().getInterfaces(), new p256q2.b(fVar2, jVar.f33307f, 5L));
        if (objNewProxyInstance2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.emarsys.mobileengage.geofence.GeofenceInternal");
        }
        ((f) objNewProxyInstance2).f(null);
    }

    @Override // com.emarsys.core.activity.ActivityLifecycleAction
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final ActivityLifecycleAction.ActivityLifecycle getF10201d() {
        return this.f10201d;
    }

    @Override // com.emarsys.core.activity.ActivityLifecycleAction
    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getF10200c() {
        return this.f10200c;
    }
}
