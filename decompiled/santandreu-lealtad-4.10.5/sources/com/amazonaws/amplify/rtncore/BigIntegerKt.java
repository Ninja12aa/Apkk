package com.amazonaws.amplify.rtncore;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.react.bridge.ReadableMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BigInteger.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"parseBigInteger", "Ljava/math/BigInteger;", SDKConstants.PARAM_KEY, "", "payload", "Lcom/facebook/react/bridge/ReadableMap;", "aws-amplify_react-native_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class BigIntegerKt {
    public static final java.math.BigInteger parseBigInteger(String key, ReadableMap payload) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(payload, "payload");
        String string = payload.getString(key);
        if (string == null) {
            throw new IllegalArgumentException("Payload is missing " + key);
        }
        return new java.math.BigInteger(string, 16);
    }
}
