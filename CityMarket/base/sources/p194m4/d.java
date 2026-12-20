package p194m4;

import Je.j;
import Je.k;
import Je.l;
import android.content.Context;
import com.huawei.hms.support.api.entity.core.CommonCode;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationCommandFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0017\u0018\u0000 02\u00020\u0001:\u00010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0012\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u001d\u001a\u00020\u001eH\u0013J\u0014\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010 H\u0012J\u001a\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0%2\b\u0010#\u001a\u0004\u0018\u00010 H\u0012J\u0014\u0010&\u001a\u0004\u0018\u00010\u001c2\b\u0010'\u001a\u0004\u0018\u00010(H\u0012J&\u0010)\u001a\u00020\u001c2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010#\u001a\u0004\u0018\u00010 2\b\u0010'\u001a\u0004\u0018\u00010(H\u0012J\u0014\u0010,\u001a\u0004\u0018\u00010\u001c2\b\u0010#\u001a\u0004\u0018\u00010 H\u0012J\u001e\u0010-\u001a\u0004\u0018\u00010(2\b\u0010#\u001a\u0004\u0018\u00010 2\b\u0010*\u001a\u0004\u0018\u00010+H\u0012J\u0010\u0010.\u001a\u00020(2\u0006\u0010#\u001a\u00020 H\u0012J\u0010\u0010/\u001a\u00020(2\u0006\u0010#\u001a\u00020 H\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078RX\u0092\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8RX\u0092\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\u00128RX\u0092\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00178RX\u0092\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u0018\u0010\u0019¨\u00061"}, d2 = {"Lcom/emarsys/mobileengage/notification/NotificationCommandFactory;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "eventServiceInternal", "Lcom/emarsys/mobileengage/event/EventServiceInternal;", "getEventServiceInternal", "()Lcom/emarsys/mobileengage/event/EventServiceInternal;", "eventServiceInternal$delegate", "Lkotlin/Lazy;", "pushInternal", "Lcom/emarsys/mobileengage/push/PushInternal;", "getPushInternal", "()Lcom/emarsys/mobileengage/push/PushInternal;", "pushInternal$delegate", "actionCommandFactory", "Lcom/emarsys/mobileengage/notification/ActionCommandFactory;", "getActionCommandFactory", "()Lcom/emarsys/mobileengage/notification/ActionCommandFactory;", "actionCommandFactory$delegate", "notificationInformationListenerProvider", "Lcom/emarsys/mobileengage/push/NotificationInformationListenerProvider;", "getNotificationInformationListenerProvider", "()Lcom/emarsys/mobileengage/push/NotificationInformationListenerProvider;", "notificationInformationListenerProvider$delegate", "createNotificationCommand", "Ljava/lang/Runnable;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "extractPayload", "Lcom/emarsys/mobileengage/service/NotificationData;", "handlePushInformation", "Lcom/emarsys/mobileengage/notification/command/NotificationInformationCommand;", "notificationData", "createMandatoryCommands", "", "handleAction", "action", "Lorg/json/JSONObject;", "handleTracking", "actionId", "", "handleInapp", "getAction", "createActionCommandPayload", "extractMandatoryActionPayload", "Companion", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f33376f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f33377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33381e;

    /* JADX INFO: compiled from: NotificationCommandFactory.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/emarsys/mobileengage/notification/NotificationCommandFactory$Companion;", "", "<init>", "()V", "SDK_ACTIVITY_NAME", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f33377a = context;
        this.f33378b = m.b(new j(18));
        this.f33379c = m.b(new k(14));
        this.f33380d = m.b(new l(13));
        this.f33381e = m.b(new j(19));
    }
}
