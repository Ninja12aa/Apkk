package com.google.crypto.tink.daead;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.util.Bytes;

/* loaded from: classes.dex */
public abstract class DeterministicAeadKey extends Key {
    public abstract Bytes getOutputPrefix();
}
