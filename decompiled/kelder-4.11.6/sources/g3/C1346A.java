package g3;

import android.media.CamcorderProfile;
import com.google.android.gms.internal.measurement.AbstractC0859i6;
import com.google.android.gms.internal.measurement.C0795c2;
import com.google.android.gms.internal.measurement.C0824f1;
import com.google.android.gms.internal.measurement.C0829f6;
import com.google.android.gms.internal.measurement.C0844h1;
import com.google.android.gms.internal.measurement.C0976v2;
import com.google.android.gms.internal.measurement.G2;
import com.google.android.gms.internal.measurement.P2;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import u.InterfaceC1765e;

/* renamed from: g3.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1346A implements InterfaceC1412w, InterfaceC1765e {

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ C1346A f8961T = new C1346A(0);

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ C1346A f8962U = new C1346A(1);

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ C1346A f8963V = new C1346A(2);

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ C1346A f8964W = new C1346A(3);

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ C1346A f8965X = new C1346A(4);

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ C1346A f8966Y = new C1346A(5);

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ C1346A f8967Z = new C1346A(6);

    /* renamed from: a0, reason: collision with root package name */
    public static final /* synthetic */ C1346A f8968a0 = new C1346A(7);

    /* renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ C1346A f8969b0 = new C1346A(8);

    /* renamed from: c0, reason: collision with root package name */
    public static final /* synthetic */ C1346A f8970c0 = new C1346A(9);

    /* renamed from: d0, reason: collision with root package name */
    public static final /* synthetic */ C1346A f8971d0 = new C1346A(10);

    /* renamed from: e0, reason: collision with root package name */
    public static final /* synthetic */ C1346A f8972e0 = new C1346A(11);

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8973S;

    public /* synthetic */ C1346A(int i5) {
        this.f8973S = i5;
    }

    public static String a(String str, int i5, int i6, String str2, int i7) {
        int i8 = 0;
        int i9 = (i7 & 1) != 0 ? 0 : i5;
        int length = (i7 & 2) != 0 ? str.length() : i6;
        boolean z2 = (i7 & 8) == 0;
        boolean z6 = (i7 & 32) == 0;
        boolean z7 = (i7 & 64) == 0;
        kotlin.jvm.internal.l.f(str, "<this>");
        int i10 = i9;
        while (i10 < length) {
            int codePointAt = str.codePointAt(i10);
            int i11 = 43;
            if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && !z7) || a5.o.b(str2, (char) codePointAt) || ((codePointAt == 37 && !z2) || (codePointAt == 43 && z6)))) {
                x5.a aVar = new x5.a();
                aVar.q(i9, str, i10);
                x5.a aVar2 = null;
                while (i10 < length) {
                    int codePointAt2 = str.codePointAt(i10);
                    if (!z2 || (codePointAt2 != 9 && codePointAt2 != 10 && codePointAt2 != 12 && codePointAt2 != 13)) {
                        if (codePointAt2 == i11 && z6) {
                            String str3 = z2 ? "+" : "%2B";
                            aVar.q(i8, str3, str3.length());
                        } else if (codePointAt2 < 32 || codePointAt2 == 127 || ((codePointAt2 >= 128 && !z7) || a5.o.b(str2, (char) codePointAt2) || (codePointAt2 == 37 && !z2))) {
                            if (aVar2 == null) {
                                aVar2 = new x5.a();
                            }
                            aVar2.u(codePointAt2);
                            while (aVar2.f12616T != 0) {
                                byte f6 = aVar2.f();
                                aVar.n(37);
                                char[] cArr = v5.d.f12250i;
                                aVar.n(cArr[((f6 & 255) >> 4) & 15]);
                                aVar.n(cArr[f6 & 15]);
                                i8 = 0;
                            }
                        } else {
                            aVar.u(codePointAt2);
                        }
                    }
                    i10 += Character.charCount(codePointAt2);
                    i11 = 43;
                }
                return aVar.i();
            }
            i10 += Character.charCount(codePointAt);
        }
        String substring = str.substring(i9, length);
        kotlin.jvm.internal.l.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x01b6, code lost:
    
        if (r8 < 65536) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b0, code lost:
    
        if (r12 == ':') goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:205:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02d3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static v5.d b(java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 1053
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.C1346A.b(java.lang.String):v5.d");
    }

    public static String e(int i5, int i6, int i7, String str) {
        int i8;
        if ((i7 & 1) != 0) {
            i5 = 0;
        }
        if ((i7 & 2) != 0) {
            i6 = str.length();
        }
        boolean z2 = (i7 & 4) == 0;
        kotlin.jvm.internal.l.f(str, "<this>");
        int i9 = i5;
        while (i9 < i6) {
            char charAt = str.charAt(i9);
            if (charAt == '%' || (charAt == '+' && z2)) {
                x5.a aVar = new x5.a();
                aVar.q(i5, str, i9);
                while (i9 < i6) {
                    int codePointAt = str.codePointAt(i9);
                    if (codePointAt != 37 || (i8 = i9 + 2) >= i6) {
                        if (codePointAt == 43 && z2) {
                            aVar.n(32);
                            i9++;
                        }
                        aVar.u(codePointAt);
                        i9 += Character.charCount(codePointAt);
                    } else {
                        int c6 = w5.a.c(str.charAt(i9 + 1));
                        int c7 = w5.a.c(str.charAt(i8));
                        if (c6 != -1 && c7 != -1) {
                            aVar.n((c6 << 4) + c7);
                            i9 = Character.charCount(codePointAt) + i8;
                        }
                        aVar.u(codePointAt);
                        i9 += Character.charCount(codePointAt);
                    }
                }
                return aVar.i();
            }
            i9++;
        }
        String substring = str.substring(i5, i6);
        kotlin.jvm.internal.l.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static ArrayList f(String str) {
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        while (i5 <= str.length()) {
            int f6 = a5.o.f(str, '&', i5, 4);
            if (f6 == -1) {
                f6 = str.length();
            }
            int f7 = a5.o.f(str, '=', i5, 4);
            if (f7 == -1 || f7 > f6) {
                String substring = str.substring(i5, f6);
                kotlin.jvm.internal.l.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(substring);
                arrayList.add(null);
            } else {
                String substring2 = str.substring(i5, f7);
                kotlin.jvm.internal.l.e(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(substring2);
                String substring3 = str.substring(f7 + 1, f6);
                kotlin.jvm.internal.l.e(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                arrayList.add(substring3);
            }
            i5 = f6 + 1;
        }
        return arrayList;
    }

    @Override // u.InterfaceC1765e
    public CamcorderProfile c(int i5, int i6) {
        return CamcorderProfile.get(i5, i6);
    }

    @Override // u.InterfaceC1765e
    public boolean d(int i5, int i6) {
        return CamcorderProfile.hasProfile(i5, i6);
    }

    public String toString() {
        switch (this.f8973S) {
            case 15:
                return "EmptyConsumer";
            default:
                return super.toString();
        }
    }

    @Override // g3.InterfaceC1412w
    public Object zza() {
        switch (this.f8973S) {
            case 0:
                List list = G.f9110a;
                com.google.android.gms.internal.measurement.R1.f7106T.get();
                G2 g2 = com.google.android.gms.internal.measurement.T1.f7127a;
                AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) g2.f6844T;
                AbstractC0859i6 abstractC0859i6 = (AbstractC0859i6) atomicReferenceArray.get(2);
                if (abstractC0859i6 == null) {
                    C0829f6 c0829f6 = new C0829f6("measurement.test.double_flag", (C2.k) ((P2) g2.f6845U).f7075T);
                    while (true) {
                        if (atomicReferenceArray.compareAndSet(2, null, c0829f6)) {
                            abstractC0859i6 = c0829f6;
                        } else if (atomicReferenceArray.get(2) != null) {
                            abstractC0859i6 = (AbstractC0859i6) atomicReferenceArray.get(2);
                            abstractC0859i6.getClass();
                        }
                    }
                }
                return (Double) abstractC0859i6.get();
            case 1:
                List list2 = G.f9110a;
                C0824f1.f7316T.get();
                return (Long) C0844h1.f7349a.f(604800000L, "measurement.sdk.attribution.cache.ttl", 61).get();
            case 2:
                List list3 = G.f9110a;
                C0824f1.f7316T.get();
                return (String) C0844h1.f7349a.i(60, "measurement.rb.attribution.uri_scheme", "https").get();
            case 3:
                List list4 = G.f9110a;
                C0824f1.f7316T.get();
                return (String) C0844h1.f7349a.i(80, "measurement.rb.attribution.user_properties", "_npa,npa|_fot,fot").get();
            case 4:
                List list5 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(16L, "measurement.rb.attribution.max_retry_delay_seconds", 54).get()).longValue());
            case 5:
                List list6 = G.f9110a;
                C0824f1.f7316T.get();
                return (Boolean) C0844h1.f7349a.b(31, "measurement.config.notify_trigger_uris_on_backgrounded", true).get();
            case 6:
                List list7 = G.f9110a;
                return (Boolean) com.google.android.gms.internal.measurement.D1.f6782b.get();
            case 7:
                List list8 = G.f9110a;
                return (Boolean) C0976v2.f7607a.get();
            case 8:
                List list9 = G.f9110a;
                C0824f1.f7316T.get();
                return Integer.valueOf((int) ((Long) C0844h1.f7349a.f(1000L, "measurement.upload.max_events_per_bundle", 70).get()).longValue());
            case 9:
                List list10 = G.f9110a;
                com.google.android.gms.internal.measurement.U1.f7137T.get();
                return (Boolean) com.google.android.gms.internal.measurement.W1.f7174a.b(7, "measurement.rb.attribution.enable_trigger_redaction", true).get();
            case 10:
                List list11 = G.f9110a;
                return (Boolean) C0795c2.f7275a.get();
            default:
                return new Boolean(((Boolean) com.google.android.gms.internal.measurement.Q1.f7088a.get()).booleanValue());
        }
    }
}
