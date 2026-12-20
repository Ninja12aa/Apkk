package p297sb;

import android.content.pm.PackageManager;
import com.onesignal.common.threading.F;
import com.onesignal.core.internal.device.IDeviceService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.e;
import p311t9.b;

/* JADX INFO: compiled from: GooglePlayServicesUpgradePrompt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\nB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lsb/i;", "", "Ln9/e;", "_applicationService", "Lcom/onesignal/core/internal/device/IDeviceService;", "_deviceService", "Lt9/b;", "_configModelStore", "<init>", "(Ln9/e;Lcom/onesignal/core/internal/device/IDeviceService;Lt9/b;)V", "a", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f35900d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f35901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final IDeviceService f35902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final b f35903c;

    /* JADX INFO: compiled from: GooglePlayServicesUpgradePrompt.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lsb/i$a;", "", "<init>", "()V", "", "PLAY_SERVICES_RESOLUTION_REQUEST", "I", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

    public i(@NotNull e _applicationService, @NotNull IDeviceService _deviceService, @NotNull b _configModelStore) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_deviceService, "_deviceService");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        this.f35901a = _applicationService;
        this.f35902b = _deviceService;
        this.f35903c = _configModelStore;
    }

    @Nullable
    public final Object a(@NotNull p pVar) {
        boolean z10;
        if (!this.f35902b.e()) {
            return Unit.f31176a;
        }
        try {
            PackageManager packageManager = this.f35901a.f().getPackageManager();
            CharSequence charSequenceLoadLabel = packageManager.getPackageInfo("com.google.android.gms", 128).applicationInfo.loadLabel(packageManager);
            Intrinsics.d(charSequenceLoadLabel, "null cannot be cast to non-null type kotlin.String");
            z10 = !((String) charSequenceLoadLabel).equals("Market");
        } catch (PackageManager.NameNotFoundException unused) {
            z10 = false;
        }
        if (z10) {
            b bVar = this.f35903c;
            if (!bVar.f().getDisableGMSMissingPrompt() && !bVar.f().getUserRejectedGMSUpdate()) {
                return F.i(new k(this, null), pVar);
            }
        }
        return Unit.f31176a;
    }
}
