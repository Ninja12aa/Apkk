package V3;

import F2.c;
import W3.b;
import android.app.Activity;
import com.emarsys.core.activity.ActivityLifecycleAction;
import com.emarsys.core.storage.i;
import com.google.mlkit.common.MlKitException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p193m3.j;

/* JADX INFO: compiled from: DeviceInfoStartAction.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/emarsys/mobileengage/device/DeviceInfoStartAction;", "Lcom/emarsys/core/activity/ActivityLifecycleAction;", "clientInternal", "Lcom/emarsys/mobileengage/client/ClientServiceInternal;", "deviceInfoPayloadStorage", "Lcom/emarsys/core/storage/Storage;", "", "deviceInfo", "Lcom/emarsys/core/device/DeviceInfo;", "triggeringLifecycle", "Lcom/emarsys/core/activity/ActivityLifecycleAction$ActivityLifecycle;", "priority", "", "repeatable", "", "<init>", "(Lcom/emarsys/mobileengage/client/ClientServiceInternal;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/device/DeviceInfo;Lcom/emarsys/core/activity/ActivityLifecycleAction$ActivityLifecycle;IZ)V", "getTriggeringLifecycle", "()Lcom/emarsys/core/activity/ActivityLifecycleAction$ActivityLifecycle;", "getPriority", "()I", "getRepeatable", "()Z", "execute", "", "activity", "Landroid/app/Activity;", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements ActivityLifecycleAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final T3.a f8493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final i<String> f8494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final c f8495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ActivityLifecycleAction.ActivityLifecycle f8496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8498f;

    public a(@NotNull T3.a clientInternal, @NotNull i<String> deviceInfoPayloadStorage, @NotNull c deviceInfo, @NotNull ActivityLifecycleAction.ActivityLifecycle triggeringLifecycle, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(clientInternal, "clientInternal");
        Intrinsics.checkNotNullParameter(deviceInfoPayloadStorage, "deviceInfoPayloadStorage");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(triggeringLifecycle, "triggeringLifecycle");
        this.f8493a = clientInternal;
        this.f8494b = deviceInfoPayloadStorage;
        this.f8495c = deviceInfo;
        this.f8496d = triggeringLifecycle;
        this.f8497e = i10;
        this.f8498f = z10;
    }

    public /* synthetic */ a(T3.a aVar, i iVar, c cVar, ActivityLifecycleAction.ActivityLifecycle activityLifecycle, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, iVar, cVar, (i11 & 8) != 0 ? ActivityLifecycleAction.ActivityLifecycle.RESUME : activityLifecycle, (i11 & 16) != 0 ? MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE : i10, (i11 & 32) != 0 ? true : z10);
    }

    @Override // com.emarsys.core.activity.ActivityLifecycleAction
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getF8497e() {
        return this.f8497e;
    }

    @Override // com.emarsys.core.activity.ActivityLifecycleAction
    public final void b(@Nullable Activity activity) {
        J2.a aVar = ((j) b.a()).f33307f;
        aVar.f3391a.a(new A3.c(12, this, aVar));
    }

    @Override // com.emarsys.core.activity.ActivityLifecycleAction
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final ActivityLifecycleAction.ActivityLifecycle getF8496d() {
        return this.f8496d;
    }

    @Override // com.emarsys.core.activity.ActivityLifecycleAction
    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getF8498f() {
        return this.f8498f;
    }
}
