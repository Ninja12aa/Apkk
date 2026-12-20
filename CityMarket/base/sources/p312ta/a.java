package p312ta;

import android.content.Context;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.e;
import p279r9.b;

/* JADX INFO: compiled from: LocationBackgroundService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lta/a;", "Lr9/b;", "Ln9/e;", "_applicationService", "Lra/a;", "_locationManager", "LAa/a;", "_prefs", "Lua/a;", "_capturer", "LN9/a;", "_time", "<init>", "(Ln9/e;Lra/a;LAa/a;Lua/a;LN9/a;)V", "com.onesignal.location"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f36235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p280ra.a f36236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Aa.a f36237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p328ua.a f36238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final N9.a f36239e;

    public a(@NotNull e _applicationService, @NotNull p280ra.a _locationManager, @NotNull Aa.a _prefs, @NotNull p328ua.a _capturer, @NotNull N9.a _time) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_locationManager, "_locationManager");
        Intrinsics.checkNotNullParameter(_prefs, "_prefs");
        Intrinsics.checkNotNullParameter(_capturer, "_capturer");
        Intrinsics.checkNotNullParameter(_time, "_time");
        this.f36235a = _applicationService;
        this.f36236b = _locationManager;
        this.f36237c = _prefs;
        this.f36238d = _capturer;
        this.f36239e = _time;
    }

    @Override // p279r9.b
    @Nullable
    public final Long a() {
        if (!this.f36236b.getF35852f()) {
            S9.a.b("LocationController scheduleUpdate not possible, location shared not enabled");
            return null;
        }
        p360wa.b bVar = p360wa.b.f36885a;
        Context context = this.f36235a.f();
        bVar.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (p270r0.a.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || p270r0.a.a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            return Long.valueOf(600000 - (this.f36239e.b() - this.f36237c.b()));
        }
        S9.a.b("LocationController scheduleUpdate not possible, location permission not enabled");
        return null;
    }

    @Override // p279r9.b
    @Nullable
    public final Unit f() {
        this.f36238d.a();
        return Unit.f31176a;
    }
}
