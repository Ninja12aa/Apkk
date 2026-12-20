package p020b4;

import A3.f;
import W3.b;
import Y3.c;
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

/* JADX INFO: compiled from: AppStartAction.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/emarsys/mobileengage/iam/AppStartAction;", "Lcom/emarsys/core/activity/ActivityLifecycleAction;", "eventServiceInternal", "Lcom/emarsys/mobileengage/event/EventServiceInternal;", "contactTokenStorage", "Lcom/emarsys/core/storage/Storage;", "", "priority", "", "repeatable", "", "triggeringLifecycle", "Lcom/emarsys/core/activity/ActivityLifecycleAction$ActivityLifecycle;", "<init>", "(Lcom/emarsys/mobileengage/event/EventServiceInternal;Lcom/emarsys/core/storage/Storage;IZLcom/emarsys/core/activity/ActivityLifecycleAction$ActivityLifecycle;)V", "getPriority", "()I", "getRepeatable", "()Z", "getTriggeringLifecycle", "()Lcom/emarsys/core/activity/ActivityLifecycleAction$ActivityLifecycle;", "execute", "", "activity", "Landroid/app/Activity;", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements ActivityLifecycleAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f16229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final i<String> f16230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f16232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final ActivityLifecycleAction.ActivityLifecycle f16233e;

    public a(@NotNull c eventServiceInternal, @NotNull i<String> contactTokenStorage, int i10, boolean z10, @NotNull ActivityLifecycleAction.ActivityLifecycle triggeringLifecycle) {
        Intrinsics.checkNotNullParameter(eventServiceInternal, "eventServiceInternal");
        Intrinsics.checkNotNullParameter(contactTokenStorage, "contactTokenStorage");
        Intrinsics.checkNotNullParameter(triggeringLifecycle, "triggeringLifecycle");
        this.f16229a = eventServiceInternal;
        this.f16230b = contactTokenStorage;
        this.f16231c = i10;
        this.f16232d = z10;
        this.f16233e = triggeringLifecycle;
    }

    public /* synthetic */ a(c cVar, i iVar, int i10, boolean z10, ActivityLifecycleAction.ActivityLifecycle activityLifecycle, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, iVar, (i11 & 4) != 0 ? MlKitException.CODE_SCANNER_UNAVAILABLE : i10, (i11 & 8) != 0 ? false : z10, (i11 & 16) != 0 ? ActivityLifecycleAction.ActivityLifecycle.RESUME : activityLifecycle);
    }

    @Override // com.emarsys.core.activity.ActivityLifecycleAction
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getF16231c() {
        return this.f16231c;
    }

    @Override // com.emarsys.core.activity.ActivityLifecycleAction
    public final void b(@Nullable Activity activity) {
        J2.a aVar = ((j) b.a()).f33307f;
        aVar.f3391a.a(new f(23, this, aVar));
    }

    @Override // com.emarsys.core.activity.ActivityLifecycleAction
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final ActivityLifecycleAction.ActivityLifecycle getF16233e() {
        return this.f16233e;
    }

    @Override // com.emarsys.core.activity.ActivityLifecycleAction
    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getF16232d() {
        return this.f16232d;
    }
}
