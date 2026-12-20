package p123hc;

import com.usdk_nimbusds.jose.Payload;
import java.io.Serializable;
import java.text.ParseException;
import p107gc.b5;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Payload f28711a = null;

    public static b5[] a(String str) throws ParseException {
        String strTrim = str.trim();
        int iIndexOf = strTrim.indexOf(".");
        if (iIndexOf == -1) {
            throw new ParseException("Invalid serialized unsecured/JWS/JWE object: Missing part delimiters", 0);
        }
        int i10 = iIndexOf + 1;
        int iIndexOf2 = strTrim.indexOf(".", i10);
        if (iIndexOf2 == -1) {
            throw new ParseException("Invalid serialized unsecured/JWS/JWE object: Missing second delimiter", 0);
        }
        int i11 = iIndexOf2 + 1;
        int iIndexOf3 = strTrim.indexOf(".", i11);
        if (iIndexOf3 == -1) {
            return new b5[]{new b5(strTrim.substring(0, iIndexOf)), new b5(strTrim.substring(i10, iIndexOf2)), new b5(strTrim.substring(i11))};
        }
        int i12 = iIndexOf3 + 1;
        int iIndexOf4 = strTrim.indexOf(".", i12);
        if (iIndexOf4 == -1) {
            throw new ParseException("Invalid serialized JWE object: Missing fourth delimiter", 0);
        }
        if (iIndexOf4 == -1 || strTrim.indexOf(".", iIndexOf4 + 1) == -1) {
            return new b5[]{new b5(strTrim.substring(0, iIndexOf)), new b5(strTrim.substring(i10, iIndexOf2)), new b5(strTrim.substring(i11, iIndexOf3)), new b5(strTrim.substring(i12, iIndexOf4)), new b5(strTrim.substring(iIndexOf4 + 1))};
        }
        throw new ParseException("Invalid serialized unsecured/JWS/JWE object: Too many part delimiters", 0);
    }
}
