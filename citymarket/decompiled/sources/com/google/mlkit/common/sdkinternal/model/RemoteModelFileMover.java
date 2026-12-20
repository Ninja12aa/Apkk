package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.io.File;

@KeepForSdk
/* loaded from: classes2.dex */
public interface RemoteModelFileMover {
    @RecentlyNonNull
    @KeepForSdk
    File getModelFileDestination();

    @RecentlyNullable
    @KeepForSdk
    File moveAllFilesFromPrivateTempToPrivateDestination(@RecentlyNonNull File file);
}
