package com.pairip.licensecheck;

import android.os.Bundle;
import android.util.Base64;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class LicenseResponseHelper {
    private static final String KEY_FACTORY_ALGORITHM = "RSA";
    private static final String PAYLOAD_LICENSE_DATA = "LICENSE_DATA";
    private static final String PAYLOAD_PACKAGE_NAME = "packageName";
    private static final String PAYLOAD_REPEATED_CHECK_DURATION_TO_RETRY_MILLIS = "repeatedCheckDurationToRetryMillis";
    private static final String PAYLOAD_REPEATED_CHECK_TIME_TO_RETRY_MILLIS = "repeatedCheckTimeToRetryMillis";
    private static final String SIGNATURE_ALGORITHM = "SHA256withRSA";
    private static final Charset UTF_8 = Charset.forName("UTF-8");

    private LicenseResponseHelper() {
    }

    private static JSONObject base64ToJson(String str) throws LicenseCheckException {
        try {
            return new JSONObject(new String(Base64.decode(str, 8), UTF_8));
        } catch (IllegalArgumentException | JSONException e10) {
            throw new LicenseCheckException("Invalid response", e10);
        }
    }

    private static String[] getJwsPartsForLicenseData(Bundle bundle) throws LicenseCheckException {
        String string = bundle.getString(PAYLOAD_LICENSE_DATA);
        if (string == null) {
            throw new LicenseCheckException("Invalid response");
        }
        String[] strArrSplit = string.split("\\.", -1);
        if (strArrSplit.length == 3) {
            return strArrSplit;
        }
        throw new LicenseCheckException("Invalid response");
    }

    private static PublicKey getPublicKey() throws LicenseCheckException {
        try {
            return KeyFactory.getInstance(KEY_FACTORY_ALGORITHM).generatePublic(new X509EncodedKeySpec(Base64.decode(LicenseClient.getLicensePubKey(), 0)));
        } catch (IllegalArgumentException e10) {
            throw new LicenseCheckException("Could not decode public key", e10);
        } catch (NoSuchAlgorithmException e11) {
            throw new LicenseCheckException(String.format("%s algorithm not found on device", KEY_FACTORY_ALGORITHM), e11);
        } catch (InvalidKeySpecException e12) {
            throw new LicenseCheckException("Could not create key specification from the public key", e12);
        }
    }

    public static RepeatedCheckMetadata getRepeatedCheckMetadata(Bundle bundle) throws LicenseCheckException {
        try {
            JSONObject jSONObjectBase64ToJson = base64ToJson(getJwsPartsForLicenseData(bundle)[1]);
            if (jSONObjectBase64ToJson.has(PAYLOAD_REPEATED_CHECK_DURATION_TO_RETRY_MILLIS) && jSONObjectBase64ToJson.has(PAYLOAD_REPEATED_CHECK_TIME_TO_RETRY_MILLIS)) {
                return new RepeatedCheckMetadata(jSONObjectBase64ToJson.getLong(PAYLOAD_REPEATED_CHECK_DURATION_TO_RETRY_MILLIS), jSONObjectBase64ToJson.getLong(PAYLOAD_REPEATED_CHECK_TIME_TO_RETRY_MILLIS));
            }
            return null;
        } catch (IllegalArgumentException e10) {
            throw new LicenseCheckException("Invalid repeated check payload", e10);
        } catch (JSONException e11) {
            throw new LicenseCheckException("Could not decode json", e11);
        }
    }

    public static void validateResponse(Bundle bundle, String str) throws LicenseCheckException {
        try {
            String[] jwsPartsForLicenseData = getJwsPartsForLicenseData(bundle);
            JSONObject jSONObjectBase64ToJson = base64ToJson(jwsPartsForLicenseData[0]);
            JSONObject jSONObjectBase64ToJson2 = base64ToJson(jwsPartsForLicenseData[1]);
            String str2 = jwsPartsForLicenseData[2];
            String str3 = jwsPartsForLicenseData[0] + "." + jwsPartsForLicenseData[1];
            if (!jSONObjectBase64ToJson.getString("alg").equals("RS256")) {
                throw new LicenseCheckException("Response must be signed with RS256 algorithm.");
            }
            verifySignature(str3, str2, SIGNATURE_ALGORITHM, getPublicKey());
            if (!jSONObjectBase64ToJson2.getString(PAYLOAD_PACKAGE_NAME).equals(str)) {
                throw new LicenseCheckException("Package name doesn't match.");
            }
        } catch (JSONException e10) {
            throw new LicenseCheckException("Could not decode json", e10);
        }
    }

    private static void verifySignature(String str, String str2, String str3, PublicKey publicKey) throws LicenseCheckException {
        try {
            Signature signature = Signature.getInstance(str3);
            signature.initVerify(publicKey);
            signature.update(str.getBytes(UTF_8));
            if (signature.verify(Base64.decode(str2, 8))) {
            } else {
                throw new LicenseCheckException("Signature verification failed.");
            }
        } catch (IllegalArgumentException e10) {
            throw new LicenseCheckException("Could not base64 decode returned signature", e10);
        } catch (InvalidKeyException e11) {
            throw new LicenseCheckException("Could not sign data with the public key", e11);
        } catch (NoSuchAlgorithmException e12) {
            throw new LicenseCheckException(String.format("Could not find %s algorithm on the device", str3), e12);
        } catch (SignatureException e13) {
            throw new LicenseCheckException("Could not parse returned signature.", e13);
        }
    }
}
