package p210n4;

import android.content.Context;
import com.google.firebase.crashlytics.internal.common.A;
import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppEventCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/emarsys/mobileengage/notification/command/AppEventCommand;", "Ljava/lang/Runnable;", "context", "Landroid/content/Context;", "cacheableEventHandler", "Lcom/emarsys/mobileengage/event/CacheableEventHandler;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", Constants.NAME, "", "payload", "Lorg/json/JSONObject;", "<init>", "(Landroid/content/Context;Lcom/emarsys/mobileengage/event/CacheableEventHandler;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;Ljava/lang/String;Lorg/json/JSONObject;)V", "getName", "()Ljava/lang/String;", "getPayload", "()Lorg/json/JSONObject;", "notificationEventHandler", "Lcom/emarsys/mobileengage/api/event/EventHandler;", "getNotificationEventHandler", "()Lcom/emarsys/mobileengage/api/event/EventHandler;", "run", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f33568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Y3.a f33569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final J2.a f33570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f33571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final JSONObject f33572e;

    public a(@NotNull Context context, @NotNull Y3.a cacheableEventHandler, @NotNull J2.a concurrentHandlerHolder, @NotNull String name, @Nullable JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cacheableEventHandler, "cacheableEventHandler");
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f33568a = context;
        this.f33569b = cacheableEventHandler;
        this.f33570c = concurrentHandlerHolder;
        this.f33571d = name;
        this.f33572e = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f33570c.b(new A(9, this.f33569b, this));
    }
}
