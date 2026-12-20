package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.common.model.RemoteModel;
import java.util.Set;

@KeepForSdk
/* loaded from: classes2.dex */
public interface RemoteModelManagerInterface<RemoteT extends RemoteModel> {
    @RecentlyNonNull
    @KeepForSdk
    Task<Void> deleteDownloadedModel(@RecentlyNonNull RemoteT remotet);

    @RecentlyNonNull
    @KeepForSdk
    Task<Void> download(@RecentlyNonNull RemoteT remotet, @RecentlyNonNull DownloadConditions downloadConditions);

    @RecentlyNonNull
    @KeepForSdk
    Task<Set<RemoteT>> getDownloadedModels();

    @RecentlyNonNull
    @KeepForSdk
    Task<Boolean> isModelDownloaded(@RecentlyNonNull RemoteT remotet);
}
