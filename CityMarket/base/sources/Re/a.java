package Re;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f6638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f6639e;

    public a(String str, String str2, String str3, String str4, String str5, String str6) {
        if (TextUtils.isEmpty(str)) {
            throw new Se.a("'sdkTransactionID' can not be null or empty!", null);
        }
        if (TextUtils.isEmpty(str)) {
            throw new Se.a("'sdkEphemeralPublicKey' can not be null or empty!", null);
        }
        if (TextUtils.isEmpty(str)) {
            throw new Se.a("'sdkAppID' can not be null or empty!", null);
        }
        if (TextUtils.isEmpty(str)) {
            throw new Se.a("'sdkReferenceNumber' can not be null or empty!", null);
        }
        if (TextUtils.isEmpty(str)) {
            throw new Se.a("'messageVersion' can not be null or empty!", null);
        }
        this.f6636b = str;
        this.f6635a = str2;
        this.f6639e = str3;
        this.f6637c = str4;
        this.f6638d = str5;
    }
}
