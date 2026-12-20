package p390y9;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.google.firebase.messaging.E;
import com.google.firebase.messaging.FirebaseMessaging;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.device.IDeviceService;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.e;

/* JADX INFO: compiled from: DeviceService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Ly9/c;", "Lcom/onesignal/core/internal/device/IDeviceService;", "Ln9/e;", "_applicationService", "<init>", "(Ln9/e;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c implements IDeviceService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f37898a;

    /* JADX INFO: compiled from: DeviceService.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"Ly9/c$a;", "", "<init>", "()V", "", "GOOGLE_PLAY_SERVICES_PACKAGE", "Ljava/lang/String;", "", "HMS_AVAILABLE_SUCCESSFUL", "I", "HMS_CORE_SERVICES_PACKAGE", "PREFER_HMS_METADATA_NAME", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

    public c(@NotNull e _applicationService) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        this.f37898a = _applicationService;
    }

    @Override // com.onesignal.core.internal.device.IDeviceService
    public final boolean a() {
        try {
            E e10 = FirebaseMessaging.f22232n;
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @Override // com.onesignal.core.internal.device.IDeviceService
    public final boolean b() {
        try {
            HashMap map = AGConnectServicesConfig.f22463a;
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @Override // com.onesignal.core.internal.device.IDeviceService
    public final boolean c() {
        return f() == IDeviceService.DeviceType.Fire;
    }

    @Override // com.onesignal.core.internal.device.IDeviceService
    public final boolean d() {
        return i("com.google.android.gms");
    }

    @Override // com.onesignal.core.internal.device.IDeviceService
    public final boolean e() {
        return f() == IDeviceService.DeviceType.Android;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0048  */
    @Override // com.onesignal.core.internal.device.IDeviceService
    @NotNull
    public final IDeviceService.DeviceType f() throws IllegalAccessException, InvocationTargetException {
        boolean z10;
        e eVar = this.f37898a;
        try {
            Class.forName("com.amazon.device.messaging.ADM");
            return IDeviceService.DeviceType.Fire;
        } catch (ClassNotFoundException unused) {
            try {
                String str = HuaweiApiAvailability.SERVICES_PACKAGE;
                if (b()) {
                    Object objInvoke = HuaweiApiAvailability.class.getMethod("isHuaweiMobileServicesAvailable", Context.class).invoke(HuaweiApiAvailability.class.getMethod("getInstance", null).invoke(null, null), eVar.f());
                    Intrinsics.d(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                    if (((Integer) objInvoke).intValue() == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
            } catch (ClassNotFoundException unused2) {
            }
            boolean zI = a() ? i("com.google.android.gms") : false;
            if (zI && z10) {
                Context contextF = eVar.f();
                AndroidUtils.f25600a.getClass();
                return AndroidUtils.b(contextF, "com.onesignal.preferHMS") ? IDeviceService.DeviceType.Huawei : IDeviceService.DeviceType.Android;
            }
            if (zI) {
                return IDeviceService.DeviceType.Android;
            }
            if (z10) {
                return IDeviceService.DeviceType.Huawei;
            }
            if (!i("com.google.android.gms") && i("com.huawei.hwid")) {
                return IDeviceService.DeviceType.Huawei;
            }
            return IDeviceService.DeviceType.Android;
        }
    }

    @Override // com.onesignal.core.internal.device.IDeviceService
    @NotNull
    public final IDeviceService.JetpackLibraryStatus g() {
        AndroidUtils.f25600a.getClass();
        return IDeviceService.JetpackLibraryStatus.OK;
    }

    @Override // com.onesignal.core.internal.device.IDeviceService
    public final boolean h() {
        return f() == IDeviceService.DeviceType.Huawei;
    }

    public final boolean i(String str) {
        ApplicationInfo applicationInfo;
        try {
            PackageInfo packageInfo = this.f37898a.f().getPackageManager().getPackageInfo(str, 128);
            return (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || !applicationInfo.enabled) ? false : true;
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            return false;
        }
    }
}
