package okhttp3;

import a6.a0;
import a6.c0;
import a6.y;
import kotlin.Metadata;
import okhttp3.internal.authenticator.JavaNetAuthenticator;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public interface Authenticator {

    /* renamed from: a, reason: collision with root package name */
    public static final a f14039a = a.f14042a;

    /* renamed from: b, reason: collision with root package name */
    public static final Authenticator f14040b = new a.C0158a();

    /* renamed from: c, reason: collision with root package name */
    public static final Authenticator f14041c = new JavaNetAuthenticator(null, 1, null);

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f14042a = new a();

        /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
