package androidx.datastore.preferences.protobuf;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.Serializable;

/* loaded from: classes.dex */
public enum u0 {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING),
    BYTE_STRING(AbstractC0626i.f5737T),
    ENUM(null),
    MESSAGE(null);

    u0(Serializable serializable) {
    }
}
