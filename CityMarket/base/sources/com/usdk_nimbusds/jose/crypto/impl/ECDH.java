package com.usdk_nimbusds.jose.crypto.impl;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import javax.crypto.KeyAgreement;
import javax.crypto.spec.SecretKeySpec;
import p107gc.C2757j2;
import p107gc.C2827v1;
import p107gc.C2852z2;

/* JADX INFO: loaded from: classes3.dex */
public final class ECDH {

    public enum AlgorithmMode {
        DIRECT,
        KW
    }

    public static AlgorithmMode a(C2757j2 c2757j2) throws C2827v1 {
        if (c2757j2.equals(C2757j2.f28285j)) {
            return AlgorithmMode.DIRECT;
        }
        if (c2757j2.equals(C2757j2.f28286k) || c2757j2.equals(C2757j2.f28287l) || c2757j2.equals(C2757j2.f28288m)) {
            return AlgorithmMode.KW;
        }
        throw new C2827v1(C2852z2.e(c2757j2, a.f26367d));
    }

    public static SecretKeySpec b(ECPublicKey eCPublicKey, ECPrivateKey eCPrivateKey, Provider provider) throws C2827v1 {
        try {
            KeyAgreement keyAgreement = provider != null ? KeyAgreement.getInstance("ECDH", provider) : KeyAgreement.getInstance("ECDH");
            try {
                keyAgreement.init(eCPrivateKey);
                keyAgreement.doPhase(eCPublicKey, true);
                return new SecretKeySpec(keyAgreement.generateSecret(), "AES");
            } catch (InvalidKeyException e10) {
                throw new C2827v1("Invalid key for ECDH key agreement: " + e10.getMessage(), e10);
            }
        } catch (NoSuchAlgorithmException e11) {
            throw new C2827v1("Couldn't get an ECDH key agreement instance: " + e11.getMessage(), e11);
        }
    }
}
