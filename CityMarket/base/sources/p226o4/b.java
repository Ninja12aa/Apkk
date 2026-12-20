package p226o4;

import J2.a;
import N3.k;
import Y3.c;
import com.appsflyer.internal.l;
import com.emarsys.core.request.model.RequestMethod;
import com.emarsys.core.storage.i;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultPushInternal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b\u0012\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0010\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\"H\u0016J\u0012\u0010%\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u001c\u0010&\u001a\u00020\u001a2\b\u0010'\u001a\u0004\u0018\u00010\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u001a\u0010(\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010)\u001a\u00020\fH\u0002J\u0010\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020,H\u0016J\u0010\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020,H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/emarsys/mobileengage/push/DefaultPushInternal;", "Lcom/emarsys/mobileengage/push/PushInternal;", "requestManager", "Lcom/emarsys/core/request/RequestManager;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "requestModelFactory", "Lcom/emarsys/mobileengage/request/MobileEngageRequestModelFactory;", "eventServiceInternal", "Lcom/emarsys/mobileengage/event/EventServiceInternal;", "pushTokenStorage", "Lcom/emarsys/core/storage/Storage;", "", "localPushTokenStorage", "notificationCacheableEventHandler", "Lcom/emarsys/mobileengage/event/CacheableEventHandler;", "silentMessageCacheableEventHandler", "notificationInformationListenerProvider", "Lcom/emarsys/mobileengage/push/NotificationInformationListenerProvider;", "silentNotificationInformationListenerProvider", "Lcom/emarsys/mobileengage/push/SilentNotificationInformationListenerProvider;", "isAutomaticPushSendingEnabled", "", "<init>", "(Lcom/emarsys/core/request/RequestManager;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;Lcom/emarsys/mobileengage/request/MobileEngageRequestModelFactory;Lcom/emarsys/mobileengage/event/EventServiceInternal;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/mobileengage/event/CacheableEventHandler;Lcom/emarsys/mobileengage/event/CacheableEventHandler;Lcom/emarsys/mobileengage/push/NotificationInformationListenerProvider;Lcom/emarsys/mobileengage/push/SilentNotificationInformationListenerProvider;Z)V", "setPushToken", "", "pushToken", "completionListener", "Lcom/emarsys/core/api/result/CompletionListener;", "getPushToken", "()Ljava/lang/String;", "setNotificationInformationListener", "notificationInformationListener", "Lcom/emarsys/mobileengage/api/push/NotificationInformationListener;", "setSilentNotificationInformationListener", "silentNotificationInformationListener", "clearPushToken", "trackMessageOpen", "sid", "handleMessageOpen", "messageId", "setNotificationEventHandler", "notificationEventHandler", "Lcom/emarsys/mobileengage/api/event/EventHandler;", "setSilentMessageEventHandler", "silentMessageEventHandler", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final U2.b f33848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final a f33849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p242p4.a f33850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final c f33851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final i<String> f33852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final i<String> f33853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final Y3.a f33854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final Y3.a f33855h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f33856i;

    public b(@NotNull U2.b requestManager, @NotNull a concurrentHandlerHolder, @NotNull p242p4.a requestModelFactory, @NotNull c eventServiceInternal, @NotNull i<String> pushTokenStorage, @NotNull i<String> localPushTokenStorage, @NotNull Y3.a notificationCacheableEventHandler, @NotNull Y3.a silentMessageCacheableEventHandler, @NotNull e notificationInformationListenerProvider, @NotNull h silentNotificationInformationListenerProvider, boolean z10) {
        Intrinsics.checkNotNullParameter(requestManager, "requestManager");
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        Intrinsics.checkNotNullParameter(requestModelFactory, "requestModelFactory");
        Intrinsics.checkNotNullParameter(eventServiceInternal, "eventServiceInternal");
        Intrinsics.checkNotNullParameter(pushTokenStorage, "pushTokenStorage");
        Intrinsics.checkNotNullParameter(localPushTokenStorage, "localPushTokenStorage");
        Intrinsics.checkNotNullParameter(notificationCacheableEventHandler, "notificationCacheableEventHandler");
        Intrinsics.checkNotNullParameter(silentMessageCacheableEventHandler, "silentMessageCacheableEventHandler");
        Intrinsics.checkNotNullParameter(notificationInformationListenerProvider, "notificationInformationListenerProvider");
        Intrinsics.checkNotNullParameter(silentNotificationInformationListenerProvider, "silentNotificationInformationListenerProvider");
        this.f33848a = requestManager;
        this.f33849b = concurrentHandlerHolder;
        this.f33850c = requestModelFactory;
        this.f33851d = eventServiceInternal;
        this.f33852e = pushTokenStorage;
        this.f33853f = localPushTokenStorage;
        this.f33854g = notificationCacheableEventHandler;
        this.f33855h = silentMessageCacheableEventHandler;
        this.f33856i = z10;
    }

    @Override // p226o4.f
    public final void a(@NotNull P3.a silentMessageEventHandler) {
        Intrinsics.checkNotNullParameter(silentMessageEventHandler, "silentMessageEventHandler");
        this.f33855h.b(silentMessageEventHandler);
    }

    @Override // p226o4.f
    public final void b(@NotNull P3.a notificationEventHandler) {
        Intrinsics.checkNotNullParameter(notificationEventHandler, "notificationEventHandler");
        this.f33854g.b(notificationEventHandler);
    }

    @Override // p226o4.f
    @Nullable
    public final String c() {
        String str = this.f33852e.get();
        if (str != null) {
            return str;
        }
        if (this.f33856i) {
            return this.f33853f.get();
        }
        return null;
    }

    @Override // p226o4.f
    public final void d(@NotNull final String pushToken, @Nullable final p304t2.a aVar) {
        Intrinsics.checkNotNullParameter(pushToken, "pushToken");
        this.f33853f.set(pushToken);
        if (Intrinsics.a(this.f33852e.get(), pushToken)) {
            this.f33849b.b(new p163k4.b(aVar, 7));
            return;
        }
        p242p4.a aVar2 = this.f33850c;
        aVar2.getClass();
        Intrinsics.checkNotNullParameter(pushToken, "pushToken");
        String strF = aVar2.f();
        k kVar = aVar2.f34399a;
        W2.b.a aVar3 = new W2.b.a(kVar.f4997e, kVar.f4998f);
        String strA = aVar2.f34400b.a();
        X3.a.f9333a.getClass();
        aVar3.e(strA + X3.a.a(strF) + "/push-token");
        aVar3.c(RequestMethod.PUT);
        p338v4.b bVar = p338v4.b.f36629a;
        Intrinsics.checkNotNullParameter(pushToken, "pushToken");
        LinkedHashMap payload = I.i(new Pair("pushToken", pushToken));
        Intrinsics.checkNotNullParameter(payload, "payload");
        aVar3.f8821c = payload;
        this.f33848a.a(aVar3.a(), new p304t2.a() { // from class: o4.a
            @Override // p304t2.a
            public final void a(Throwable th) {
                if (th == null) {
                    this.f33845a.f33852e.set(pushToken);
                }
                p304t2.a aVar4 = aVar;
                if (aVar4 != null) {
                    aVar4.a(th);
                }
            }
        });
    }

    @Override // p226o4.f
    public final void e(@Nullable String str) {
        if (str == null) {
            this.f33849b.b(new l(1));
        } else {
            HashMap map = new HashMap();
            map.put("sid", str);
            map.put("origin", "main");
            this.f33851d.g("push:click", map, null);
        }
    }

    @Override // p226o4.f
    public final void f(@Nullable p304t2.a aVar) {
        p242p4.a aVar2 = this.f33850c;
        String strF = aVar2.f();
        k kVar = aVar2.f34399a;
        W2.b.a aVar3 = new W2.b.a(kVar.f4997e, kVar.f4998f);
        String strA = aVar2.f34400b.a();
        X3.a.f9333a.getClass();
        aVar3.e(strA + X3.a.a(strF) + "/push-token");
        aVar3.c(RequestMethod.DELETE);
        W2.b bVarA = aVar3.a();
        this.f33852e.remove();
        this.f33848a.a(bVarA, aVar);
    }
}
