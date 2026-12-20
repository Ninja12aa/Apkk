package com.appsflyer.internal;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class AFd1vSDK implements AFd1wSDK {

    @NotNull
    private final AFc1cSDK getRevenue;

    public AFd1vSDK(@NotNull AFc1cSDK aFc1cSDK) {
        Intrinsics.checkNotNullParameter(aFc1cSDK, "");
        this.getRevenue = aFc1cSDK;
    }

    @Override // com.appsflyer.internal.AFd1wSDK
    public final void AFAdRevenueData(@NotNull byte[] bArr, @Nullable Map<String, String> map, int i10) {
        Intrinsics.checkNotNullParameter(bArr, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        if (new AFd1qSDK(bArr, map, 2000).AFAdRevenueData()) {
            this.getRevenue.AFAdRevenueData();
        }
    }
}
