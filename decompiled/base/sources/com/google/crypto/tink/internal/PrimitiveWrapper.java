package com.google.crypto.tink.internal;

import com.google.crypto.tink.internal.KeysetHandleInterface;

/* loaded from: classes.dex */
public interface PrimitiveWrapper {

    /* loaded from: classes.dex */
    public interface PrimitiveFactory {
        Object create(KeysetHandleInterface.Entry entry);
    }

    Class getInputPrimitiveClass();

    Class getPrimitiveClass();

    Object wrap(KeysetHandleInterface keysetHandleInterface, MonitoringAnnotations monitoringAnnotations, PrimitiveFactory primitiveFactory);
}
