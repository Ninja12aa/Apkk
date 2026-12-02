package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public interface ConnectionCallbacks {
    void onConnected(@Nullable Bundle bundle);

    void onConnectionSuspended(int i);
}
