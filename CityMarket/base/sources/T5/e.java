package T5;

import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f7951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p243p5.a f7952b;

    static {
        p5.a.g gVar = new p5.a.g();
        p5.a.g gVar2 = new p5.a.g();
        b bVar = new b();
        f7951a = bVar;
        c cVar = new c();
        new Scope("profile");
        new Scope("email");
        f7952b = new p243p5.a("SignIn.API", bVar, gVar);
        new p243p5.a("SignIn.INTERNAL_API", cVar, gVar2);
    }
}
