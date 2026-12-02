package c6;

import java.util.logging.Logger;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    private static final Logger f5827a = Logger.getLogger("okio.Okio");

    public static final boolean b(AssertionError assertionError) {
        boolean z6;
        s5.h.f(assertionError, "<this>");
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null) {
                z6 = kotlin.text.l.H(message, "getsockname failed", false, 2, null);
            } else {
                z6 = false;
            }
            if (z6) {
                return true;
            }
        }
        return false;
    }
}
