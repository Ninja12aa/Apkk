package okhttp3;

import a6.a0;
import a6.c0;
import a6.y;
import kotlin.Metadata;
import okhttp3.internal.authenticator.JavaNetAuthenticator;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public interface Authenticator {

    /* renamed from: a, reason: collision with root package name */
    public static final a f14042a = a.f14045a;

    /* renamed from: b, reason: collision with root package name */
    public static final Authenticator f14043b = new a.C0158a();

    /* renamed from: c, reason: collision with root package name */
    public static final Authenticator f14044c = new JavaNetAuthenticator(null, 1, null);

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f14045a = new a();

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: okhttp3.Authenticator$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static final class C0158a implements Authenticator {
            @Override // okhttp3.Authenticator
            public y authenticate(c0 c0Var, a0 a0Var) {
                h.f(a0Var, "response");
                return null;
            }
        }

        private a() {
        }
    }

    y authenticate(c0 c0Var, a0 a0Var);
}
