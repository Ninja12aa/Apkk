package G4;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p193m3.j;
import p226o4.f;

/* JADX INFO: compiled from: Push.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u000b\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0012H\u0016J\b\u0010\u0015\u001a\u00020\rH\u0016J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0018H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R(\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00078V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/emarsys/push/Push;", "Lcom/emarsys/push/PushApi;", "loggingInstance", "", "<init>", "(Z)V", "value", "", "pushToken", "getPushToken", "()Ljava/lang/String;", "setPushToken", "(Ljava/lang/String;)V", "", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "setNotificationInformationListener", "notificationInformationListener", "Lcom/emarsys/mobileengage/api/push/NotificationInformationListener;", "setSilentNotificationInformationListener", "silentNotificationInformationListener", "clearPushToken", "setNotificationEventHandler", "notificationEventHandler", "Lcom/emarsys/mobileengage/api/event/EventHandler;", "setSilentMessageEventHandler", "silentMessageEventHandler", "emarsys-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2411a;

    public a() {
        this(false, 1, null);
    }

    public a(boolean z10) {
        this.f2411a = z10;
    }

    public /* synthetic */ a(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }

    @Override // G4.b
    public final void a(@NotNull P3.a silentMessageEventHandler) {
        Intrinsics.checkNotNullParameter(silentMessageEventHandler, "silentMessageEventHandler");
        (this.f2411a ? ((j) W3.b.a()).w() : ((j) W3.b.a()).E()).a(silentMessageEventHandler);
    }

    @Override // G4.b
    public final void b(@NotNull P3.a notificationEventHandler) {
        Intrinsics.checkNotNullParameter(notificationEventHandler, "notificationEventHandler");
        (this.f2411a ? ((j) W3.b.a()).w() : ((j) W3.b.a()).E()).b(notificationEventHandler);
    }

    @Override // G4.b
    @Nullable
    public final String c() {
        return (this.f2411a ? ((j) W3.b.a()).w() : ((j) W3.b.a()).E()).c();
    }

    @Override // G4.b
    public final void d(@NotNull String pushToken, @Nullable p304t2.a aVar) {
        Intrinsics.checkNotNullParameter(pushToken, "pushToken");
        (this.f2411a ? ((j) W3.b.a()).w() : ((j) W3.b.a()).E()).d(pushToken, aVar);
    }

    @Override // G4.b
    public final void e(@NotNull p353w3.b completionListener) {
        Intrinsics.checkNotNullParameter(completionListener, "completionListener");
        (this.f2411a ? ((j) W3.b.a()).w() : ((j) W3.b.a()).E()).f(completionListener);
    }

    @Override // G4.b
    public final void f(@Nullable String str) {
        f fVarW = this.f2411a ? ((j) W3.b.a()).w() : ((j) W3.b.a()).E();
        Intrinsics.c(str);
        fVarW.d(str, null);
    }
}
