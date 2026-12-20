package p106gb;

import com.onesignal.core.internal.device.IDeviceService;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: NotificationLifecycleService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.lifecycle.impl.NotificationLifecycleService$notificationOpened$2", f = "NotificationLifecycleService.kt", l = {153}, m = "invokeSuspend")
public final class h extends i implements Function1<b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f27600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f27602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f27603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ IDeviceService.DeviceType f27604f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(a aVar, String str, String str2, String str3, IDeviceService.DeviceType deviceType, b<? super h> bVar) {
        super(1, bVar);
        this.f27600b = aVar;
        this.f27601c = str;
        this.f27602d = str2;
        this.f27603e = str3;
        this.f27604f = deviceType;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@NotNull b<?> bVar) {
        return new h(this.f27600b, this.f27601c, this.f27602d, this.f27603e, this.f27604f, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(b<? super Unit> bVar) {
        return ((h) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f27599a;
        if (i10 == 0) {
            q.b(obj);
            this.f27599a = 1;
            if (a.m(this.f27600b, this.f27601c, this.f27602d, this.f27603e, this.f27604f, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
        }
        return Unit.f31176a;
    }
}
