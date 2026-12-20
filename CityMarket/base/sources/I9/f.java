package I9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionsResultHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LI9/f;", "", "LI9/g;", "_requestPermissionService", "LJ9/a;", "_preferences", "<init>", "(LI9/g;LJ9/a;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final g f3118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final J9.a f3119b;

    public f(@NotNull g _requestPermissionService, @NotNull J9.a _preferences) {
        Intrinsics.checkNotNullParameter(_requestPermissionService, "_requestPermissionService");
        Intrinsics.checkNotNullParameter(_preferences, "_preferences");
        this.f3118a = _requestPermissionService;
        this.f3119b = _preferences;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    public final void a(@NotNull e request, boolean z10, @Nullable Boolean bool, boolean z11) {
        Unit unit;
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.f3115b;
        boolean z12 = false;
        if (str == null) {
            z10 = false;
        } else {
            J9.a aVar = this.f3119b;
            if (z10) {
                aVar.h("OneSignal", "USER_RESOLVED_PERMISSION_".concat(str), Boolean.TRUE);
            } else if (request.f3116c) {
                String strConcat = "USER_RESOLVED_PERMISSION_".concat(str);
                Boolean bool2 = Boolean.FALSE;
                Boolean boolA = aVar.a("OneSignal", strConcat, bool2);
                boolean zBooleanValue = boolA != null ? boolA.booleanValue() : false;
                if (bool != null) {
                    boolean z13 = request.f3117d;
                    if (!z13 || bool.booleanValue()) {
                        Boolean boolA2 = aVar.a("OneSignal", "PROMPTED_PERMISSION_".concat(str), bool2);
                        if (!(boolA2 != null ? boolA2.booleanValue() : false) || z13 || bool.booleanValue()) {
                            z12 = zBooleanValue;
                        } else {
                            aVar.h("OneSignal", strConcat, Boolean.TRUE);
                            z12 = true;
                        }
                    } else {
                        aVar.h("OneSignal", strConcat, Boolean.TRUE);
                    }
                } else {
                    z12 = zBooleanValue;
                }
            }
            if (z11) {
                aVar.h("OneSignal", "PROMPTED_PERMISSION_".concat(str), Boolean.TRUE);
            }
        }
        String permissionType = request.f3114a;
        if (permissionType != null) {
            g gVar = this.f3118a;
            gVar.getClass();
            Intrinsics.checkNotNullParameter(permissionType, "permissionType");
            H9.f.a aVar2 = gVar.f3124e.get(permissionType);
            if (aVar2 == null) {
                throw new RuntimeException("Missing handler for permissionRequestType: ".concat(permissionType));
            }
            if (z10) {
                aVar2.a();
            } else {
                aVar2.f(z12);
            }
            unit = Unit.f31176a;
        } else {
            unit = null;
        }
        if (unit == null) {
            S9.a.c("PermissionsResultHandler: Cannot resolve callback because permissionRequestType is null. Ending permission flow.", null);
        }
    }
}
