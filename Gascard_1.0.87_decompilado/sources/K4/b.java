package K4;

import B.AbstractC0025m0;
import G5.i;
import M1.C0153z;
import O2.AbstractC0270l5;
import O2.AbstractC0291n6;
import O2.C0254k;
import O2.C0294o;
import O2.C0343t;
import O2.C0363v;
import O2.E;
import O2.EnumC0261k6;
import O2.G;
import O2.I8;
import O2.J8;
import O2.K;
import O2.M8;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.util.Log;
import b3.h;
import b3.o;
import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import s4.g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements h {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1684H;

    /* renamed from: L, reason: collision with root package name */
    public int f1685L;

    /* renamed from: M, reason: collision with root package name */
    public int f1686M;

    /* renamed from: Q, reason: collision with root package name */
    public final Object f1687Q;

    public b(Context context) {
        this.f1684H = 4;
        this.f1686M = 0;
        this.f1687Q = context;
    }

    public static void b(int i6, int i7, int i8) {
        String str;
        if (i7 == i8) {
            return;
        }
        StringBuilder p6 = AbstractC0025m0.p("Field ", i6, ": expected ");
        String str2 = "varint";
        if (i7 == 0) {
            str = "varint";
        } else if (i7 == 1) {
            str = "fixed64";
        } else if (i7 == 2) {
            str = "length-delimited";
        } else if (i7 == 5) {
            str = "fixed32";
        } else {
            str = "unknown";
        }
        p6.append(str);
        p6.append(" (wire type ");
        p6.append(i7);
        p6.append(") but got ");
        if (i8 != 0) {
            if (i8 == 1) {
                str2 = "fixed64";
            } else if (i8 == 2) {
                str2 = "length-delimited";
            } else if (i8 == 5) {
                str2 = "fixed32";
            } else {
                str2 = "unknown";
            }
        }
        p6.append(str2);
        p6.append(" (wire type ");
        p6.append(i8);
        p6.append(")");
        throw new IOException(p6.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:150:0x00cd, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0347, code lost:
    
        throw r0;
     */
    @Override // b3.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o a(Object obj) {
        char c6;
        int i6;
        int i7;
        int i8;
        char c7;
        Iterator it;
        int i9;
        int i10;
        float f2;
        u4.c cVar = (u4.c) this.f1687Q;
        int i11 = this.f1685L;
        int i12 = this.f1686M;
        List list = (List) obj;
        if (cVar.f13595a0 == null) {
            return AbstractC0291n6.e(list);
        }
        cVar.f13596b0++;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (true) {
            c6 = 65535;
            if (!it2.hasNext()) {
                break;
            }
            g gVar = (g) it2.next();
            int format = gVar.f12832a.getFormat();
            if (format > 4096 || format == 0) {
                format = -1;
            }
            if (format == -1) {
                arrayList2.add(gVar);
            } else {
                arrayList.add(gVar);
            }
        }
        if (arrayList.isEmpty()) {
            int size = arrayList2.size();
            int i13 = 0;
            while (i13 < size) {
                Point[] pointArr = ((g) arrayList2.get(i13)).f12834c;
                if (pointArr != null) {
                    M8 m8 = cVar.f13595a0;
                    int i14 = cVar.f13596b0;
                    int i15 = i11;
                    int i16 = i12;
                    c7 = c6;
                    int i17 = 0;
                    int i18 = 0;
                    for (Point point : Arrays.asList(pointArr)) {
                        i15 = Math.min(i15, point.x);
                        i16 = Math.min(i16, point.y);
                        i18 = Math.max(i18, point.x);
                        i17 = Math.max(i17, point.y);
                    }
                    float f6 = i15 + 0.0f;
                    float f7 = i11;
                    float f8 = i16 + 0.0f;
                    float f9 = i12;
                    float f10 = f6 / f7;
                    float f11 = f8 / f9;
                    float f12 = (i18 + 0.0f) / f7;
                    float f13 = (i17 + 0.0f) / f9;
                    J8 j8 = new J8(f10, f11, f12, f13);
                    synchronized (m8.f2502c) {
                        try {
                            if (m8.f2515q != 2) {
                                i6 = i11;
                                i7 = i12;
                                i8 = size;
                            } else {
                                if (j8.b()) {
                                    I8 i82 = m8.f2500a;
                                    if (!i82.f2430d || i82.f2431e <= 0.0f) {
                                        if (!m8.f2514p) {
                                            EnumC0261k6 enumC0261k6 = EnumC0261k6.SCANNER_AUTO_ZOOM_FIRST_ATTEMPT;
                                            float f14 = m8.j;
                                            m8.d(enumC0261k6, f14, f14, j8);
                                            m8.f2514p = true;
                                        }
                                        C0153z c0153z = M8.f2499s;
                                        Locale locale = Locale.getDefault();
                                        i6 = i11;
                                        Float valueOf = Float.valueOf(f10);
                                        Float valueOf2 = Float.valueOf(f11);
                                        Float valueOf3 = Float.valueOf(f12);
                                        Float valueOf4 = Float.valueOf(f13);
                                        Float valueOf5 = Float.valueOf(0.0f);
                                        Integer valueOf6 = Integer.valueOf(i14);
                                        c0153z.b(String.format(locale, "Process PredictedArea: [%.2f, %.2f, %.2f, %.2f, %.2f], frameIndex = %d", valueOf, valueOf2, valueOf3, valueOf4, valueOf5, valueOf6));
                                        m8.f2503d.d(valueOf6, j8);
                                        Set b6 = m8.f2503d.b();
                                        int size2 = ((C0294o) b6).f3019H.size() - 1;
                                        m8.f2500a.getClass();
                                        if (size2 > 10) {
                                            Iterator it3 = ((C0294o) b6).iterator();
                                            int i19 = i14;
                                            while (it3.hasNext()) {
                                                int intValue = ((Integer) it3.next()).intValue();
                                                if (i19 > intValue) {
                                                    i19 = intValue;
                                                }
                                            }
                                            M8.f2499s.b("Removing recent frameIndex = " + i19);
                                            C0363v c0363v = m8.f2503d;
                                            Collection collection = (Collection) c0363v.f3082Q.remove(Integer.valueOf(i19));
                                            if (collection == null) {
                                                List list2 = Collections.EMPTY_LIST;
                                            } else {
                                                ArrayList arrayList3 = new ArrayList(3);
                                                arrayList3.addAll(collection);
                                                c0363v.f3083X -= collection.size();
                                                collection.clear();
                                                Collections.unmodifiableList(arrayList3);
                                            }
                                        }
                                        HashSet hashSet = new HashSet();
                                        C0363v c0363v2 = m8.f2503d;
                                        C0343t c0343t = c0363v2.f3074H;
                                        if (c0343t == null) {
                                            c0343t = new C0343t(0, c0363v2);
                                            c0363v2.f3074H = c0343t;
                                        }
                                        Iterator it4 = c0343t.iterator();
                                        while (true) {
                                            C0254k c0254k = (C0254k) it4;
                                            if (!c0254k.hasNext()) {
                                                break;
                                            }
                                            Map.Entry entry = (Map.Entry) c0254k.next();
                                            if (((Integer) entry.getKey()).intValue() != i14) {
                                                J8 j82 = (J8) entry.getValue();
                                                if (!j82.b() || !j8.b()) {
                                                    it = it4;
                                                    i9 = i12;
                                                    i10 = size;
                                                    f2 = 0.0f;
                                                } else {
                                                    it = it4;
                                                    i9 = i12;
                                                    i10 = size;
                                                    J8 j83 = new J8(Math.max(j82.f2449a, j8.f2449a), Math.max(j82.f2450b, j8.f2450b), Math.min(j82.f2451c, j8.f2451c), Math.min(j82.f2452d, j8.f2452d));
                                                    f2 = j83.a() / ((j82.a() + j8.a()) - j83.a());
                                                }
                                                if (f2 >= m8.f2500a.f2428b) {
                                                    hashSet.add((Integer) entry.getKey());
                                                }
                                                it4 = it;
                                                i12 = i9;
                                                size = i10;
                                            }
                                        }
                                        i7 = i12;
                                        i8 = size;
                                        int size3 = hashSet.size();
                                        I8 i83 = m8.f2500a;
                                        if (size3 < i83.f2427a) {
                                            if (i83.f2430d && i83.f2432f <= 0.0f) {
                                            }
                                        }
                                        synchronized (m8.f2502c) {
                                            if (m8.a() >= m8.f2500a.f2433g) {
                                                Float valueOf7 = Float.valueOf(j8.f2449a);
                                                Float valueOf8 = Float.valueOf(j8.f2450b);
                                                Float valueOf9 = Float.valueOf(j8.f2451c);
                                                Float valueOf10 = Float.valueOf(j8.f2452d);
                                                E e5 = G.f2389L;
                                                Object[] objArr = {valueOf7, valueOf8, valueOf9, valueOf10};
                                                AbstractC0270l5.a(4, objArr);
                                                E listIterator = new K(4, objArr).listIterator(0);
                                                float f15 = 1.0E9f;
                                                while (listIterator.hasNext()) {
                                                    float max = (m8.f2500a.f2429c / 2.0f) / Math.max(Math.abs(((Float) listIterator.next()).floatValue() - 0.5f), 0.001f);
                                                    if (f15 > max) {
                                                        f15 = max;
                                                    }
                                                }
                                                float f16 = m8.j;
                                                float f17 = f15 * f16;
                                                float f18 = m8.f2509k;
                                                if (f17 < 1.0f) {
                                                    f17 = 1.0f;
                                                }
                                                if (f18 <= 0.0f || f17 <= f18) {
                                                    f18 = f17;
                                                }
                                                I8 i84 = m8.f2500a;
                                                if (i84.f2435i) {
                                                    float f19 = (f18 - f16) / f16;
                                                    if (f19 <= i84.j && f19 >= (-i84.f2436k)) {
                                                        M8.f2499s.b("Auto zoom to " + f18 + " is filtered by threshold");
                                                        m8.f2510l = m8.f2505f.a();
                                                    }
                                                }
                                                M8.f2499s.b("Going to set zoom = " + f18);
                                                m8.b(f18, EnumC0261k6.SCANNER_AUTO_ZOOM_AUTO_ZOOM, j8);
                                            }
                                        }
                                    }
                                }
                                i6 = i11;
                                i7 = i12;
                                i8 = size;
                            }
                        } finally {
                        }
                    }
                    i13++;
                    c6 = c7;
                    i11 = i6;
                    i12 = i7;
                    size = i8;
                } else {
                    i6 = i11;
                    i7 = i12;
                    i8 = size;
                    c7 = c6;
                }
                i13++;
                c6 = c7;
                i11 = i6;
                i12 = i7;
                size = i8;
            }
        } else {
            cVar.f13597c0 = true;
        }
        cVar.f13594Z.getClass();
        return AbstractC0291n6.e(arrayList);
    }

    public byte c(int i6, int i7) {
        return ((byte[][]) this.f1687Q)[i7][i6];
    }

    public io.sentry.android.core.internal.threaddump.a d() {
        int i6 = this.f1686M;
        if (i6 >= 0 && i6 < this.f1685L) {
            ArrayList arrayList = (ArrayList) this.f1687Q;
            this.f1686M = i6 + 1;
            return (io.sentry.android.core.internal.threaddump.a) arrayList.get(i6);
        }
        return null;
    }

    public boolean e() {
        if (j() != 0) {
            return true;
        }
        return false;
    }

    public byte[] f() {
        int j = (int) j();
        if (j >= 0) {
            int i6 = this.f1686M;
            int i7 = this.f1685L;
            if (i6 - i7 >= j) {
                byte[] bArr = new byte[j];
                System.arraycopy((byte[]) this.f1687Q, i7, bArr, 0, j);
                this.f1685L += j;
                return bArr;
            }
            throw new EOFException("Not enough bytes for length-delimited field");
        }
        throw new IOException(AbstractC0025m0.i(j, "Negative length: "));
    }

    public b g() {
        return new b(f());
    }

    public String h() {
        return new String(f(), StandardCharsets.UTF_8);
    }

    public int i() {
        if (this.f1685L < this.f1686M) {
            return (int) j();
        }
        return 0;
    }

    public long j() {
        long j = 0;
        for (int i6 = 0; i6 < 64; i6 += 7) {
            int i7 = this.f1685L;
            if (i7 < this.f1686M) {
                byte[] bArr = (byte[]) this.f1687Q;
                this.f1685L = i7 + 1;
                j |= (r3 & Byte.MAX_VALUE) << i6;
                if ((bArr[i7] & 128) == 0) {
                    return j;
                }
            } else {
                throw new EOFException("Truncated varint");
            }
        }
        throw new IOException("Malformed varint");
    }

    public void k(int i6, int i7, int i8) {
        ((byte[][]) this.f1687Q)[i7][i6] = (byte) i8;
    }

    public void l(int i6, int i7, boolean z3) {
        ((byte[][]) this.f1687Q)[i7][i6] = z3 ? (byte) 1 : (byte) 0;
    }

    public void m(int i6) {
        int i7 = this.f1686M;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 == 5) {
                        int i8 = this.f1685L;
                        if (i7 - i8 >= 4) {
                            this.f1685L = i8 + 4;
                            return;
                        }
                        throw new EOFException("Not enough bytes to skip fixed32");
                    }
                    throw new IOException(AbstractC0025m0.i(i6, "Unknown wire type: "));
                }
                int j = (int) j();
                int i9 = this.f1685L;
                if (i7 - i9 >= j) {
                    this.f1685L = i9 + j;
                    return;
                }
                throw new EOFException("Not enough bytes to skip length-delimited");
            }
            int i10 = this.f1685L;
            if (i7 - i10 >= 8) {
                this.f1685L = i10 + 8;
                return;
            }
            throw new EOFException("Not enough bytes to skip fixed64");
        }
        j();
    }

    public synchronized int n() {
        PackageInfo packageInfo;
        if (this.f1685L == 0) {
            try {
                packageInfo = E2.c.a((Context) this.f1687Q).f899a.getPackageManager().getPackageInfo("com.google.android.gms", 0);
            } catch (PackageManager.NameNotFoundException e5) {
                Log.w("Metadata", "Failed to find package ".concat(e5.toString()));
                packageInfo = null;
            }
            if (packageInfo != null) {
                this.f1685L = packageInfo.versionCode;
            }
        }
        return this.f1685L;
    }

    public synchronized int o() {
        int i6 = this.f1686M;
        if (i6 != 0) {
            return i6;
        }
        Context context = (Context) this.f1687Q;
        PackageManager packageManager = context.getPackageManager();
        if (E2.c.a(context).f899a.getPackageManager().checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("Metadata", "Google Play services missing or without correct permission.");
            return 0;
        }
        int i7 = 1;
        if (!C2.b.a()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
                this.f1686M = i7;
                return i7;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (queryBroadcastReceivers != null && !queryBroadcastReceivers.isEmpty()) {
            i7 = 2;
            this.f1686M = i7;
            return i7;
        }
        Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
        if (true == C2.b.a()) {
            i7 = 2;
        }
        this.f1686M = i7;
        return i7;
    }

    public String toString() {
        switch (this.f1684H) {
            case 0:
                int i6 = this.f1685L;
                int i7 = this.f1686M;
                StringBuilder sb = new StringBuilder((i6 * 2 * i7) + 2);
                for (int i8 = 0; i8 < i7; i8++) {
                    byte[] bArr = ((byte[][]) this.f1687Q)[i8];
                    for (int i9 = 0; i9 < i6; i9++) {
                        byte b6 = bArr[i9];
                        if (b6 != 0) {
                            if (b6 != 1) {
                                sb.append("  ");
                            } else {
                                sb.append(" 1");
                            }
                        } else {
                            sb.append(" 0");
                        }
                    }
                    sb.append('\n');
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ b(u4.c cVar, int i6, int i7) {
        this.f1684H = 5;
        this.f1687Q = cVar;
        this.f1685L = i6;
        this.f1686M = i7;
    }

    public b(byte[] bArr) {
        this.f1684H = 1;
        int length = bArr.length;
        this.f1687Q = bArr;
        this.f1685L = 0;
        this.f1686M = length;
    }

    public b(int i6, int i7) {
        this.f1684H = 0;
        this.f1687Q = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i7, i6);
        this.f1685L = i6;
        this.f1686M = i7;
    }

    public b(ArrayList arrayList) {
        this.f1684H = 2;
        this.f1687Q = arrayList;
        this.f1685L = arrayList.size();
    }

    public b(Bitmap bitmap, int i6, int i7) {
        this.f1684H = 3;
        i.f("bitmap", bitmap);
        this.f1687Q = bitmap;
        this.f1685L = i6;
        this.f1686M = i7;
    }
}
