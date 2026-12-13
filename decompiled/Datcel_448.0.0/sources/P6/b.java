package P6;

import D0.n;
import E0.s;
import E0.x;
import R2.C;
import Z6.r;
import a7.C0364b;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import b5.m;
import c7.C0541a;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.j;
import io.flutter.plugin.platform.o;
import io.flutter.plugin.platform.p;
import java.util.HashMap;
import java.util.HashSet;
import r2.AbstractC1198l;
import s3.k;
import v7.InterfaceC1398b;
import z5.C1563d;

/* loaded from: classes.dex */
public final class b implements InterfaceC1398b {

    /* renamed from: x, reason: collision with root package name */
    public static long f5317x = 1;

    /* renamed from: y, reason: collision with root package name */
    public static final HashMap f5318y = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final FlutterJNI f5319a;

    /* renamed from: b, reason: collision with root package name */
    public final j f5320b;

    /* renamed from: c, reason: collision with root package name */
    public final Q6.b f5321c;

    /* renamed from: d, reason: collision with root package name */
    public final s f5322d;

    /* renamed from: e, reason: collision with root package name */
    public final C0364b f5323e;

    /* renamed from: f, reason: collision with root package name */
    public final k f5324f;

    /* renamed from: g, reason: collision with root package name */
    public final O0.k f5325g;

    /* renamed from: h, reason: collision with root package name */
    public final L5.c f5326h;

    /* renamed from: i, reason: collision with root package name */
    public final n f5327i;

    /* renamed from: j, reason: collision with root package name */
    public final O1.e f5328j;

    /* renamed from: k, reason: collision with root package name */
    public final C f5329k;
    public final x l;
    public final n m;

    /* renamed from: n, reason: collision with root package name */
    public final Y6.k f5330n;

    /* renamed from: o, reason: collision with root package name */
    public final Y6.f f5331o;

    /* renamed from: p, reason: collision with root package name */
    public final n f5332p;

    /* renamed from: q, reason: collision with root package name */
    public final C f5333q;

    /* renamed from: r, reason: collision with root package name */
    public final p f5334r;

    /* renamed from: s, reason: collision with root package name */
    public final o f5335s;

    /* renamed from: t, reason: collision with root package name */
    public final m f5336t;

    /* renamed from: u, reason: collision with root package name */
    public final HashSet f5337u;

    /* renamed from: v, reason: collision with root package name */
    public final long f5338v;

    /* renamed from: w, reason: collision with root package name */
    public final C6.g f5339w;

    public b(Context context, String[] strArr) {
        this(context, null, new p(), strArr, true, false);
    }

    public b(Context context, FlutterJNI flutterJNI, p pVar, String[] strArr, boolean z8, boolean z9) {
        AssetManager assets;
        this.f5337u = new HashSet();
        this.f5339w = new C6.g(this, 1);
        long j9 = f5317x;
        f5317x = 1 + j9;
        this.f5338v = j9;
        f5318y.put(Long.valueOf(j9), this);
        try {
            assets = context.createPackageContext(context.getPackageName(), 0).getAssets();
        } catch (PackageManager.NameNotFoundException unused) {
            assets = context.getAssets();
        }
        p2.b v9 = p2.b.v();
        if (flutterJNI == null) {
            Object obj = v9.f14913c;
            flutterJNI = new FlutterJNI();
        }
        this.f5319a = flutterJNI;
        Q6.b bVar = new Q6.b(flutterJNI, assets, this.f5338v);
        this.f5321c = bVar;
        flutterJNI.setPlatformMessageHandler((Q6.i) bVar.f5472e);
        p2.b.v().getClass();
        this.f5324f = new k(bVar, flutterJNI);
        new i4.e(bVar);
        this.f5325g = new O0.k(bVar);
        C c3 = new C(bVar, 14);
        L5.c cVar = new L5.c();
        new r(bVar, "flutter/mousecursor", Z6.x.f8223b, null).b(new x(cVar, 23));
        this.f5326h = cVar;
        this.f5327i = new n(bVar, 24);
        new r(bVar, "flutter/backgesture", Z6.x.f8223b, null).b(new C1563d(28));
        this.f5329k = new C(bVar, 15);
        C c9 = new C(bVar, context.getPackageManager());
        r rVar = new r(bVar, "flutter/restoration", Z6.x.f8223b, null);
        O1.e eVar = new O1.e();
        eVar.f4978b = false;
        eVar.f4979c = false;
        Y6.f fVar = new Y6.f(eVar, 1);
        eVar.f4981e = rVar;
        eVar.f4977a = z9;
        rVar.b(fVar);
        this.f5328j = eVar;
        this.l = new x(bVar);
        this.m = new n(bVar, 27);
        Y6.k kVar = new Y6.k(bVar);
        this.f5330n = kVar;
        this.f5331o = new Y6.f(bVar);
        this.f5332p = new n(bVar, 28);
        this.f5333q = new C(bVar, 20);
        C0364b c0364b = new C0364b(context, c3);
        this.f5323e = c0364b;
        T6.e eVar2 = (T6.e) v9.f14912b;
        if (!flutterJNI.isAttached()) {
            eVar2.d(context.getApplicationContext());
            eVar2.a(context, strArr);
        }
        o oVar = new o();
        oVar.f12806a = pVar.f12830a;
        oVar.f12810e = flutterJNI;
        pVar.f12834e = flutterJNI;
        flutterJNI.addEngineLifecycleListener(this.f5339w);
        flutterJNI.setPlatformViewsController(pVar);
        flutterJNI.setPlatformViewsController2(oVar);
        flutterJNI.setLocalizationPlugin(c0364b);
        v9.getClass();
        flutterJNI.setDeferredComponentManager(null);
        flutterJNI.setSettingsChannel(kVar);
        if (!flutterJNI.isAttached()) {
            flutterJNI.attachToNative();
            if (!flutterJNI.isAttached()) {
                throw new RuntimeException("FlutterEngine failed to attach to its native Object reference.");
            }
        }
        this.f5320b = new j(flutterJNI);
        this.f5334r = pVar;
        this.f5335s = oVar;
        m mVar = new m(23, false);
        mVar.f9451b = pVar;
        mVar.f9452c = oVar;
        this.f5336t = mVar;
        s sVar = new s(context.getApplicationContext(), this, eVar2);
        this.f5322d = sVar;
        c0364b.b(context.getResources().getConfiguration());
        if (z8 && eVar2.f6539d.f3944a) {
            P7.i.s(this);
        }
        AbstractC1198l.a(context, this);
        sVar.a(new C0541a(c9));
    }
}
