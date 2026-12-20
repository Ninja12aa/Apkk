package Z3;

import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p051d3.l;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.H;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoggingGeofenceInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0010\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0016\u0010\u0013\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J\u0016\u0010\u0015\u001a\u00020\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0007H\u0016J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0012H\u0016R\u0012\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/emarsys/mobileengage/geofence/LoggingGeofenceInternal;", "Lcom/emarsys/mobileengage/geofence/GeofenceInternal;", "klass", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "registeredGeofences", "", "Lcom/emarsys/mobileengage/api/geofence/Geofence;", "getRegisteredGeofences", "()Ljava/util/List;", "fetchGeofences", "", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "enable", "disable", "isEnabled", "", "registerGeofences", "geofences", "onGeofenceTriggered", "triggeringEmarsysGeofences", "Lcom/emarsys/mobileengage/geofence/model/TriggeringEmarsysGeofence;", "setEventHandler", "eventHandler", "Lcom/emarsys/mobileengage/api/event/EventHandler;", "setInitialEnterTriggerEnabled", "enabled", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class i implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Class<?> f10209a;

    public i(@NotNull Class<?> klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        this.f10209a = klass;
    }

    @Override // Z3.f
    public final void a(@NotNull P3.a eventHandler) {
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        Map mapD = H.d(new Pair("event_handler", Boolean.TRUE));
        String strA = l.a();
        f3.d.a aVar = p083f3.d.f27256h;
        Intrinsics.c(strA);
        p098g3.g gVar = new p098g3.g(this.f10209a, strA, mapD);
        aVar.getClass();
        f3.d.a.a(gVar, false);
    }

    @Override // Z3.f
    public final void b(boolean z10) {
        Map mapD = H.d(new Pair("enabled", Boolean.valueOf(z10)));
        String strA = l.a();
        f3.d.a aVar = p083f3.d.f27256h;
        Intrinsics.c(strA);
        p098g3.g gVar = new p098g3.g(this.f10209a, strA, mapD);
        aVar.getClass();
        f3.d.a.a(gVar, false);
    }

    @Override // Z3.f
    @NotNull
    public final List<Q3.a> c() {
        return EmptyList.f31207a;
    }

    @Override // Z3.f
    public final void d() {
        String strA = l.a();
        f3.d.a aVar = p083f3.d.f27256h;
        Intrinsics.c(strA);
        p098g3.g gVar = new p098g3.g(this.f10209a, strA, null);
        aVar.getClass();
        f3.d.a.a(gVar, false);
    }

    @Override // Z3.f
    public final void e(@NotNull List<p004a4.c> triggeringEmarsysGeofences) {
        Intrinsics.checkNotNullParameter(triggeringEmarsysGeofences, "triggeringEmarsysGeofences");
        Map mapD = H.d(new Pair("triggeringEmarsysGeofences", triggeringEmarsysGeofences));
        String strA = l.a();
        f3.d.a aVar = p083f3.d.f27256h;
        Intrinsics.c(strA);
        p098g3.g gVar = new p098g3.g(this.f10209a, strA, mapD);
        aVar.getClass();
        f3.d.a.a(gVar, false);
    }

    @Override // Z3.f
    public final void f(@Nullable p304t2.a aVar) {
        Map mapD = H.d(new Pair("completionListener", false));
        String strA = l.a();
        f3.d.a aVar2 = p083f3.d.f27256h;
        Intrinsics.c(strA);
        p098g3.g gVar = new p098g3.g(this.f10209a, strA, mapD);
        aVar2.getClass();
        f3.d.a.a(gVar, false);
    }

    @Override // Z3.f
    public final void g(@Nullable p304t2.a aVar) {
        Map mapD = H.d(new Pair("completionListener", false));
        String strA = l.a();
        f3.d.a aVar2 = p083f3.d.f27256h;
        Intrinsics.c(strA);
        p098g3.g gVar = new p098g3.g(this.f10209a, strA, mapD);
        aVar2.getClass();
        f3.d.a.a(gVar, false);
    }

    @Override // Z3.f
    public final boolean isEnabled() {
        String strA = l.a();
        f3.d.a aVar = p083f3.d.f27256h;
        Intrinsics.c(strA);
        p098g3.g gVar = new p098g3.g(this.f10209a, strA, null);
        aVar.getClass();
        f3.d.a.a(gVar, false);
        return false;
    }
}
