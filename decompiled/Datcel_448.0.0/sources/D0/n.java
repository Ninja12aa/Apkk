package D0;

import A0.t;
import E0.x;
import G0.u;
import O6.L;
import O6.M;
import R2.C;
import S0.B;
import U.C0281f;
import U.InterfaceC0278c;
import V.q;
import Z6.p;
import Z6.r;
import a7.C0363a;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import l0.AbstractActivityC0918A;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.utils.StringUtils;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import org.json.JSONException;
import org.json.JSONObject;
import p7.C1073K;
import q.f1;
import r2.AbstractC1195i;
import s7.C1244b;
import v0.C1342E;
import x0.C1434a;
import x0.C1435b;
import x1.C1436a;
import x4.AbstractC1444E;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import x4.C1447H;
import x4.C1448I;
import x4.C1452M;
import x4.C1488x;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;
import y0.InterfaceC1511f;
import z5.C1563d;

/* loaded from: classes.dex */
public class n implements W0.i, F6.a, x1.l, p, O4.h, L, q, InterfaceC0278c, U0.e, W1.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1313a;

    /* renamed from: b, reason: collision with root package name */
    public Object f1314b;

    public /* synthetic */ n(int i9, boolean z8) {
        this.f1313a = i9;
    }

    public static n t(Intent intent) {
        ArrayList arrayList = new ArrayList();
        if (intent.getBooleanExtra("trace-startup", false)) {
            arrayList.add("--trace-startup");
        }
        if (intent.getBooleanExtra("start-paused", false)) {
            arrayList.add("--start-paused");
        }
        int intExtra = intent.getIntExtra("vm-service-port", 0);
        if (intExtra > 0) {
            arrayList.add("--vm-service-port=" + Integer.toString(intExtra));
        }
        if (intent.getBooleanExtra("disable-service-auth-codes", false)) {
            arrayList.add("--disable-service-auth-codes");
        }
        if (intent.getBooleanExtra("endless-trace-buffer", false)) {
            arrayList.add("--endless-trace-buffer");
        }
        if (intent.getBooleanExtra("use-test-fonts", false)) {
            arrayList.add("--use-test-fonts");
        }
        if (intent.getBooleanExtra("enable-dart-profiling", false)) {
            arrayList.add("--enable-dart-profiling");
        }
        if (intent.getBooleanExtra("profile-startup", false)) {
            arrayList.add("--profile-startup");
        }
        if (intent.getBooleanExtra("enable-software-rendering", false)) {
            arrayList.add("--enable-software-rendering");
        }
        if (intent.getBooleanExtra("skia-deterministic-rendering", false)) {
            arrayList.add("--skia-deterministic-rendering");
        }
        if (intent.getBooleanExtra("trace-skia", false)) {
            arrayList.add("--trace-skia");
        }
        String stringExtra = intent.getStringExtra("trace-skia-allowlist");
        if (stringExtra != null) {
            arrayList.add("--trace-skia-allowlist=".concat(stringExtra));
        }
        if (intent.getBooleanExtra("trace-systrace", false)) {
            arrayList.add("--trace-systrace");
        }
        if (intent.hasExtra("trace-to-file")) {
            arrayList.add("--trace-to-file=" + intent.getStringExtra("trace-to-file"));
        }
        if (intent.hasExtra("profile-microtasks")) {
            arrayList.add("--profile-microtasks");
        }
        if (intent.hasExtra("enable-impeller")) {
            if (intent.getBooleanExtra("enable-impeller", false)) {
                arrayList.add("--enable-impeller=true");
            } else {
                arrayList.add("--enable-impeller=false");
            }
        }
        if (intent.getBooleanExtra("enable-vulkan-validation", false)) {
            arrayList.add("--enable-vulkan-validation");
        }
        if (intent.getBooleanExtra("dump-skp-on-shader-compilation", false)) {
            arrayList.add("--dump-skp-on-shader-compilation");
        }
        if (intent.getBooleanExtra("cache-sksl", false)) {
            arrayList.add("--cache-sksl");
        }
        if (intent.getBooleanExtra("purge-persistent-cache", false)) {
            arrayList.add("--purge-persistent-cache");
        }
        if (intent.getBooleanExtra("verbose-logging", false)) {
            arrayList.add("--verbose-logging");
        }
        if (intent.hasExtra("dart-flags")) {
            arrayList.add("--dart-flags=" + intent.getStringExtra("dart-flags"));
        }
        n nVar = new n(14, false);
        nVar.f1314b = new HashSet(arrayList);
        return nVar;
    }

    @Override // F6.a
    public void B(F6.h hVar) {
        ((f1) ((W6.b) this.f1314b)).a(hVar);
    }

    @Override // x1.l
    public void C(byte[] bArr, int i9, int i10, x1.k kVar, InterfaceC1511f interfaceC1511f) {
        C1435b a2;
        C1521p c1521p = (C1521p) this.f1314b;
        c1521p.H(bArr, i9 + i10);
        c1521p.J(i9);
        ArrayList arrayList = new ArrayList();
        while (c1521p.a() > 0) {
            AbstractC1506a.b("Incomplete Mp4Webvtt Top Level box header found.", c1521p.a() >= 8);
            int k2 = c1521p.k();
            if (c1521p.k() == 1987343459) {
                int i11 = k2 - 8;
                CharSequence charSequence = null;
                C1434a c1434a = null;
                while (i11 > 0) {
                    AbstractC1506a.b("Incomplete vtt cue box header found.", i11 >= 8);
                    int k8 = c1521p.k();
                    int k9 = c1521p.k();
                    int i12 = k8 - 8;
                    byte[] bArr2 = c1521p.f17717a;
                    int i13 = c1521p.f17718b;
                    String str = AbstractC1527v.f17731a;
                    String str2 = new String(bArr2, i13, i12, StandardCharsets.UTF_8);
                    c1521p.K(i12);
                    i11 = (i11 - 8) - i12;
                    if (k9 == 1937011815) {
                        G1.g gVar = new G1.g();
                        G1.h.e(str2, gVar);
                        c1434a = gVar.a();
                    } else if (k9 == 1885436268) {
                        charSequence = G1.h.f(null, Collections.EMPTY_LIST, str2.trim());
                    }
                }
                if (charSequence == null) {
                    charSequence = StringUtils.EMPTY;
                }
                if (c1434a != null) {
                    c1434a.f17368a = charSequence;
                    c1434a.f17369b = null;
                    a2 = c1434a.a();
                } else {
                    Pattern pattern = G1.h.f2422a;
                    G1.g gVar2 = new G1.g();
                    gVar2.f2413c = charSequence;
                    a2 = gVar2.a().a();
                }
                arrayList.add(a2);
            } else {
                c1521p.K(k2 - 8);
            }
        }
        interfaceC1511f.accept(new C1436a(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // V.q
    public boolean b(View view) {
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.f1314b;
        if (!swipeDismissBehavior.r(view)) {
            return false;
        }
        WeakHashMap weakHashMap = U.L.f6624a;
        boolean z8 = view.getLayoutDirection() == 1;
        int i9 = swipeDismissBehavior.f10255d;
        view.offsetLeftAndRight((!(i9 == 0 && z8) && (i9 != 1 || z8)) ? view.getWidth() : -view.getWidth());
        view.setAlpha(0.0f);
        return true;
    }

    @Override // U.InterfaceC0278c
    public C0281f build() {
        ContentInfo build;
        build = ((ContentInfo.Builder) this.f1314b).build();
        return new C0281f(new x(build));
    }

    @Override // W1.m
    public String[] c() {
        return ((WebViewProviderFactoryBoundaryInterface) this.f1314b).getSupportedFeatures();
    }

    @Override // W0.i
    public void d(W0.k kVar, long j9, long j10, int i9) {
        B b9;
        W0.q qVar = (W0.q) kVar;
        F0.j jVar = (F0.j) this.f1314b;
        jVar.getClass();
        if (i9 == 0) {
            long j11 = qVar.f7225a;
            b9 = new B(qVar.f7226b);
        } else {
            long j12 = qVar.f7225a;
            Uri uri = qVar.f7228d.f3c;
            b9 = new B(j10);
        }
        B b10 = b9;
        jVar.f2147D.h(b10, qVar.f7227c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i9);
    }

    @Override // U.InterfaceC0278c
    public void e(Bundle bundle) {
        ((ContentInfo.Builder) this.f1314b).setExtras(bundle);
    }

    @Override // O6.L
    public void f() {
        ((M) this.f1314b).f5061b = null;
    }

    @Override // U.InterfaceC0278c
    public void g(Uri uri) {
        ((ContentInfo.Builder) this.f1314b).setLinkUri(uri);
    }

    @Override // W1.m
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) p8.a.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f1314b).getStatics());
    }

    @Override // W1.m
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) p8.a.a(WebkitToCompatConverterBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.f1314b).getWebkitToCompatConverter());
    }

    @Override // W0.i
    public void i(W0.k kVar, long j9, long j10, boolean z8) {
        ((F0.j) this.f1314b).z((W0.q) kVar, j10);
    }

    @Override // U.InterfaceC0278c
    public void j(int i9) {
        ((ContentInfo.Builder) this.f1314b).setFlags(i9);
    }

    public void k(String str, String str2) {
        String a2 = O0.o.a(str.trim());
        String trim = str2.trim();
        C1452M c1452m = (C1452M) this.f1314b;
        c1452m.getClass();
        AbstractC1484t.c(a2, trim);
        C1488x c1488x = (C1488x) c1452m.f17500a;
        if (c1488x == null) {
            c1488x = C1488x.a();
            c1452m.f17500a = c1488x;
        }
        AbstractC1444E abstractC1444E = (AbstractC1444E) c1488x.get(a2);
        if (abstractC1444E == null) {
            C1448I c1448i = AbstractC1451L.f17499b;
            AbstractC1484t.d(4, "expectedSize");
            C1447H c1447h = new C1447H(4);
            C1488x c1488x2 = (C1488x) c1452m.f17500a;
            if (c1488x2 == null) {
                c1488x2 = C1488x.a();
                c1452m.f17500a = c1488x2;
            }
            c1488x2.put(a2, c1447h);
            abstractC1444E = c1447h;
        }
        abstractC1444E.b(trim);
    }

    @Override // O6.L
    public void m(io.flutter.embedding.engine.renderer.j jVar) {
        ((M) this.f1314b).f5061b = jVar;
    }

    public void n(List list) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            String str = (String) list.get(i9);
            String str2 = AbstractC1527v.f17731a;
            String[] split = str.split(":\\s?", 2);
            if (split.length == 2) {
                k(split[0], split[1]);
            }
        }
    }

    @Override // O4.h
    public Object o(String str) {
        return ((O4.j) this.f1314b).e(str, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // Z6.p
    public void onMethodCall(Z6.o oVar, Z6.q qVar) {
        Object obj;
        boolean isStylusHandwritingAvailable;
        boolean isStylusHandwritingAvailable2;
        boolean z8 = true;
        switch (this.f1313a) {
            case 7:
                if (!ExternalParsersConfigReaderMetKeys.CHECK_TAG.equals(oVar.f8214a)) {
                    ((Y6.i) qVar).b();
                    return;
                } else {
                    ConnectivityManager connectivityManager = (ConnectivityManager) ((L5.c) this.f1314b).f4340a;
                    ((Y6.i) qVar).c(L5.c.I(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())));
                    return;
                }
            case 22:
                ((i4.e) this.f1314b).getClass();
                return;
            case 23:
                C c3 = (C) this.f1314b;
                if (((C0363a) c3.f5718c) == null) {
                    return;
                }
                String str = oVar.f8214a;
                str.getClass();
                if (!str.equals("Localization.getStringResource")) {
                    ((Y6.i) qVar).b();
                    return;
                }
                JSONObject jSONObject = (JSONObject) oVar.f8215b;
                try {
                    ((Y6.i) qVar).c(((C0363a) c3.f5718c).u(jSONObject.getString(ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR), jSONObject.has("locale") ? jSONObject.getString("locale") : null));
                    return;
                } catch (JSONException e9) {
                    ((Y6.i) qVar).a(null, "error", e9.getMessage());
                    return;
                }
            case 25:
                C c9 = (C) this.f1314b;
                if (((io.flutter.plugin.platform.m) c9.f5718c) == null) {
                    return;
                }
                String str2 = oVar.f8214a;
                str2.getClass();
                obj = oVar.f8215b;
                switch (str2) {
                    case "create":
                        Map map = (Map) obj;
                        ByteBuffer wrap = map.containsKey("params") ? ByteBuffer.wrap((byte[]) map.get("params")) : null;
                        try {
                            int intValue = ((Integer) map.get("id")).intValue();
                            String str3 = (String) map.get("viewType");
                            int intValue2 = ((Integer) map.get("direction")).intValue();
                            io.flutter.plugin.platform.o oVar2 = (io.flutter.plugin.platform.o) ((io.flutter.plugin.platform.m) c9.f5718c).f12802b;
                            C1244b c1244b = (C1244b) ((HashMap) oVar2.f12806a.f12802b).get(str3);
                            if (c1244b == null) {
                                throw new IllegalStateException("Trying to create a platform view of unregistered type: " + str3);
                            }
                            io.flutter.plugin.platform.f a2 = c1244b.a(oVar2.f12808c, wrap != null ? c1244b.f16047a.b(wrap) : null);
                            View view = a2.getView();
                            if (view == null) {
                                throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
                            }
                            view.setLayoutDirection(intValue2);
                            oVar2.f12814v.put(intValue, a2);
                            ((Y6.i) qVar).c(null);
                            return;
                        } catch (IllegalStateException e10) {
                            ((Y6.i) qVar).a(null, "error", Log.getStackTraceString(e10));
                            return;
                        }
                    case "clearFocus":
                        try {
                            ((io.flutter.plugin.platform.m) c9.f5718c).m(((Integer) obj).intValue());
                            ((Y6.i) qVar).c(null);
                            return;
                        } catch (IllegalStateException e11) {
                            ((Y6.i) qVar).a(null, "error", Log.getStackTraceString(e11));
                            return;
                        }
                    case "touch":
                        List list = (List) obj;
                        try {
                            ((io.flutter.plugin.platform.m) c9.f5718c).r(new Y6.d(((Integer) list.get(0)).intValue(), (Number) list.get(1), (Number) list.get(2), ((Integer) list.get(3)).intValue(), ((Integer) list.get(4)).intValue(), list.get(5), list.get(6), ((Integer) list.get(7)).intValue(), ((Integer) list.get(8)).intValue(), (float) ((Double) list.get(9)).doubleValue(), (float) ((Double) list.get(10)).doubleValue(), ((Integer) list.get(11)).intValue(), ((Integer) list.get(12)).intValue(), ((Integer) list.get(13)).intValue(), ((Integer) list.get(14)).intValue(), ((Number) list.get(15)).longValue()));
                            ((Y6.i) qVar).c(null);
                            return;
                        } catch (IllegalStateException e12) {
                            ((Y6.i) qVar).a(null, "error", Log.getStackTraceString(e12));
                            return;
                        }
                    case "setDirection":
                        Map map2 = (Map) obj;
                        try {
                            ((io.flutter.plugin.platform.m) c9.f5718c).f(((Integer) map2.get("id")).intValue(), ((Integer) map2.get("direction")).intValue());
                            ((Y6.i) qVar).c(null);
                            return;
                        } catch (IllegalStateException e13) {
                            ((Y6.i) qVar).a(null, "error", Log.getStackTraceString(e13));
                            return;
                        }
                    case "isSurfaceControlEnabled":
                        FlutterJNI flutterJNI = ((io.flutter.plugin.platform.o) ((io.flutter.plugin.platform.m) c9.f5718c).f12802b).f12810e;
                        ((Y6.i) qVar).c(Boolean.valueOf(flutterJNI != null ? flutterJNI.IsSurfaceControlEnabled() : false));
                        return;
                    case "dispose":
                        try {
                            ((io.flutter.plugin.platform.m) c9.f5718c).q(((Integer) ((Map) obj).get("id")).intValue());
                            ((Y6.i) qVar).c(null);
                            return;
                        } catch (IllegalStateException e14) {
                            ((Y6.i) qVar).a(null, "error", Log.getStackTraceString(e14));
                            return;
                        }
                    default:
                        ((Y6.i) qVar).b();
                        return;
                }
            default:
                x xVar = (x) this.f1314b;
                if (((b5.m) xVar.f2012b) == null) {
                    return;
                }
                String str4 = oVar.f8214a;
                str4.getClass();
                switch (str4.hashCode()) {
                    case -705821951:
                        if (str4.equals("Scribe.isFeatureAvailable")) {
                            break;
                        }
                        break;
                    case 1759284829:
                        if (str4.equals("Scribe.startStylusHandwriting")) {
                            break;
                        }
                        break;
                    case 2119738044:
                        if (str4.equals("Scribe.isStylusHandwritingAvailable")) {
                            break;
                        }
                        break;
                }
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Switch insn not found in header
                    	at java.base/java.util.Objects.requireNonNull(Objects.java:259)
                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:84)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:84)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    */
                /*
                    Method dump skipped, instructions count: 1090
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: D0.n.onMethodCall(Z6.o, Z6.q):void");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
            @Override // W0.i
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public I1.f p(W0.k kVar, long j9, long j10, IOException iOException, int i9) {
                long j11;
                int i10 = 0;
                Object[] objArr = 0;
                W0.q qVar = (W0.q) kVar;
                F0.j jVar = (F0.j) this.f1314b;
                jVar.getClass();
                long j12 = qVar.f7225a;
                Uri uri = qVar.f7228d.f3c;
                B b9 = new B(j10);
                jVar.f2177z.getClass();
                if (!(iOException instanceof C1342E) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof t) && !(iOException instanceof W0.m)) {
                    int i11 = A0.i.f32b;
                    for (Throwable th = iOException; th != null; th = th.getCause()) {
                        if (!(th instanceof A0.i) || ((A0.i) th).f33a != 2008) {
                        }
                    }
                    j11 = Math.min((i9 - 1) * PipesIterator.DEFAULT_QUEUE_SIZE, 5000);
                    I1.f fVar = j11 != -9223372036854775807L ? W0.n.f7221f : new I1.f(i10, j11, objArr == true ? 1 : 0);
                    jVar.f2147D.g(b9, qVar.f7227c, iOException, !fVar.a());
                    return fVar;
                }
                j11 = -9223372036854775807L;
                if (j11 != -9223372036854775807L) {
                }
                jVar.f2147D.g(b9, qVar.f7227c, iOException, !fVar.a());
                return fVar;
            }

            public V.g q(int i9) {
                return null;
            }

            @Override // W0.i
            public void r(W0.k kVar, long j9, long j10) {
                int i9;
                boolean z8;
                long j11;
                W0.q qVar = (W0.q) kVar;
                F0.j jVar = (F0.j) this.f1314b;
                jVar.getClass();
                long j12 = qVar.f7225a;
                Uri uri = qVar.f7228d.f3c;
                B b9 = new B(j10);
                jVar.f2177z.getClass();
                jVar.f2147D.d(b9, qVar.f7227c);
                G0.c cVar = (G0.c) qVar.f7230f;
                G0.c cVar2 = jVar.f2163U;
                int size = cVar2 == null ? 0 : cVar2.m.size();
                long j13 = cVar.b(0).f2336b;
                int i10 = 0;
                while (i10 < size && jVar.f2163U.b(i10).f2336b < j13) {
                    i10++;
                }
                if (cVar.f2306d) {
                    if (size - i10 > cVar.m.size()) {
                        AbstractC1506a.A("DashMediaSource", "Loaded out of sync manifest");
                    } else {
                        j11 = -9223372036854775807L;
                        long j14 = jVar.f2169a0;
                        if (j14 != -9223372036854775807L) {
                            i9 = i10;
                            z8 = true;
                            if (cVar.f2310h * 1000 <= j14) {
                                AbstractC1506a.A("DashMediaSource", "Loaded stale dynamic manifest: " + cVar.f2310h + ", " + jVar.f2169a0);
                            }
                        } else {
                            i9 = i10;
                            z8 = true;
                        }
                        jVar.f2168Z = 0;
                    }
                    int i11 = jVar.f2168Z;
                    jVar.f2168Z = i11 + 1;
                    if (i11 < jVar.f2177z.k(qVar.f7227c)) {
                        jVar.f2159Q.postDelayed(jVar.f2152I, Math.min((jVar.f2168Z - 1) * PipesIterator.DEFAULT_QUEUE_SIZE, 5000));
                        return;
                    } else {
                        jVar.P = new F0.b();
                        return;
                    }
                }
                i9 = i10;
                z8 = true;
                j11 = -9223372036854775807L;
                jVar.f2163U = cVar;
                jVar.f2164V = cVar.f2306d & jVar.f2164V;
                jVar.f2165W = j9 - j10;
                jVar.f2166X = j9;
                jVar.f2170b0 += i9;
                synchronized (jVar.f2150G) {
                    if (qVar.f7226b.f40a.equals(jVar.f2161S)) {
                        Uri uri2 = jVar.f2163U.f2313k;
                        if (uri2 == null) {
                            uri2 = AbstractC1195i.r(qVar.f7228d.f3c);
                        }
                        jVar.f2161S = uri2;
                    }
                }
                G0.c cVar3 = jVar.f2163U;
                if (!cVar3.f2306d || jVar.f2167Y != j11) {
                    jVar.B(true);
                    return;
                }
                u uVar = cVar3.f2311i;
                if (uVar == null) {
                    jVar.y();
                    return;
                }
                String str = uVar.f2378b;
                if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
                    try {
                        jVar.f2167Y = AbstractC1527v.P(uVar.f2379c) - jVar.f2166X;
                        jVar.B(z8);
                        return;
                    } catch (C1342E e9) {
                        jVar.A(e9);
                        return;
                    }
                }
                if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
                    jVar.C(uVar, new F0.h());
                    return;
                }
                if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                    jVar.C(uVar, new C1563d(3));
                } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
                    jVar.y();
                } else {
                    jVar.A(new IOException("Unsupported UTC timing scheme"));
                }
            }

            public V.g s(int i9) {
                return null;
            }

            public boolean u(int i9, int i10, Bundle bundle) {
                return false;
            }

            @Override // F6.a
            public Activity w() {
                AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) ((f1) ((W6.b) this.f1314b)).f15288a;
                kotlin.jvm.internal.k.e(abstractActivityC0918A, "getActivity(...)");
                return abstractActivityC0918A;
            }

            @Override // x1.l
            public int y() {
                return 2;
            }

            public /* synthetic */ n(Object obj, int i9) {
                this.f1313a = i9;
                this.f1314b = obj;
            }

            public n(Q6.b bVar, int i9) {
                this.f1313a = i9;
                switch (i9) {
                    case 27:
                        new r(bVar, "flutter/sensitivecontent", Z6.x.f8223b, null).b(new Y6.f(this, 2));
                        break;
                    case 28:
                        this.f1314b = new J5.B((Object) bVar, "flutter/system", (Object) Z6.l.f8212a, (Object) null, 16);
                        break;
                    default:
                        C1563d c1563d = new C1563d(29);
                        r rVar = new r(bVar, "flutter/navigation", Z6.m.f8213a, null);
                        this.f1314b = rVar;
                        rVar.b(c1563d);
                        break;
                }
            }

            public n(int i9) {
                this.f1313a = i9;
                switch (i9) {
                    case 6:
                        this.f1314b = new SparseArray();
                        break;
                    case 10:
                        this.f1314b = new C1452M();
                        break;
                    case 18:
                        this.f1314b = new C1073K();
                        break;
                    case 19:
                        if (Build.VERSION.SDK_INT >= 26) {
                            this.f1314b = new V.i(this);
                            break;
                        } else {
                            this.f1314b = new V.h(this);
                            break;
                        }
                    default:
                        this.f1314b = new C1521p();
                        break;
                }
            }

            @Override // O6.L
            public void h() {
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public n(String str, int i9, String str2) {
                this(10);
                this.f1313a = 10;
                k("User-Agent", str);
                k("CSeq", String.valueOf(i9));
                if (str2 != null) {
                    k("Session", str2);
                }
            }

            public n(Uri uri, ClipDescription clipDescription, Uri uri2) {
                this.f1313a = 20;
                if (Build.VERSION.SDK_INT >= 25) {
                    this.f1314b = new W.g(uri, clipDescription, uri2);
                } else {
                    this.f1314b = new s3.k(uri, clipDescription, uri2, 18);
                }
            }

            public n(ClipData clipData, int i9) {
                this.f1313a = 17;
                this.f1314b = m.m(clipData, i9);
            }
        }
