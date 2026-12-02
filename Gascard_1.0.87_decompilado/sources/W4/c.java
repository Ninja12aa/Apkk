package W4;

import B.n0;
import O2.AbstractC0381w7;
import O2.B6;
import O3.y;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import f5.C0964E;
import f5.C0965F;
import f5.C0966G;
import f5.C0970K;
import f5.C0979b;
import f5.C0980c;
import f5.C0984g;
import f5.C0986i;
import f5.C0987j;
import g5.C1017k;
import g5.C1025s;
import g5.C1026t;
import h5.C1039a;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.t;
import io.flutter.plugin.platform.u;
import j5.C1366a;
import java.util.HashMap;
import java.util.HashSet;
import q2.C1567k;
import q5.InterfaceC1626b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements InterfaceC1626b {

    /* renamed from: y, reason: collision with root package name */
    public static long f4925y = 1;

    /* renamed from: z, reason: collision with root package name */
    public static final HashMap f4926z = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final FlutterJNI f4927a;

    /* renamed from: b, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.l f4928b;

    /* renamed from: c, reason: collision with root package name */
    public final X4.b f4929c;

    /* renamed from: d, reason: collision with root package name */
    public final n0 f4930d;

    /* renamed from: e, reason: collision with root package name */
    public final C1039a f4931e;

    /* renamed from: f, reason: collision with root package name */
    public final e3.m f4932f;

    /* renamed from: g, reason: collision with root package name */
    public final C0984g f4933g;

    /* renamed from: h, reason: collision with root package name */
    public final C0987j f4934h;

    /* renamed from: i, reason: collision with root package name */
    public final A.j f4935i;
    public final C0979b j;

    /* renamed from: k, reason: collision with root package name */
    public final C0964E f4936k;

    /* renamed from: l, reason: collision with root package name */
    public final V0.a f4937l;

    /* renamed from: m, reason: collision with root package name */
    public final C0966G f4938m;

    /* renamed from: n, reason: collision with root package name */
    public final Q3.c f4939n;

    /* renamed from: o, reason: collision with root package name */
    public final C0970K f4940o;

    /* renamed from: p, reason: collision with root package name */
    public final A2.f f4941p;

    /* renamed from: q, reason: collision with root package name */
    public final A.j f4942q;

    /* renamed from: r, reason: collision with root package name */
    public final V0.a f4943r;

    /* renamed from: s, reason: collision with root package name */
    public final u f4944s;

    /* renamed from: t, reason: collision with root package name */
    public final t f4945t;

    /* renamed from: u, reason: collision with root package name */
    public final V0.a f4946u;

    /* renamed from: v, reason: collision with root package name */
    public final HashSet f4947v;

    /* renamed from: w, reason: collision with root package name */
    public final long f4948w;

    /* renamed from: x, reason: collision with root package name */
    public final a f4949x;

    public c(Context context, String[] strArr) {
        this(context, null, new u(), strArr, true, false);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [f5.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object, f5.d] */
    /* JADX WARN: Type inference failed for: r15v1, types: [f5.G, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4, types: [f5.j, java.lang.Object] */
    public c(Context context, FlutterJNI flutterJNI, u uVar, String[] strArr, boolean z3, boolean z4) {
        AssetManager assets;
        this.f4947v = new HashSet();
        this.f4949x = new a(this);
        long j = f4925y;
        f4925y = 1 + j;
        this.f4948w = j;
        f4926z.put(Long.valueOf(j), this);
        try {
            assets = context.createPackageContext(context.getPackageName(), 0).getAssets();
        } catch (PackageManager.NameNotFoundException unused) {
            assets = context.getAssets();
        }
        C1567k B6 = C1567k.B();
        if (flutterJNI == null) {
            Object obj = B6.f12439M;
            flutterJNI = new FlutterJNI();
        }
        this.f4927a = flutterJNI;
        X4.b bVar = new X4.b(flutterJNI, assets, this.f4948w);
        this.f4929c = bVar;
        flutterJNI.setPlatformMessageHandler(bVar.f5182Q);
        C1567k.B().getClass();
        this.f4932f = new e3.m(bVar, flutterJNI);
        new MethodChannel(bVar, "flutter/deferredcomponent", C1025s.f7650a, null).b(new C0980c(new Object()));
        C1567k.B().getClass();
        new HashMap();
        y yVar = new y((Object) bVar, "flutter/lifecycle", (Object) C1026t.f7652b, (Object) null);
        ?? obj2 = new Object();
        obj2.f7542b = null;
        obj2.f7543c = null;
        obj2.f7541a = true;
        obj2.f7544d = yVar;
        this.f4933g = obj2;
        V0.a aVar = new V0.a(bVar, 9);
        ?? obj3 = new Object();
        new MethodChannel(bVar, "flutter/mousecursor", C1025s.f7650a, null).b(new C0986i(obj3));
        this.f4934h = obj3;
        this.f4935i = new A.j(bVar, 27);
        this.j = new C0979b(bVar);
        this.f4937l = new V0.a(bVar, 10);
        V0.a aVar2 = new V0.a(bVar, context.getPackageManager());
        this.f4936k = new C0964E(bVar, z4);
        ?? obj4 = new Object();
        new MethodChannel(bVar, "flutter/scribe", C1017k.f7646a, null).b(new C0965F(obj4));
        this.f4938m = obj4;
        this.f4939n = new Q3.c(bVar);
        C0970K c0970k = new C0970K(bVar);
        this.f4940o = c0970k;
        this.f4941p = new A2.f(bVar);
        this.f4942q = new A.j(bVar, 28);
        this.f4943r = new V0.a(bVar, 15);
        C1039a c1039a = new C1039a(aVar, context);
        this.f4931e = c1039a;
        a5.d dVar = (a5.d) B6.f12438L;
        if (!flutterJNI.isAttached()) {
            dVar.e(context.getApplicationContext());
            dVar.a(context, strArr);
        }
        t tVar = new t();
        tVar.f7946H = uVar.f7963H;
        tVar.f7950X = flutterJNI;
        uVar.f7967X = flutterJNI;
        flutterJNI.addEngineLifecycleListener(this.f4949x);
        flutterJNI.setPlatformViewsController(uVar);
        flutterJNI.setPlatformViewsController2(tVar);
        flutterJNI.setLocalizationPlugin(c1039a);
        B6.getClass();
        flutterJNI.setDeferredComponentManager(null);
        flutterJNI.setSettingsChannel(c0970k);
        if (!flutterJNI.isAttached()) {
            flutterJNI.attachToNative();
            if (!flutterJNI.isAttached()) {
                throw new RuntimeException("FlutterEngine failed to attach to its native Object reference.");
            }
        }
        this.f4928b = new io.flutter.embedding.engine.renderer.l(flutterJNI);
        this.f4944s = uVar;
        this.f4945t = tVar;
        V0.a aVar3 = new V0.a(20, false);
        aVar3.f4558L = uVar;
        aVar3.f4559M = tVar;
        this.f4946u = aVar3;
        n0 n0Var = new n0(context.getApplicationContext(), this, dVar);
        this.f4930d = n0Var;
        c1039a.c(context.getResources().getConfiguration());
        if (z3 && dVar.f5515e.f3249a) {
            B6.a(this);
        }
        AbstractC0381w7.a(context, this);
        n0Var.a(new C1366a(aVar2));
    }
}
