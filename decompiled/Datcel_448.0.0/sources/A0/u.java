package A0;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* loaded from: classes.dex */
public class u extends i {

    /* renamed from: c, reason: collision with root package name */
    public final int f87c;

    public u() {
        super(2008);
        this.f87c = 1;
    }

    public static u a(IOException iOException, int i9) {
        String message = iOException.getMessage();
        int i10 = iOException instanceof SocketTimeoutException ? 2002 : iOException instanceof InterruptedIOException ? 1004 : (message == null || !s8.k.v(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        return i10 == 2007 ? new t("Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted", iOException, 2007) : new u(iOException, i10, i9);
    }

    public u(String str, int i9) {
        super(str, i9 == 2000 ? 2001 : i9);
        this.f87c = 1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public u(IOException iOException, int i9, int i10) {
        super(iOException, i9);
        if (i9 == 2000 && i10 == 1) {
            i9 = 2001;
        }
        this.f87c = i10;
    }

    public u(String str, IOException iOException, int i9) {
        super(str, iOException, i9 == 2000 ? 2001 : i9);
        this.f87c = 1;
    }
}
