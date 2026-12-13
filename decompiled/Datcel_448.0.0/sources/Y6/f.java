package Y6;

import I.RunnableC0054c;
import R2.C;
import Z6.o;
import Z6.p;
import Z6.r;
import a3.InterfaceC0361b;
import android.content.Context;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Window;
import android.widget.TextView;
import androidx.media.AudioAttributesImpl;
import androidx.media.AudioAttributesImplApi21;
import b6.C0446a;
import b6.C0447b;
import b6.C0448c;
import c0.C0510s;
import com.google.android.gms.common.api.internal.A;
import com.google.android.gms.common.internal.InterfaceC0570e;
import g5.C0764g;
import i0.C0801g;
import j5.AbstractC0876n;
import j5.InterfaceC0868f;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Vector;
import k.x;
import l0.C0967z;
import l5.C0980c;
import m5.InterfaceC0992a;
import m5.InterfaceC0993b;
import o2.C1029a;
import o5.q;
import o5.s;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import p.D;
import p.w;
import q.C1120k;
import q.InterfaceC1128o;
import q2.I;
import r2.C1196j;
import v0.C1340C;
import x7.C1502k;
import y0.C1521p;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public class f implements p, T7.d, com.dexterous.flutterlocalnotifications.h, InterfaceC0570e, InterfaceC0361b, InterfaceC0868f, io.flutter.plugin.editing.a, w, InterfaceC0993b, InterfaceC1128o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8064a;

    /* renamed from: b, reason: collision with root package name */
    public Object f8065b;

    public /* synthetic */ f(Object obj, int i9) {
        this.f8064a = i9;
        this.f8065b = obj;
    }

    @Override // T7.d
    public Object E(T7.e eVar, InterfaceC1572f interfaceC1572f) {
        Object E8 = ((C) this.f8065b).E(new C0510s(eVar, 0), interfaceC1572f);
        return E8 == A7.a.f168a ? E8 : C1502k.f17666a;
    }

    @Override // p.w
    public void a(p.l lVar, boolean z8) {
        switch (this.f8064a) {
            case 18:
                ((x) this.f8065b).q(lVar);
                break;
            default:
                if (lVar instanceof D) {
                    ((D) lVar).f14749M.k().c(false);
                }
                w wVar = ((C1120k) this.f8065b).f15317e;
                if (wVar != null) {
                    wVar.a(lVar, z8);
                    break;
                }
                break;
        }
    }

    @Override // m5.InterfaceC0993b
    public o5.m b(o5.m mVar, o5.m mVar2, P6.c cVar) {
        s<q> sVar;
        AbstractC0876n.b("Can't use IndexedNode that doesn't have filter's index", mVar2.f14687c == ((o5.l) this.f8065b));
        if (cVar != null) {
            Iterator it = mVar.f14685a.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                sVar = mVar2.f14685a;
                if (!hasNext) {
                    break;
                }
                q qVar = (q) it.next();
                if (!sVar.h(qVar.f14694a)) {
                    cVar.g(new C0980c(1, o5.m.k(qVar.f14695b), qVar.f14694a, null, null));
                }
            }
            if (!sVar.o()) {
                for (q qVar2 : sVar) {
                    o5.c cVar2 = qVar2.f14694a;
                    s sVar2 = mVar.f14685a;
                    boolean h9 = sVar2.h(cVar2);
                    s sVar3 = qVar2.f14695b;
                    o5.c cVar3 = qVar2.f14694a;
                    if (h9) {
                        s r9 = sVar2.r(cVar3);
                        if (!r9.equals(sVar3)) {
                            cVar.g(new C0980c(4, o5.m.k(sVar3), cVar3, null, o5.m.k(r9)));
                        }
                    } else {
                        cVar.g(new C0980c(2, o5.m.k(sVar3), cVar3, null, null));
                    }
                }
            }
        }
        return mVar2;
    }

    @Override // m5.InterfaceC0993b
    public boolean d() {
        return false;
    }

    @Override // j5.InterfaceC0868f
    public Object e(C0764g c0764g, Object obj, Object obj2) {
        Iterator it = ((Map) obj).entrySet().iterator();
        while (it.hasNext()) {
            i5.d dVar = (i5.d) ((Map.Entry) it.next()).getValue();
            if (!dVar.f12568d) {
                ((i5.e) this.f8065b).f(new i5.d(dVar.f12565a, dVar.f12566b, dVar.f12567c, true, dVar.f12569e));
            }
        }
        return null;
    }

    @Override // m5.InterfaceC0993b
    public o5.l f() {
        return (o5.l) this.f8065b;
    }

    @Override // m5.InterfaceC0993b
    public o5.m g(o5.m mVar, o5.c cVar, s sVar, C0764g c0764g, InterfaceC0992a interfaceC0992a, P6.c cVar2) {
        AbstractC0876n.b("The index must match the filter", mVar.f14687c == ((o5.l) this.f8065b));
        s sVar2 = mVar.f14685a;
        s r9 = sVar2.r(cVar);
        if (!r9.m(c0764g).equals(sVar.m(c0764g)) || r9.isEmpty() != sVar.isEmpty()) {
            if (cVar2 != null) {
                if (sVar.isEmpty()) {
                    if (sVar2.h(cVar)) {
                        cVar2.g(new C0980c(1, o5.m.k(r9), cVar, null, null));
                    } else {
                        AbstractC0876n.b("A child remove without an old child only makes sense on a leaf node", sVar2.o());
                    }
                } else if (r9.isEmpty()) {
                    cVar2.g(new C0980c(2, o5.m.k(sVar), cVar, null, null));
                } else {
                    cVar2.g(new C0980c(4, o5.m.k(sVar), cVar, null, o5.m.k(r9)));
                }
            }
            if (!sVar2.o() || !sVar.isEmpty()) {
                return mVar.v(cVar, sVar);
            }
        }
        return mVar;
    }

    @Override // w7.a
    public Object get() {
        String packageName = ((Context) ((H0.c) this.f8065b).f2484a).getPackageName();
        if (packageName != null) {
            return packageName;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // m5.InterfaceC0993b
    public o5.m h(o5.m mVar, s sVar) {
        return mVar.f14685a.isEmpty() ? mVar : new o5.m(mVar.f14685a.j(sVar), mVar.f14687c, mVar.f14686b);
    }

    @Override // com.dexterous.flutterlocalnotifications.h
    public void i(boolean z8) {
        ((Z6.q) this.f8065b).c(Boolean.valueOf(z8));
    }

    @Override // p.w
    public boolean j(p.l lVar) {
        switch (this.f8064a) {
            case 18:
                Window.Callback callback = ((x) this.f8065b).f13657y.getCallback();
                if (callback == null) {
                    return true;
                }
                callback.onMenuOpened(108, lVar);
                return true;
            default:
                C1120k c1120k = (C1120k) this.f8065b;
                if (lVar == c1120k.f15315c) {
                    return false;
                }
                ((D) lVar).f14750N.getClass();
                c1120k.getClass();
                w wVar = c1120k.f15317e;
                if (wVar != null) {
                    return wVar.j(lVar);
                }
                return false;
        }
    }

    public void k(byte[] bArr) {
        for (byte b9 : bArr) {
            ((Vector) this.f8065b).add(Byte.valueOf(b9));
        }
    }

    @Override // com.dexterous.flutterlocalnotifications.h
    public void l() {
        ((Z6.q) this.f8065b).a(null, "permissionRequestInProgress", "Another permission request is already in progress");
    }

    public void m(int i9) {
        byte[] bArr = {27, 97, 0};
        bArr[2] = (byte) B.j.d(i9);
        k(bArr);
    }

    public void n(int i9, int i10) {
        byte b9 = i9 == 2 ? (byte) 8 : (byte) 0;
        if (i10 == 2) {
            b9 = (byte) (b9 | 128);
        }
        byte[] bArr = {27, 33, 0};
        bArr[2] = b9;
        k(bArr);
    }

    public AudioAttributesImpl o() {
        return new AudioAttributesImplApi21(((AudioAttributes.Builder) this.f8065b).build());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // Z6.p
    public void onMethodCall(o oVar, Z6.q qVar) {
        char c3;
        char c9;
        int i9 = 2;
        switch (this.f8064a) {
            case 0:
                C c10 = (C) this.f8065b;
                if (((h) c10.f5718c) == null) {
                    return;
                }
                String str = oVar.f8214a;
                str.getClass();
                Object obj = oVar.f8215b;
                switch (str.hashCode()) {
                    case -1352294148:
                        if (str.equals("create")) {
                            c3 = 0;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case -1019779949:
                        if (str.equals(MimeTypesReaderMetKeys.MATCH_OFFSET_ATTR)) {
                            c3 = 1;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case -934437708:
                        if (str.equals("resize")) {
                            c3 = 2;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case -756050293:
                        if (str.equals("clearFocus")) {
                            c3 = 3;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case -308988850:
                        if (str.equals("synchronizeToNativeViewHierarchy")) {
                            c3 = 4;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 110550847:
                        if (str.equals("touch")) {
                            c3 = 5;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 576796989:
                        if (str.equals("setDirection")) {
                            c3 = 6;
                            break;
                        }
                        c3 = 65535;
                        break;
                    case 1671767583:
                        if (str.equals("dispose")) {
                            c3 = 7;
                            break;
                        }
                        c3 = 65535;
                        break;
                    default:
                        c3 = 65535;
                        break;
                }
                switch (c3) {
                    case 0:
                        Map map = (Map) obj;
                        boolean z8 = map.containsKey("hybrid") && ((Boolean) map.get("hybrid")).booleanValue();
                        ByteBuffer wrap = map.containsKey("params") ? ByteBuffer.wrap((byte[]) map.get("params")) : null;
                        try {
                            if (z8) {
                                ((h) c10.f5718c).j(new c(((Integer) map.get("id")).intValue(), (String) map.get("viewType"), 0.0d, 0.0d, 0.0d, 0.0d, ((Integer) map.get("direction")).intValue(), 3, wrap));
                                ((i) qVar).c(null);
                                return;
                            }
                            if (map.containsKey("hybridFallback") && ((Boolean) map.get("hybridFallback")).booleanValue()) {
                                r11 = true;
                            }
                            long b9 = ((h) c10.f5718c).b(new c(((Integer) map.get("id")).intValue(), (String) map.get("viewType"), map.containsKey("top") ? ((Double) map.get("top")).doubleValue() : 0.0d, map.containsKey("left") ? ((Double) map.get("left")).doubleValue() : 0.0d, ((Double) map.get("width")).doubleValue(), ((Double) map.get("height")).doubleValue(), ((Integer) map.get("direction")).intValue(), r11 ? 2 : 1, wrap));
                            if (b9 != -2) {
                                ((i) qVar).c(Long.valueOf(b9));
                                return;
                            } else {
                                if (!r11) {
                                    throw new AssertionError("Platform view attempted to fall back to hybrid mode when not requested.");
                                }
                                ((i) qVar).c(null);
                                return;
                            }
                        } catch (IllegalStateException e9) {
                            ((i) qVar).a(null, "error", Log.getStackTraceString(e9));
                            return;
                        }
                    case 1:
                        Map map2 = (Map) obj;
                        try {
                            ((h) c10.f5718c).e(((Integer) map2.get("id")).intValue(), ((Double) map2.get("top")).doubleValue(), ((Double) map2.get("left")).doubleValue());
                            ((i) qVar).c(null);
                            return;
                        } catch (IllegalStateException e10) {
                            ((i) qVar).a(null, "error", Log.getStackTraceString(e10));
                            return;
                        }
                    case 2:
                        Map map3 = (Map) obj;
                        try {
                            ((h) c10.f5718c).p(new g(((Integer) map3.get("id")).intValue(), ((Double) map3.get("width")).doubleValue(), ((Double) map3.get("height")).doubleValue()), new e((i) qVar));
                            return;
                        } catch (IllegalStateException e11) {
                            ((i) qVar).a(null, "error", Log.getStackTraceString(e11));
                            return;
                        }
                    case 3:
                        try {
                            ((h) c10.f5718c).m(((Integer) obj).intValue());
                            ((i) qVar).c(null);
                            return;
                        } catch (IllegalStateException e12) {
                            ((i) qVar).a(null, "error", Log.getStackTraceString(e12));
                            return;
                        }
                    case 4:
                        try {
                            ((h) c10.f5718c).c(((Boolean) obj).booleanValue());
                            ((i) qVar).c(null);
                            return;
                        } catch (IllegalStateException e13) {
                            ((i) qVar).a(null, "error", Log.getStackTraceString(e13));
                            return;
                        }
                    case 5:
                        List list = (List) obj;
                        try {
                            ((h) c10.f5718c).r(new d(((Integer) list.get(0)).intValue(), (Number) list.get(1), (Number) list.get(2), ((Integer) list.get(3)).intValue(), ((Integer) list.get(4)).intValue(), list.get(5), list.get(6), ((Integer) list.get(7)).intValue(), ((Integer) list.get(8)).intValue(), (float) ((Double) list.get(9)).doubleValue(), (float) ((Double) list.get(10)).doubleValue(), ((Integer) list.get(11)).intValue(), ((Integer) list.get(12)).intValue(), ((Integer) list.get(13)).intValue(), ((Integer) list.get(14)).intValue(), ((Number) list.get(15)).longValue()));
                            ((i) qVar).c(null);
                            return;
                        } catch (IllegalStateException e14) {
                            ((i) qVar).a(null, "error", Log.getStackTraceString(e14));
                            return;
                        }
                    case 6:
                        Map map4 = (Map) obj;
                        try {
                            ((h) c10.f5718c).f(((Integer) map4.get("id")).intValue(), ((Integer) map4.get("direction")).intValue());
                            ((i) qVar).c(null);
                            return;
                        } catch (IllegalStateException e15) {
                            ((i) qVar).a(null, "error", Log.getStackTraceString(e15));
                            return;
                        }
                    case 7:
                        try {
                            ((h) c10.f5718c).q(((Integer) ((Map) obj).get("id")).intValue());
                            ((i) qVar).c(null);
                            return;
                        } catch (IllegalStateException e16) {
                            ((i) qVar).a(null, "error", Log.getStackTraceString(e16));
                            return;
                        }
                    default:
                        ((i) qVar).b();
                        return;
                }
            case 1:
                String str2 = oVar.f8214a;
                str2.getClass();
                O1.e eVar = (O1.e) this.f8065b;
                if (!str2.equals("get")) {
                    if (!str2.equals("put")) {
                        ((i) qVar).b();
                        return;
                    } else {
                        eVar.f4980d = (byte[]) oVar.f8215b;
                        ((i) qVar).c(null);
                        return;
                    }
                }
                eVar.f4979c = true;
                if (eVar.f4978b || !eVar.f4977a) {
                    ((i) qVar).c(O1.e.f((byte[]) eVar.f4980d));
                    return;
                } else {
                    eVar.f4982f = (i) qVar;
                    return;
                }
            default:
                D0.n nVar = (D0.n) this.f8065b;
                if (((D0.k) nVar.f1314b) == null) {
                    return;
                }
                String str3 = oVar.f8214a;
                str3.getClass();
                switch (str3.hashCode()) {
                    case -1937987631:
                        if (str3.equals("SensitiveContent.getContentSensitivity")) {
                            c9 = 0;
                            break;
                        }
                        c9 = 65535;
                        break;
                    case 598223325:
                        if (str3.equals("SensitiveContent.setContentSensitivity")) {
                            c9 = 1;
                            break;
                        }
                        c9 = 65535;
                        break;
                    case 1615625817:
                        if (str3.equals("SensitiveContent.isSupported")) {
                            c9 = 2;
                            break;
                        }
                        c9 = 65535;
                        break;
                    default:
                        c9 = 65535;
                        break;
                }
                switch (c9) {
                    case 0:
                        try {
                            int j9 = ((D0.k) nVar.f1314b).j();
                            ((i) qVar).c(Integer.valueOf(j9 != 0 ? j9 != 1 ? j9 != 2 ? 3 : 2 : 1 : 0));
                            return;
                        } catch (IllegalArgumentException | IllegalStateException e17) {
                            ((i) qVar).a(null, "error", e17.getMessage());
                            return;
                        }
                    case 1:
                        int intValue = ((Integer) oVar.f8215b).intValue();
                        try {
                            D0.k kVar = (D0.k) nVar.f1314b;
                            nVar.getClass();
                            if (intValue == 0) {
                                i9 = 0;
                            } else if (intValue == 1) {
                                i9 = 1;
                            } else if (intValue != 2) {
                                throw new IllegalArgumentException(U4.e.g("contentSensitivityIndex ", intValue, " not known to the SensitiveContentChannel."));
                            }
                            kVar.r(i9);
                            return;
                        } catch (IllegalArgumentException | IllegalStateException e18) {
                            ((i) qVar).a(null, "error", e18.getMessage());
                            return;
                        }
                    case 2:
                        ((D0.k) nVar.f1314b).getClass();
                        ((i) qVar).c(Boolean.valueOf(Build.VERSION.SDK_INT >= 35));
                        return;
                    default:
                        ((i) qVar).b();
                        return;
                }
        }
    }

    public void p(byte[] bArr, int i9, int i10, int i11, int i12) {
        int i13 = i10 + i11;
        int i14 = i12 == 0 ? 1 : 2;
        int[] iArr = new int[i13 / i14];
        for (int i15 = 0; i15 < i13; i15++) {
            if (i12 == 0 || i15 % 2 == i12 - 1) {
                iArr[i15 / i14] = bArr[i15 + i9] & ForkServer.ERROR;
            }
        }
        try {
            ((f) this.f8065b).q(iArr, i11 / i14);
            for (int i16 = 0; i16 < i10; i16++) {
                if (i12 == 0 || i16 % 2 == i12 - 1) {
                    bArr[i16 + i9] = (byte) iArr[i16 / i14];
                }
            }
        } catch (C0448c unused) {
            throw V5.b.a();
        }
    }

    public void q(int[] iArr, int i9) {
        int[] iArr2;
        C0446a c0446a;
        int[] iArr3;
        int i10;
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        int length = iArr.length;
        if (length <= 1 || iArr[0] != 0) {
            iArr2 = iArr;
        } else {
            int i11 = 1;
            while (i11 < length && iArr[i11] == 0) {
                i11++;
            }
            if (i11 == length) {
                iArr2 = new int[]{0};
            } else {
                int i12 = length - i11;
                int[] iArr4 = new int[i12];
                System.arraycopy(iArr, i11, iArr4, 0, i12);
                iArr2 = iArr4;
            }
        }
        int[] iArr5 = new int[i9];
        boolean z8 = true;
        int i13 = 0;
        while (true) {
            c0446a = (C0446a) this.f8065b;
            if (i13 >= i9) {
                break;
            }
            int i14 = c0446a.f9464a[c0446a.f9470g + i13];
            if (i14 == 0) {
                i10 = iArr2[iArr2.length - 1];
            } else if (i14 == 1) {
                int i15 = 0;
                for (int i16 : iArr2) {
                    C0446a c0446a2 = C0446a.f9458h;
                    i15 ^= i16;
                }
                i10 = i15;
            } else {
                int i17 = iArr2[0];
                int length2 = iArr2.length;
                for (int i18 = 1; i18 < length2; i18++) {
                    i17 = c0446a.c(i14, i17) ^ iArr2[i18];
                }
                i10 = i17;
            }
            iArr5[(i9 - 1) - i13] = i10;
            if (i10 != 0) {
                z8 = false;
            }
            i13++;
        }
        if (z8) {
            return;
        }
        C0447b c0447b = new C0447b(c0446a, iArr5);
        C0447b a2 = c0446a.a(i9, 1);
        if (a2.d() >= c0447b.d()) {
            a2 = c0447b;
            c0447b = a2;
        }
        C0447b c0447b2 = c0446a.f9466c;
        C0447b c0447b3 = c0446a.f9467d;
        C0447b c0447b4 = a2;
        C0447b c0447b5 = c0447b;
        C0447b c0447b6 = c0447b4;
        C0447b c0447b7 = c0447b2;
        while (c0447b6.d() >= i9 / 2) {
            if (c0447b6.e()) {
                throw new C0448c("r_{i-1} was zero");
            }
            int b9 = c0446a.b(c0447b6.c(c0447b6.d()));
            C0447b c0447b8 = c0447b2;
            while (c0447b5.d() >= c0447b6.d() && !c0447b5.e()) {
                int d4 = c0447b5.d() - c0447b6.d();
                int c3 = c0446a.c(c0447b5.c(c0447b5.d()), b9);
                c0447b8 = c0447b8.a(c0446a.a(d4, c3));
                c0447b5 = c0447b5.a(c0447b6.h(d4, c3));
            }
            C0447b a4 = c0447b8.g(c0447b3).a(c0447b7);
            if (c0447b5.d() >= c0447b6.d()) {
                throw new IllegalStateException("Division algorithm failed to reduce polynomial?");
            }
            C0447b c0447b9 = c0447b5;
            c0447b5 = c0447b6;
            c0447b6 = c0447b9;
            c0447b7 = c0447b3;
            c0447b3 = a4;
        }
        int c9 = c0447b3.c(0);
        if (c9 == 0) {
            throw new C0448c("sigmaTilde(0) was zero");
        }
        int b10 = c0446a.b(c9);
        C0447b[] c0447bArr = {c0447b3.f(b10), c0447b6.f(b10)};
        C0447b c0447b10 = c0447bArr[0];
        C0447b c0447b11 = c0447bArr[1];
        int d7 = c0447b10.d();
        if (d7 == 1) {
            iArr3 = new int[]{c0447b10.c(1)};
        } else {
            int[] iArr6 = new int[d7];
            int i19 = 0;
            for (int i20 = 1; i20 < c0446a.f9468e && i19 < d7; i20++) {
                if (c0447b10.b(i20) == 0) {
                    iArr6[i19] = c0446a.b(i20);
                    i19++;
                }
            }
            if (i19 != d7) {
                throw new C0448c("Error locator degree does not match number of roots");
            }
            iArr3 = iArr6;
        }
        int length3 = iArr3.length;
        int[] iArr7 = new int[length3];
        for (int i21 = 0; i21 < length3; i21++) {
            int b11 = c0446a.b(iArr3[i21]);
            int i22 = 1;
            for (int i23 = 0; i23 < length3; i23++) {
                if (i21 != i23) {
                    int c10 = c0446a.c(iArr3[i23], b11);
                    i22 = c0446a.c(i22, (c10 & 1) == 0 ? c10 | 1 : c10 & (-2));
                }
            }
            int c11 = c0446a.c(c0447b11.b(b11), c0446a.b(i22));
            iArr7[i21] = c11;
            if (c0446a.f9470g != 0) {
                iArr7[i21] = c0446a.c(c11, b11);
            }
        }
        for (int i24 = 0; i24 < iArr3.length; i24++) {
            int length4 = iArr.length - 1;
            int i25 = iArr3[i24];
            if (i25 == 0) {
                throw new IllegalArgumentException();
            }
            int i26 = length4 - c0446a.f9465b[i25];
            if (i26 < 0) {
                throw new C0448c("Bad error location");
            }
            iArr[i26] = iArr[i26] ^ iArr7[i24];
        }
    }

    public void r(String str, Bundle bundle) {
        q2.s sVar = q2.s.f15565a;
        if (I.c()) {
            ((C1196j) this.f8065b).g(str, bundle);
        }
    }

    public void s() {
        ((C0967z) this.f8065b).f14016e.Q();
    }

    public void t() {
        ((C1029a) ((RunnableC0054c) this.f8065b).f2931c).f14549u.b(3);
    }

    public void u(byte[] bArr) {
        new Handler(Looper.getMainLooper()).post(new Z4.d(23, this, bArr));
    }

    public void v() {
        ((C1029a) ((RunnableC0054c) this.f8065b).f2931c).f14549u.b(2);
    }

    public C1340C w(a1.n nVar, o1.g gVar) {
        C1521p c1521p = (C1521p) this.f8065b;
        C1340C c1340c = null;
        int i9 = 0;
        while (true) {
            try {
                nVar.t(c1521p.f17717a, 0, 10, false);
                c1521p.J(0);
                if (c1521p.A() != 4801587) {
                    break;
                }
                c1521p.K(3);
                int w9 = c1521p.w();
                int i10 = w9 + 10;
                if (c1340c == null) {
                    byte[] bArr = new byte[i10];
                    System.arraycopy(c1521p.f17717a, 0, bArr, 0, 10);
                    nVar.t(bArr, 10, w9, false);
                    c1340c = new o1.i(gVar).E(bArr, i10);
                } else {
                    nVar.b(w9, false);
                }
                i9 += i10;
            } catch (EOFException unused) {
            }
        }
        nVar.f8370f = 0;
        nVar.b(i9, false);
        return c1340c;
    }

    public void x(Exception exc) {
        a5.i iVar = (a5.i) this.f8065b;
        iVar.getClass();
        if (z.h.f17895f.g(iVar, null, new z.c(exc))) {
            z.h.c(iVar);
        }
    }

    public f y(int i9) {
        if (i9 == 16) {
            i9 = 12;
        }
        ((AudioAttributes.Builder) this.f8065b).setUsage(i9);
        return this;
    }

    public /* bridge */ f z(int i9) {
        return y(i9);
    }

    public f(A a2) {
        this.f8064a = 10;
        Objects.requireNonNull(a2);
        this.f8065b = a2;
    }

    public f(Context context) {
        this.f8064a = 24;
        this.f8065b = new C1196j(context, (String) null);
    }

    public f(Context context, String str) {
        this.f8064a = 24;
        this.f8065b = new C1196j(context, str);
    }

    public f(int i9) {
        this.f8064a = i9;
        switch (i9) {
            case 8:
                this.f8065b = new Handler(Looper.getMainLooper());
                break;
            case 13:
                this.f8065b = new f(C0446a.f9463o, 6);
                break;
            case 27:
                this.f8065b = new AudioAttributes.Builder();
                break;
            case 29:
                break;
            default:
                this.f8065b = new C1521p(10);
                break;
        }
    }

    public f(Q6.b bVar) {
        this.f8064a = 3;
        new r(bVar, "flutter/spellcheck", Z6.x.f8223b, null).b(new E0.x(this, 27));
    }

    public f(TextView textView) {
        this.f8064a = 15;
        this.f8065b = new C0801g(textView);
    }

    @Override // m5.InterfaceC0993b
    public f c() {
        return this;
    }
}
