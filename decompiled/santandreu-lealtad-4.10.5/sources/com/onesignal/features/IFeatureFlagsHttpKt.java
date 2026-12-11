package com.onesignal.features;

import kotlin.Metadata;

/* compiled from: IFeatureFlagsHttp.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"HTTP_CLIENT_ERROR_STATUS_MAX_EXCLUSIVE", "", "HTTP_CLIENT_ERROR_STATUS_MIN", "isHttpClientErrorStatus", "", "statusCode", "kmp_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class IFeatureFlagsHttpKt {
    public static final int HTTP_CLIENT_ERROR_STATUS_MAX_EXCLUSIVE = 500;
    public static final int HTTP_CLIENT_ERROR_STATUS_MIN = 400;

    public static final boolean isHttpClientErrorStatus(int i) {
        return 400 <= i && i < 500;
    }
}
