package com.google.android.datatransport.runtime.scheduling.persistence;

import androidx.annotation.WorkerThread;
import java.io.Closeable;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@WorkerThread
/* loaded from: classes.dex */
public interface EventStore extends Closeable {
    h c0(com.google.android.datatransport.runtime.k kVar, com.google.android.datatransport.runtime.f fVar);

    int e();

    void g(Iterable iterable);

    long h0(com.google.android.datatransport.runtime.k kVar);

    boolean k0(com.google.android.datatransport.runtime.k kVar);

    void l0(Iterable iterable);

    Iterable q(com.google.android.datatransport.runtime.k kVar);

    void t(com.google.android.datatransport.runtime.k kVar, long j6);

    Iterable w();
}
