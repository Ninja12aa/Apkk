package p107gc;

import com.usdk_nimbusds.jose.Requirement;
import net.jcip.annotations.Immutable;

/* JADX INFO: renamed from: gc.q3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class C2800q3 extends M {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2800q3 f28388c = new C2800q3("HS256", Requirement.REQUIRED);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2800q3 f28389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C2800q3 f28390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C2800q3 f28391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C2800q3 f28392g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C2800q3 f28393h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C2800q3 f28394i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C2800q3 f28395j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C2800q3 f28396k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C2800q3 f28397l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C2800q3 f28398m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C2800q3 f28399n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C2800q3 f28400o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C2800q3 f28401p;

    static {
        Requirement requirement = Requirement.OPTIONAL;
        f28389d = new C2800q3("HS384", requirement);
        f28390e = new C2800q3("HS512", requirement);
        Requirement requirement2 = Requirement.RECOMMENDED;
        f28391f = new C2800q3("RS256", requirement2);
        f28392g = new C2800q3("RS384", requirement);
        f28393h = new C2800q3("RS512", requirement);
        f28394i = new C2800q3("ES256", requirement2);
        f28395j = new C2800q3("ES256K", requirement);
        f28396k = new C2800q3("ES384", requirement);
        f28397l = new C2800q3("ES512", requirement);
        f28398m = new C2800q3("PS256", requirement);
        f28399n = new C2800q3("PS384", requirement);
        f28400o = new C2800q3("PS512", requirement);
        f28401p = new C2800q3("EdDSA", requirement);
    }

    public C2800q3(String str) {
        super(str, null);
    }

    public C2800q3(String str, Requirement requirement) {
        super(str, requirement);
    }
}
