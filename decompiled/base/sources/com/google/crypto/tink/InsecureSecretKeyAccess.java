package com.google.crypto.tink;

/* loaded from: classes.dex */
public abstract class InsecureSecretKeyAccess {
    public static SecretKeyAccess get() {
        return SecretKeyAccess.instance();
    }
}
