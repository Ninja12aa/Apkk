package com.google.crypto.tink;

/* loaded from: classes2.dex */
public abstract class InsecureSecretKeyAccess {
    public static SecretKeyAccess get() {
        return SecretKeyAccess.instance();
    }
}
