package com.google.crypto.tink.internal;

/* loaded from: classes.dex */
public final class RegistryConfiguration extends InternalConfiguration {
    private static final RegistryConfiguration CONFIG = new RegistryConfiguration();

    public static RegistryConfiguration get() {
        return CONFIG;
    }

    private RegistryConfiguration() {
    }

    @Override // com.google.crypto.tink.internal.InternalConfiguration
    public Object wrap(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, Class cls) {
        return MutablePrimitiveRegistry.globalInstance().wrap(keysetHandleInterface, monitoringAnnotations, cls);
    }
}
