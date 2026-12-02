package com.google.crypto.tink.internal;

/* loaded from: classes2.dex */
public interface PrimitiveWrapper {
    Class getInputPrimitiveClass();

    Class getPrimitiveClass();

    Object wrap(PrimitiveSet primitiveSet);
}
