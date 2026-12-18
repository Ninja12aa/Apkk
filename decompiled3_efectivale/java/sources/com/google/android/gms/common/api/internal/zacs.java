package com.google.android.gms.common.api.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Set;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@WorkerThread
/* loaded from: classes.dex */
public interface zacs {
    void b(ConnectionResult connectionResult);

    void c(IAccountAccessor iAccountAccessor, Set set);
}
