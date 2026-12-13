package C6;

import A0.g;
import A0.l;
import B.j;
import B2.v;
import C0.C0011d;
import C0.C0016i;
import C0.C0018k;
import C0.C0020m;
import C0.C0023p;
import C0.C0024q;
import C0.C0026t;
import C0.C0030x;
import C0.C0031y;
import C0.E;
import C0.I;
import C0.L;
import C0.t0;
import C0.x0;
import D0.k;
import D2.n;
import D4.B;
import I0.c;
import J0.s;
import S0.AbstractC0251a;
import S0.C0255e;
import S0.C0258h;
import S0.C0270u;
import S0.c0;
import S0.m0;
import S0.p0;
import V0.t;
import Y6.i;
import Y6.m;
import Z6.p;
import Z6.q;
import Z6.r;
import a1.o;
import a1.u;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.audiofx.AudioEffect;
import android.media.audiofx.Equalizer;
import android.media.audiofx.LoudnessEnhancer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import i4.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import n1.C1004b;
import n1.C1005c;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;
import p7.C1073K;
import v0.AbstractC1343F;
import v0.AbstractC1352O;
import v0.C1338A;
import v0.C1340C;
import v0.C1344G;
import v0.C1347J;
import v0.C1353P;
import v0.C1355S;
import v0.C1361d;
import v0.C1374q;
import v0.C1376s;
import v0.C1377t;
import v0.C1378u;
import v0.C1379v;
import v0.C1381x;
import v0.InterfaceC1339B;
import v0.InterfaceC1346I;
import v0.V;
import v0.W;
import x4.AbstractC1451L;
import x4.C1448I;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1517l;
import y0.C1524s;
import y0.C1525t;
import z5.C1563d;

/* loaded from: classes.dex */
public final class e implements p, InterfaceC1346I {

    /* renamed from: S, reason: collision with root package name */
    public static final Random f1156S = new Random();

    /* renamed from: A, reason: collision with root package name */
    public C1361d f1157A;

    /* renamed from: B, reason: collision with root package name */
    public final C0018k f1158B;

    /* renamed from: C, reason: collision with root package name */
    public final C1355S f1159C;

    /* renamed from: D, reason: collision with root package name */
    public final boolean f1160D;

    /* renamed from: E, reason: collision with root package name */
    public final C0016i f1161E;

    /* renamed from: F, reason: collision with root package name */
    public final List f1162F;

    /* renamed from: J, reason: collision with root package name */
    public HashMap f1166J;

    /* renamed from: K, reason: collision with root package name */
    public L f1167K;

    /* renamed from: L, reason: collision with root package name */
    public Integer f1168L;

    /* renamed from: M, reason: collision with root package name */
    public Integer f1169M;

    /* renamed from: N, reason: collision with root package name */
    public String f1170N;

    /* renamed from: O, reason: collision with root package name */
    public Integer f1171O;

    /* renamed from: Q, reason: collision with root package name */
    public final c f1172Q;

    /* renamed from: R, reason: collision with root package name */
    public int f1173R;

    /* renamed from: a, reason: collision with root package name */
    public final Context f1174a;

    /* renamed from: b, reason: collision with root package name */
    public final f f1175b;

    /* renamed from: c, reason: collision with root package name */
    public final f f1176c;

    /* renamed from: d, reason: collision with root package name */
    public long f1177d;

    /* renamed from: e, reason: collision with root package name */
    public long f1178e;

    /* renamed from: f, reason: collision with root package name */
    public long f1179f;

    /* renamed from: t, reason: collision with root package name */
    public Long f1180t;

    /* renamed from: u, reason: collision with root package name */
    public i f1181u;

    /* renamed from: v, reason: collision with root package name */
    public i f1182v;

    /* renamed from: w, reason: collision with root package name */
    public i f1183w;

    /* renamed from: y, reason: collision with root package name */
    public C1005c f1185y;

    /* renamed from: z, reason: collision with root package name */
    public C1004b f1186z;

    /* renamed from: x, reason: collision with root package name */
    public final HashMap f1184x = new HashMap();

    /* renamed from: G, reason: collision with root package name */
    public final ArrayList f1163G = new ArrayList();

    /* renamed from: H, reason: collision with root package name */
    public final HashMap f1164H = new HashMap();

    /* renamed from: I, reason: collision with root package name */
    public int f1165I = 0;
    public final Handler P = new Handler(Looper.getMainLooper());

    public e(Context context, Z6.f fVar, String str, Map map, List list, Map map2, Boolean bool, boolean z8) {
        boolean z9 = false;
        z9 = false;
        this.f1172Q = new c(this, z9 ? 1 : 0);
        this.f1174a = context;
        this.f1162F = list;
        this.f1160D = z8;
        if (map2 != null) {
            m mVar = new m();
            mVar.f8089b = ((Boolean) map2.get("isGaplessSupportRequired")).booleanValue();
            mVar.f8090c = ((Boolean) map2.get("isSpeedChangeSupportRequired")).booleanValue();
            mVar.f8088a = ((Integer) map2.get("audioOffloadMode")).intValue();
            this.f1159C = new C1355S(mVar);
        } else {
            boolean booleanValue = bool.booleanValue();
            m mVar2 = new m();
            mVar2.f8089b = !bool.booleanValue();
            mVar2.f8090c = !bool.booleanValue();
            mVar2.f8088a = booleanValue ? 1 : 0;
            this.f1159C = new C1355S(mVar2);
        }
        new r(fVar, U4.e.h("com.ryanheise.just_audio.methods.", str)).b(this);
        this.f1175b = new f(fVar, U4.e.h("com.ryanheise.just_audio.events.", str));
        this.f1176c = new f(fVar, U4.e.h("com.ryanheise.just_audio.data.", str));
        this.f1173R = 1;
        if (map != null) {
            Map map3 = (Map) map.get("androidLoadControl");
            if (map3 != null) {
                int longValue = (int) (R(map3.get("minBufferDuration")).longValue() / 1000);
                int longValue2 = (int) (R(map3.get("maxBufferDuration")).longValue() / 1000);
                int longValue3 = (int) (R(map3.get("bufferForPlaybackDuration")).longValue() / 1000);
                int longValue4 = (int) (R(map3.get("bufferForPlaybackAfterRebufferDuration")).longValue() / 1000);
                C0018k.a("bufferForPlaybackMs", longValue3, 0, "0");
                C0018k.a("bufferForPlaybackAfterRebufferMs", longValue4, 0, "0");
                C0018k.a("minBufferMs", longValue, longValue3, "bufferForPlaybackMs");
                C0018k.a("minBufferMs", longValue, longValue4, "bufferForPlaybackAfterRebufferMs");
                C0018k.a("maxBufferMs", longValue2, longValue, "minBufferMs");
                boolean booleanValue2 = ((Boolean) map3.get("prioritizeTimeOverSizeThresholds")).booleanValue();
                int longValue5 = (int) (R(map3.get("backBufferDuration")).longValue() / 1000);
                C0018k.a("backBufferDurationMs", longValue5, 0, "0");
                this.f1158B = new C0018k(new W0.e(), longValue, longValue2, longValue3, longValue4, map3.get("targetBufferBytes") != null ? ((Integer) map3.get("targetBufferBytes")).intValue() : -1, booleanValue2, longValue5);
            }
            Map map4 = (Map) map.get("androidLivePlaybackSpeedControl");
            if (map4 != null) {
                String str2 = AbstractC1527v.f17731a;
                float doubleValue = (float) ((Double) map4.get("fallbackMinPlaybackSpeed")).doubleValue();
                AbstractC1506a.c(0.0f < doubleValue && doubleValue <= 1.0f);
                float doubleValue2 = (float) ((Double) map4.get("fallbackMaxPlaybackSpeed")).doubleValue();
                AbstractC1506a.c(doubleValue2 >= 1.0f);
                long longValue6 = R(map4.get("minUpdateInterval")).longValue() / 1000;
                AbstractC1506a.c(longValue6 > 0);
                float doubleValue3 = (float) ((Double) map4.get("proportionalControlFactor")).doubleValue();
                AbstractC1506a.c(doubleValue3 > 0.0f);
                float f9 = doubleValue3 / 1000000.0f;
                long longValue7 = R(map4.get("maxLiveOffsetErrorForUnitSpeed")).longValue() / 1000;
                AbstractC1506a.c(longValue7 > 0);
                long M8 = AbstractC1527v.M(longValue7);
                long longValue8 = R(map4.get("targetLiveOffsetIncrementOnRebuffer")).longValue() / 1000;
                AbstractC1506a.c(longValue8 >= 0);
                long M9 = AbstractC1527v.M(longValue8);
                float doubleValue4 = (float) ((Double) map4.get("minPossibleLiveOffsetSmoothingFactor")).doubleValue();
                if (doubleValue4 >= 0.0f && doubleValue4 < 1.0f) {
                    z9 = true;
                }
                AbstractC1506a.c(z9);
                this.f1161E = new C0016i(doubleValue, doubleValue2, longValue6, f9, M8, M9, doubleValue4);
            }
        }
    }

    public static m0 H(List list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i9 = 0; i9 < size; i9++) {
            iArr[i9] = ((Integer) list.get(i9)).intValue();
        }
        return new m0(Arrays.copyOf(iArr, size), new Random(f1156S.nextLong()));
    }

    public static Long R(Object obj) {
        return (obj == null || (obj instanceof Long)) ? (Long) obj : Long.valueOf(((Integer) obj).intValue());
    }

    public static Object U(Object obj, String str) {
        if (obj instanceof Map) {
            return ((Map) obj).get(str);
        }
        return null;
    }

    public static HashMap V(Object... objArr) {
        HashMap hashMap = new HashMap();
        for (int i9 = 0; i9 < objArr.length; i9 += 2) {
            hashMap.put((String) objArr[i9], objArr[i9 + 1]);
        }
        return hashMap;
    }

    @Override // v0.InterfaceC1346I
    public final void B(W w9) {
        for (int i9 = 0; i9 < w9.f16855a.size(); i9++) {
            C1353P c1353p = ((V) w9.f16855a.get(i9)).f16850b;
            for (int i10 = 0; i10 < c1353p.f16804a; i10++) {
                C1340C c1340c = c1353p.f16807d[i10].l;
                if (c1340c != null) {
                    int i11 = 0;
                    while (true) {
                        InterfaceC1339B[] interfaceC1339BArr = c1340c.f16755a;
                        if (i11 < interfaceC1339BArr.length) {
                            InterfaceC1339B interfaceC1339B = interfaceC1339BArr[i11];
                            if (interfaceC1339B instanceof C1004b) {
                                this.f1186z = (C1004b) interfaceC1339B;
                                f();
                            }
                            i11++;
                        }
                    }
                }
            }
        }
    }

    public final C0270u D(Object obj) {
        return (C0270u) this.f1184x.get((String) obj);
    }

    public final void I() {
        if (this.f1173R == 2) {
            Z(10000000, "Connection aborted", null, true);
        }
        i iVar = this.f1182v;
        if (iVar != null) {
            iVar.c(new HashMap());
            this.f1182v = null;
        }
        this.f1184x.clear();
        v();
        L l = this.f1167K;
        if (l != null) {
            l.H();
            this.f1167K = null;
            this.f1173R = 1;
            f();
        }
        this.f1175b.a();
        this.f1176c.a();
    }

    public final void J() {
        HashMap hashMap = new HashMap();
        Long valueOf = Q() == -9223372036854775807L ? null : Long.valueOf(Q() * 1000);
        L l = this.f1167K;
        this.f1179f = l != null ? l.o() : 0L;
        hashMap.put("processingState", Integer.valueOf(j.d(this.f1173R)));
        hashMap.put("updatePosition", Long.valueOf(this.f1177d * 1000));
        hashMap.put("updateTime", Long.valueOf(this.f1178e));
        hashMap.put("bufferedPosition", Long.valueOf(Math.max(this.f1177d, this.f1179f) * 1000));
        HashMap hashMap2 = new HashMap();
        if (this.f1185y != null) {
            HashMap hashMap3 = new HashMap();
            hashMap3.put("title", this.f1185y.f14343b);
            hashMap3.put("url", this.f1185y.f14344c);
            hashMap2.put("info", hashMap3);
        }
        if (this.f1186z != null) {
            HashMap hashMap4 = new HashMap();
            hashMap4.put("bitrate", Integer.valueOf(this.f1186z.f14336a));
            hashMap4.put("genre", this.f1186z.f14337b);
            hashMap4.put("name", this.f1186z.f14338c);
            hashMap4.put("metadataInterval", Integer.valueOf(this.f1186z.f14341f));
            hashMap4.put("url", this.f1186z.f14339d);
            hashMap4.put("isPublic", Boolean.valueOf(this.f1186z.f14340e));
            hashMap2.put("headers", hashMap4);
        }
        hashMap.put("icyMetadata", hashMap2);
        hashMap.put("duration", valueOf);
        hashMap.put("currentIndex", this.f1171O);
        hashMap.put("androidAudioSessionId", this.f1168L);
        hashMap.put("errorCode", this.f1169M);
        hashMap.put("errorMessage", this.f1170N);
        this.f1166J = hashMap;
    }

    public final void K() {
        Object obj;
        if (this.f1167K == null) {
            C0024q c0024q = new C0024q(new x0() { // from class: C6.b
                @Override // C0.x0
                public final t0[] a(Handler handler, I i9, I i10, I i11, I i12) {
                    e eVar = e.this;
                    t0[] a2 = new C0020m(eVar.f1174a).a(handler, i9, i10, i11, i12);
                    t0[] t0VarArr = (t0[]) Arrays.copyOf(a2, a2.length + 1);
                    t0VarArr[a2.length] = new d(eVar);
                    return t0VarArr;
                }
            }, 1);
            Context context = this.f1174a;
            C0026t c0026t = new C0026t(context, c0024q, new C0011d(context, 2));
            AbstractC1506a.i(!c0026t.f1022t);
            c0026t.m = this.f1160D;
            C0018k c0018k = this.f1158B;
            if (c0018k != null) {
                AbstractC1506a.i(!c0026t.f1022t);
                c0026t.f1010f = new C0024q(c0018k, 0);
            }
            C0016i c0016i = this.f1161E;
            if (c0016i != null) {
                AbstractC1506a.i(!c0026t.f1022t);
                c0026t.f1018p = c0016i;
            }
            L a2 = c0026t.a();
            this.f1167K = a2;
            a2.Y();
            t tVar = a2.f679i;
            V0.j e9 = ((V0.p) tVar).e();
            e9.getClass();
            V0.i iVar = new V0.i(e9);
            iVar.f16827o = this.f1159C;
            V0.j jVar = new V0.j(iVar);
            a2.Y();
            tVar.getClass();
            a2.Y();
            V0.j e10 = ((V0.p) tVar).e();
            if (!jVar.equals(((V0.p) tVar).e())) {
                tVar.b(jVar);
            }
            if (!e10.equals(jVar)) {
                a2.m.e(19, new E(jVar));
            }
            L l = this.f1167K;
            l.Y();
            n nVar = l.f643C;
            nVar.getClass();
            Looper myLooper = Looper.myLooper();
            if (myLooper == ((C1525t) nVar.f1416c).f17726a.getLooper()) {
                obj = nVar.f1418e;
            } else {
                AbstractC1506a.i(myLooper == ((C1525t) nVar.f1415b).f17726a.getLooper());
                obj = nVar.f1419f;
            }
            b0(((Integer) obj).intValue());
            L l8 = this.f1167K;
            l8.getClass();
            l8.m.a(this);
        }
    }

    public final HashMap L() {
        Equalizer equalizer = (Equalizer) this.f1164H.get("AndroidEqualizer");
        ArrayList arrayList = new ArrayList();
        for (short s5 = 0; s5 < equalizer.getNumberOfBands(); s5 = (short) (s5 + 1)) {
            arrayList.add(V("index", Short.valueOf(s5), "lowerFrequency", Double.valueOf(equalizer.getBandFreqRange(s5)[0] / 1000.0d), "upperFrequency", Double.valueOf(equalizer.getBandFreqRange(s5)[1] / 1000.0d), "centerFrequency", Double.valueOf(equalizer.getCenterFreq(s5) / 1000.0d), "gain", Double.valueOf(equalizer.getBandLevel(s5) / 100.0d)));
        }
        return V("parameters", V("minDecibels", Double.valueOf(equalizer.getBandLevelRange()[0] / 100.0d), "maxDecibels", Double.valueOf(equalizer.getBandLevelRange()[1] / 100.0d), "bands", arrayList));
    }

    public final void M(int i9, double d4) {
        ((Equalizer) this.f1164H.get("AndroidEqualizer")).setBandLevel((short) i9, (short) Math.round(d4 * 100.0d));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.media3.exoplayer.hls.HlsMediaSource$Factory] */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.media3.exoplayer.dash.DashMediaSource$Factory] */
    public final AbstractC0251a N(Object obj) {
        Map map;
        String str;
        AbstractC0251a c0270u;
        int i9;
        Map map2;
        boolean z8 = true;
        Map map3 = (Map) obj;
        String str2 = (String) map3.get("id");
        HashMap hashMap = this.f1184x;
        AbstractC0251a abstractC0251a = (AbstractC0251a) hashMap.get(str2);
        if (abstractC0251a != null) {
            return abstractC0251a;
        }
        map = map3;
        str = (String) map.get("id");
        String str3 = (String) map.get("type");
        str3.getClass();
        switch (str3) {
            case "concatenating":
                boolean booleanValue = ((Boolean) map.get("useLazyPreparation")).booleanValue();
                m0 H8 = H((List) U(map, "shuffleOrder"));
                ArrayList O5 = O(map.get("children"));
                AbstractC0251a[] abstractC0251aArr = new AbstractC0251a[O5.size()];
                O5.toArray(abstractC0251aArr);
                c0270u = new C0270u(booleanValue, H8, abstractC0251aArr);
                break;
            case "hls":
                final l u6 = u((Map) U(map, "headers"));
                ?? r02 = new S0.I(u6) { // from class: androidx.media3.exoplayer.hls.HlsMediaSource$Factory

                    /* renamed from: a, reason: collision with root package name */
                    public final D0.n f9145a;

                    /* renamed from: b, reason: collision with root package name */
                    public c f9146b;

                    /* renamed from: c, reason: collision with root package name */
                    public C1073K f9147c;

                    /* renamed from: h, reason: collision with root package name */
                    public final H0.c f9152h = new H0.c();

                    /* renamed from: e, reason: collision with root package name */
                    public final C1563d f9149e = new C1563d(5);

                    /* renamed from: f, reason: collision with root package name */
                    public final B f9150f = J0.c.f3283B;

                    /* renamed from: i, reason: collision with root package name */
                    public final C1563d f9153i = new C1563d(25);

                    /* renamed from: g, reason: collision with root package name */
                    public final e f9151g = new e(19);

                    /* renamed from: k, reason: collision with root package name */
                    public final int f9155k = 1;
                    public final long l = -9223372036854775807L;

                    /* renamed from: j, reason: collision with root package name */
                    public final boolean f9154j = true;

                    /* renamed from: d, reason: collision with root package name */
                    public boolean f9148d = true;

                    {
                        this.f9145a = new D0.n(u6, 5);
                    }

                    @Override // S0.I
                    public final void b(boolean z9) {
                        this.f9148d = z9;
                    }

                    @Override // S0.I
                    public final void d(C1073K c1073k) {
                        this.f9147c = c1073k;
                    }

                    @Override // S0.I
                    /* renamed from: e, reason: merged with bridge method [inline-methods] */
                    public final I0.m c(C1381x c1381x) {
                        c1381x.f17010b.getClass();
                        if (this.f9146b == null) {
                            c cVar = new c();
                            cVar.f3024a = new C1073K();
                            this.f9146b = cVar;
                        }
                        C1073K c1073k = this.f9147c;
                        if (c1073k != null) {
                            this.f9146b.f3024a = c1073k;
                        }
                        c cVar2 = this.f9146b;
                        cVar2.f3025b = this.f9148d;
                        cVar2.getClass();
                        s sVar = this.f9149e;
                        List list = c1381x.f17010b.f17004c;
                        if (!list.isEmpty()) {
                            sVar = new l(11, sVar, list);
                        }
                        H0.j b9 = this.f9152h.b(c1381x);
                        C1563d c1563d = this.f9153i;
                        this.f9150f.getClass();
                        D0.n nVar = this.f9145a;
                        return new I0.m(c1381x, nVar, cVar2, this.f9151g, b9, c1563d, new J0.c(nVar, c1563d, sVar), this.l, this.f9154j, this.f9155k);
                    }

                    @Override // S0.I
                    public final void a() {
                    }
                };
                u uVar = new u();
                C1448I c1448i = AbstractC1451L.f17499b;
                i0 i0Var = i0.f17552e;
                List list = Collections.EMPTY_LIST;
                i0 i0Var2 = i0.f17552e;
                G0.t tVar = new G0.t();
                C1379v c1379v = C1379v.f17008a;
                Uri parse = Uri.parse((String) map.get("uri"));
                c0270u = r02.c(new C1381x(StringUtils.EMPTY, new C1376s(uVar), parse != null ? new C1378u(parse, "application/x-mpegURL", null, list, i0Var2, null, -9223372036854775807L) : null, new C1377t(tVar), C1338A.f16729B, c1379v));
                break;
            case "dash":
                final l u9 = u((Map) U(map, "headers"));
                ?? r03 = new S0.I(u9) { // from class: androidx.media3.exoplayer.dash.DashMediaSource$Factory

                    /* renamed from: a, reason: collision with root package name */
                    public final k f9138a;

                    /* renamed from: b, reason: collision with root package name */
                    public final g f9139b;

                    /* renamed from: c, reason: collision with root package name */
                    public final H0.c f9140c;

                    /* renamed from: d, reason: collision with root package name */
                    public final e f9141d;

                    /* renamed from: e, reason: collision with root package name */
                    public final C1563d f9142e;

                    /* renamed from: f, reason: collision with root package name */
                    public final long f9143f;

                    /* renamed from: g, reason: collision with root package name */
                    public final long f9144g;

                    {
                        D2.p pVar = new D2.p(4);
                        pVar.f1425c = new C1073K();
                        k kVar = new k();
                        kVar.f1286c = pVar;
                        kVar.f1285b = u9;
                        kVar.f1284a = 1;
                        this.f9138a = kVar;
                        this.f9139b = u9;
                        this.f9140c = new H0.c();
                        this.f9142e = new C1563d(25);
                        this.f9143f = 30000L;
                        this.f9144g = 5000000L;
                        this.f9141d = new e(19);
                        ((D2.p) kVar.f1286c).f1424b = true;
                    }

                    @Override // S0.I
                    public final void a() {
                        ((D2.p) this.f9138a.f1286c).getClass();
                    }

                    @Override // S0.I
                    public final void b(boolean z9) {
                        ((D2.p) this.f9138a.f1286c).f1424b = z9;
                    }

                    @Override // S0.I
                    public final void d(C1073K c1073k) {
                        D2.p pVar = (D2.p) this.f9138a.f1286c;
                        pVar.getClass();
                        pVar.f1425c = c1073k;
                    }

                    @Override // S0.I
                    /* renamed from: e, reason: merged with bridge method [inline-methods] */
                    public final F0.j c(C1381x c1381x) {
                        c1381x.f17010b.getClass();
                        G0.e eVar = new G0.e();
                        List list2 = c1381x.f17010b.f17004c;
                        return new F0.j(c1381x, this.f9139b, !list2.isEmpty() ? new l(18, eVar, list2) : eVar, this.f9138a, this.f9141d, this.f9140c.b(c1381x), this.f9142e, this.f9143f, this.f9144g);
                    }
                };
                u uVar2 = new u();
                C1448I c1448i2 = AbstractC1451L.f17499b;
                i0 i0Var3 = i0.f17552e;
                List list2 = Collections.EMPTY_LIST;
                i0 i0Var4 = i0.f17552e;
                G0.t tVar2 = new G0.t();
                C1379v c1379v2 = C1379v.f17008a;
                Uri parse2 = Uri.parse((String) map.get("uri"));
                c0270u = r03.c(new C1381x(StringUtils.EMPTY, new C1376s(uVar2), parse2 != null ? new C1378u(parse2, "application/dash+xml", null, list2, i0Var4, str, -9223372036854775807L) : null, new C1377t(tVar2), C1338A.f16729B, c1379v2));
                break;
            case "looping":
                Integer num = (Integer) map.get("count");
                AbstractC0251a N8 = N(map.get("child"));
                int intValue = num.intValue();
                AbstractC0251a[] abstractC0251aArr2 = new AbstractC0251a[intValue];
                for (int i10 = 0; i10 < intValue; i10++) {
                    abstractC0251aArr2[i10] = N8;
                }
                c0270u = new C0270u(false, new m0(), abstractC0251aArr2);
                break;
            case "clipping":
                Long R8 = R(map.get("start"));
                Long R9 = R(map.get("end"));
                AbstractC0251a N9 = N(map.get("child"));
                long longValue = R8 != null ? R8.longValue() : 0L;
                long longValue2 = R9 != null ? R9.longValue() : Long.MIN_VALUE;
                C0255e c0255e = new C0255e(N9);
                AbstractC1506a.c(longValue >= 0);
                AbstractC1506a.i(!c0255e.f6044e);
                c0255e.f6041b = longValue;
                AbstractC1506a.i(!c0255e.f6044e);
                c0255e.f6042c = longValue2;
                c0270u = new C0258h(c0255e);
                break;
            case "progressive":
                l u10 = u((Map) U(map, "headers"));
                Map map4 = (Map) U(map, "options");
                o oVar = new o();
                if (map4 == null || (map2 = (Map) map4.get("androidExtractorOptions")) == null) {
                    i9 = 0;
                } else {
                    z8 = ((Boolean) map2.get("constantBitrateSeekingEnabled")).booleanValue();
                    r0 = ((Boolean) map2.get("constantBitrateSeekingAlwaysEnabled")).booleanValue();
                    i9 = ((Integer) map2.get("mp3Flags")).intValue();
                }
                synchronized (oVar) {
                    oVar.f8375a = z8;
                }
                synchronized (oVar) {
                    oVar.f8376b = r0;
                }
                synchronized (oVar) {
                    oVar.f8377c = i9;
                }
                C0030x c0030x = new C0030x(oVar, 20);
                C1563d c1563d = new C1563d(25);
                u uVar3 = new u();
                C1448I c1448i3 = AbstractC1451L.f17499b;
                i0 i0Var5 = i0.f17552e;
                List list3 = Collections.EMPTY_LIST;
                i0 i0Var6 = i0.f17552e;
                G0.t tVar3 = new G0.t();
                C1379v c1379v3 = C1379v.f17008a;
                Uri parse3 = Uri.parse((String) map.get("uri"));
                C1378u c1378u = parse3 != null ? new C1378u(parse3, null, null, list3, i0Var6, str, -9223372036854775807L) : null;
                C1381x c1381x = new C1381x(StringUtils.EMPTY, new C1376s(uVar3), c1378u, new C1377t(tVar3), C1338A.f16729B, c1379v3);
                c1378u.getClass();
                c1381x.f17010b.getClass();
                c1381x.f17010b.getClass();
                c0270u = new c0(c1381x, u10, c0030x, H0.j.f2491a, c1563d, 1048576, null);
                break;
            case "silence":
                long longValue3 = R(map.get("duration")).longValue();
                AbstractC1506a.i(longValue3 > 0);
                C1374q a2 = p0.f6134x.a();
                a2.f16992h = str;
                c0270u = new p0(longValue3, a2.a());
                break;
            default:
                throw new IllegalArgumentException("Unknown AudioSource type: " + map.get("type"));
        }
        hashMap.put(str2, c0270u);
        return c0270u;
    }

    public final ArrayList O(Object obj) {
        if (!(obj instanceof List)) {
            throw new RuntimeException("List expected: " + obj);
        }
        List list = (List) obj;
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < list.size(); i9++) {
            arrayList.add(N(list.get(i9)));
        }
        return arrayList;
    }

    public final long P() {
        int i9 = this.f1173R;
        if (i9 != 1 && i9 != 2) {
            Long l = this.f1180t;
            return (l == null || l.longValue() == -9223372036854775807L) ? this.f1167K.t() : this.f1180t.longValue();
        }
        long t5 = this.f1167K.t();
        if (t5 < 0) {
            return 0L;
        }
        return t5;
    }

    public final long Q() {
        L l;
        int i9 = this.f1173R;
        if (i9 == 1 || i9 == 2 || (l = this.f1167K) == null) {
            return -9223372036854775807L;
        }
        return l.x();
    }

    public final void S(List list, m0 m0Var, long j9, Integer num, i iVar) {
        this.f1171O = Integer.valueOf(num != null ? num.intValue() : 0);
        int d4 = j.d(this.f1173R);
        if (d4 != 0) {
            if (d4 != 1) {
                L l = this.f1167K;
                l.Y();
                l.T(null);
                i0 i0Var = i0.f17552e;
                long j10 = l.f673e0.f977s;
                new x0.c(i0Var);
            } else {
                Z(10000000, "Connection aborted", null, false);
                L l8 = this.f1167K;
                l8.Y();
                l8.T(null);
                i0 i0Var2 = i0.f17552e;
                long j11 = l8.f673e0.f977s;
                new x0.c(i0Var2);
            }
        }
        this.f1181u = iVar;
        j0();
        this.f1173R = 2;
        this.f1169M = null;
        this.f1170N = null;
        J();
        int intValue = num != null ? num.intValue() : 0;
        L l9 = this.f1167K;
        l9.Y();
        l9.M(list, intValue, j9, false);
        this.f1167K.P(m0Var);
        this.f1167K.G();
    }

    public final void T(double d4) {
        ((LoudnessEnhancer) this.f1164H.get("AndroidLoudnessEnhancer")).setTargetGain((int) Math.round(d4 * 100.0d));
    }

    public final void W() {
        if (this.f1167K.z()) {
            L l = this.f1167K;
            l.Y();
            l.V(1, false);
            j0();
            J();
            i iVar = this.f1182v;
            if (iVar != null) {
                iVar.c(new HashMap());
                this.f1182v = null;
            }
        }
    }

    public final void X(i iVar) {
        i iVar2;
        if (this.f1167K.z()) {
            iVar.c(new HashMap());
            return;
        }
        i iVar3 = this.f1182v;
        if (iVar3 != null) {
            iVar3.c(new HashMap());
        }
        this.f1182v = iVar;
        L l = this.f1167K;
        l.Y();
        l.V(1, true);
        j0();
        if (this.f1173R != 5 || (iVar2 = this.f1182v) == null) {
            return;
        }
        iVar2.c(new HashMap());
        this.f1182v = null;
    }

    public final void Y(long j9, Integer num, i iVar) {
        int i9 = this.f1173R;
        if (i9 == 1 || i9 == 2) {
            iVar.c(new HashMap());
            return;
        }
        i iVar2 = this.f1183w;
        if (iVar2 != null) {
            try {
                iVar2.c(new HashMap());
            } catch (RuntimeException unused) {
            }
            this.f1183w = null;
            this.f1180t = null;
        }
        this.f1180t = Long.valueOf(j9);
        this.f1183w = iVar;
        try {
            this.f1167K.h(num != null ? num.intValue() : this.f1167K.s(), j9, false);
        } catch (RuntimeException e9) {
            this.f1183w = null;
            this.f1180t = null;
            throw e9;
        }
    }

    public final void Z(int i9, String str, HashMap hashMap, boolean z8) {
        f fVar = this.f1175b;
        String valueOf = String.valueOf(i9);
        Z6.h hVar = fVar.f1187a;
        if (hVar != null) {
            hVar.a(valueOf, str, hashMap);
        }
        this.f1169M = Integer.valueOf(i9);
        this.f1170N = str;
        if (z8) {
            this.f1173R = 1;
        }
        f();
        i iVar = this.f1181u;
        if (iVar != null) {
            iVar.a(hashMap, String.valueOf(i9), str);
            this.f1181u = null;
        }
    }

    public final void a0(int i9, int i10, int i11) {
        C1361d c1361d = new C1361d(i9, i10, i11);
        if (this.f1173R == 2) {
            this.f1157A = c1361d;
        } else {
            this.f1167K.L(c1361d, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b0(int i9) {
        Equalizer equalizer;
        if (i9 == 0) {
            this.f1168L = null;
        } else {
            this.f1168L = Integer.valueOf(i9);
        }
        v();
        if (this.f1168L != null) {
            for (Map map : this.f1162F) {
                int intValue = this.f1168L.intValue();
                String str = (String) map.get("type");
                str.getClass();
                if (str.equals("AndroidEqualizer")) {
                    equalizer = new Equalizer(0, intValue);
                } else {
                    if (!str.equals("AndroidLoudnessEnhancer")) {
                        throw new IllegalArgumentException("Unknown AudioEffect type: " + map.get("type"));
                    }
                    int round = (int) Math.round(((Double) map.get("targetGain")).doubleValue() * 100.0d);
                    LoudnessEnhancer loudnessEnhancer = new LoudnessEnhancer(intValue);
                    loudnessEnhancer.setTargetGain(round);
                    equalizer = loudnessEnhancer;
                }
                if (((Boolean) map.get("enabled")).booleanValue()) {
                    equalizer.setEnabled(true);
                }
                this.f1163G.add(equalizer);
                this.f1164H.put((String) map.get("type"), equalizer);
            }
        }
        J();
    }

    @Override // v0.InterfaceC1346I
    public final void c(int i9) {
        int e9;
        int e10;
        Integer valueOf = Integer.valueOf(this.f1167K.s());
        if (!valueOf.equals(this.f1171O)) {
            this.f1171O = valueOf;
            f();
        }
        L l = this.f1167K;
        l.Y();
        if (l.f673e0.f965e == 4) {
            try {
                if (this.f1167K.z()) {
                    if (this.f1165I == 0) {
                        L l8 = this.f1167K;
                        l8.getClass();
                        if (l8.v().o() > 0) {
                            this.f1167K.h(0, 0L, false);
                        }
                    }
                    L l9 = this.f1167K;
                    l9.getClass();
                    AbstractC1352O v9 = l9.v();
                    if (v9.p()) {
                        e9 = -1;
                    } else {
                        int s5 = l9.s();
                        l9.Y();
                        int i10 = l9.f644D;
                        if (i10 == 1) {
                            i10 = 0;
                        }
                        l9.Y();
                        e9 = v9.e(s5, i10, l9.f645E);
                    }
                    if (e9 != -1) {
                        L l10 = this.f1167K;
                        l10.getClass();
                        AbstractC1352O v10 = l10.v();
                        if (v10.p()) {
                            e10 = -1;
                        } else {
                            int s9 = l10.s();
                            l10.Y();
                            int i11 = l10.f644D;
                            if (i11 == 1) {
                                i11 = 0;
                            }
                            l10.Y();
                            e10 = v10.e(s9, i11, l10.f645E);
                        }
                        if (e10 == -1) {
                            l10.Y();
                        } else if (e10 == l10.s()) {
                            l10.h(l10.s(), -9223372036854775807L, true);
                        } else {
                            l10.h(e10, -9223372036854775807L, false);
                        }
                    }
                } else {
                    int s10 = this.f1167K.s();
                    L l11 = this.f1167K;
                    l11.getClass();
                    if (s10 < l11.v().o()) {
                        L l12 = this.f1167K;
                        l12.h(l12.s(), 0L, false);
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        L l13 = this.f1167K;
        l13.getClass();
        this.f1165I = l13.v().o();
    }

    public final void c0(int i9) {
        this.f1167K.O(i9);
    }

    public final void d(String str, boolean z8) {
        ((AudioEffect) this.f1164H.get(str)).setEnabled(z8);
    }

    public final void d0(float f9) {
        L l = this.f1167K;
        l.Y();
        C1344G c1344g = l.f673e0.f973o;
        if (c1344g.f16765b == f9) {
            return;
        }
        this.f1167K.N(new C1344G(c1344g.f16764a, f9));
        J();
    }

    public final void e0(boolean z8) {
        L l = this.f1167K;
        l.Y();
        if (l.f645E != z8) {
            l.f645E = z8;
            C1525t c1525t = l.l.f773u;
            c1525t.getClass();
            C1524s b9 = C1525t.b();
            b9.f17724a = c1525t.f17726a.obtainMessage(12, z8 ? 1 : 0, 0);
            b9.b();
            C0031y c0031y = new C0031y(1, z8);
            C1517l c1517l = l.m;
            c1517l.c(9, c0031y);
            l.U();
            c1517l.b();
        }
    }

    public final void f() {
        J();
        n();
    }

    public final void f0(Object obj) {
        Map map = (Map) obj;
        AbstractC0251a abstractC0251a = (AbstractC0251a) this.f1184x.get((String) U(map, "id"));
        if (abstractC0251a == null) {
            return;
        }
        String str = (String) U(map, "type");
        str.getClass();
        if (!str.equals("concatenating")) {
            if (str.equals("looping")) {
                f0(U(map, "child"));
            }
        } else {
            ((C0270u) abstractC0251a).N(H((List) U(map, "shuffleOrder")));
            Iterator it = ((List) U(map, "children")).iterator();
            while (it.hasNext()) {
                f0(it.next());
            }
        }
    }

    public final void g0(boolean z8) {
        L l = this.f1167K;
        l.Y();
        if (l.f663X == z8) {
            return;
        }
        l.f663X = z8;
        l.K(Boolean.valueOf(z8), 1, 9);
        l.m.e(23, new C0031y(0, z8));
    }

    @Override // v0.InterfaceC1346I
    public final void h(AbstractC1343F abstractC1343F) {
        if (!(abstractC1343F instanceof C0023p)) {
            Log.e("AudioPlayer", "default PlaybackException: " + abstractC1343F.getMessage());
            Z(abstractC1343F.f16761a, abstractC1343F.getMessage(), V("index", this.f1171O), true);
            return;
        }
        C0023p c0023p = (C0023p) abstractC1343F;
        int i9 = c0023p.f979c;
        if (i9 == 0) {
            StringBuilder sb = new StringBuilder("TYPE_SOURCE: ");
            AbstractC1506a.i(i9 == 0);
            Throwable cause = c0023p.getCause();
            cause.getClass();
            sb.append(((IOException) cause).getMessage());
            Log.e("AudioPlayer", sb.toString());
        } else if (i9 != 1) {
            int i10 = c0023p.f979c;
            if (i9 != 2) {
                StringBuilder sb2 = new StringBuilder("default ExoPlaybackException: ");
                AbstractC1506a.i(i10 == 2);
                Throwable cause2 = c0023p.getCause();
                cause2.getClass();
                sb2.append(((RuntimeException) cause2).getMessage());
                Log.e("AudioPlayer", sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder("TYPE_UNEXPECTED: ");
                AbstractC1506a.i(i10 == 2);
                Throwable cause3 = c0023p.getCause();
                cause3.getClass();
                sb3.append(((RuntimeException) cause3).getMessage());
                Log.e("AudioPlayer", sb3.toString());
            }
        } else {
            StringBuilder sb4 = new StringBuilder("TYPE_RENDERER: ");
            AbstractC1506a.i(i9 == 1);
            Throwable cause4 = c0023p.getCause();
            cause4.getClass();
            sb4.append(((Exception) cause4).getMessage());
            Log.e("AudioPlayer", sb4.toString());
        }
        Z(i9, c0023p.getMessage(), V("index", this.f1171O), true);
    }

    public final void h0(float f9) {
        L l = this.f1167K;
        l.Y();
        C1344G c1344g = l.f673e0.f973o;
        if (c1344g.f16764a == f9) {
            return;
        }
        this.f1167K.N(new C1344G(f9, c1344g.f16765b));
        if (this.f1167K.z()) {
            j0();
        }
        J();
    }

    public final void i0(float f9) {
        this.f1167K.S(f9);
    }

    public final void j0() {
        this.f1177d = P();
        this.f1178e = System.currentTimeMillis();
    }

    @Override // v0.InterfaceC1346I
    public final void k(int i9, C1347J c1347j, C1347J c1347j2) {
        j0();
        if (i9 == 0 || i9 == 1) {
            Integer valueOf = Integer.valueOf(this.f1167K.s());
            if (!valueOf.equals(this.f1171O)) {
                this.f1171O = valueOf;
            }
        }
        f();
    }

    public final boolean k0() {
        L l = this.f1167K;
        if (l == null) {
            return false;
        }
        if (!(l.z() && this.f1173R == 4) && P() == this.f1177d) {
            return false;
        }
        this.f1177d = P();
        this.f1178e = System.currentTimeMillis();
        return true;
    }

    public final void n() {
        HashMap hashMap = this.f1166J;
        if (hashMap != null) {
            Z6.h hVar = this.f1175b.f1187a;
            if (hVar != null) {
                hVar.b(hashMap);
            }
            this.f1166J = null;
        }
    }

    @Override // Z6.p
    public final void onMethodCall(Z6.o oVar, q qVar) {
        char c3;
        K();
        try {
            try {
                try {
                    String str = oVar.f8214a;
                    switch (str.hashCode()) {
                        case -2058172951:
                            if (str.equals("androidEqualizerBandSetGain")) {
                                c3 = 21;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -1987605894:
                            if (str.equals("setShuffleMode")) {
                                c3 = '\b';
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -1875704736:
                            if (str.equals("setSkipSilence")) {
                                c3 = 6;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -1540835818:
                            if (str.equals("concatenatingInsertAll")) {
                                c3 = 14;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -1484304041:
                            if (str.equals("setShuffleOrder")) {
                                c3 = '\t';
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -704119678:
                            if (str.equals("setCanUseNetworkResourcesForLiveStreamingWhilePaused")) {
                                c3 = 11;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -345307082:
                            if (str.equals("androidLoudnessEnhancerSetTargetGain")) {
                                c3 = 19;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -104999328:
                            if (str.equals("setAndroidAudioAttributes")) {
                                c3 = 17;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -48357143:
                            if (str.equals("setLoopMode")) {
                                c3 = 7;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 3327206:
                            if (str.equals("load")) {
                                c3 = 0;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 3443508:
                            if (str.equals("play")) {
                                c3 = 1;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 3526264:
                            if (str.equals("seek")) {
                                c3 = '\r';
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 106440182:
                            if (str.equals("pause")) {
                                c3 = 2;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 670514716:
                            if (str.equals("setVolume")) {
                                c3 = 3;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 845471111:
                            if (str.equals("concatenatingRemoveRange")) {
                                c3 = 15;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 986980643:
                            if (str.equals("concatenatingMove")) {
                                c3 = 16;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 1401390078:
                            if (str.equals("setPitch")) {
                                c3 = 5;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 1404354821:
                            if (str.equals("setSpeed")) {
                                c3 = 4;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 1454606831:
                            if (str.equals("setPreferredPeakBitRate")) {
                                c3 = '\f';
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 1624925565:
                            if (str.equals("androidEqualizerGetParameters")) {
                                c3 = 20;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 1631191096:
                            if (str.equals("setAutomaticallyWaitsToMinimizeStalling")) {
                                c3 = '\n';
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 2117606630:
                            if (str.equals("audioEffectSetEnabled")) {
                                c3 = 18;
                                break;
                            }
                            c3 = 65535;
                            break;
                        default:
                            c3 = 65535;
                            break;
                    }
                    Handler handler = this.P;
                    long j9 = -9223372036854775807L;
                    switch (c3) {
                        case 0:
                            Long R8 = R(oVar.a("initialPosition"));
                            Integer num = (Integer) oVar.a("initialIndex");
                            Map map = (Map) oVar.a("audioSource");
                            ArrayList O5 = O(map.get("children"));
                            AbstractC0251a[] abstractC0251aArr = new AbstractC0251a[O5.size()];
                            O5.toArray(abstractC0251aArr);
                            m0 H8 = H((List) U(map, "shuffleOrder"));
                            List asList = Arrays.asList(abstractC0251aArr);
                            if (R8 != null) {
                                j9 = R8.longValue() / 1000;
                            }
                            S(asList, H8, j9, num, (i) qVar);
                            break;
                        case 1:
                            X((i) qVar);
                            break;
                        case 2:
                            W();
                            ((i) qVar).c(new HashMap());
                            break;
                        case 3:
                            i0((float) ((Double) oVar.a("volume")).doubleValue());
                            ((i) qVar).c(new HashMap());
                            break;
                        case 4:
                            h0((float) ((Double) oVar.a("speed")).doubleValue());
                            ((i) qVar).c(new HashMap());
                            break;
                        case 5:
                            d0((float) ((Double) oVar.a("pitch")).doubleValue());
                            ((i) qVar).c(new HashMap());
                            break;
                        case 6:
                            g0(((Boolean) oVar.a("enabled")).booleanValue());
                            ((i) qVar).c(new HashMap());
                            break;
                        case 7:
                            c0(((Integer) oVar.a("loopMode")).intValue());
                            ((i) qVar).c(new HashMap());
                            break;
                        case '\b':
                            e0(((Integer) oVar.a("shuffleMode")).intValue() == 1);
                            ((i) qVar).c(new HashMap());
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            f0(oVar.a("audioSource"));
                            ((i) qVar).c(new HashMap());
                            break;
                        case '\n':
                            ((i) qVar).c(new HashMap());
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            ((i) qVar).c(new HashMap());
                            break;
                        case '\f':
                            ((i) qVar).c(new HashMap());
                            break;
                        case '\r':
                            Long R9 = R(oVar.a("position"));
                            Integer num2 = (Integer) oVar.a("index");
                            if (R9 != null) {
                                j9 = R9.longValue() / 1000;
                            }
                            Y(j9, num2, (i) qVar);
                            break;
                        case 14:
                            if (((String) oVar.a("id")).length() != 0) {
                                D(oVar.a("id")).C(((Integer) oVar.a("index")).intValue(), O(oVar.a("children")), handler, new a((i) qVar, 0));
                                D(oVar.a("id")).N(H((List) oVar.a("shuffleOrder")));
                                break;
                            } else {
                                this.f1167K.m(((Integer) oVar.a("index")).intValue(), O(oVar.a("children")));
                                this.f1167K.P(H((List) oVar.a("shuffleOrder")));
                                ((i) qVar).c(new HashMap());
                                break;
                            }
                        case 15:
                            if (((String) oVar.a("id")).length() != 0) {
                                D(oVar.a("id")).K(((Integer) oVar.a("startIndex")).intValue(), ((Integer) oVar.a("endIndex")).intValue(), handler, new a((i) qVar, 1));
                                D(oVar.a("id")).N(H((List) oVar.a("shuffleOrder")));
                                break;
                            } else {
                                this.f1167K.I(((Integer) oVar.a("startIndex")).intValue(), ((Integer) oVar.a("endIndex")).intValue());
                                this.f1167K.P(H((List) oVar.a("shuffleOrder")));
                                ((i) qVar).c(new HashMap());
                                break;
                            }
                        case 16:
                            if (((String) oVar.a("id")).length() != 0) {
                                D(oVar.a("id")).J(((Integer) oVar.a("currentIndex")).intValue(), ((Integer) oVar.a("newIndex")).intValue(), handler, new a((i) qVar, 2));
                                D(oVar.a("id")).N(H((List) oVar.a("shuffleOrder")));
                                break;
                            } else {
                                this.f1167K.f(((Integer) oVar.a("currentIndex")).intValue(), ((Integer) oVar.a("newIndex")).intValue());
                                this.f1167K.P(H((List) oVar.a("shuffleOrder")));
                                ((i) qVar).c(new HashMap());
                                break;
                            }
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            a0(((Integer) oVar.a("contentType")).intValue(), ((Integer) oVar.a("flags")).intValue(), ((Integer) oVar.a("usage")).intValue());
                            ((i) qVar).c(new HashMap());
                            break;
                        case 18:
                            d((String) oVar.a("type"), ((Boolean) oVar.a("enabled")).booleanValue());
                            ((i) qVar).c(new HashMap());
                            break;
                        case 19:
                            T(((Double) oVar.a("targetGain")).doubleValue());
                            ((i) qVar).c(new HashMap());
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            ((i) qVar).c(L());
                            break;
                        case 21:
                            M(((Integer) oVar.a("bandIndex")).intValue(), ((Double) oVar.a("gain")).doubleValue());
                            ((i) qVar).c(new HashMap());
                            break;
                        default:
                            ((i) qVar).b();
                            break;
                    }
                    n();
                } catch (Exception e9) {
                    e9.printStackTrace();
                    ((i) qVar).a(null, "Error: " + e9, e9.toString());
                    n();
                }
            } catch (IllegalStateException e10) {
                e10.printStackTrace();
                ((i) qVar).a(null, "Illegal state: " + e10.getMessage(), e10.toString());
                n();
            }
        } catch (Throwable th) {
            n();
            throw th;
        }
    }

    @Override // v0.InterfaceC1346I
    public final void r(int i9) {
        b0(i9);
        n();
    }

    @Override // v0.InterfaceC1346I
    public final void s(int i9) {
        if (i9 == 2) {
            k0();
            int i10 = this.f1173R;
            if (i10 != 3 && i10 != 2) {
                this.f1173R = 3;
                this.f1169M = null;
                this.f1170N = null;
                f();
            }
            Handler handler = this.P;
            c cVar = this.f1172Q;
            handler.removeCallbacks(cVar);
            handler.post(cVar);
            return;
        }
        if (i9 == 3) {
            if (this.f1167K.z()) {
                j0();
            }
            this.f1173R = 4;
            this.f1169M = null;
            this.f1170N = null;
            f();
            if (this.f1181u != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("duration", Q() == -9223372036854775807L ? null : Long.valueOf(Q() * 1000));
                this.f1181u.c(hashMap);
                this.f1181u = null;
                C1361d c1361d = this.f1157A;
                if (c1361d != null) {
                    this.f1167K.L(c1361d, false);
                    this.f1157A = null;
                }
            }
            i iVar = this.f1183w;
            if (iVar != null) {
                this.f1180t = null;
                iVar.c(new HashMap());
                this.f1183w = null;
                return;
            }
            return;
        }
        if (i9 != 4) {
            return;
        }
        if (this.f1173R != 5) {
            j0();
            this.f1173R = 5;
            this.f1169M = null;
            this.f1170N = null;
            f();
        }
        if (this.f1181u != null) {
            HashMap hashMap2 = new HashMap();
            hashMap2.put("duration", Q() == -9223372036854775807L ? null : Long.valueOf(Q() * 1000));
            this.f1181u.c(hashMap2);
            this.f1181u = null;
            C1361d c1361d2 = this.f1157A;
            if (c1361d2 != null) {
                this.f1167K.L(c1361d2, false);
                this.f1157A = null;
            }
        }
        i iVar2 = this.f1182v;
        if (iVar2 != null) {
            iVar2.c(new HashMap());
            this.f1182v = null;
        }
    }

    public final l u(Map map) {
        HashMap hashMap;
        String str;
        String str2 = null;
        if (map == null) {
            hashMap = null;
        } else {
            hashMap = new HashMap();
            for (Object obj : map.keySet()) {
                hashMap.put((String) obj, (String) map.get(obj));
            }
        }
        if (hashMap != null && (str2 = (String) hashMap.remove("User-Agent")) == null) {
            str2 = (String) hashMap.remove("user-agent");
        }
        Context context = this.f1174a;
        if (str2 == null) {
            String str3 = AbstractC1527v.f17731a;
            try {
                str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (PackageManager.NameNotFoundException unused) {
                str = "?";
            }
            str2 = v.n(h.e.l("just_audio/", str, " (Linux;Android "), Build.VERSION.RELEASE, ") AndroidXMedia3/1.8.0");
        }
        A0.n nVar = new A0.n(0);
        nVar.f67e = str2;
        nVar.f63a = true;
        if (hashMap != null && hashMap.size() > 0) {
            nVar.c(hashMap);
        }
        return new l(context, nVar);
    }

    public final void v() {
        Iterator it = this.f1163G.iterator();
        while (it.hasNext()) {
            ((AudioEffect) it.next()).release();
            it.remove();
        }
        this.f1164H.clear();
    }

    @Override // v0.InterfaceC1346I
    public final void w(C1340C c1340c) {
        int i9 = 0;
        while (true) {
            InterfaceC1339B[] interfaceC1339BArr = c1340c.f16755a;
            if (i9 >= interfaceC1339BArr.length) {
                return;
            }
            InterfaceC1339B interfaceC1339B = interfaceC1339BArr[i9];
            if (interfaceC1339B instanceof C1005c) {
                this.f1185y = (C1005c) interfaceC1339B;
                f();
            }
            i9++;
        }
    }
}
