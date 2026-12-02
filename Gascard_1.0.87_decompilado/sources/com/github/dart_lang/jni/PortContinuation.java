package com.github.dart_lang.jni;

import P5.E;
import W5.f;
import v5.e;
import v5.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class PortContinuation<T> implements e {
    private final long port;

    static {
        System.loadLibrary("dartjni");
    }

    public PortContinuation(long j) {
        this.port = j;
    }

    private native void _resumeWith(long j, Object obj);

    @Override // v5.e
    public j getContext() {
        f fVar = E.f3751a;
        return W5.e.f5007M;
    }

    @Override // v5.e
    public void resumeWith(Object obj) {
        _resumeWith(this.port, obj);
    }
}
