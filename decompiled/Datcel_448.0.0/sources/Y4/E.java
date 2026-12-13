package Y4;

import com.google.firebase.auth.FirebaseAuth;
import org.apache.tika.metadata.TikaCoreProperties;

/* loaded from: classes.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public final String f7900a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7901b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7902c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7903d;

    /* renamed from: e, reason: collision with root package name */
    public final long f7904e;

    /* renamed from: f, reason: collision with root package name */
    public final String f7905f;

    /* renamed from: g, reason: collision with root package name */
    public final FirebaseAuth f7906g;

    public E(String str, String str2, int i9, int i10, long j9, String str3, FirebaseAuth firebaseAuth) {
        com.google.android.gms.common.internal.D.e(str3, "sessionInfo cannot be empty.");
        com.google.android.gms.common.internal.D.e(str, "sharedSecretKey cannot be empty. This is required to generate QR code URL.");
        this.f7900a = str;
        com.google.android.gms.common.internal.D.e(str2, "hashAlgorithm cannot be empty.");
        this.f7901b = str2;
        this.f7902c = i9;
        this.f7903d = i10;
        this.f7904e = j9;
        this.f7905f = str3;
        this.f7906g = firebaseAuth;
    }

    public final String a(String str, String str2) {
        com.google.android.gms.common.internal.D.e(str, "accountName cannot be empty.");
        com.google.android.gms.common.internal.D.e(str2, "issuer cannot be empty.");
        return "otpauth://totp/" + str2 + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + str + "?secret=" + this.f7900a + "&issuer=" + str2 + "&algorithm=" + this.f7901b + "&digits=" + this.f7902c;
    }
}
