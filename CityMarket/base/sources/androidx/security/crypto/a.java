package androidx.security.crypto;

import android.security.keystore.KeyGenParameterSpec;

/* JADX INFO: compiled from: MasterKeys.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f15967a;

    static {
        new KeyGenParameterSpec.Builder("_androidx_security_master_key_", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build();
        f15967a = new Object();
    }

    private a() {
    }
}
