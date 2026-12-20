package com.huawei.agconnect.config.impl;

import android.text.TextUtils;
import android.util.Log;
import com.huawei.agconnect.config.ConfigReader;
import com.huawei.agconnect.config.IDecrypt;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class DecryptExclamationMark implements IDecrypt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConfigReader f22488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SecretKeySpec f22489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22490c = false;

    public DecryptExclamationMark(ConfigReader configReader) {
        this.f22488a = configReader;
    }

    public static String a(String str) {
        try {
            Matcher matcher = Pattern.compile("^\\[!([A-Fa-f0-9]*)]").matcher(str);
            return matcher.find() ? matcher.group(1) : "";
        } catch (IllegalStateException | IndexOutOfBoundsException unused) {
            Log.e("AGC_Mark", "getRawString exception");
            return "";
        }
    }

    public static boolean b(String str) {
        return !TextUtils.isEmpty(str) && Pattern.matches("^\\[!([A-Fa-f0-9]*)]", str);
    }

    public final String c(String str) {
        String str2;
        if (!this.f22490c) {
            ConfigReader configReader = this.f22488a;
            try {
                this.f22489b = Keys.a(new AesParam(configReader.getString("/code/code1", null), configReader.getString("/code/code2", null), configReader.getString("/code/code3", null), configReader.getString("/code/code4", null), "PBKDF2WithHmacSHA1", 10000));
            } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException unused) {
                Log.e("AGC_Mark", "Exception when reading the 'K&I' for 'Config'.");
                this.f22489b = null;
            }
            this.f22490c = true;
        }
        if (this.f22489b == null) {
            str2 = "mKey is null, return default value";
        } else {
            if (!b(str)) {
                return null;
            }
            try {
                return new String(Keys.c(this.f22489b, Hex.a(a(str))), "UTF-8");
            } catch (UnsupportedEncodingException | IllegalArgumentException | GeneralSecurityException unused2) {
                str2 = "UnsupportedEncodingException||GeneralSecurityException||IllegalArgumentException";
            }
        }
        Log.e("AGC_Mark", str2);
        return null;
    }
}
