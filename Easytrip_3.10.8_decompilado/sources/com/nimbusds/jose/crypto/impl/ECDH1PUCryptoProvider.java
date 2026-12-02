package com.nimbusds.jose.crypto.impl;

import com.nimbusds.jose.EncryptionMethod;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWEAlgorithm;
import com.nimbusds.jose.JWECryptoParts;
import com.nimbusds.jose.JWEHeader;
import com.nimbusds.jose.crypto.impl.ECDH;
import com.nimbusds.jose.jca.JWEJCAContext;
import com.nimbusds.jose.jwk.Curve;
import com.nimbusds.jose.util.Base64URL;
import j$.util.DesugarCollections;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.crypto.SecretKey;

/* loaded from: classes5.dex */
public abstract class ECDH1PUCryptoProvider extends BaseJWEProvider {
    public static final Set<JWEAlgorithm> SUPPORTED_ALGORITHMS;
    public static final Set<EncryptionMethod> SUPPORTED_ENCRYPTION_METHODS = ContentCryptoProvider.SUPPORTED_ENCRYPTION_METHODS;
    private final ConcatKDF concatKDF;
    private final Curve curve;

    public abstract Set<Curve> supportedEllipticCurves();

    @Override // com.nimbusds.jose.crypto.impl.BaseJWEProvider, com.nimbusds.jose.jca.JCAAware
    public /* bridge */ /* synthetic */ JWEJCAContext getJCAContext() {
        return super.getJCAContext();
    }

    @Override // com.nimbusds.jose.crypto.impl.BaseJWEProvider, com.nimbusds.jose.JWEProvider
    public /* bridge */ /* synthetic */ Set supportedEncryptionMethods() {
        return super.supportedEncryptionMethods();
    }

    @Override // com.nimbusds.jose.crypto.impl.BaseJWEProvider, com.nimbusds.jose.JWEProvider
    public /* bridge */ /* synthetic */ Set supportedJWEAlgorithms() {
        return super.supportedJWEAlgorithms();
    }

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(JWEAlgorithm.ECDH_1PU);
        linkedHashSet.add(JWEAlgorithm.ECDH_1PU_A128KW);
        linkedHashSet.add(JWEAlgorithm.ECDH_1PU_A192KW);
        linkedHashSet.add(JWEAlgorithm.ECDH_1PU_A256KW);
        SUPPORTED_ALGORITHMS = DesugarCollections.unmodifiableSet(linkedHashSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ECDH1PUCryptoProvider(Curve curve) throws JOSEException {
        super(SUPPORTED_ALGORITHMS, ContentCryptoProvider.SUPPORTED_ENCRYPTION_METHODS);
        Curve curve2 = curve != null ? curve : new Curve("unknown");
        if (!supportedEllipticCurves().contains(curve)) {
            throw new JOSEException(AlgorithmSupportMessage.unsupportedEllipticCurve(curve2, supportedEllipticCurves()));
        }
        this.curve = curve;
        this.concatKDF = new ConcatKDF("SHA-256");
    }

    protected ConcatKDF getConcatKDF() {
        return this.concatKDF;
    }

    public Curve getCurve() {
        return this.curve;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public JWECryptoParts encryptWithZ(JWEHeader jWEHeader, SecretKey secretKey, byte[] bArr, SecretKey secretKey2) throws JOSEException {
        ECDH.AlgorithmMode resolveAlgorithmMode = ECDH1PU.resolveAlgorithmMode(jWEHeader.getAlgorithm());
        EncryptionMethod encryptionMethod = jWEHeader.getEncryptionMethod();
        if (resolveAlgorithmMode.equals(ECDH.AlgorithmMode.DIRECT)) {
            getConcatKDF().getJCAContext().setProvider(getJCAContext().getMACProvider());
            return ContentCryptoProvider.encrypt(jWEHeader, bArr, ECDH1PU.deriveSharedKey(jWEHeader, secretKey, getConcatKDF()), null, getJCAContext());
        }
        if (resolveAlgorithmMode.equals(ECDH.AlgorithmMode.KW)) {
            if (!EncryptionMethod.Family.AES_CBC_HMAC_SHA.contains(encryptionMethod)) {
                throw new JOSEException(AlgorithmSupportMessage.unsupportedEncryptionMethod(jWEHeader.getEncryptionMethod(), EncryptionMethod.Family.AES_CBC_HMAC_SHA));
            }
            if (secretKey2 == null) {
                secretKey2 = ContentCryptoProvider.generateCEK(encryptionMethod, getJCAContext().getSecureRandom());
            }
            JWECryptoParts encrypt = ContentCryptoProvider.encrypt(jWEHeader, bArr, secretKey2, null, getJCAContext());
            return new JWECryptoParts(jWEHeader, Base64URL.encode(AESKW.wrapCEK(secretKey2, ECDH1PU.deriveSharedKey(jWEHeader, secretKey, encrypt.getAuthenticationTag(), getConcatKDF()), getJCAContext().getKeyEncryptionProvider())), encrypt.getInitializationVector(), encrypt.getCipherText(), encrypt.getAuthenticationTag());
        }
        throw new JOSEException("Unexpected JWE ECDH algorithm mode: " + resolveAlgorithmMode);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public byte[] decryptWithZ(JWEHeader jWEHeader, SecretKey secretKey, Base64URL base64URL, Base64URL base64URL2, Base64URL base64URL3, Base64URL base64URL4) throws JOSEException {
        SecretKey unwrapCEK;
        ECDH.AlgorithmMode resolveAlgorithmMode = ECDH1PU.resolveAlgorithmMode(jWEHeader.getAlgorithm());
        getConcatKDF().getJCAContext().setProvider(getJCAContext().getMACProvider());
        JWEHeader build = new JWEHeader.Builder(jWEHeader).iv(base64URL2).authTag(base64URL4).build();
        if (resolveAlgorithmMode.equals(ECDH.AlgorithmMode.DIRECT)) {
            unwrapCEK = ECDH1PU.deriveSharedKey(build, secretKey, getConcatKDF());
        } else {
            if (!resolveAlgorithmMode.equals(ECDH.AlgorithmMode.KW)) {
                throw new JOSEException("Unexpected JWE ECDH algorithm mode: " + resolveAlgorithmMode);
            }
            if (base64URL == null) {
                throw new JOSEException("Missing JWE encrypted key");
            }
            unwrapCEK = AESKW.unwrapCEK(ECDH1PU.deriveSharedKey(build, secretKey, base64URL4, getConcatKDF()), base64URL.decode(), getJCAContext().getKeyEncryptionProvider());
        }
        return ContentCryptoProvider.decrypt(jWEHeader, null, base64URL2, base64URL3, base64URL4, unwrapCEK, getJCAContext());
    }
}
