package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyStatus;

/* loaded from: classes.dex */
public interface KeysetHandleInterface {

    /* loaded from: classes.dex */
    public interface Entry {
        int getId();

        Key getKey();

        KeyStatus getStatus();
    }

    Entry getAt(int i);

    Entry getPrimary();

    int size();
}
