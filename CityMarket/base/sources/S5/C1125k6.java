package S5;

import android.os.SystemClock;
import java.math.BigInteger;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: renamed from: S5.k6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1125k6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7420b;

    private C1125k6(p6 p6Var, String str) {
        Objects.requireNonNull(p6Var);
        this.f7419a = str;
        p6Var.d().getClass();
        this.f7420b = SystemClock.elapsedRealtime();
    }

    public /* synthetic */ C1125k6(p6 p6Var, String str, byte[] bArr) {
        this(p6Var, str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1125k6(p6 p6Var, byte[] bArr) {
        byte[] bArr2 = new byte[16];
        p6Var.l0().k0().nextBytes(bArr2);
        this(p6Var, String.format(Locale.US, "%032x", new BigInteger(1, bArr2)));
    }
}
