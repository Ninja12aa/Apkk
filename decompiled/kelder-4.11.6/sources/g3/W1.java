package g3;

import com.google.android.gms.internal.measurement.C0925p4;
import com.google.android.gms.internal.measurement.C0934q4;
import com.google.android.gms.internal.measurement.C0978v4;
import com.google.android.gms.internal.measurement.C0987w4;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.J4;
import com.google.android.gms.internal.measurement.K4;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.M3;
import com.google.android.gms.internal.measurement.S3;
import h0.C1431b;
import h0.C1434e;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class W1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f9384a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9385b;

    /* renamed from: c, reason: collision with root package name */
    public final J4 f9386c;

    /* renamed from: d, reason: collision with root package name */
    public final BitSet f9387d;

    /* renamed from: e, reason: collision with root package name */
    public final BitSet f9388e;

    /* renamed from: f, reason: collision with root package name */
    public final C1434e f9389f;

    /* renamed from: g, reason: collision with root package name */
    public final C1434e f9390g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C1353c f9391h;

    public W1(C1353c c1353c, String str, J4 j42, BitSet bitSet, BitSet bitSet2, C1434e c1434e, C1434e c1434e2) {
        Objects.requireNonNull(c1353c);
        this.f9391h = c1353c;
        this.f9384a = str;
        this.f9387d = bitSet;
        this.f9388e = bitSet2;
        this.f9389f = c1434e;
        this.f9390g = new C1434e(0);
        Iterator it = ((C1431b) c1434e2.keySet()).iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) c1434e2.get(num));
            this.f9390g.put(num, arrayList);
        }
        this.f9385b = false;
        this.f9386c = j42;
    }

    public final void a(C1350b c1350b) {
        int u3;
        boolean z2;
        boolean z6;
        switch (c1350b.f9441g) {
            case 0:
                u3 = ((M3) c1350b.f9443i).u();
                break;
            default:
                u3 = ((S3) c1350b.f9443i).u();
                break;
        }
        if (c1350b.f9437c != null) {
            this.f9388e.set(u3, true);
        }
        Boolean bool = c1350b.f9438d;
        if (bool != null) {
            this.f9387d.set(u3, bool.booleanValue());
        }
        if (c1350b.f9439e != null) {
            Integer valueOf = Integer.valueOf(u3);
            C1434e c1434e = this.f9389f;
            Long l6 = (Long) c1434e.get(valueOf);
            long longValue = c1350b.f9439e.longValue() / 1000;
            if (l6 == null || longValue > l6.longValue()) {
                c1434e.put(valueOf, Long.valueOf(longValue));
            }
        }
        if (c1350b.f9440f != null) {
            C1434e c1434e2 = this.f9390g;
            Integer valueOf2 = Integer.valueOf(u3);
            List list = (List) c1434e2.get(valueOf2);
            if (list == null) {
                list = new ArrayList();
                c1434e2.put(valueOf2, list);
            }
            switch (c1350b.f9441g) {
                case 0:
                    z2 = false;
                    break;
                default:
                    z2 = true;
                    break;
            }
            if (z2) {
                list.clear();
            }
            com.google.android.gms.internal.measurement.B1.a();
            C1396q0 c1396q0 = (C1396q0) this.f9391h.f2277S;
            C1365g c1365g = c1396q0.f9711V;
            F f6 = G.f9070F0;
            String str = this.f9384a;
            if (c1365g.N(str, f6)) {
                switch (c1350b.f9441g) {
                    case 0:
                        z6 = ((M3) c1350b.f9443i).z();
                        break;
                    default:
                        z6 = false;
                        break;
                }
                if (z6) {
                    list.clear();
                }
            }
            com.google.android.gms.internal.measurement.B1.a();
            if (!c1396q0.f9711V.N(str, f6)) {
                list.add(Long.valueOf(c1350b.f9440f.longValue() / 1000));
                return;
            }
            Long valueOf3 = Long.valueOf(c1350b.f9440f.longValue() / 1000);
            if (list.contains(valueOf3)) {
                return;
            }
            list.add(valueOf3);
        }
    }

    public final C0934q4 b(int i5) {
        ArrayList arrayList;
        List list;
        C0925p4 A6 = C0934q4.A();
        A6.e();
        ((C0934q4) A6.f7348T).B(i5);
        A6.e();
        ((C0934q4) A6.f7348T).E(this.f9385b);
        J4 j42 = this.f9386c;
        if (j42 != null) {
            A6.e();
            ((C0934q4) A6.f7348T).D(j42);
        }
        I4 B6 = J4.B();
        ArrayList i02 = P1.i0(this.f9387d);
        B6.e();
        ((J4) B6.f7348T).F(i02);
        ArrayList i03 = P1.i0(this.f9388e);
        B6.e();
        ((J4) B6.f7348T).D(i03);
        C1434e c1434e = this.f9389f;
        if (c1434e == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(c1434e.f9899U);
            Iterator it = ((C1431b) c1434e.keySet()).iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int intValue = num.intValue();
                Long l6 = (Long) c1434e.get(num);
                if (l6 != null) {
                    C0978v4 x6 = C0987w4.x();
                    x6.e();
                    ((C0987w4) x6.f7348T).y(intValue);
                    long longValue = l6.longValue();
                    x6.e();
                    ((C0987w4) x6.f7348T).z(longValue);
                    arrayList2.add((C0987w4) x6.h());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            B6.e();
            ((J4) B6.f7348T).H(arrayList);
        }
        C1434e c1434e2 = this.f9390g;
        if (c1434e2 == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList3 = new ArrayList(c1434e2.f9899U);
            Iterator it2 = ((C1431b) c1434e2.keySet()).iterator();
            while (it2.hasNext()) {
                Integer num2 = (Integer) it2.next();
                K4 y6 = L4.y();
                int intValue2 = num2.intValue();
                y6.e();
                ((L4) y6.f7348T).z(intValue2);
                List list2 = (List) c1434e2.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    y6.e();
                    ((L4) y6.f7348T).A(list2);
                }
                arrayList3.add((L4) y6.h());
            }
            list = arrayList3;
        }
        B6.e();
        ((J4) B6.f7348T).J(list);
        A6.e();
        ((C0934q4) A6.f7348T).C((J4) B6.h());
        return (C0934q4) A6.h();
    }

    public W1(C1353c c1353c, String str) {
        Objects.requireNonNull(c1353c);
        this.f9391h = c1353c;
        this.f9384a = str;
        this.f9385b = true;
        this.f9387d = new BitSet();
        this.f9388e = new BitSet();
        this.f9389f = new C1434e(0);
        this.f9390g = new C1434e(0);
    }
}
