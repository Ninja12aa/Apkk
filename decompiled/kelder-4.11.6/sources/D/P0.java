package D;

import android.hardware.camera2.params.InputConfiguration;
import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class P0 extends L0 {

    /* renamed from: i, reason: collision with root package name */
    public final K.b f961i = new K.b(0);
    public boolean j = true;

    /* renamed from: k, reason: collision with root package name */
    public boolean f962k = false;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f963l = new ArrayList();

    public final void a(Q0 q0) {
        Object obj;
        O o6 = q0.f976g;
        int i5 = o6.f954c;
        N n4 = this.f932b;
        if (i5 != -1) {
            this.f962k = true;
            int i6 = n4.f942c;
            Integer valueOf = Integer.valueOf(i5);
            List list = Q0.f969i;
            if (list.indexOf(valueOf) < list.indexOf(Integer.valueOf(i6))) {
                i5 = i6;
            }
            n4.f942c = i5;
        }
        C0073c c0073c = O.f951k;
        Object obj2 = C0091l.f1130f;
        C0111v0 c0111v0 = o6.f953b;
        try {
            obj2 = c0111v0.f(c0073c);
        } catch (IllegalArgumentException unused) {
        }
        Range range = (Range) obj2;
        Objects.requireNonNull(range);
        Range range2 = C0091l.f1130f;
        if (!range.equals(range2)) {
            C0100p0 c0100p0 = (C0100p0) n4.f944e;
            C0073c c0073c2 = O.f951k;
            c0100p0.getClass();
            try {
                obj = c0100p0.f(c0073c2);
            } catch (IllegalArgumentException unused2) {
                obj = range2;
            }
            if (((Range) obj).equals(range2)) {
                ((C0100p0) n4.f944e).x(O.f951k, range);
            } else {
                C0100p0 c0100p02 = (C0100p0) n4.f944e;
                C0073c c0073c3 = O.f951k;
                Object obj3 = C0091l.f1130f;
                c0100p02.getClass();
                try {
                    obj3 = c0100p02.f(c0073c3);
                } catch (IllegalArgumentException unused3) {
                }
                if (!((Range) obj3).equals(range)) {
                    this.j = false;
                    B5.a.b("ValidatingBuilder", "Different ExpectedFrameRateRange values");
                }
            }
        }
        int b2 = o6.b();
        if (b2 != 0) {
            n4.getClass();
            if (b2 != 0) {
                ((C0100p0) n4.f944e).x(a1.f1047B, Integer.valueOf(b2));
            }
        }
        int c6 = o6.c();
        if (c6 != 0) {
            n4.getClass();
            if (c6 != 0) {
                ((C0100p0) n4.f944e).x(a1.f1048C, Integer.valueOf(c6));
            }
        }
        O o7 = q0.f976g;
        ((C0103r0) n4.f946g).f1006a.putAll((Map) o7.f958g.f1006a);
        this.f933c.addAll(q0.f972c);
        this.f934d.addAll(q0.f973d);
        n4.a(o7.f956e);
        this.f935e.addAll(q0.f974e);
        O0 o02 = q0.f975f;
        if (o02 != null) {
            this.f963l.add(o02);
        }
        InputConfiguration inputConfiguration = q0.f977h;
        if (inputConfiguration != null) {
            this.f937g = inputConfiguration;
        }
        LinkedHashSet<C0087j> linkedHashSet = this.f931a;
        linkedHashSet.addAll(q0.f970a);
        HashSet hashSet = (HashSet) n4.f943d;
        hashSet.addAll(Collections.unmodifiableList(o6.f952a));
        ArrayList arrayList = new ArrayList();
        for (C0087j c0087j : linkedHashSet) {
            arrayList.add(c0087j.f1123a);
            Iterator it = c0087j.f1124b.iterator();
            while (it.hasNext()) {
                arrayList.add((X) it.next());
            }
        }
        if (!arrayList.containsAll(hashSet)) {
            B5.a.b("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
            this.j = false;
        }
        C0087j c0087j2 = q0.f971b;
        if (c0087j2 != null) {
            C0087j c0087j3 = this.f938h;
            if (c0087j3 == c0087j2 || c0087j3 == null) {
                this.f938h = c0087j2;
            } else {
                B5.a.b("ValidatingBuilder", "Invalid configuration due to that two different postview output configs are set");
                this.j = false;
            }
        }
        n4.c(c0111v0);
    }

    public final Q0 b() {
        if (!this.j) {
            throw new IllegalArgumentException("Unsupported session configuration combination");
        }
        ArrayList arrayList = new ArrayList(this.f931a);
        K.b bVar = this.f961i;
        if (bVar.f2180S) {
            Collections.sort(arrayList, new K.a(0, bVar));
        }
        return new Q0(arrayList, new ArrayList(this.f933c), new ArrayList(this.f934d), new ArrayList(this.f935e), this.f932b.d(), !this.f963l.isEmpty() ? new B.K(3, this) : null, this.f937g, this.f938h);
    }
}
