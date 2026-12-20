package p265qb;

import com.onesignal.core.internal.device.IDeviceService;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p249pb.a;

/* JADX INFO: compiled from: ReceiveReceiptProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lqb/b;", "Lpb/a;", "Lcom/onesignal/core/internal/device/IDeviceService;", "_deviceService", "LNa/a;", "_backend", "<init>", "(Lcom/onesignal/core/internal/device/IDeviceService;LNa/a;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final IDeviceService f35409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Na.a f35410b;

    public b(@NotNull IDeviceService _deviceService, @NotNull Na.a _backend) {
        Intrinsics.checkNotNullParameter(_deviceService, "_deviceService");
        Intrinsics.checkNotNullParameter(_backend, "_backend");
        this.f35409a = _deviceService;
        this.f35410b = _backend;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // p249pb.a
    @Nullable
    public final Object a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull c cVar) {
        a aVar;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i10 = aVar.f35408c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f35408c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, cVar);
            }
        } else {
            aVar = new a(this, cVar);
        }
        a aVar2 = aVar;
        Object obj = aVar2.f35406a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar2.f35408c;
        try {
            if (i11 == 0) {
                q.b(obj);
                IDeviceService.DeviceType deviceTypeF = this.f35409a.f();
                Na.a aVar3 = this.f35410b;
                aVar2.f35408c = 1;
                if (aVar3.a(str, str3, str2, deviceTypeF, aVar2) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
        } catch (p120h9.a e10) {
            S9.a.d("Receive receipt failed with statusCode: " + e10.f28705a + " response: " + e10.f28706b, null);
        }
        return Unit.f31176a;
    }
}
