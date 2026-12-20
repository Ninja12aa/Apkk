package I3;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p193m3.j;

/* JADX INFO: compiled from: Geofence.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\b\u0010\u0010\u001a\u00020\fH\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/emarsys/geofence/Geofence;", "Lcom/emarsys/geofence/GeofenceApi;", "loggingInstance", "", "<init>", "(Z)V", "registeredGeofences", "", "Lcom/emarsys/mobileengage/api/geofence/Geofence;", "getRegisteredGeofences", "()Ljava/util/List;", "enable", "", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "isEnabled", "disable", "setEventHandler", "eventHandler", "Lcom/emarsys/mobileengage/api/event/EventHandler;", "setInitialEnterTriggerEnabled", "enabled", "emarsys-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2913a;

    public a() {
        this(false, 1, null);
    }

    public a(boolean z10) {
        this.f2913a = z10;
    }

    public /* synthetic */ a(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }

    @Override // I3.b
    public final void a(@NotNull P3.a eventHandler) {
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        (this.f2913a ? ((j) W3.b.a()).r() : ((j) W3.b.a()).m()).a(eventHandler);
    }

    @Override // I3.b
    public final void b(boolean z10) {
        (this.f2913a ? ((j) W3.b.a()).r() : ((j) W3.b.a()).m()).b(z10);
    }

    @Override // I3.b
    @NotNull
    public final List<Q3.a> c() {
        return (this.f2913a ? ((j) W3.b.a()).r() : ((j) W3.b.a()).m()).c();
    }

    @Override // I3.b
    public final void d() {
        (this.f2913a ? ((j) W3.b.a()).r() : ((j) W3.b.a()).m()).d();
    }

    @Override // I3.b
    public final void e() {
        (this.f2913a ? ((j) W3.b.a()).r() : ((j) W3.b.a()).m()).g(null);
    }

    @Override // I3.b
    public final boolean isEnabled() {
        return (this.f2913a ? ((j) W3.b.a()).r() : ((j) W3.b.a()).m()).isEnabled();
    }
}
