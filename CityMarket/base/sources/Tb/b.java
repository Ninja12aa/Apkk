package Tb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExecutorsIvExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    @NotNull
    public static final d a(@NotNull E9.e op, @NotNull String onesignalId, @NotNull Qb.c jwtTokenStore, @NotNull p327u9.d identityVerificationService) {
        Intrinsics.checkNotNullParameter(op, "op");
        Intrinsics.checkNotNullParameter(onesignalId, "onesignalId");
        Intrinsics.checkNotNullParameter(jwtTokenStore, "jwtTokenStore");
        Intrinsics.checkNotNullParameter(identityVerificationService, "identityVerificationService");
        if (!identityVerificationService.c()) {
            d.f8065d.getClass();
            Intrinsics.checkNotNullParameter(onesignalId, "onesignalId");
            return new d("onesignal_id", onesignalId, null);
        }
        boolean zB = identityVerificationService.b();
        Intrinsics.checkNotNullParameter(op, "op");
        Intrinsics.checkNotNullParameter(onesignalId, "onesignalId");
        Intrinsics.checkNotNullParameter(jwtTokenStore, "jwtTokenStore");
        if (!zB) {
            d.f8065d.getClass();
            Intrinsics.checkNotNullParameter(onesignalId, "onesignalId");
            return new d("onesignal_id", onesignalId, null);
        }
        String externalId = op.getExternalId();
        if (externalId != null) {
            return new d("external_id", externalId, jwtTokenStore.b(externalId));
        }
        S9.a.c("IV active but op has null externalId; falling back to onesignal_id", null);
        d.f8065d.getClass();
        Intrinsics.checkNotNullParameter(onesignalId, "onesignalId");
        return new d("onesignal_id", onesignalId, null);
    }

    @Nullable
    public static final String b(@NotNull E9.e op, @NotNull Qb.c jwtTokenStore, @NotNull p327u9.d identityVerificationService) {
        String externalId;
        Intrinsics.checkNotNullParameter(op, "op");
        Intrinsics.checkNotNullParameter(jwtTokenStore, "jwtTokenStore");
        Intrinsics.checkNotNullParameter(identityVerificationService, "identityVerificationService");
        if (!identityVerificationService.c()) {
            return null;
        }
        boolean zB = identityVerificationService.b();
        Intrinsics.checkNotNullParameter(op, "op");
        Intrinsics.checkNotNullParameter(jwtTokenStore, "jwtTokenStore");
        if (zB && (externalId = op.getExternalId()) != null) {
            return jwtTokenStore.b(externalId);
        }
        return null;
    }
}
