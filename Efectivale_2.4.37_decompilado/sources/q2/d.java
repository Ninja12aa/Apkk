package q2;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final Api.d f14378a;

    /* renamed from: b, reason: collision with root package name */
    public static final Api.d f14379b;

    /* renamed from: c, reason: collision with root package name */
    public static final Api.a f14380c;

    /* renamed from: d, reason: collision with root package name */
    static final Api.a f14381d;

    /* renamed from: e, reason: collision with root package name */
    public static final Scope f14382e;

    /* renamed from: f, reason: collision with root package name */
    public static final Scope f14383f;

    /* renamed from: g, reason: collision with root package name */
    public static final Api f14384g;

    /* renamed from: h, reason: collision with root package name */
    public static final Api f14385h;

    static {
        Api.d dVar = new Api.d();
        f14378a = dVar;
        Api.d dVar2 = new Api.d();
        f14379b = dVar2;
        b bVar = new b();
        f14380c = bVar;
        c cVar = new c();
        f14381d = cVar;
        f14382e = new Scope("profile");
        f14383f = new Scope("email");
        f14384g = new Api("SignIn.API", bVar, dVar);
        f14385h = new Api("SignIn.INTERNAL_API", cVar, dVar2);
    }
}
