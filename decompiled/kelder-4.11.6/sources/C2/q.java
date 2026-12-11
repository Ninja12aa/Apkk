package C2;

import F2.C;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final /* synthetic */ class q implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f842a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f843b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f844c;

    public /* synthetic */ q(boolean z2, String str, p pVar) {
        this.f842a = z2;
        this.f843b = str;
        this.f844c = pVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        MessageDigest messageDigest;
        p pVar = this.f844c;
        boolean z2 = this.f842a;
        String str = this.f843b;
        String str2 = (z2 || !s.b(str, pVar, true, false).f860a) ? "not allowed" : "debug cert rejected";
        int i5 = 0;
        while (true) {
            if (i5 >= 2) {
                messageDigest = null;
                break;
            }
            try {
                messageDigest = MessageDigest.getInstance("SHA-256");
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                break;
            }
            i5++;
        }
        C.h(messageDigest);
        byte[] digest = messageDigest.digest(pVar.f841e);
        int length = digest.length;
        char[] cArr = new char[length + length];
        int i6 = 0;
        for (byte b2 : digest) {
            char[] cArr2 = L2.d.f2336b;
            cArr[i6] = cArr2[(b2 & 255) >>> 4];
            cArr[i6 + 1] = cArr2[b2 & 15];
            i6 += 2;
        }
        return str2 + ": pkg=" + str + ", sha256=" + new String(cArr) + ", atk=" + z2 + ", ver=12451000.false";
    }
}
