package com.google.protobuf;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.Serializable;

/* loaded from: classes.dex */
public enum a1 {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING),
    BYTE_STRING(AbstractC1236k.f8359T),
    ENUM(null),
    MESSAGE(null);

    a1(Serializable serializable) {
    }
}
