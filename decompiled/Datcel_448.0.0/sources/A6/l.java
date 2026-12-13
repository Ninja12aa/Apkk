package A6;

import C0.C0014g;
import C0.C0023p;
import C0.C0030x;
import C0.H;
import C0.I;
import C0.K;
import C0.L;
import C0.S;
import C0.V;
import C0.q0;
import C0.s0;
import E0.RunnableC0042g;
import E0.w;
import I0.r;
import J5.C0133k;
import O0.A;
import O0.B;
import O0.C;
import O0.D;
import O0.G;
import O0.o;
import O0.u;
import O0.y;
import R2.s;
import S0.J;
import S0.a0;
import Y0.C0320c;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.metadata.HttpHeaders;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;
import v0.AbstractC1352O;
import v0.C1342E;
import v0.C1350M;
import v0.C1372o;
import x4.AbstractC1451L;
import x4.C1447H;
import x4.C1448I;
import x4.C1453N;
import x4.i0;
import x4.n0;
import x4.x0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.InterfaceC1511f;

/* loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f160a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f161b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f162c;

    public /* synthetic */ l(int i9, Object obj, Object obj2) {
        this.f160a = i9;
        this.f161b = obj;
        this.f162c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0246 A[Catch: IllegalArgumentException -> 0x00db, E -> 0x00de, TryCatch #0 {IllegalArgumentException -> 0x00db, blocks: (B:18:0x00bb, B:21:0x00e1, B:23:0x00e6, B:24:0x00e9, B:26:0x00f1, B:28:0x00f9, B:30:0x0105, B:31:0x0107, B:33:0x0123, B:35:0x0146, B:37:0x014e, B:38:0x0159, B:40:0x0154, B:41:0x015e, B:43:0x0162, B:45:0x0166, B:48:0x0179, B:50:0x017f, B:52:0x0191, B:55:0x0196, B:58:0x019e, B:59:0x01a5, B:60:0x01a6, B:62:0x01c6, B:63:0x01c9, B:64:0x01ce, B:65:0x01cf, B:68:0x01dd, B:71:0x01e9, B:74:0x01fe, B:75:0x0205, B:76:0x0206, B:78:0x020e, B:80:0x0215, B:82:0x021d, B:83:0x022d, B:88:0x023d, B:90:0x0246, B:93:0x0257, B:94:0x025f, B:97:0x0222, B:98:0x0229, B:99:0x0211, B:100:0x0273, B:102:0x0278, B:106:0x028c, B:108:0x0292, B:111:0x029f, B:113:0x02a7, B:115:0x02c2), top: B:9:0x00ab }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        String str;
        i0 i0Var;
        boolean z8;
        A0.l lVar = (A0.l) this.f161b;
        AbstractC1451L abstractC1451L = (AbstractC1451L) this.f162c;
        O0.n nVar = (O0.n) lVar.f51c;
        nVar.getClass();
        Pattern pattern = A.f4767a;
        CharSequence charSequence = (CharSequence) abstractC1451L.get(0);
        Pattern pattern2 = A.f4768b;
        boolean matches = pattern2.matcher(charSequence).matches();
        D0.k kVar = nVar.f4904t;
        if (!matches) {
            Matcher matcher = A.f4767a.matcher((CharSequence) abstractC1451L.get(0));
            AbstractC1506a.c(matcher.matches());
            String group = matcher.group(1);
            group.getClass();
            A.a(group);
            String group2 = matcher.group(2);
            group2.getClass();
            Uri.parse(group2);
            int indexOf = abstractC1451L.indexOf(StringUtils.EMPTY);
            AbstractC1506a.c(indexOf > 0);
            List subList = abstractC1451L.subList(1, indexOf);
            D0.n nVar2 = new D0.n(10);
            nVar2.n(subList);
            o oVar = new o(nVar2);
            new p5.e(A.f4774h, 2).b(abstractC1451L.subList(indexOf + 1, abstractC1451L.size()));
            String b9 = oVar.b("CSeq");
            b9.getClass();
            int parseInt = Integer.parseInt(b9);
            O0.n nVar3 = (O0.n) kVar.f1286c;
            o oVar2 = new o(new D0.n(nVar3.f4900c, parseInt, nVar3.f4908x));
            D0.k kVar2 = new D0.k();
            kVar2.f1284a = 405;
            kVar2.f1285b = oVar2;
            kVar2.f1286c = StringUtils.EMPTY;
            o oVar3 = (o) kVar2.f1285b;
            AbstractC1506a.c(oVar3.b("CSeq") != null);
            C1447H c1447h = new C1447H(4);
            int i9 = kVar2.f1284a;
            if (i9 == 200) {
                str = "OK";
            } else if (i9 == 461) {
                str = "Unsupported Transport";
            } else if (i9 == 500) {
                str = "Internal Server Error";
            } else if (i9 == 505) {
                str = "RTSP Version Not Supported";
            } else if (i9 == 301) {
                str = "Move Permanently";
            } else if (i9 == 302) {
                str = "Move Temporarily";
            } else if (i9 == 400) {
                str = "Bad Request";
            } else if (i9 == 401) {
                str = "Unauthorized";
            } else if (i9 == 404) {
                str = "Not Found";
            } else if (i9 != 405) {
                switch (i9) {
                    case 454:
                        str = "Session Not Found";
                        break;
                    case 455:
                        str = "Method Not Valid In This State";
                        break;
                    case 456:
                        str = "Header Field Not Valid";
                        break;
                    case 457:
                        str = "Invalid Range";
                        break;
                    default:
                        throw new IllegalArgumentException();
                }
            } else {
                str = "Method Not Allowed";
            }
            String str2 = AbstractC1527v.f17731a;
            Locale locale = Locale.US;
            c1447h.a("RTSP/1.0 " + i9 + StringUtils.SPACE + str);
            C1453N c1453n = oVar3.f4911a;
            x0 it = c1453n.f17511d.keySet().iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                AbstractC1451L d4 = c1453n.d(str3);
                for (int i10 = 0; i10 < d4.size(); i10++) {
                    c1447h.a(String.format(Locale.US, "%s: %s", str3, d4.get(i10)));
                }
            }
            c1447h.a(StringUtils.EMPTY);
            c1447h.a((String) kVar2.f1286c);
            nVar3.f4906v.b(c1447h.f());
            kVar.f1284a = Math.max(kVar.f1284a, parseInt + 1);
            return;
        }
        Matcher matcher2 = pattern2.matcher((CharSequence) abstractC1451L.get(0));
        AbstractC1506a.c(matcher2.matches());
        String group3 = matcher2.group(1);
        group3.getClass();
        int parseInt2 = Integer.parseInt(group3);
        int indexOf2 = abstractC1451L.indexOf(StringUtils.EMPTY);
        AbstractC1506a.c(indexOf2 > 0);
        List subList2 = abstractC1451L.subList(1, indexOf2);
        D0.n nVar4 = new D0.n(10);
        nVar4.n(subList2);
        o oVar4 = new o(nVar4);
        String b10 = new p5.e(A.f4774h, 2).b(abstractC1451L.subList(indexOf2 + 1, abstractC1451L.size()));
        String b11 = oVar4.b("CSeq");
        b11.getClass();
        int parseInt3 = Integer.parseInt(b11);
        SparseArray sparseArray = nVar.f4903f;
        B b12 = (B) sparseArray.get(parseInt3);
        if (b12 == null) {
            return;
        }
        sparseArray.remove(parseInt3);
        F0.i iVar = nVar.f4898a;
        int i11 = b12.f4776b;
        try {
            try {
                if (parseInt2 != 200) {
                    if (parseInt2 == 401) {
                        if (nVar.f4907w == null || nVar.f4895D) {
                            O0.n.a(nVar, new F0.b(A.g(i11) + StringUtils.SPACE + parseInt2));
                            return;
                        }
                        AbstractC1451L d7 = oVar4.f4911a.d(o.a("WWW-Authenticate"));
                        if (d7.isEmpty()) {
                            throw C1342E.b("Missing WWW-Authenticate header in a 401 response.", null);
                        }
                        for (int i12 = 0; i12 < d7.size(); i12++) {
                            t3.o e9 = A.e((String) d7.get(i12));
                            nVar.f4892A = e9;
                            if (e9.f16298b == 2) {
                                break;
                            }
                        }
                        kVar.p();
                        nVar.f4895D = true;
                        return;
                    }
                    if (parseInt2 == 461) {
                        String str4 = A.g(i11) + StringUtils.SPACE + parseInt2;
                        String b13 = b12.f4777c.b("Transport");
                        b13.getClass();
                        O0.n.a(nVar, (i11 != 10 || b13.contains("TCP")) ? new F0.b(str4) : new u(str4));
                        return;
                    }
                    if (parseInt2 != 301 && parseInt2 != 302) {
                        O0.n.a(nVar, new F0.b(A.g(i11) + StringUtils.SPACE + parseInt2));
                        return;
                    }
                    if (nVar.f4893B != -1) {
                        nVar.f4893B = 0;
                    }
                    String b14 = oVar4.b(HttpHeaders.LOCATION);
                    if (b14 == null) {
                        iVar.f("Redirection without new location.", null);
                        return;
                    }
                    Uri parse = Uri.parse(b14);
                    nVar.f4905u = parse;
                    G0.u d9 = A.d(parse);
                    if (d9 != null) {
                        nVar.f4907w = d9;
                    }
                    Uri uri = nVar.f4905u;
                    String str5 = nVar.f4908x;
                    kVar.getClass();
                    kVar.q(kVar.k(2, str5, n0.e(1, new Object[]{"Accept", "application/sdp"}, null), uri));
                    return;
                }
                switch (i11) {
                    case 1:
                    case 3:
                    case 7:
                    case 8:
                    case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    case 12:
                        return;
                    case 2:
                        lVar.U(new A0.l(24, oVar4, G.a(b10)));
                        return;
                    case 4:
                        AbstractC1451L D8 = AbstractC1451L.D(A.b(oVar4.b("Public")));
                        if (nVar.f4910z != null) {
                            return;
                        }
                        if (!D8.isEmpty() && !D8.contains(2)) {
                            iVar.f("DESCRIBE not supported.", null);
                            return;
                        }
                        Uri uri2 = nVar.f4905u;
                        String str6 = nVar.f4908x;
                        kVar.getClass();
                        kVar.q(kVar.k(2, str6, n0.e(1, new Object[]{"Accept", "application/sdp"}, null), uri2));
                        return;
                    case 5:
                        lVar.V();
                        return;
                    case 6:
                        String b15 = oVar4.b("Range");
                        C a2 = b15 == null ? C.f4779c : C.a(b15);
                        try {
                            String b16 = oVar4.b("RTP-Info");
                            if (b16 == null) {
                                C1448I c1448i = AbstractC1451L.f17499b;
                                i0Var = i0.f17552e;
                            } else {
                                i0Var = D.a(nVar.f4905u, b16);
                            }
                        } catch (C1342E unused) {
                            C1448I c1448i2 = AbstractC1451L.f17499b;
                            i0Var = i0.f17552e;
                        }
                        AbstractC1451L D9 = AbstractC1451L.D(i0Var);
                        int i13 = nVar.f4893B;
                        if (i13 != 1 && i13 != 2) {
                            z8 = false;
                            AbstractC1506a.i(z8);
                            nVar.f4893B = 2;
                            if (nVar.f4910z == null) {
                                long j9 = nVar.f4909y / 2;
                                O0.m mVar = new O0.m(nVar, j9);
                                nVar.f4910z = mVar;
                                if (!mVar.f4890c) {
                                    mVar.f4890c = true;
                                    mVar.f4888a.postDelayed(mVar, j9);
                                }
                            }
                            nVar.f4897F = -9223372036854775807L;
                            nVar.f4899b.e(AbstractC1527v.M(a2.f4781a), D9);
                            return;
                        }
                        z8 = true;
                        AbstractC1506a.i(z8);
                        nVar.f4893B = 2;
                        if (nVar.f4910z == null) {
                        }
                        nVar.f4897F = -9223372036854775807L;
                        nVar.f4899b.e(AbstractC1527v.M(a2.f4781a), D9);
                        return;
                    case 10:
                        String b17 = oVar4.b("Session");
                        String b18 = oVar4.b("Transport");
                        if (b17 == null || b18 == null) {
                            throw C1342E.b("Missing mandatory session or transport header", null);
                        }
                        F0.l c3 = A.c(b17);
                        AbstractC1506a.i(nVar.f4893B != -1);
                        nVar.f4893B = 1;
                        nVar.f4908x = (String) c3.f2180c;
                        nVar.f4909y = c3.f2179b;
                        nVar.b();
                        return;
                    default:
                        throw new IllegalStateException();
                }
            } catch (IllegalArgumentException e10) {
                e = e10;
                O0.n.a(nVar, new F0.b(e));
            }
        } catch (C1342E e11) {
            e = e11;
            O0.n.a(nVar, new F0.b(e));
        }
    }

    private final void b() {
        E0.h hVar = (E0.h) this.f161b;
        C0014g c0014g = (C0014g) this.f162c;
        hVar.getClass();
        synchronized (c0014g) {
        }
        I i9 = hVar.f1924b;
        String str = AbstractC1527v.f17731a;
        L l = i9.f636a;
        D0.f fVar = l.f687s;
        D0.a I8 = fVar.I((J) fVar.f1259d.f10780e);
        fVar.M(I8, 1020, new C0030x(I8, c0014g, 8));
        l.f655O = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x012c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j9;
        boolean z8;
        L5.c cVar;
        w wVar;
        int i9;
        B5.a aVar;
        int i10 = 9;
        boolean z9 = true;
        switch (this.f160a) {
            case 0:
                ((n) this.f161b).f166b.c(this.f162c);
                return;
            case 1:
                L l = (L) this.f161b;
                S s5 = (S) this.f162c;
                int i11 = l.f646F - s5.f710b;
                l.f646F = i11;
                if (s5.f712d) {
                    l.f647G = s5.f713e;
                    l.f648H = true;
                }
                if (i11 == 0) {
                    AbstractC1352O abstractC1352O = ((C0.n0) s5.f714f).f961a;
                    if (!l.f673e0.f961a.p() && abstractC1352O.p()) {
                        l.f675f0 = -1;
                        l.f677g0 = 0L;
                    }
                    if (!abstractC1352O.p()) {
                        List asList = Arrays.asList(((s0) abstractC1352O).f1002i);
                        AbstractC1506a.i(asList.size() == l.f684p.size());
                        for (int i12 = 0; i12 < asList.size(); i12++) {
                            ((K) l.f684p.get(i12)).f640b = (AbstractC1352O) asList.get(i12);
                        }
                    }
                    long j10 = -9223372036854775807L;
                    if (l.f648H) {
                        if (((C0.n0) s5.f714f).f962b.equals(l.f673e0.f962b) && ((C0.n0) s5.f714f).f964d == l.f673e0.f977s) {
                            z9 = false;
                        }
                        if (z9) {
                            if (abstractC1352O.p() || ((C0.n0) s5.f714f).f962b.b()) {
                                j10 = ((C0.n0) s5.f714f).f964d;
                            } else {
                                C0.n0 n0Var = (C0.n0) s5.f714f;
                                J j11 = n0Var.f962b;
                                long j12 = n0Var.f964d;
                                Object obj = j11.f5898a;
                                C1350M c1350m = l.f683o;
                                abstractC1352O.g(obj, c1350m);
                                j10 = j12 + c1350m.f16784e;
                            }
                        }
                        j9 = j10;
                        z8 = z9;
                    } else {
                        j9 = -9223372036854775807L;
                        z8 = false;
                    }
                    l.f648H = false;
                    l.W((C0.n0) s5.f714f, 1, z8, l.f647G, j9, -1, false);
                    return;
                }
                return;
            case 2:
                q0 q0Var = (q0) this.f162c;
                ((V) this.f161b).getClass();
                try {
                    synchronized (q0Var) {
                    }
                    try {
                        q0Var.f988a.q(q0Var.f990c, q0Var.f991d);
                        return;
                    } finally {
                        q0Var.a(true);
                    }
                } catch (C0023p e9) {
                    AbstractC1506a.n("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e9);
                    throw new RuntimeException(e9);
                }
            case 3:
                ((D0.l) this.f161b).f1292d.reportTrackChangeEvent((TrackChangeEvent) this.f162c);
                return;
            case 4:
                ((D0.l) this.f161b).f1292d.reportNetworkEvent((NetworkEvent) this.f162c);
                return;
            case 5:
                ((D0.l) this.f161b).f1292d.reportPlaybackErrorEvent((PlaybackErrorEvent) this.f162c);
                return;
            case 6:
                ((D0.l) this.f161b).f1292d.reportPlaybackMetrics((PlaybackMetrics) this.f162c);
                return;
            case 7:
                ((D0.l) this.f161b).f1292d.reportPlaybackStateEvent((PlaybackStateEvent) this.f162c);
                return;
            case 8:
                D6.g gVar = (D6.g) this.f161b;
                gVar.getClass();
                D6.f fVar = (D6.f) this.f162c;
                fVar.f1546b.run();
                gVar.f1552f = fVar;
                gVar.f1551e.run();
                return;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                D6.i iVar = (D6.i) this.f161b;
                D6.g gVar2 = (D6.g) this.f162c;
                synchronized (iVar) {
                    HashSet hashSet = new HashSet((HashSet) iVar.f1557e);
                    ((HashSet) iVar.f1558f).remove(gVar2);
                    ((HashSet) iVar.f1557e).add(gVar2);
                    D6.f fVar2 = gVar2.f1552f;
                    if (fVar2 == null || (cVar = fVar2.f1545a) == null || !((D6.e) cVar.f4340a).j()) {
                        D6.f fVar3 = gVar2.f1552f;
                        if ((fVar3 != null ? fVar3.a() : null) != null) {
                            HashMap hashMap = (HashMap) iVar.f1559t;
                            D6.f fVar4 = gVar2.f1552f;
                            hashMap.remove(fVar4 != null ? fVar4.a() : null);
                        }
                    }
                    iVar.g(gVar2);
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        iVar.g((D6.g) it.next());
                    }
                }
                return;
            case 10:
                E0.h hVar = (E0.h) this.f161b;
                C0014g c0014g = (C0014g) this.f162c;
                hVar.getClass();
                synchronized (c0014g) {
                }
                I i13 = hVar.f1924b;
                String str = AbstractC1527v.f17731a;
                D0.f fVar5 = i13.f636a.f687s;
                fVar5.M(fVar5.I((J) fVar5.f1259d.f10780e), 1013, new D0.c(7));
                return;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                E0.i iVar2 = (E0.i) this.f162c;
                E0.h hVar2 = ((E0.C) ((L5.c) this.f161b).f4340a).f1856S0;
                Handler handler = hVar2.f1923a;
                if (handler != null) {
                    handler.post(new RunnableC0042g(hVar2, iVar2, i10));
                    return;
                }
                return;
            case 12:
                String str2 = (String) this.f161b;
                String buttonText = (String) this.f162c;
                kotlin.jvm.internal.k.f(buttonText, "$buttonText");
                HashSet hashSet2 = H2.f.f2836e;
                H2.a.j(str2, buttonText, new float[0]);
                return;
            case 13:
                ((J0.b) ((I0.l) ((r) this.f161b).f3164c.f4340a).f3096b.f3288d.get(((I0.k) this.f162c).f3084z)).c(true);
                return;
            case 14:
                ((I6.b) this.f161b).f3261b.b((ArrayList) this.f162c);
                return;
            case 15:
                J0.b bVar = (J0.b) this.f161b;
                bVar.f3279v = false;
                bVar.e((Uri) this.f162c);
                return;
            case 16:
                ((C0133k) this.f161b).a((Intent) this.f162c);
                return;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f162c;
                try {
                    taskCompletionSource.setResult(((J5.u) this.f161b).a());
                    return;
                } catch (Exception e10) {
                    taskCompletionSource.setException(e10);
                    return;
                }
            case 18:
                ((K.b) this.f161b).i((Typeface) this.f162c);
                return;
            case 19:
                a();
                return;
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                y yVar = (y) this.f161b;
                byte[] bArr = (byte[]) this.f162c;
                yVar.getClass();
                try {
                    yVar.f4962a.write(bArr);
                    return;
                } catch (Exception unused) {
                    if (yVar.f4965d.f4972f) {
                        return;
                    }
                    A0.l lVar = yVar.f4965d.f4967a;
                    return;
                }
            case 21:
                s this$0 = (s) this.f161b;
                Bundle bundle = (Bundle) this.f162c;
                if (O2.a.b(s.class)) {
                    return;
                }
                try {
                    kotlin.jvm.internal.k.f(this$0, "this$0");
                    kotlin.jvm.internal.k.f(bundle, "$bundle");
                    this$0.f5816b.r("fb_mobile_login_heartbeat", bundle);
                    return;
                } catch (Throwable th) {
                    O2.a.a(th, s.class);
                    return;
                }
            case 22:
                ((InterfaceC1511f) this.f161b).accept(this.f162c);
                return;
            case 23:
                ((a0) this.f161b).E((a1.C) this.f162c);
                return;
            case 24:
                U4.c cVar2 = (U4.c) this.f161b;
                cVar2.getClass();
                String str3 = (String) U4.f.f6804b.f2012b;
                Z4.l lVar2 = cVar2.f6793c.f6805a;
                String string = ((SharedPreferences) lVar2.get()).getString("com.google.firebase.appcheck.TOKEN_TYPE", null);
                String string2 = ((SharedPreferences) lVar2.get()).getString("com.google.firebase.appcheck.APP_CHECK_TOKEN", null);
                if (string != null && string2 != null) {
                    try {
                    } catch (IllegalArgumentException e11) {
                        StringBuilder l8 = h.e.l("Failed to parse TokenType of stored token  with type [", string, "] with exception: ");
                        l8.append(e11.getMessage());
                        Log.e(str3, l8.toString(), null);
                        ((SharedPreferences) lVar2.get()).edit().remove("com.google.firebase.appcheck.APP_CHECK_TOKEN").remove("com.google.firebase.appcheck.TOKEN_TYPE").apply();
                    }
                    if (string == null) {
                        throw new NullPointerException("Name is null");
                    }
                    if (string.equals("DEFAULT_APP_CHECK_TOKEN")) {
                        i9 = 1;
                    } else {
                        if (!string.equals("UNKNOWN_APP_CHECK_TOKEN")) {
                            throw new IllegalArgumentException("No enum constant com.google.firebase.appcheck.internal.StorageHelper.TokenType.".concat(string));
                        }
                        i9 = 2;
                    }
                    int d4 = B.j.d(i9);
                    if (d4 == 0) {
                        wVar = w.b(string2);
                    } else if (d4 != 1) {
                        Log.e(str3, "Reached unreachable section in #retrieveAppCheckToken()", null);
                    } else {
                        wVar = w.a(string2);
                    }
                    if (wVar != null) {
                        cVar2.f6800j = wVar;
                    }
                    ((TaskCompletionSource) this.f162c).setResult(null);
                    return;
                }
                wVar = null;
                if (wVar != null) {
                }
                ((TaskCompletionSource) this.f162c).setResult(null);
                return;
            case 25:
                ((C0320c) ((R2.C) this.f161b).f5718c).f7660g.a((v0.a0) this.f162c);
                return;
            case 26:
                E0.h hVar3 = (E0.h) this.f161b;
                hVar3.getClass();
                String str4 = AbstractC1527v.f17731a;
                L l9 = hVar3.f1924b.f636a;
                v0.a0 a0Var = (v0.a0) this.f162c;
                l9.f670c0 = a0Var;
                l9.m.e(25, new H(a0Var));
                return;
            case 27:
                E0.h hVar4 = (E0.h) this.f161b;
                hVar4.getClass();
                String str5 = AbstractC1527v.f17731a;
                L l10 = hVar4.f1924b.f636a;
                l10.f655O = (C1372o) this.f162c;
                D0.f fVar6 = l10.f687s;
                fVar6.M(fVar6.L(), 1017, new D0.c(i10));
                return;
            case 28:
                b();
                return;
            default:
                Z4.n nVar = (Z4.n) this.f161b;
                B5.b bVar2 = (B5.b) this.f162c;
                if (nVar.f8163b != Z4.n.f8161d) {
                    throw new IllegalStateException("provide() can be called only once.");
                }
                synchronized (nVar) {
                    aVar = nVar.f8162a;
                    nVar.f8162a = null;
                    nVar.f8163b = bVar2;
                }
                aVar.a(bVar2);
                return;
        }
    }

    public /* synthetic */ l(Object obj, Object obj2, Object obj3, int i9) {
        this.f160a = i9;
        this.f161b = obj;
        this.f162c = obj2;
    }
}
