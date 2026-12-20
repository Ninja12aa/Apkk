package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public interface RemoteModelFileMover {
    @NonNull
    File getModelFileDestination();

    File moveAllFilesFromPrivateTempToPrivateDestination(@NonNull File file);
}
