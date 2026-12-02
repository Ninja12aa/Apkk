package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public interface StatusExceptionMapper {
    @NonNull
    Exception getException(@NonNull Status status);
}
