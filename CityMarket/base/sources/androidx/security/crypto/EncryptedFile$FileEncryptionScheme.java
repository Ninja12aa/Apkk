package androidx.security.crypto;

import V6.h;
import com.google.crypto.tink.KeyTemplate;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public enum EncryptedFile$FileEncryptionScheme {
    AES256_GCM_HKDF_4KB("AES256_GCM_HKDF_4KB");

    private final String mKeyTemplateName;

    EncryptedFile$FileEncryptionScheme(String str) {
        this.mKeyTemplateName = str;
    }

    public KeyTemplate getKeyTemplate() {
        return h.a(this.mKeyTemplateName);
    }
}
