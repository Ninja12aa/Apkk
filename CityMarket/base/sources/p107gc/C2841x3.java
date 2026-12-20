package p107gc;

import com.usdk_nimbusds.jose.Requirement;
import net.jcip.annotations.Immutable;

/* JADX INFO: renamed from: gc.x3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class C2841x3 extends M {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2841x3 f28504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C2841x3 f28505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C2841x3 f28506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C2841x3 f28507g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C2841x3 f28508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C2841x3 f28509i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final C2841x3 f28510j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C2841x3 f28511k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28512c;

    static {
        Requirement requirement = Requirement.REQUIRED;
        f28504d = new C2841x3("A128CBC-HS256", requirement, 256);
        Requirement requirement2 = Requirement.OPTIONAL;
        f28505e = new C2841x3("A192CBC-HS384", requirement2, 384);
        f28506f = new C2841x3("A256CBC-HS512", requirement, 512);
        f28507g = new C2841x3("A128CBC+HS256", requirement2, 256);
        f28508h = new C2841x3("A256CBC+HS512", requirement2, 512);
        Requirement requirement3 = Requirement.RECOMMENDED;
        f28509i = new C2841x3("A128GCM", requirement3, 128);
        f28510j = new C2841x3("A192GCM", requirement2, 192);
        f28511k = new C2841x3("A256GCM", requirement3, 256);
    }

    public C2841x3(String str) {
        this(str, null, 0);
    }

    public C2841x3(String str, Requirement requirement, int i10) {
        super(str, requirement);
        this.f28512c = i10;
    }
}
