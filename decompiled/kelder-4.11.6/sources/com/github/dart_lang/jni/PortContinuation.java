package com.github.dart_lang.jni;

import I4.f;
import I4.k;
import c5.E;
import j5.d;
import j5.e;

/* loaded from: classes.dex */
public class PortContinuation<T> implements f {
    private final long port;

    static {
        System.loadLibrary("dartjni");
    }

    public PortContinuation(long j) {
        this.port = j;
    }

    private native void _resumeWith(long j, Object obj);

    @Override // I4.f
    public k getContext() {
        e eVar = E.f6563a;
        return d.f10381U;
    }

    @Override // I4.f
    public void resumeWith(Object obj) {
        _resumeWith(this.port, obj);
    }
}
