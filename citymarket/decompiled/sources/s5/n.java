package s5;

import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.google.android.gms.location.LocationRequest;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f33874a = new n();

    private n() {
    }

    public final long a(long j10, long j11) {
        return (j11 - j10) / 1000;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0014 A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(int i10) {
        if (i10 > 0) {
            if (i10 > 20) {
                if (i10 <= 100) {
                    return 102;
                }
            }
            return 100;
        }
        if (i10 == -4) {
            return 102;
        }
        if (i10 == -3 || i10 == -2 || i10 == -1) {
            return 100;
        }
        return LocationRequest.PRIORITY_LOW_POWER;
    }

    public final int c(int i10) {
        if (i10 == -3 || i10 == -2 || i10 == -1) {
            return 20;
        }
        if (i10 == -4) {
            return 100;
        }
        return (i10 == -7 || i10 == -6 || i10 == -5) ? AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS : i10;
    }
}
