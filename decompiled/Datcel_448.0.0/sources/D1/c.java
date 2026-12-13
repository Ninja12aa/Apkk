package D1;

import P7.i;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Pair;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.apache.tika.utils.StringUtils;
import x0.C1434a;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f1326a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1327b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f1328c;

    /* renamed from: d, reason: collision with root package name */
    public final long f1329d;

    /* renamed from: e, reason: collision with root package name */
    public final long f1330e;

    /* renamed from: f, reason: collision with root package name */
    public final g f1331f;

    /* renamed from: g, reason: collision with root package name */
    public final String[] f1332g;

    /* renamed from: h, reason: collision with root package name */
    public final String f1333h;

    /* renamed from: i, reason: collision with root package name */
    public final String f1334i;

    /* renamed from: j, reason: collision with root package name */
    public final c f1335j;

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f1336k;
    public final HashMap l;
    public ArrayList m;

    public c(String str, String str2, long j9, long j10, g gVar, String[] strArr, String str3, String str4, c cVar) {
        this.f1326a = str;
        this.f1327b = str2;
        this.f1334i = str4;
        this.f1331f = gVar;
        this.f1332g = strArr;
        this.f1328c = str2 != null;
        this.f1329d = j9;
        this.f1330e = j10;
        str3.getClass();
        this.f1333h = str3;
        this.f1335j = cVar;
        this.f1336k = new HashMap();
        this.l = new HashMap();
    }

    public static c a(String str) {
        return new c(null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", StringUtils.SPACE).replaceAll("[ \t\\x0B\f\r]+", StringUtils.SPACE), -9223372036854775807L, -9223372036854775807L, null, null, StringUtils.EMPTY, null, null);
    }

    public static SpannableStringBuilder e(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            C1434a c1434a = new C1434a();
            c1434a.f17368a = new SpannableStringBuilder();
            c1434a.f17369b = null;
            treeMap.put(str, c1434a);
        }
        CharSequence charSequence = ((C1434a) treeMap.get(str)).f17368a;
        charSequence.getClass();
        return (SpannableStringBuilder) charSequence;
    }

    public final c b(int i9) {
        ArrayList arrayList = this.m;
        if (arrayList != null) {
            return (c) arrayList.get(i9);
        }
        throw new IndexOutOfBoundsException();
    }

    public final int c() {
        ArrayList arrayList = this.m;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public final void d(TreeSet treeSet, boolean z8) {
        String str = this.f1326a;
        boolean equals = "p".equals(str);
        boolean equals2 = "div".equals(str);
        if (z8 || equals || (equals2 && this.f1334i != null)) {
            long j9 = this.f1329d;
            if (j9 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j9));
            }
            long j10 = this.f1330e;
            if (j10 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j10));
            }
        }
        if (this.m == null) {
            return;
        }
        for (int i9 = 0; i9 < this.m.size(); i9++) {
            ((c) this.m.get(i9)).d(treeSet, z8 || equals);
        }
    }

    public final boolean f(long j9) {
        long j10 = this.f1329d;
        long j11 = this.f1330e;
        if (j10 == -9223372036854775807L && j11 == -9223372036854775807L) {
            return true;
        }
        if (j10 <= j9 && j11 == -9223372036854775807L) {
            return true;
        }
        if (j10 != -9223372036854775807L || j9 >= j11) {
            return j10 <= j9 && j9 < j11;
        }
        return true;
    }

    public final void g(long j9, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.f1333h;
        if (!StringUtils.EMPTY.equals(str3)) {
            str = str3;
        }
        if (f(j9) && "div".equals(this.f1326a) && (str2 = this.f1334i) != null) {
            arrayList.add(new Pair(str, str2));
            return;
        }
        for (int i9 = 0; i9 < c(); i9++) {
            b(i9).g(j9, str, arrayList);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02d7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(long j9, Map map, HashMap hashMap, String str, TreeMap treeMap) {
        Iterator it;
        int i9;
        int i10;
        c cVar;
        int i11;
        int i12;
        g w9;
        int i13;
        float f9;
        int i14;
        int i15;
        Map map2 = map;
        int i16 = -1;
        int i17 = 1;
        if (f(j9)) {
            String str2 = this.f1333h;
            String str3 = StringUtils.EMPTY.equals(str2) ? str : str2;
            Iterator it2 = this.l.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str4 = (String) entry.getKey();
                HashMap hashMap2 = this.f1336k;
                int intValue = hashMap2.containsKey(str4) ? ((Integer) hashMap2.get(str4)).intValue() : 0;
                int intValue2 = ((Integer) entry.getValue()).intValue();
                if (intValue != intValue2) {
                    C1434a c1434a = (C1434a) treeMap.get(str4);
                    c1434a.getClass();
                    f fVar = (f) hashMap.get(str3);
                    fVar.getClass();
                    g w10 = p8.a.w(this.f1331f, this.f1332g, map2);
                    SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) c1434a.f17368a;
                    if (spannableStringBuilder == null) {
                        spannableStringBuilder = new SpannableStringBuilder();
                        c1434a.f17368a = spannableStringBuilder;
                        c1434a.f17369b = null;
                    }
                    if (w10 != null) {
                        int i18 = w10.f1366h;
                        if (((i18 == i16 && w10.f1367i == i16) ? i16 : (i18 == i17 ? i17 : 0) | (w10.f1367i == i17 ? 2 : 0)) != i16) {
                            int i19 = w10.f1366h;
                            if (i19 == i16) {
                                if (w10.f1367i == i16) {
                                    i15 = i16;
                                    i17 = 1;
                                    StyleSpan styleSpan = new StyleSpan(i15);
                                    i9 = 33;
                                    spannableStringBuilder.setSpan(styleSpan, intValue, intValue2, 33);
                                } else {
                                    i17 = 1;
                                }
                            }
                            i15 = (i19 == i17 ? i17 : 0) | (w10.f1367i == i17 ? 2 : 0);
                            StyleSpan styleSpan2 = new StyleSpan(i15);
                            i9 = 33;
                            spannableStringBuilder.setSpan(styleSpan2, intValue, intValue2, 33);
                        } else {
                            i9 = 33;
                        }
                        if (w10.f1364f == i17) {
                            spannableStringBuilder.setSpan(new StrikethroughSpan(), intValue, intValue2, i9);
                        }
                        if (w10.f1365g == i17) {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), intValue, intValue2, i9);
                        }
                        if (w10.f1361c) {
                            if (!w10.f1361c) {
                                throw new IllegalStateException("Font color has not been defined.");
                            }
                            i.a(spannableStringBuilder, new ForegroundColorSpan(w10.f1360b), intValue, intValue2);
                        }
                        if (w10.f1363e) {
                            if (!w10.f1363e) {
                                throw new IllegalStateException("Background color has not been defined.");
                            }
                            i.a(spannableStringBuilder, new BackgroundColorSpan(w10.f1362d), intValue, intValue2);
                        }
                        if (w10.f1359a != null) {
                            i.a(spannableStringBuilder, new TypefaceSpan(w10.f1359a), intValue, intValue2);
                        }
                        b bVar = w10.f1374r;
                        if (bVar != null) {
                            int i20 = bVar.f1323a;
                            if (i20 == i16) {
                                int i21 = fVar.f1358j;
                                i20 = (i21 == 2 || i21 == 1) ? 3 : 1;
                                i14 = 1;
                            } else {
                                i14 = bVar.f1324b;
                            }
                            i10 = i16;
                            int i22 = bVar.f1325c;
                            if (i22 == -2) {
                                i22 = 1;
                            }
                            i.a(spannableStringBuilder, new x0.g(i20, i14, i22), intValue, intValue2);
                        } else {
                            i10 = i16;
                        }
                        int i23 = w10.m;
                        if (i23 == 2) {
                            c cVar2 = this.f1335j;
                            while (true) {
                                if (cVar2 == null) {
                                    cVar2 = null;
                                    break;
                                }
                                g w11 = p8.a.w(cVar2.f1331f, cVar2.f1332g, map2);
                                if (w11 != null && w11.m == 1) {
                                    break;
                                } else {
                                    cVar2 = cVar2.f1335j;
                                }
                            }
                            if (cVar2 != null) {
                                ArrayDeque arrayDeque = new ArrayDeque();
                                arrayDeque.push(cVar2);
                                while (true) {
                                    if (arrayDeque.isEmpty()) {
                                        cVar = null;
                                        break;
                                    }
                                    c cVar3 = (c) arrayDeque.pop();
                                    g w12 = p8.a.w(cVar3.f1331f, cVar3.f1332g, map2);
                                    if (w12 != null && w12.m == 3) {
                                        cVar = cVar3;
                                        break;
                                    }
                                    for (int c3 = cVar3.c() - 1; c3 >= 0; c3--) {
                                        arrayDeque.push(cVar3.b(c3));
                                    }
                                }
                                if (cVar != null) {
                                    if (cVar.c() != 1 || cVar.b(0).f1327b == null) {
                                        AbstractC1506a.r("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                                    } else {
                                        String str5 = cVar.b(0).f1327b;
                                        String str6 = AbstractC1527v.f17731a;
                                        g w13 = p8.a.w(cVar.f1331f, cVar.f1332g, map2);
                                        if (w13 != null) {
                                            i11 = w13.f1370n;
                                            i12 = i10;
                                        } else {
                                            i11 = i10;
                                            i12 = i11;
                                        }
                                        if (i11 == i12 && (w9 = p8.a.w(cVar2.f1331f, cVar2.f1332g, map2)) != null) {
                                            i11 = w9.f1370n;
                                        }
                                        spannableStringBuilder.setSpan(new x0.f(str5, i11), intValue, intValue2, 33);
                                    }
                                    if (w10.f1373q == 1) {
                                        i.a(spannableStringBuilder, new x0.e(), intValue, intValue2);
                                    }
                                    i13 = w10.f1368j;
                                    if (i13 != 1) {
                                        it = it2;
                                        f9 = 100.0f;
                                        i.a(spannableStringBuilder, new AbsoluteSizeSpan((int) w10.f1369k, true), intValue, intValue2);
                                    } else if (i13 == 2) {
                                        it = it2;
                                        f9 = 100.0f;
                                        i.a(spannableStringBuilder, new RelativeSizeSpan(w10.f1369k), intValue, intValue2);
                                    } else if (i13 != 3) {
                                        it = it2;
                                        f9 = 100.0f;
                                    } else {
                                        float f10 = w10.f1369k / 100.0f;
                                        RelativeSizeSpan[] relativeSizeSpanArr = (RelativeSizeSpan[]) spannableStringBuilder.getSpans(intValue, intValue2, RelativeSizeSpan.class);
                                        int length = relativeSizeSpanArr.length;
                                        f9 = 100.0f;
                                        int i24 = 0;
                                        while (i24 < length) {
                                            RelativeSizeSpan relativeSizeSpan = relativeSizeSpanArr[i24];
                                            Iterator it3 = it2;
                                            if (spannableStringBuilder.getSpanStart(relativeSizeSpan) <= intValue && spannableStringBuilder.getSpanEnd(relativeSizeSpan) >= intValue2) {
                                                f10 = relativeSizeSpan.getSizeChange() * f10;
                                            }
                                            if (spannableStringBuilder.getSpanStart(relativeSizeSpan) == intValue && spannableStringBuilder.getSpanEnd(relativeSizeSpan) == intValue2) {
                                                if (spannableStringBuilder.getSpanFlags(relativeSizeSpan) == 33) {
                                                    spannableStringBuilder.removeSpan(relativeSizeSpan);
                                                }
                                            }
                                            i24++;
                                            it2 = it3;
                                        }
                                        it = it2;
                                        spannableStringBuilder.setSpan(new RelativeSizeSpan(f10), intValue, intValue2, 33);
                                    }
                                    if (!"p".equals(this.f1326a)) {
                                        float f11 = w10.f1375s;
                                        if (f11 != Float.MAX_VALUE) {
                                            c1434a.f17382q = (f11 * (-90.0f)) / f9;
                                        }
                                        Layout.Alignment alignment = w10.f1371o;
                                        if (alignment != null) {
                                            c1434a.f17370c = alignment;
                                        }
                                        Layout.Alignment alignment2 = w10.f1372p;
                                        if (alignment2 != null) {
                                            c1434a.f17371d = alignment2;
                                        }
                                    }
                                    map2 = map;
                                    it2 = it;
                                    i16 = -1;
                                    i17 = 1;
                                }
                            }
                        } else if (i23 == 3 || i23 == 4) {
                            spannableStringBuilder.setSpan(new a(), intValue, intValue2, 33);
                        }
                        if (w10.f1373q == 1) {
                        }
                        i13 = w10.f1368j;
                        if (i13 != 1) {
                        }
                        if (!"p".equals(this.f1326a)) {
                        }
                        map2 = map;
                        it2 = it;
                        i16 = -1;
                        i17 = 1;
                    }
                }
                it = it2;
                map2 = map;
                it2 = it;
                i16 = -1;
                i17 = 1;
            }
            for (int i25 = 0; i25 < c(); i25++) {
                b(i25).h(j9, map, hashMap, str3, treeMap);
            }
        }
    }

    public final void i(long j9, boolean z8, String str, TreeMap treeMap) {
        boolean z9;
        TreeMap treeMap2;
        long j10;
        HashMap hashMap = this.f1336k;
        hashMap.clear();
        HashMap hashMap2 = this.l;
        hashMap2.clear();
        String str2 = this.f1326a;
        if (ExternalParsersConfigReaderMetKeys.METADATA_TAG.equals(str2)) {
            return;
        }
        String str3 = this.f1333h;
        String str4 = StringUtils.EMPTY.equals(str3) ? str : str3;
        if (this.f1328c && z8) {
            SpannableStringBuilder e9 = e(str4, treeMap);
            String str5 = this.f1327b;
            str5.getClass();
            e9.append((CharSequence) str5);
            return;
        }
        if ("br".equals(str2) && z8) {
            e(str4, treeMap).append('\n');
            return;
        }
        if (f(j9)) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String str6 = (String) entry.getKey();
                CharSequence charSequence = ((C1434a) entry.getValue()).f17368a;
                charSequence.getClass();
                hashMap.put(str6, Integer.valueOf(charSequence.length()));
            }
            boolean equals = "p".equals(str2);
            for (int i9 = 0; i9 < c(); i9++) {
                c b9 = b(i9);
                if (z8 || equals) {
                    z9 = true;
                    treeMap2 = treeMap;
                    j10 = j9;
                } else {
                    z9 = false;
                    j10 = j9;
                    treeMap2 = treeMap;
                }
                b9.i(j10, z9, str4, treeMap2);
            }
            if (equals) {
                SpannableStringBuilder e10 = e(str4, treeMap);
                int length = e10.length() - 1;
                while (length >= 0 && e10.charAt(length) == ' ') {
                    length--;
                }
                if (length >= 0 && e10.charAt(length) != '\n') {
                    e10.append('\n');
                }
            }
            for (Map.Entry entry2 : treeMap.entrySet()) {
                String str7 = (String) entry2.getKey();
                CharSequence charSequence2 = ((C1434a) entry2.getValue()).f17368a;
                charSequence2.getClass();
                hashMap2.put(str7, Integer.valueOf(charSequence2.length()));
            }
        }
    }
}
