package p106gb;

import com.onesignal.core.internal.device.IDeviceService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationLifecycleService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.lifecycle.impl.NotificationLifecycleService", f = "NotificationLifecycleService.kt", l = {210, 221}, m = "confirmNotificationOpened")
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f27584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f27585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f27586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f27587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IDeviceService.DeviceType f27588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27590g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f27591h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a f27592i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f27593j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(a aVar, b<? super f> bVar) {
        super(bVar);
        this.f27592i = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f27591h = obj;
        this.f27593j |= Integer.MIN_VALUE;
        return a.m(this.f27592i, null, null, null, null, this);
    }
}
