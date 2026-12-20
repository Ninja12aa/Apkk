package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.ModelInfo;

@KeepForSdk
/* loaded from: classes2.dex */
public interface ModelInfoRetrieverInterop {
    @RecentlyNullable
    @KeepForSdk
    ModelInfo retrieveRemoteModelInfo(@RecentlyNonNull RemoteModel remoteModel);
}
