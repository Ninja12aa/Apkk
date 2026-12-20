package p233ob;

import com.onesignal.core.internal.device.IDeviceService;
import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PushTokenManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lob/b;", "Lob/a;", "Lrb/a;", "_pushRegistrator", "Lcom/onesignal/core/internal/device/IDeviceService;", "_deviceService", "<init>", "(Lrb/a;Lcom/onesignal/core/internal/device/IDeviceService;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b implements p233ob.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p281rb.a f33989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final IDeviceService f33990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public SubscriptionStatus f33991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public String f33992d;

    /* JADX INFO: compiled from: PushTokenManager.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33993a;

        static {
            int[] iArr = new int[IDeviceService.JetpackLibraryStatus.values().length];
            try {
                iArr[IDeviceService.JetpackLibraryStatus.MISSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IDeviceService.JetpackLibraryStatus.OUTDATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f33993a = iArr;
        }
    }

    public b(@NotNull p281rb.a _pushRegistrator, @NotNull IDeviceService _deviceService) {
        Intrinsics.checkNotNullParameter(_pushRegistrator, "_pushRegistrator");
        Intrinsics.checkNotNullParameter(_deviceService, "_deviceService");
        this.f33989a = _pushRegistrator;
        this.f33990b = _deviceService;
        this.f33991c = SubscriptionStatus.NO_PERMISSION;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p233ob.a
    @Nullable
    public final Object a(@NotNull c cVar) {
        c cVar2;
        b bVar;
        SubscriptionStatus subscriptionStatus;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f33997d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f33997d = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        Object objB = cVar2.f33995b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar2.f33997d;
        boolean zIsRetryableTokenError = true;
        if (i11 == 0) {
            q.b(objB);
            int i12 = a.f33993a[this.f33990b.g().ordinal()];
            if (i12 == 1) {
                S9.a.d("Could not find the Jetpack/AndroidX. Please make sure it has been correctly added to your project.", null);
                this.f33991c = SubscriptionStatus.MISSING_JETPACK_LIBRARY;
            } else if (i12 != 2) {
                cVar2.f33994a = this;
                cVar2.f33997d = 1;
                objB = this.f33989a.b(cVar2);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
                bVar = this;
            } else {
                S9.a.d("The included Jetpack/AndroidX Library is too old or incomplete.", null);
                this.f33991c = SubscriptionStatus.OUTDATED_JETPACK_LIBRARY;
            }
            bVar = this;
            return new d(bVar.f33992d, bVar.f33991c);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        bVar = cVar2.f33994a;
        q.b(objB);
        p281rb.a.C0451a c0451a = (p281rb.a.C0451a) objB;
        int value = c0451a.f35672b.getValue();
        SubscriptionStatus subscriptionStatus2 = SubscriptionStatus.SUBSCRIBED;
        int value2 = subscriptionStatus2.getValue();
        SubscriptionStatus subscriptionStatus3 = c0451a.f35672b;
        if (value != value2) {
            if (subscriptionStatus3.getValue() < subscriptionStatus2.getValue()) {
                bVar.getClass();
                if (!c0451a.f35673c && (bVar.f33992d != null || (subscriptionStatus3.isRetryableTokenError() && (subscriptionStatus = bVar.f33991c) != SubscriptionStatus.NO_PERMISSION && !subscriptionStatus.isRetryableTokenError()))) {
                    zIsRetryableTokenError = false;
                }
            } else {
                zIsRetryableTokenError = bVar.f33991c.isRetryableTokenError();
            }
        }
        if (zIsRetryableTokenError) {
            bVar.f33991c = subscriptionStatus3;
            bVar.f33992d = c0451a.f35671a;
        }
        return new d(bVar.f33992d, bVar.f33991c);
    }
}
