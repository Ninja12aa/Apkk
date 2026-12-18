package q2;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final Api.d f14375a;

    /* renamed from: b, reason: collision with root package name */
    public static final Api.d f14376b;

    /* renamed from: c, reason: collision with root package name */
    public static final Api.a f14377c;

    /* renamed from: d, reason: collision with root package name */
    static final Api.a f14378d;

    /* renamed from: e, reason: collision with root package name */
    public static final Scope f14379e;

    /* renamed from: f, reason: collision with root package name */
    public static final Scope f14380f;

    /* renamed from: g, reason: collision with root package name */
    public static final Api f14381g;

    /* renamed from: h, reason: collision with root package name */
    public static final Api f14382h;

    static {
        Api.d dVar = new Api.d();
        f14375a = dVar;
        Api.d dVar2 = new Api.d();
        f14376b = dVar2;
        b bVar = new b();
        f14377c = bVar;
        c cVar = new c();
        f14378d = cVar;
        f14379e = new Scope("profile");
        f14380f = new Scope("email");
        f14381g = new Api("SignIn.API", bVar, dVar);
        f14382h = new Api("SignIn.INTERNAL_API", cVar, dVar2);
    }
}
