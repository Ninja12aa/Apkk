package com.huawei.wisesecurity.ucs_credential;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.mlsdk.common.MLApplicationSetting;
import com.huawei.wisesecurity.ucs.common.exception.UcsErrorCode;
import com.huawei.wisesecurity.ucs.common.exception.UcsException;
import com.huawei.wisesecurity.ucs.common.log.LogUcs;
import com.huawei.wisesecurity.ucs.common.utils.SpUtil;
import com.huawei.wisesecurity.ucs.common.utils.StringUtil;
import com.huawei.wisesecurity.ucs.credential.Credential;
import com.huawei.wisesecurity.ucs.credential.CredentialClient;
import com.huawei.wisesecurity.ucs.credential.entity.ErrorBody;
import com.huawei.wisesecurity.ucs.credential.entity.UcsKeyStoreProvider;
import com.huawei.wisesecurity.ucs.credential.nativelib.UcsLib;
import com.huawei.wisesecurity.ucs.credential.outer.NetworkCapability;
import com.huawei.wisesecurity.ucs.credential.outer.NetworkResponse;
import java.nio.charset.StandardCharsets;
import java.security.cert.Certificate;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class a0 extends b {
    public a0(CredentialClient credentialClient, Context context, NetworkCapability networkCapability) throws UcsException {
        super(credentialClient, context, networkCapability);
    }

    @Override // com.huawei.wisesecurity.ucs_credential.b
    public Credential a(String str) throws UcsException {
        try {
            if (Integer.parseInt(new JSONObject(str).getString("expire")) == 0) {
                return this.g.genCredentialFromString(str);
            }
            throw new UcsException(1017L, "unenable expire.");
        } catch (NumberFormatException e) {
            StringBuilder a = f.a("parse TSMS resp expire error : ");
            a.append(e.getMessage());
            throw new UcsException(2001L, a.toString());
        } catch (JSONException e2) {
            StringBuilder a2 = f.a("parse TSMS resp get json error : ");
            a2.append(e2.getMessage());
            throw new UcsException(UcsErrorCode.JSON_ERROR, a2.toString());
        }
    }

    @Override // com.huawei.wisesecurity.ucs_credential.b
    public Credential a(String str, String str2, String str3, String str4, d dVar) throws UcsException {
        try {
            LogUcs.i("KeyStoreHandler", "applyCredential use KeyStoreHandler.", new Object[0]);
            return a(str, str2, str3, str4);
        } catch (Throwable th) {
            StringBuilder a = f.a("applyCredential use KeyStoreHandler get exception: ");
            a.append(th.getMessage());
            LogUcs.e("KeyStoreHandler", a.toString(), new Object[0]);
            return dVar.a(0, str, str2, str3, str4, dVar);
        }
    }

    @Override // com.huawei.wisesecurity.ucs_credential.b
    public String a(NetworkResponse networkResponse) throws UcsException {
        boolean isSuccessful = networkResponse.isSuccessful();
        String body = networkResponse.getBody();
        if (isSuccessful) {
            return body;
        }
        ErrorBody fromString = ErrorBody.fromString(body);
        StringBuilder a = f.a("tsms service error, ");
        a.append(fromString.getErrorMessage());
        String sb = a.toString();
        LogUcs.e("KeyStoreHandler", sb, new Object[0]);
        if (b.b(fromString.getErrorCode())) {
            d0.b(this.b);
            LogUcs.i("KeyStoreHandler", "turn off android keystore CertificateChain", new Object[0]);
        }
        throw new UcsException(1024L, sb);
    }

    @Override // com.huawei.wisesecurity.ucs_credential.b
    public void a() throws UcsException {
        Context context = this.b;
        if (!d0.a() || SpUtil.getInt("ucs_keystore_sp_key_t", -1, context) == 0) {
            throw h.a("KeyStoreHandler", "keyStoreCertificateChain is off. not support keyStore RSA.", new Object[0], 1022L, "keyStoreCertificateChain is off. not support keyStore RSA.");
        }
    }

    @Override // com.huawei.wisesecurity.ucs_credential.b
    public String b() throws UcsException {
        String str;
        if (p0.a == null) {
            p0.b.a((UcsKeyStoreProvider) null);
        }
        p0 p0Var = p0.b;
        p0Var.a("ucs_alias_rootKey");
        Certificate[] b = p0Var.b("ucs_alias_rootKey");
        if (!c0.a(b)) {
            String jVar = new j("PS256", b, "AndroidKS").toString();
            List<String> pkgNameCertFP = UcsLib.getPkgNameCertFP(this.b);
            String str2 = this.e;
            String str3 = this.d;
            String str4 = pkgNameCertFP.get(0);
            String str5 = pkgNameCertFP.get(1);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("alg", 2);
                jSONObject.put("kekAlg", 1);
                jSONObject.put(MLApplicationSetting.BundleKeyConstants.AppInfo.PACKAGE_NAME, str2);
                jSONObject.put("appId", str3);
                jSONObject.put("akskVersion", 1);
                jSONObject.put("appPkgName", str4);
                jSONObject.put("appCertFP", str5);
                str = StringUtil.base64EncodeToString(jSONObject.toString().getBytes(StandardCharsets.UTF_8), 10);
            } catch (UcsException | JSONException e) {
                LogUcs.e("CredentialJws", "generate payload exception: {0}", e.getMessage());
                str = "";
            }
            if (!TextUtils.isEmpty(jVar) && !TextUtils.isEmpty(str)) {
                String base64EncodeToString = StringUtil.base64EncodeToString(p0Var.a("ucs_alias_rootKey", jVar + "." + str), 10);
                if (!TextUtils.isEmpty(jVar) && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(base64EncodeToString)) {
                    StringBuilder sb = new StringBuilder();
                    if (!TextUtils.isEmpty(jVar) && !TextUtils.isEmpty(str)) {
                        sb.append(jVar + "." + str);
                        sb.append(".");
                        sb.append(base64EncodeToString);
                        return sb.toString();
                    }
                    throw new UcsException(1006L, "Get signStr error");
                }
                throw new UcsException(1006L, "get credential JWS is empty...");
            }
            throw new UcsException(1006L, "Get signStr error");
        }
        d0.b(this.b);
        throw new UcsException(2001L, "android keystore RSA no support software attestation root.");
    }
}
