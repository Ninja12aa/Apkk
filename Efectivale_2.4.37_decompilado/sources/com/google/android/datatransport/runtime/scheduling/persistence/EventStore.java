package com.google.android.datatransport.runtime.scheduling.persistence;

import androidx.annotation.WorkerThread;
import java.io.Closeable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
