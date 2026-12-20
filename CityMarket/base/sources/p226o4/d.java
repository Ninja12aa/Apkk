package p226o4;

import P3.a;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p051d3.l;
import p098g3.g;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoggingPushInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u000e\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u001c\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0013H\u0016J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0018H\u0016R\u0012\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/emarsys/mobileengage/push/LoggingPushInternal;", "Lcom/emarsys/mobileengage/push/PushInternal;", "klass", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "setPushToken", "", "pushToken", "", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "getPushToken", "()Ljava/lang/String;", "clearPushToken", "trackMessageOpen", "sid", "setNotificationEventHandler", "notificationEventHandler", "Lcom/emarsys/mobileengage/api/event/EventHandler;", "setSilentMessageEventHandler", "silentMessageEventHandler", "setNotificationInformationListener", "notificationInformationListener", "Lcom/emarsys/mobileengage/api/push/NotificationInformationListener;", "setSilentNotificationInformationListener", "silentNotificationInformationListener", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Class<?> f33858a;

    public d(@NotNull Class<?> klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        this.f33858a = klass;
    }

    @Override // p226o4.f
    public final void a(@NotNull a silentMessageEventHandler) {
        Intrinsics.checkNotNullParameter(silentMessageEventHandler, "silentMessageEventHandler");
        Map mapD = H.d(new Pair("silent_message_event_handler", Boolean.TRUE));
        String strA = l.a();
        f3.d.a aVar = p083f3.d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f33858a, strA, mapD);
        aVar.getClass();
        f3.d.a.a(gVar, false);
    }

    @Override // p226o4.f
    public final void b(@NotNull a notificationEventHandler) {
        Intrinsics.checkNotNullParameter(notificationEventHandler, "notificationEventHandler");
        Map mapD = H.d(new Pair("notification_event_handler", Boolean.TRUE));
        String strA = l.a();
        f3.d.a aVar = p083f3.d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f33858a, strA, mapD);
        aVar.getClass();
        f3.d.a.a(gVar, false);
    }

    @Override // p226o4.f
    @Nullable
    public final String c() {
        String strA = l.a();
        f3.d.a aVar = p083f3.d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f33858a, strA, null);
        aVar.getClass();
        f3.d.a.a(gVar, false);
        return null;
    }

    @Override // p226o4.f
    public final void d(@NotNull String pushToken, @Nullable p304t2.a aVar) {
        Intrinsics.checkNotNullParameter(pushToken, "pushToken");
        Map mapH = I.h(new Pair("push_token", pushToken), new Pair("completion_listener", Boolean.valueOf(aVar != null)));
        String strA = l.a();
        f3.d.a aVar2 = p083f3.d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f33858a, strA, mapH);
        aVar2.getClass();
        f3.d.a.a(gVar, false);
    }

    @Override // p226o4.f
    public final void e(@Nullable String str) {
        Map mapH = I.h(new Pair("messageId", str), new Pair("completion_listener", false));
        String strA = l.a();
        f3.d.a aVar = p083f3.d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f33858a, strA, mapH);
        aVar.getClass();
        f3.d.a.a(gVar, false);
    }

    @Override // p226o4.f
    public final void f(@Nullable p304t2.a aVar) {
        Map mapD = H.d(new Pair("completion_listener", Boolean.valueOf(aVar != null)));
        String strA = l.a();
        f3.d.a aVar2 = p083f3.d.f27256h;
        Intrinsics.c(strA);
        g gVar = new g(this.f33858a, strA, mapD);
        aVar2.getClass();
        f3.d.a.a(gVar, false);
    }
}
