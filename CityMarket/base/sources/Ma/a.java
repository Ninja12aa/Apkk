package Ma;

import android.content.Context;
import android.os.Bundle;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicLong;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.e;

/* JADX INFO: compiled from: FirebaseAnalyticsTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\nB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"LMa/a;", "LLa/a;", "Ln9/e;", "_applicationService", "Lt9/b;", "_configModelStore", "LN9/a;", "_time", "<init>", "(Ln9/e;Lt9/b;LN9/a;)V", "a", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements La.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final C0065a f4690g = new C0065a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public static Class<?> f4691h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f4692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p311t9.b f4693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final N9.a f4694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public AtomicLong f4695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public AtomicLong f4696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Object f4697f;

    /* JADX INFO: renamed from: Ma.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FirebaseAnalyticsTracker.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u001c\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LMa/a$a;", "", "<init>", "()V", "", "EVENT_NOTIFICATION_INFLUENCE_OPEN", "Ljava/lang/String;", "EVENT_NOTIFICATION_OPENED", "EVENT_NOTIFICATION_RECEIVED", "Ljava/lang/Class;", "firebaseAnalyticsClass", "Ljava/lang/Class;", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0065a {
        private C0065a() {
        }

        public /* synthetic */ C0065a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final Method a(C0065a c0065a, Class cls) {
            c0065a.getClass();
            try {
                Intrinsics.c(cls);
                return cls.getMethod("logEvent", String.class, Bundle.class);
            } catch (NoSuchMethodException e10) {
                e10.printStackTrace();
                return null;
            }
        }
    }

    public a(@NotNull e _applicationService, @NotNull p311t9.b _configModelStore, @NotNull N9.a _time) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_time, "_time");
        this.f4692a = _applicationService;
        this.f4693b = _configModelStore;
        this.f4694c = _time;
    }

    @Override // La.a
    public final void a(@NotNull String notificationId, @NotNull String campaign) {
        Intrinsics.checkNotNullParameter(notificationId, "notificationId");
        Intrinsics.checkNotNullParameter(campaign, "campaign");
        if (this.f4693b.f().getFirebaseAnalytics()) {
            try {
                Object objC = c();
                Method methodA = C0065a.a(f4690g, f4691h);
                Bundle bundle = new Bundle();
                bundle.putString("source", "OneSignal");
                bundle.putString("medium", "notification");
                bundle.putString("notification_id", notificationId);
                bundle.putString("campaign", campaign);
                Intrinsics.c(methodA);
                methodA.invoke(objC, "os_notification_received", bundle);
                if (this.f4695d == null) {
                    this.f4695d = new AtomicLong();
                }
                AtomicLong atomicLong = this.f4695d;
                Intrinsics.c(atomicLong);
                atomicLong.set(this.f4694c.b());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // La.a
    public final void b(@NotNull String notificationId, @NotNull String campaign) {
        Intrinsics.checkNotNullParameter(notificationId, "notificationId");
        Intrinsics.checkNotNullParameter(campaign, "campaign");
        if (this.f4693b.f().getFirebaseAnalytics()) {
            if (this.f4696e == null) {
                this.f4696e = new AtomicLong();
            }
            AtomicLong atomicLong = this.f4696e;
            Intrinsics.c(atomicLong);
            atomicLong.set(this.f4694c.b());
            try {
                Object objC = c();
                Method methodA = C0065a.a(f4690g, f4691h);
                Bundle bundle = new Bundle();
                bundle.putString("source", "OneSignal");
                bundle.putString("medium", "notification");
                bundle.putString("notification_id", notificationId);
                bundle.putString("campaign", campaign);
                Intrinsics.c(methodA);
                methodA.invoke(objC, "os_notification_opened", bundle);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public final Object c() {
        Method method;
        if (this.f4697f == null) {
            Class<?> cls = f4691h;
            f4690g.getClass();
            try {
                Intrinsics.c(cls);
                method = cls.getMethod("getInstance", Context.class);
            } catch (NoSuchMethodException e10) {
                e10.printStackTrace();
                method = null;
            }
            try {
                Intrinsics.c(method);
                this.f4697f = method.invoke(null, this.f4692a.f());
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
        return this.f4697f;
    }
}
