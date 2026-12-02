package O2;

import M1.C0153z;
import P2.C0509n4;
import P2.EnumC0496l3;
import android.content.res.Resources;
import j0.C1355c;
import j0.C1356d;
import java.util.Arrays;
import java.util.Locale;
import o4.AbstractC1502c;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.y8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0402y8 implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f3138H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f3139L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f3140M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ Object f3141Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Object f3142X;

    public /* synthetic */ RunnableC0402y8(Object obj, Object obj2, Enum r32, String str, int i6) {
        this.f3138H = i6;
        this.f3140M = obj;
        this.f3141Q = obj2;
        this.f3142X = r32;
        this.f3139L = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
    
        if (r7.isEmpty() == false) goto L20;
     */
    /* JADX WARN: Type inference failed for: r7v2, types: [O2.Y7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v9, types: [O2.Y7, java.lang.Object] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        K k6;
        String a6;
        String str2;
        P2.W4 w42;
        String a7;
        int i6 = 0;
        switch (this.f3138H) {
            case 0:
                C8 c8 = (C8) this.f3140M;
                M4.j jVar = (M4.j) this.f3141Q;
                EnumC0261k6 enumC0261k6 = (EnumC0261k6) this.f3142X;
                String str3 = (String) this.f3139L;
                n.H0 h0 = (n.H0) jVar.f2152b;
                h0.f11848L = enumC0261k6;
                Z7 z7 = (Z7) h0.f11847H;
                if (z7 != null && (str = z7.f2717d) != null && !str.isEmpty()) {
                    v2.v.g(str);
                } else {
                    str = "NA";
                }
                ?? obj = new Object();
                obj.f2697a = c8.f2334a;
                obj.f2698b = c8.f2335b;
                synchronized (C8.class) {
                    try {
                        k6 = C8.f2332k;
                        if (k6 == null) {
                            C1355c c1355c = new C1355c(new C1356d(Resources.getSystem().getConfiguration().getLocales()));
                            D d6 = new D();
                            while (i6 < c1355c.f11352a.f11353a.size()) {
                                Locale locale = c1355c.f11352a.f11353a.get(i6);
                                C0153z c0153z = AbstractC1502c.f12196a;
                                d6.a(locale.toLanguageTag());
                                i6++;
                            }
                            k6 = d6.c();
                            C8.f2332k = k6;
                        }
                    } finally {
                    }
                }
                obj.f2706k = k6;
                obj.f2703g = Boolean.TRUE;
                obj.f2700d = str;
                obj.f2699c = str3;
                if (c8.f2339f.g()) {
                    a6 = (String) c8.f2339f.d();
                } else {
                    a6 = c8.f2337d.a();
                }
                obj.f2701e = a6;
                obj.f2705i = 10;
                obj.j = Integer.valueOf(c8.f2341h);
                jVar.f2153c = obj;
                c8.f2336c.a(jVar);
                return;
            case 1:
                P2.N4 n42 = (P2.N4) this.f3140M;
                io.sentry.internal.debugmeta.b bVar = (io.sentry.internal.debugmeta.b) this.f3141Q;
                EnumC0496l3 enumC0496l3 = (EnumC0496l3) this.f3142X;
                String str4 = (String) this.f3139L;
                C1567k c1567k = (C1567k) bVar.f9933L;
                c1567k.f12439M = enumC0496l3;
                C0509n4 c0509n4 = (C0509n4) c1567k.f12438L;
                if (c0509n4 != null) {
                    str2 = c0509n4.f3693d;
                    int i7 = P2.S0.f3473a;
                    if (str2 != null) {
                        break;
                    }
                }
                str2 = "NA";
                ?? obj2 = new Object();
                obj2.f2697a = n42.f3443a;
                obj2.f2698b = n42.f3444b;
                synchronized (P2.N4.class) {
                    w42 = P2.N4.j;
                    if (w42 == null) {
                        C1355c c1355c2 = new C1355c(new C1356d(Resources.getSystem().getConfiguration().getLocales()));
                        Object[] objArr = new Object[4];
                        int i8 = 0;
                        while (i6 < c1355c2.f11352a.f11353a.size()) {
                            Locale locale2 = c1355c2.f11352a.f11353a.get(i6);
                            C0153z c0153z2 = AbstractC1502c.f12196a;
                            String languageTag = locale2.toLanguageTag();
                            languageTag.getClass();
                            int i9 = i8 + 1;
                            int length = objArr.length;
                            if (length < i9) {
                                int i10 = length + (length >> 1) + 1;
                                if (i10 < i9) {
                                    int highestOneBit = Integer.highestOneBit(i8);
                                    i10 = highestOneBit + highestOneBit;
                                }
                                if (i10 < 0) {
                                    i10 = Integer.MAX_VALUE;
                                }
                                objArr = Arrays.copyOf(objArr, i10);
                            }
                            objArr[i8] = languageTag;
                            i6++;
                            i8 = i9;
                        }
                        P2.S4 s42 = P2.U4.f3487L;
                        if (i8 == 0) {
                            w42 = P2.W4.f3495X;
                        } else {
                            w42 = new P2.W4(i8, objArr);
                        }
                        P2.N4.j = w42;
                    }
                }
                obj2.f2706k = w42;
                obj2.f2703g = Boolean.TRUE;
                obj2.f2700d = str2;
                obj2.f2699c = str4;
                if (n42.f3448f.g()) {
                    a7 = (String) n42.f3448f.d();
                } else {
                    a7 = n42.f3446d.a();
                }
                obj2.f2701e = a7;
                obj2.f2705i = 10;
                obj2.j = Integer.valueOf(n42.f3450h);
                bVar.f9934M = obj2;
                n42.f3445c.a(bVar);
                return;
            default:
                m.e eVar = (m.e) ((io.flutter.plugin.editing.a) this.f3139L).f7823L;
                m.i iVar = (m.i) this.f3141Q;
                m.d dVar = (m.d) this.f3140M;
                if (dVar != null) {
                    eVar.f11616s0 = true;
                    dVar.f11591b.c(false);
                    eVar.f11616s0 = false;
                }
                if (iVar.isEnabled() && iVar.hasSubMenu()) {
                    ((m.h) this.f3142X).p(iVar, null, 4);
                    return;
                }
                return;
        }
    }

    public RunnableC0402y8(io.flutter.plugin.editing.a aVar, m.d dVar, m.i iVar, m.h hVar) {
        this.f3138H = 2;
        this.f3139L = aVar;
        this.f3140M = dVar;
        this.f3141Q = iVar;
        this.f3142X = hVar;
    }
}
