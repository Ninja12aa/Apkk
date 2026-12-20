package S5;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.C1896u8;
import com.google.android.gms.internal.measurement.C1913v8;
import com.google.android.gms.internal.measurement.C8;
import com.google.android.gms.internal.measurement.D8;
import com.google.android.gms.internal.measurement.V8;
import com.google.android.gms.internal.measurement.W8;
import com.google.android.gms.internal.measurement.X8;
import com.google.android.gms.internal.measurement.Y8;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class J6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W8 f6937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BitSet f6938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BitSet f6939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f6940f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p080f0.a f6941g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C1070e f6942h;

    public /* synthetic */ J6(C1070e c1070e, String str, W8 w10, BitSet bitSet, BitSet bitSet2, Map map, Map map2, byte[] bArr) {
        Objects.requireNonNull(c1070e);
        this.f6942h = c1070e;
        this.f6935a = str;
        this.f6938d = bitSet;
        this.f6939e = bitSet2;
        this.f6940f = map;
        this.f6941g = new p080f0.a();
        for (Integer num : map2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) map2.get(num));
            this.f6941g.put(num, arrayList);
        }
        this.f6936b = false;
        this.f6937c = w10;
    }

    public /* synthetic */ J6(C1070e c1070e, String str, byte[] bArr) {
        Objects.requireNonNull(c1070e);
        this.f6942h = c1070e;
        this.f6935a = str;
        this.f6936b = true;
        this.f6938d = new BitSet();
        this.f6939e = new BitSet();
        this.f6940f = new p080f0.a();
        this.f6941g = new p080f0.a();
    }

    public final void a(@NonNull AbstractC1054c abstractC1054c) {
        int iA = abstractC1054c.a();
        if (abstractC1054c.f7236c != null) {
            this.f6939e.set(iA, true);
        }
        Boolean bool = abstractC1054c.f7237d;
        if (bool != null) {
            this.f6938d.set(iA, bool.booleanValue());
        }
        if (abstractC1054c.f7238e != null) {
            Integer numValueOf = Integer.valueOf(iA);
            Map map = this.f6940f;
            Long l9 = (Long) map.get(numValueOf);
            long jLongValue = abstractC1054c.f7238e.longValue() / 1000;
            if (l9 == null || jLongValue > l9.longValue()) {
                map.put(numValueOf, Long.valueOf(jLongValue));
            }
        }
        if (abstractC1054c.f7239f != null) {
            p080f0.a aVar = this.f6941g;
            Integer numValueOf2 = Integer.valueOf(iA);
            List arrayList = (List) aVar.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                aVar.put(numValueOf2, arrayList);
            }
            if (abstractC1054c.b()) {
                arrayList.clear();
            }
            com.google.android.gms.internal.measurement.B3.a();
            C1178s3 c1178s3 = this.f6942h.f7124a;
            C1133m c1133m = c1178s3.f7578d;
            C1191u2 c1191u2 = C1198v2.f7667C0;
            String str = this.f6935a;
            if (c1133m.q(str, c1191u2) && abstractC1054c.c()) {
                arrayList.clear();
            }
            com.google.android.gms.internal.measurement.B3.a();
            if (!c1178s3.f7578d.q(str, c1191u2)) {
                arrayList.add(Long.valueOf(abstractC1054c.f7239f.longValue() / 1000));
                return;
            }
            Long lValueOf = Long.valueOf(abstractC1054c.f7239f.longValue() / 1000);
            if (arrayList.contains(lValueOf)) {
                return;
            }
            arrayList.add(lValueOf);
        }
    }

    @NonNull
    public final C1913v8 b(int i10) {
        ArrayList arrayList;
        List listEmptyList;
        C1896u8 c1896u8F = C1913v8.F();
        c1896u8F.m();
        ((C1913v8) c1896u8F.f17495b).G(i10);
        c1896u8F.m();
        ((C1913v8) c1896u8F.f17495b).J(this.f6936b);
        W8 w10 = this.f6937c;
        if (w10 != null) {
            c1896u8F.m();
            ((C1913v8) c1896u8F.f17495b).I(w10);
        }
        V8 v8G = W8.G();
        ArrayList arrayListO = t6.O(this.f6938d);
        v8G.m();
        ((W8) v8G.f17495b).K(arrayListO);
        ArrayList arrayListO2 = t6.O(this.f6939e);
        v8G.m();
        ((W8) v8G.f17495b).I(arrayListO2);
        Map map = this.f6940f;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(map.size());
            for (Integer num : map.keySet()) {
                int iIntValue = num.intValue();
                Long l9 = (Long) map.get(num);
                if (l9 != null) {
                    C8 c8C = D8.C();
                    c8C.m();
                    ((D8) c8C.f17495b).D(iIntValue);
                    long jLongValue = l9.longValue();
                    c8C.m();
                    ((D8) c8C.f17495b).E(jLongValue);
                    arrayList2.add((D8) c8C.p());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            v8G.m();
            ((W8) v8G.f17495b).M(arrayList);
        }
        p080f0.a aVar = this.f6941g;
        if (aVar == null) {
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList3 = new ArrayList(aVar.f27214c);
            for (Integer num2 : (f0.a.c) aVar.keySet()) {
                X8 x8D = Y8.D();
                int iIntValue2 = num2.intValue();
                x8D.m();
                ((Y8) x8D.f17495b).E(iIntValue2);
                List list = (List) aVar.get(num2);
                if (list != null) {
                    Collections.sort(list);
                    x8D.m();
                    ((Y8) x8D.f17495b).F(list);
                }
                arrayList3.add((Y8) x8D.p());
            }
            listEmptyList = arrayList3;
        }
        v8G.m();
        ((W8) v8G.f17495b).O(listEmptyList);
        c1896u8F.m();
        ((C1913v8) c1896u8F.f17495b).H((W8) v8G.p());
        return (C1913v8) c1896u8F.p();
    }
}
