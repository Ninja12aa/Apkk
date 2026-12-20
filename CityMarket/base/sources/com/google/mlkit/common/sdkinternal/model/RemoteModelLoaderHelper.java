package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.NonNull;
import java.nio.MappedByteBuffer;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public interface RemoteModelLoaderHelper {
    @NonNull
    MappedByteBuffer loadModelAtPath(@NonNull String str);
}
