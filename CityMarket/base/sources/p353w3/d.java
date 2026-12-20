package p353w3;

import A3.b;
import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p241p3.a;

/* JADX INFO: compiled from: RegisterNotificationChannelsCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J`\u0010\b\u001a\u00020\t2\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u000b2>\u0010\u000e\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\t0\u000fj\u0002`\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/emarsys/emarsys_sdk/command/mobileengage/push/RegisterNotificationChannelsCommand;", "Lcom/emarsys/emarsys_sdk/command/EmarsysCommand;", "application", "Landroid/app/Application;", "notificationChannelFactory", "Lcom/emarsys/emarsys_sdk/notification/NotificationChannelFactory;", "<init>", "(Landroid/app/Application;Lcom/emarsys/emarsys_sdk/notification/NotificationChannelFactory;)V", "execute", "", Constants.PARAMETERS, "", "", "", "resultCallback", "Lkotlin/Function2;", "Lkotlin/ParameterName;", Constants.NAME, "success", "", "error", "Lcom/emarsys/emarsys_sdk/command/ResultCallback;", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Application f36798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C3.a f36799b;

    public d(@NotNull Application application, @NotNull C3.a notificationChannelFactory) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(notificationChannelFactory, "notificationChannelFactory");
        this.f36798a = application;
        this.f36799b = notificationChannelFactory;
    }

    @Override // p241p3.a
    public final void a(@Nullable Map map, @NotNull b resultCallback) {
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        p051d3.a.f26437a.getClass();
        Object systemService = this.f36798a.getSystemService("notification");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        Object obj = map != null ? map.get("notificationChannels") : null;
        Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any>>");
        IllegalArgumentException illegalArgumentException = null;
        for (Map map2 : (List) obj) {
            try {
                C3.a aVar = this.f36799b;
                Object obj2 = map2.get("id");
                Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
                String id2 = (String) obj2;
                Object obj3 = map2.get(Constants.NAME);
                Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
                String name = (String) obj3;
                Object obj4 = map2.get("importance");
                Intrinsics.d(obj4, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) obj4).intValue();
                Object obj5 = map2.get("description");
                Intrinsics.d(obj5, "null cannot be cast to non-null type kotlin.String");
                String description = (String) obj5;
                aVar.getClass();
                Intrinsics.checkNotNullParameter(id2, "id");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(description, "description");
                NotificationChannel notificationChannel = new NotificationChannel(id2, name, iIntValue);
                notificationChannel.setDescription(description);
                notificationManager.createNotificationChannel(notificationChannel);
            } catch (Exception unused) {
                illegalArgumentException = new IllegalArgumentException("Some parameters are missing!");
            }
        }
        resultCallback.invoke(null, illegalArgumentException);
    }
}
