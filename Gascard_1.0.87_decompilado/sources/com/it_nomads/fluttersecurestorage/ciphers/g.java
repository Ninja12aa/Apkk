package com.it_nomads.fluttersecurestorage.ciphers;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g extends C1567k {
    @Override // q2.C1567k
    public final String o() {
        return "VGhpcyBpcyB0aGUga2V5IGZvcihBIHNlY3XyZZBzdG9yYWdlIEFFUyBLZXkK";
    }

    @Override // q2.C1567k
    public final Cipher p() {
        return Cipher.getInstance("AES/GCM/NoPadding");
    }

    @Override // q2.C1567k
    public final int q() {
        return 12;
    }

    @Override // q2.C1567k
    public final AlgorithmParameterSpec s(byte[] bArr) {
        return new GCMParameterSpec(RecognitionOptions.ITF, bArr);
    }
}
