package com.huawei.agconnect.config.impl;

import android.text.TextUtils;
import android.util.Log;
import com.huawei.agconnect.config.IDecrypt;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class DecryptLocalResource implements IDecrypt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SecretKeySpec f22491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AesParam f22492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22493c = false;

    public DecryptLocalResource(AesParam aesParam) {
        this.f22492b = aesParam;
    }

    public final String a(String str) {
        StringBuilder sb2;
        if (!this.f22493c) {
            try {
                this.f22491a = Keys.a(this.f22492b);
            } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e10) {
                Log.e("AGC_LocalResource", "Exception when reading the 'K&I' for 'Config'. error is " + e10.getMessage());
                this.f22491a = null;
            }
            this.f22493c = true;
        }
        if (this.f22491a == null || TextUtils.isEmpty(str)) {
            sb2 = new StringBuilder("decrypt exception: secretKey = ");
            sb2.append(this.f22491a);
            sb2.append("raw = ");
        } else {
            try {
                return new String(Keys.c(this.f22491a, Hex.a(str)), "UTF-8");
            } catch (UnsupportedEncodingException | IllegalArgumentException | GeneralSecurityException e11) {
                sb2 = new StringBuilder("decrypt exception:");
                str = e11.getMessage();
            }
        }
        sb2.append(str);
        Log.e("AGC_LocalResource", sb2.toString());
        return null;
    }
}
