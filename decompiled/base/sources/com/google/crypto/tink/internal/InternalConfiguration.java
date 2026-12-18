package com.google.crypto.tink.internal;

import com.google.crypto.tink.Configuration;

/* loaded from: classes.dex */
public abstract class InternalConfiguration extends Configuration {
    public abstract Object wrap(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, Class cls);
}
