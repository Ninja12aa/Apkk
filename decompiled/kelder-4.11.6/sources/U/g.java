package U;

import B.B0;
import B.RunnableC0008c;
import C0.C0058o;
import C2.k;
import D.C0075d;
import D.C0077e;
import D.C0079f;
import D.InterfaceC0070a0;
import D.InterfaceC0072b0;
import E2.i;
import F2.r;
import H1.q;
import N1.P;
import U2.j;
import V.C;
import V.C0185a;
import V.C0187c;
import V.C0192h;
import V.C0193i;
import V.C0196l;
import V.D;
import V.E;
import V.J;
import V1.n;
import V1.x;
import X2.AbstractC0329u;
import X2.C0275k4;
import X2.P3;
import X2.P4;
import a1.L;
import a1.s;
import a1.t;
import a1.u;
import android.content.Context;
import android.graphics.Rect;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Range;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.video.internal.compat.quirk.ExtraSupportedQualityQuirk;
import androidx.cardview.widget.CardView;
import c0.C0708A;
import c0.C0711D;
import c0.C0721j;
import c0.C0732u;
import c0.C0734w;
import c0.C0736y;
import c0.InterfaceC0710C;
import com.facebook.appevents.AppEventsConstants;
import com.google.android.gms.internal.measurement.InterfaceC0806d3;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import e0.C1279b;
import g3.A1;
import g3.C1378k0;
import g3.C1396q0;
import g3.C1414w1;
import g3.E0;
import g3.G;
import g3.I0;
import g3.T0;
import g3.X;
import io.flutter.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Matcher;
import k3.C1498k;
import k3.InterfaceC1494g;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public class g implements H.c, i, j, InterfaceC1494g, P, v0.d, InterfaceC0070a0, E0 {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f3120S;

    /* renamed from: T, reason: collision with root package name */
    public Object f3121T;

    /* renamed from: U, reason: collision with root package name */
    public Object f3122U;

    public /* synthetic */ g(int i5) {
        this.f3120S = i5;
    }

    public static g g(List list, C0187c c0187c) {
        v0.e.f(list, "qualities cannot be null");
        v0.e.b(!list.isEmpty(), "qualities cannot be empty");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0192h c0192h = (C0192h) it.next();
            v0.e.b(C0192h.f3350k.contains(c0192h), "qualities contain invalid quality: " + c0192h);
        }
        return new g(list, c0187c);
    }

    @Override // N1.P
    public void a(Bundle bundle, q qVar) {
        x xVar = (x) this.f3121T;
        xVar.getClass();
        n request = (n) this.f3122U;
        l.f(request, "request");
        xVar.s(request, bundle, qVar);
    }

    @Override // D.InterfaceC0070a0
    public InterfaceC0072b0 b(int i5) {
        return i(i5);
    }

    @Override // U2.j
    public void c(k kVar) {
        throw new IllegalStateException();
    }

    public void d(int[] iArr, int i5) {
        X3.b bVar;
        X3.b bVar2;
        X3.b bVar3;
        if (i5 == 0) {
            throw new IllegalArgumentException("No error correction bytes");
        }
        int length = iArr.length - i5;
        if (length <= 0) {
            throw new IllegalArgumentException("No data bytes provided");
        }
        ArrayList arrayList = (ArrayList) this.f3122U;
        int size = arrayList.size();
        int i6 = 0;
        int i7 = 1;
        X3.a aVar = (X3.a) this.f3121T;
        if (i5 >= size) {
            X3.b bVar4 = (X3.b) arrayList.get(arrayList.size() - 1);
            int size2 = arrayList.size();
            while (size2 <= i5) {
                int[] iArr2 = {i7, aVar.f4034a[(size2 - 1) + aVar.f4039f]};
                if (iArr2[i6] == 0) {
                    int i8 = i7;
                    while (i8 < 2 && iArr2[i8] == 0) {
                        i8++;
                    }
                    if (i8 == 2) {
                        iArr2 = new int[]{i6};
                    } else {
                        int i9 = 2 - i8;
                        int[] iArr3 = new int[i9];
                        System.arraycopy(iArr2, i8, iArr3, i6, i9);
                        iArr2 = iArr3;
                    }
                }
                bVar4.getClass();
                X3.a aVar2 = bVar4.f4040a;
                if (!aVar2.equals(aVar)) {
                    throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
                }
                int[] iArr4 = bVar4.f4041b;
                if (iArr4[i6] == 0 || iArr2[i6] == 0) {
                    bVar4 = aVar2.f4036c;
                } else {
                    int length2 = iArr4.length;
                    int length3 = iArr2.length;
                    int[] iArr5 = new int[(length2 + length3) - i7];
                    for (int i10 = i6; i10 < length2; i10++) {
                        int i11 = iArr4[i10];
                        int i12 = 0;
                        while (i12 < length3) {
                            int i13 = i10 + i12;
                            int i14 = i12;
                            iArr5[i13] = iArr5[i13] ^ aVar2.a(i11, iArr2[i14]);
                            i12 = i14 + 1;
                        }
                    }
                    bVar4 = new X3.b(aVar2, iArr5);
                }
                arrayList.add(bVar4);
                size2++;
                i6 = 0;
                i7 = 1;
            }
        }
        X3.b bVar5 = (X3.b) arrayList.get(i5);
        int[] iArr6 = new int[length];
        System.arraycopy(iArr, 0, iArr6, 0, length);
        if (length == 0) {
            throw new IllegalArgumentException();
        }
        if (length > 1 && iArr6[0] == 0) {
            int i15 = 1;
            while (i15 < length && iArr6[i15] == 0) {
                i15++;
            }
            if (i15 == length) {
                iArr6 = new int[]{0};
            } else {
                int i16 = length - i15;
                int[] iArr7 = new int[i16];
                System.arraycopy(iArr6, i15, iArr7, 0, i16);
                iArr6 = iArr7;
            }
        }
        if (i5 < 0) {
            throw new IllegalArgumentException();
        }
        int length4 = iArr6.length;
        int[] iArr8 = new int[length4 + i5];
        for (int i17 = 0; i17 < length4; i17++) {
            iArr8[i17] = aVar.a(iArr6[i17], 1);
        }
        X3.b bVar6 = new X3.b(aVar, iArr8);
        if (!aVar.equals(bVar5.f4040a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        int[] iArr9 = bVar5.f4041b;
        if (iArr9[0] == 0) {
            throw new IllegalArgumentException("Divide by 0");
        }
        if (iArr9[(iArr9.length - 1) - bVar5.b()] == 0) {
            throw new ArithmeticException();
        }
        int i18 = aVar.f4034a[(aVar.f4037d - aVar.f4035b[r6]) - 1];
        X3.b bVar7 = aVar.f4036c;
        X3.b bVar8 = bVar7;
        while (bVar6.b() >= bVar5.b()) {
            int[] iArr10 = bVar6.f4041b;
            if (iArr10[0] == 0) {
                break;
            }
            int b2 = bVar6.b() - bVar5.b();
            int a3 = aVar.a(iArr10[(iArr10.length - 1) - bVar6.b()], i18);
            if (b2 < 0) {
                throw new IllegalArgumentException();
            }
            X3.a aVar3 = bVar5.f4040a;
            if (a3 == 0) {
                bVar2 = aVar3.f4036c;
                bVar = bVar5;
            } else {
                int length5 = iArr9.length;
                int[] iArr11 = new int[length5 + b2];
                int i19 = 0;
                while (i19 < length5) {
                    iArr11[i19] = aVar3.a(iArr9[i19], a3);
                    i19++;
                    bVar5 = bVar5;
                }
                bVar = bVar5;
                bVar2 = new X3.b(aVar3, iArr11);
            }
            if (b2 < 0) {
                throw new IllegalArgumentException();
            }
            if (a3 == 0) {
                bVar3 = bVar7;
            } else {
                int[] iArr12 = new int[b2 + 1];
                iArr12[0] = a3;
                bVar3 = new X3.b(aVar, iArr12);
            }
            bVar8 = bVar8.a(bVar3);
            bVar6 = bVar6.a(bVar2);
            bVar5 = bVar;
        }
        int[] iArr13 = new X3.b[]{bVar8, bVar6}[1].f4041b;
        int length6 = i5 - iArr13.length;
        for (int i20 = 0; i20 < length6; i20++) {
            iArr[length + i20] = 0;
        }
        System.arraycopy(iArr13, 0, iArr, length + length6, iArr13.length);
    }

    @Override // D.InterfaceC0070a0
    public boolean e(int i5) {
        return i(i5) != null;
    }

    public View f(int i5, int i6, int i7, int i8) {
        int s6;
        int i9;
        int t3;
        View o6;
        int left;
        int i10;
        int right;
        int i11;
        s sVar = (s) this.f3121T;
        switch (sVar.f5223a) {
            case 0:
                s6 = sVar.f5224b.s();
                break;
            default:
                s6 = sVar.f5224b.u();
                break;
        }
        switch (sVar.f5223a) {
            case 0:
                t tVar = sVar.f5224b;
                i9 = tVar.f5230f;
                t3 = tVar.t();
                break;
            default:
                t tVar2 = sVar.f5224b;
                i9 = tVar2.f5231g;
                t3 = tVar2.r();
                break;
        }
        int i12 = i9 - t3;
        int i13 = i6 > i5 ? 1 : -1;
        View view = null;
        while (i5 != i6) {
            switch (sVar.f5223a) {
                case 0:
                    o6 = sVar.f5224b.o(i5);
                    break;
                default:
                    o6 = sVar.f5224b.o(i5);
                    break;
            }
            switch (sVar.f5223a) {
                case 0:
                    u uVar = (u) o6.getLayoutParams();
                    sVar.f5224b.getClass();
                    left = o6.getLeft() - ((u) o6.getLayoutParams()).f5232a.left;
                    i10 = ((ViewGroup.MarginLayoutParams) uVar).leftMargin;
                    break;
                default:
                    u uVar2 = (u) o6.getLayoutParams();
                    sVar.f5224b.getClass();
                    left = o6.getTop() - ((u) o6.getLayoutParams()).f5232a.top;
                    i10 = ((ViewGroup.MarginLayoutParams) uVar2).topMargin;
                    break;
            }
            int i14 = left - i10;
            switch (sVar.f5223a) {
                case 0:
                    u uVar3 = (u) o6.getLayoutParams();
                    sVar.f5224b.getClass();
                    right = o6.getRight() + ((u) o6.getLayoutParams()).f5232a.right;
                    i11 = ((ViewGroup.MarginLayoutParams) uVar3).rightMargin;
                    break;
                default:
                    u uVar4 = (u) o6.getLayoutParams();
                    sVar.f5224b.getClass();
                    right = o6.getBottom() + ((u) o6.getLayoutParams()).f5232a.bottom;
                    i11 = ((ViewGroup.MarginLayoutParams) uVar4).bottomMargin;
                    break;
            }
            int i15 = right + i11;
            L l6 = (L) this.f3122U;
            l6.f5153b = s6;
            l6.f5154c = i12;
            l6.f5155d = i14;
            l6.f5156e = i15;
            if (i7 != 0) {
                l6.f5152a = i7;
                if (l6.a()) {
                    return o6;
                }
            }
            if (i8 != 0) {
                l6.f5152a = i8;
                if (l6.a()) {
                    view = o6;
                }
            }
            i5 += i13;
        }
        return view;
    }

    @Override // v0.d
    public Object get() {
        C0185a c0185a = (C0185a) this.f3121T;
        int a3 = P3.a(c0185a);
        int b2 = P3.b(c0185a);
        C0075d c0075d = (C0075d) this.f3122U;
        int i5 = c0075d.f1075e;
        int i6 = c0185a.f3328e;
        if (i6 == -1) {
            B5.a.b("AudioSrcAdPrflRslvr", "Resolved AUDIO channel count from AudioProfile: " + i5);
        } else {
            B5.a.b("AudioSrcAdPrflRslvr", "Media spec AUDIO channel count overrides AudioProfile [AudioProfile channel count: " + i5 + ", Resolved Channel Count: " + i6 + "]");
            i5 = i6;
        }
        Range range = c0185a.f3327d;
        int i7 = c0075d.f1074d;
        int d4 = P3.d(range, i5, b2, i7);
        B5.a.b("AudioSrcAdPrflRslvr", "Using resolved AUDIO sample rate or nearest supported from AudioProfile: " + d4 + "Hz. [AudioProfile sample rate: " + i7 + "Hz]");
        List list = Y.i.f4090e;
        C0058o c0058o = new C0058o();
        c0058o.f700S = -1;
        c0058o.f701T = -1;
        c0058o.f702U = -1;
        c0058o.f703V = -1;
        c0058o.f700S = Integer.valueOf(a3);
        c0058o.f703V = Integer.valueOf(b2);
        c0058o.f702U = Integer.valueOf(i5);
        c0058o.f701T = Integer.valueOf(d4);
        return c0058o.o();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.android.datatransport.cct.CctBackendFactory h(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: U.g.h(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    public InterfaceC0072b0 i(int i5) {
        HashMap hashMap = (HashMap) this.f3122U;
        return (hashMap == null || !hashMap.containsKey(Integer.valueOf(i5))) ? ((InterfaceC0070a0) this.f3121T).b(i5) : (InterfaceC0072b0) hashMap.get(Integer.valueOf(i5));
    }

    public void j(String str, String str2, Bundle bundle, long j) {
        try {
            ((InterfaceC0806d3) this.f3121T).k(str, str2, bundle, j);
        } catch (RemoteException e6) {
            C1396q0 c1396q0 = ((AppMeasurementDynamiteService) this.f3122U).f8023c;
            if (c1396q0 != null) {
                X x6 = c1396q0.f9713X;
                C1396q0.i(x6);
                x6.f9398a0.b(e6, "Event interceptor threw exception");
            }
        }
    }

    public void k(int i5, int i6, int i7, int i8) {
        CardView cardView = (CardView) this.f3122U;
        cardView.f5568V.set(i5, i6, i7, i8);
        Rect rect = cardView.f5567U;
        super/*android.view.View*/.setPadding(i5 + rect.left, i6 + rect.top, i7 + rect.right, i8 + rect.bottom);
    }

    @Override // k3.InterfaceC1494g
    public /* synthetic */ void onCanceled() {
        try {
            ((U2.l) this.f3121T).y((E2.g) this.f3122U, true, new C1498k());
        } catch (RemoteException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0239 A[Catch: all -> 0x01fc, TryCatch #1 {all -> 0x01fc, blocks: (B:87:0x01e8, B:88:0x01ee, B:92:0x025e, B:108:0x01f3, B:109:0x01ff, B:112:0x0204, B:113:0x020b, B:115:0x020f, B:117:0x021a, B:118:0x022d, B:120:0x0231, B:123:0x0239, B:125:0x023e, B:127:0x024b, B:129:0x0255), top: B:86:0x01e8 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012e  */
    @Override // H.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSuccess(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 786
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: U.g.onSuccess(java.lang.Object):void");
    }

    @Override // H.c
    public void q(Throwable th) {
        C0193i c0193i;
        switch (this.f3120S) {
            case 0:
                ((androidx.concurrent.futures.k) this.f3121T).d(th);
                return;
            case 6:
                B5.a.b("Recorder", "Error in ReadyToReleaseFuture: " + th);
                return;
            case 8:
                B5.a.i("Recorder", "VideoEncoder Setup error: " + th, th);
                C c6 = (C) this.f3122U;
                int i5 = c6.f3200e;
                if (i5 < c6.f3198c) {
                    c6.f3200e = i5 + 1;
                    A.b bVar = new A.b(21, this);
                    c6.f3201f = AbstractC0329u.d().schedule(new RunnableC0008c(27, c6.f3202g.f3253d, bVar), E.f3220l0, TimeUnit.MILLISECONDS);
                    return;
                }
                E e6 = c6.f3202g;
                synchronized (e6.f3257g) {
                    try {
                        c0193i = null;
                        switch (e6.f3259i.ordinal()) {
                            case 1:
                            case 2:
                                C0193i c0193i2 = e6.f3262m;
                                e6.f3262m = null;
                                c0193i = c0193i2;
                            case 0:
                                e6.D(-1);
                                e6.C(D.f3211a0);
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                                throw new AssertionError("Encountered encoder setup error while in unexpected state " + e6.f3259i + ": " + th);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (c0193i != null) {
                    e6.j(c0193i, 7);
                    return;
                }
                return;
            case 12:
                Y.c cVar = (Y.c) this.f3122U;
                if (cVar.f4065l != ((C0732u) this.f3121T)) {
                    return;
                }
                B5.a.b("AudioSource", "Unable to get input buffer, the BufferProvider could be transitioning to INACTIVE state.");
                if (th instanceof IllegalStateException) {
                    return;
                }
                G.k kVar = cVar.j;
                g gVar = cVar.f4064k;
                if (kVar == null || gVar == null) {
                    return;
                }
                kVar.execute(new J(2, gVar, th));
                return;
            case IWLAN_VALUE:
                C0734w c0734w = (C0734w) this.f3122U;
                c0734w.f6483k.f6507n.remove((C0721j) this.f3121T);
                boolean z2 = th instanceof MediaCodec.CodecException;
                C0736y c0736y = c0734w.f6483k;
                if (!z2) {
                    c0736y.b(0, th.getMessage(), th);
                    return;
                }
                MediaCodec.CodecException codecException = (MediaCodec.CodecException) th;
                c0736y.getClass();
                c0736y.b(1, codecException.getMessage(), codecException);
                return;
            default:
                T0 t02 = (T0) this.f3122U;
                t02.C();
                t02.f9315a0 = false;
                t02.a0().add((A1) this.f3121T);
                int intValue = ((Integer) G.f9159v0.a(null)).intValue();
                int i6 = t02.f9316b0;
                C1396q0 c1396q0 = (C1396q0) t02.f2277S;
                if (i6 > intValue) {
                    t02.f9316b0 = 1;
                    X x6 = c1396q0.f9713X;
                    C1396q0.i(x6);
                    x6.f9398a0.c(X.K(c1396q0.q().I()), "registerTriggerAsync failed. May try later. App ID, throwable", X.K(th.toString()));
                    return;
                }
                X x7 = c1396q0.f9713X;
                C1396q0.i(x7);
                x7.f9398a0.d("registerTriggerAsync failed. App ID, delay in seconds, throwable", X.K(c1396q0.q().I()), X.K(String.valueOf(t02.f9316b0)), X.K(th.toString()));
                int i7 = t02.f9316b0;
                if (t02.f9317c0 == null) {
                    t02.f9317c0 = new I0(t02, c1396q0, 1);
                }
                t02.f9317c0.b(i7 * 1000);
                int i8 = t02.f9316b0;
                t02.f9316b0 = i8 + i8;
                return;
        }
    }

    public String toString() {
        switch (this.f3120S) {
            case 5:
                return "QualitySelector{preferredQualities=" + ((List) this.f3121T) + ", fallbackStrategy=" + ((C0187c) this.f3122U) + "}";
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018f  */
    @Override // E2.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void v(java.lang.Object r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: U.g.v(java.lang.Object, java.lang.Object):void");
    }

    @Override // U2.j
    public k zza() {
        return (k) this.f3121T;
    }

    @Override // U2.j
    public void zzc() {
        ((C1498k) this.f3122U).d(null);
    }

    public /* synthetic */ g(int i5, Object obj, Object obj2) {
        this.f3120S = i5;
        this.f3121T = obj;
        this.f3122U = obj2;
    }

    public /* synthetic */ g(int i5, Object obj, Object obj2, boolean z2) {
        this.f3120S = i5;
        this.f3122U = obj;
        this.f3121T = obj2;
    }

    public g(B0 b02) {
        this.f3120S = 10;
        this.f3122U = new C0275k4();
        this.f3121T = b02;
        P4.a();
    }

    public g(Context context, int i5) {
        this.f3120S = i5;
        switch (i5) {
            case Build.API_LEVELS.API_29 /* 29 */:
                this.f3122U = null;
                this.f3121T = context;
                break;
            default:
                this.f3122U = new AtomicLong(-1L);
                this.f3121T = new H2.e(context, null, H2.e.f2011l, new r("mlkit:vision"), D2.f.f1197c);
                break;
        }
    }

    public g(C1378k0 c1378k0, String str) {
        this.f3120S = 21;
        this.f3121T = str;
        Objects.requireNonNull(c1378k0);
        this.f3122U = c1378k0;
    }

    public g(T0 t02, A1 a12) {
        this.f3120S = 22;
        this.f3121T = a12;
        Objects.requireNonNull(t02);
        this.f3122U = t02;
    }

    public g(C1414w1 c1414w1) {
        this.f3120S = 23;
        Objects.requireNonNull(c1414w1);
        this.f3122U = c1414w1;
    }

    public g() {
        this.f3120S = 26;
        this.f3121T = new ReentrantLock();
        this.f3122U = new LinkedHashMap();
    }

    public g(X3.a aVar) {
        this.f3120S = 11;
        this.f3121T = aVar;
        ArrayList arrayList = new ArrayList();
        this.f3122U = arrayList;
        arrayList.add(new X3.b(aVar, new int[]{1}));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.HashMap] */
    public g(B.D d4, D.D d6, InterfaceC0070a0 interfaceC0070a0) {
        Range range;
        this.f3120S = 19;
        this.f3121T = interfaceC0070a0;
        ArrayList d7 = d4.d(ExtraSupportedQualityQuirk.class);
        if (d7.isEmpty()) {
            return;
        }
        ?? r6 = 0;
        InterfaceC0710C interfaceC0710C = null;
        r6 = 0;
        r6 = 0;
        v0.e.g(d7.size() == 1, null);
        ((ExtraSupportedQualityQuirk) d7.get(0)).getClass();
        if ("motorola".equalsIgnoreCase(android.os.Build.BRAND) && "moto c".equalsIgnoreCase(android.os.Build.MODEL)) {
            if (AppEventsConstants.EVENT_PARAM_VALUE_YES.equals(d6.f()) && !interfaceC0070a0.e(4)) {
                InterfaceC0072b0 b2 = interfaceC0070a0.b(1);
                C0079f c0079f = (b2 == null || b2.c().isEmpty()) ? null : (C0079f) b2.c().get(0);
                if (c0079f != null) {
                    try {
                        interfaceC0710C = C1279b.b(C0711D.D(b0.c.d(c0079f)), null);
                    } catch (C0708A e6) {
                        B5.a.i("VideoEncoderInfoImpl", "Unable to find a VideoEncoderInfoImpl", e6);
                    }
                    if (interfaceC0710C != null) {
                        range = interfaceC0710C.d();
                    } else {
                        range = C0196l.f3377f;
                    }
                    Range range2 = range;
                    Size size = L.b.f2325d;
                    int i5 = c0079f.f1092c;
                    int width = size.getWidth();
                    int height = size.getHeight();
                    int i6 = c0079f.f1097h;
                    int i7 = c0079f.f1093d;
                    C0077e e7 = C0077e.e(b2.d(), b2.a(), b2.b(), Collections.singletonList(new C0079f(c0079f.f1090a, c0079f.f1091b, b0.c.c(i5, i6, i6, i7, i7, width, c0079f.f1094e, height, c0079f.f1095f, range2), c0079f.f1093d, size.getWidth(), size.getHeight(), c0079f.f1096g, c0079f.f1097h, c0079f.f1098i, c0079f.j)));
                    r6 = new HashMap();
                    r6.put(4, e7);
                    Size size2 = new Size(c0079f.f1094e, c0079f.f1095f);
                    if (size.getHeight() * size.getWidth() > size2.getHeight() * size2.getWidth()) {
                        r6.put(1, e7);
                    }
                }
            }
        } else {
            r6 = Collections.EMPTY_MAP;
        }
        if (r6 != 0) {
            this.f3122U = new HashMap((Map) r6);
        }
    }

    public g(s sVar) {
        this.f3120S = 15;
        this.f3121T = sVar;
        L l6 = new L();
        l6.f5152a = 0;
        this.f3122U = l6;
    }

    public g(List list, C0187c c0187c) {
        this.f3120S = 5;
        v0.e.b((list.isEmpty() && c0187c == C0187c.f3332c) ? false : true, "No preferred quality and fallback strategy.");
        this.f3121T = Collections.unmodifiableList(new ArrayList(list));
        this.f3122U = c0187c;
    }

    public g(Matcher matcher, String input) {
        this.f3120S = 16;
        l.f(input, "input");
        this.f3121T = matcher;
    }

    public g(CardView cardView) {
        this.f3120S = 20;
        this.f3122U = cardView;
    }
}
