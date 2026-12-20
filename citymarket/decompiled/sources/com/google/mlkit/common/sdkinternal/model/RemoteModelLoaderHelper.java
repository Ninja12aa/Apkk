package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.nio.MappedByteBuffer;

@KeepForSdk
/* loaded from: classes2.dex */
public interface RemoteModelLoaderHelper {
    @RecentlyNonNull
    @KeepForSdk
    MappedByteBuffer loadModelAtPath(@RecentlyNonNull String str);
}
