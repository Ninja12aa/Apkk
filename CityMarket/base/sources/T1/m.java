package T1;

import android.content.Context;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Trackers.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BS\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LT1/m;", "", "Landroid/content/Context;", "context", "LX1/a;", "taskExecutor", "LT1/g;", "", "batteryChargingTracker", "LT1/c;", "batteryNotLowTracker", "LR1/b;", "networkStateTracker", "storageNotLowTracker", "<init>", "(Landroid/content/Context;LX1/a;LT1/g;LT1/c;LT1/g;LT1/g;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final g<Boolean> f7939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c f7940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final g<R1.b> f7941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final g<Boolean> f7942d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m(@NotNull Context context, @NotNull X1.a taskExecutor) {
        this(context, taskExecutor, null, null, null, null, 60, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m(@NotNull Context context, @NotNull X1.a taskExecutor, @NotNull g<Boolean> batteryChargingTracker) {
        this(context, taskExecutor, batteryChargingTracker, null, null, null, 56, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        Intrinsics.checkNotNullParameter(batteryChargingTracker, "batteryChargingTracker");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m(@NotNull Context context, @NotNull X1.a taskExecutor, @NotNull g<Boolean> batteryChargingTracker, @NotNull c batteryNotLowTracker) {
        this(context, taskExecutor, batteryChargingTracker, batteryNotLowTracker, null, null, 48, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        Intrinsics.checkNotNullParameter(batteryChargingTracker, "batteryChargingTracker");
        Intrinsics.checkNotNullParameter(batteryNotLowTracker, "batteryNotLowTracker");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m(@NotNull Context context, @NotNull X1.a taskExecutor, @NotNull g<Boolean> batteryChargingTracker, @NotNull c batteryNotLowTracker, @NotNull g<R1.b> networkStateTracker) {
        this(context, taskExecutor, batteryChargingTracker, batteryNotLowTracker, networkStateTracker, null, 32, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        Intrinsics.checkNotNullParameter(batteryChargingTracker, "batteryChargingTracker");
        Intrinsics.checkNotNullParameter(batteryNotLowTracker, "batteryNotLowTracker");
        Intrinsics.checkNotNullParameter(networkStateTracker, "networkStateTracker");
    }

    public m(@NotNull Context context, @NotNull X1.a taskExecutor, @NotNull g<Boolean> batteryChargingTracker, @NotNull c batteryNotLowTracker, @NotNull g<R1.b> networkStateTracker, @NotNull g<Boolean> storageNotLowTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        Intrinsics.checkNotNullParameter(batteryChargingTracker, "batteryChargingTracker");
        Intrinsics.checkNotNullParameter(batteryNotLowTracker, "batteryNotLowTracker");
        Intrinsics.checkNotNullParameter(networkStateTracker, "networkStateTracker");
        Intrinsics.checkNotNullParameter(storageNotLowTracker, "storageNotLowTracker");
        this.f7939a = batteryChargingTracker;
        this.f7940b = batteryNotLowTracker;
        this.f7941c = networkStateTracker;
        this.f7942d = storageNotLowTracker;
    }

    public m(Context context, X1.a taskExecutor, g gVar, c cVar, g gVar2, g gVar3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        g aVar;
        c cVar2;
        g iVar;
        g kVar;
        if ((i10 & 4) != 0) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            aVar = new a(applicationContext, taskExecutor);
        } else {
            aVar = gVar;
        }
        if ((i10 & 8) != 0) {
            Context applicationContext2 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "context.applicationContext");
            cVar2 = new c(applicationContext2, taskExecutor);
        } else {
            cVar2 = cVar;
        }
        if ((i10 & 16) != 0) {
            Context context2 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context.applicationContext");
            String str = j.f7937a;
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
            iVar = new i(context2, taskExecutor);
        } else {
            iVar = gVar2;
        }
        if ((i10 & 32) != 0) {
            Context applicationContext3 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext3, "context.applicationContext");
            kVar = new k(applicationContext3, taskExecutor);
        } else {
            kVar = gVar3;
        }
        this(context, taskExecutor, aVar, cVar2, iVar, kVar);
    }
}
