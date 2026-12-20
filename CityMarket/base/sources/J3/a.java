package J3;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p193m3.j;

/* JADX INFO: compiled from: InApp.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/emarsys/inapp/InApp;", "Lcom/emarsys/inapp/InAppApi;", "loggingInstance", "", "<init>", "(Z)V", "pause", "", "resume", "isPaused", "()Z", "setEventHandler", "eventHandler", "Lcom/emarsys/mobileengage/api/event/EventHandler;", "emarsys-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3396a;

    public a() {
        this(false, 1, null);
    }

    public a(boolean z10) {
        this.f3396a = z10;
    }

    public /* synthetic */ a(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }

    @Override // J3.b
    public final void a(@NotNull P3.a eventHandler) {
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        (this.f3396a ? ((j) W3.b.a()).s() : ((j) W3.b.a()).n()).a(eventHandler);
    }

    @Override // J3.b
    public final boolean c() {
        return (this.f3396a ? ((j) W3.b.a()).s() : ((j) W3.b.a()).n()).c();
    }

    @Override // J3.b
    public final void pause() {
        (this.f3396a ? ((j) W3.b.a()).s() : ((j) W3.b.a()).n()).pause();
    }

    @Override // J3.b
    public final void resume() {
        (this.f3396a ? ((j) W3.b.a()).s() : ((j) W3.b.a()).n()).resume();
    }
}
