package io.sentry.protocol.profiling;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements T {

    /* renamed from: H, reason: collision with root package name */
    public List f10161H = new ArrayList();

    /* renamed from: L, reason: collision with root package name */
    public List f10162L = new ArrayList();

    /* renamed from: M, reason: collision with root package name */
    public List f10163M = new ArrayList();

    /* renamed from: Q, reason: collision with root package name */
    public Map f10164Q = new HashMap();

    /* renamed from: X, reason: collision with root package name */
    public ConcurrentHashMap f10165X;

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("samples").v(iLogger, this.f10161H);
        objectWriter.H("stacks").v(iLogger, this.f10162L);
        objectWriter.H("frames").v(iLogger, this.f10163M);
        objectWriter.H("thread_metadata").v(iLogger, this.f10164Q);
        ConcurrentHashMap concurrentHashMap = this.f10165X;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                objectWriter.H(k6).v(iLogger, this.f10165X.get(k6));
            }
        }
        objectWriter.f();
    }
}
