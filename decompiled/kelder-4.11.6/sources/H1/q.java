package H1;

import N1.C0176q;
import N1.EnumC0174o;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.security.SecureRandom;

/* loaded from: classes.dex */
public class q extends RuntimeException {

    /* renamed from: S, reason: collision with root package name */
    public static final SecureRandom f1973S = new SecureRandom();
    public static final long serialVersionUID = 1;

    public q(String str) {
        super(str);
        if (str == null || !w.f2000o.get() || f1973S.nextInt(100) <= 50) {
            return;
        }
        C0176q.a(new B.J(8, str), EnumC0174o.ErrorReport);
    }

    @Override // java.lang.Throwable
    public String toString() {
        String message = getMessage();
        return message == null ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING : message;
    }
}
