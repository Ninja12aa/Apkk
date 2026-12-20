package p107gc;

import com.usdk_nimbusds.jose.Requirement;
import net.jcip.annotations.Immutable;

/* JADX INFO: renamed from: gc.j2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class C2757j2 extends M {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final C2757j2 f28278c = new C2757j2("RSA1_5", Requirement.REQUIRED);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final C2757j2 f28279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C2757j2 f28280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C2757j2 f28281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C2757j2 f28282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C2757j2 f28283h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C2757j2 f28284i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C2757j2 f28285j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C2757j2 f28286k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C2757j2 f28287l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C2757j2 f28288m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C2757j2 f28289n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C2757j2 f28290o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C2757j2 f28291p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C2757j2 f28292q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C2757j2 f28293r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final C2757j2 f28294s;

    static {
        Requirement requirement = Requirement.OPTIONAL;
        f28279d = new C2757j2("RSA-OAEP", requirement);
        f28280e = new C2757j2("RSA-OAEP-256", requirement);
        Requirement requirement2 = Requirement.RECOMMENDED;
        f28281f = new C2757j2("A128KW", requirement2);
        f28282g = new C2757j2("A192KW", requirement);
        f28283h = new C2757j2("A256KW", requirement2);
        f28284i = new C2757j2("dir", requirement2);
        f28285j = new C2757j2("ECDH-ES", requirement2);
        f28286k = new C2757j2("ECDH-ES+A128KW", requirement2);
        f28287l = new C2757j2("ECDH-ES+A192KW", requirement);
        f28288m = new C2757j2("ECDH-ES+A256KW", requirement2);
        f28289n = new C2757j2("A128GCMKW", requirement);
        f28290o = new C2757j2("A192GCMKW", requirement);
        f28291p = new C2757j2("A256GCMKW", requirement);
        f28292q = new C2757j2("PBES2-HS256+A128KW", requirement);
        f28293r = new C2757j2("PBES2-HS384+A192KW", requirement);
        f28294s = new C2757j2("PBES2-HS512+A256KW", requirement);
    }

    public C2757j2(String str) {
        super(str, null);
    }

    public C2757j2(String str, Requirement requirement) {
        super(str, requirement);
    }
}
