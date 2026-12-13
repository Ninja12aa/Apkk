package S0;

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import v0.C1370m;
import y0.AbstractC1527v;
import y0.C1516k;
import y0.C1517l;

/* renamed from: S0.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0265o implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6121a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6122b;

    public /* synthetic */ C0265o(Object obj, int i9) {
        this.f6121a = i9;
        this.f6122b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0106  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        int i9;
        Object obj = this.f6122b;
        switch (this.f6121a) {
            case 0:
                C0270u c0270u = (C0270u) obj;
                c0270u.getClass();
                int i10 = message.what;
                ArrayList arrayList = c0270u.f6170A;
                switch (i10) {
                    case 1:
                        Object obj2 = message.obj;
                        String str = AbstractC1527v.f17731a;
                        C0269t c0269t = (C0269t) obj2;
                        m0 m0Var = c0270u.f6177H;
                        int i11 = c0269t.f6162a;
                        Collection collection = (Collection) c0269t.f6163b;
                        c0270u.f6177H = m0Var.b(i11, collection.size());
                        c0270u.D(c0269t.f6162a, collection);
                        c0270u.L(c0269t.f6164c);
                        return true;
                    case 2:
                        Object obj3 = message.obj;
                        String str2 = AbstractC1527v.f17731a;
                        C0269t c0269t2 = (C0269t) obj3;
                        int i12 = c0269t2.f6162a;
                        int intValue = ((Integer) c0269t2.f6163b).intValue();
                        if (i12 == 0) {
                            m0 m0Var2 = c0270u.f6177H;
                            if (intValue == m0Var2.f6114b.length) {
                                c0270u.f6177H = m0Var2.a();
                                for (i9 = intValue - 1; i9 >= i12; i9--) {
                                    C0268s c0268s = (C0268s) arrayList.remove(i9);
                                    c0270u.f6172C.remove(c0268s.f6154b);
                                    c0270u.F(i9, -1, -c0268s.f6153a.f5891B.f6200b.o());
                                    c0268s.f6158f = true;
                                    if (c0268s.f6155c.isEmpty()) {
                                        c0270u.f6173D.remove(c0268s);
                                        C0261k c0261k = (C0261k) c0270u.f6108u.remove(c0268s);
                                        c0261k.getClass();
                                        C0259i c0259i = c0261k.f6106b;
                                        AbstractC0251a abstractC0251a = c0261k.f6105a;
                                        abstractC0251a.s(c0259i);
                                        C0260j c0260j = c0261k.f6107c;
                                        abstractC0251a.v(c0260j);
                                        abstractC0251a.u(c0260j);
                                    }
                                }
                                c0270u.L(c0269t2.f6164c);
                                return true;
                            }
                        }
                        c0270u.f6177H = c0270u.f6177H.c(i12, intValue);
                        while (i9 >= i12) {
                        }
                        c0270u.L(c0269t2.f6164c);
                        return true;
                    case 3:
                        Object obj4 = message.obj;
                        String str3 = AbstractC1527v.f17731a;
                        C0269t c0269t3 = (C0269t) obj4;
                        m0 m0Var3 = c0270u.f6177H;
                        int i13 = c0269t3.f6162a;
                        m0 c3 = m0Var3.c(i13, i13 + 1);
                        c0270u.f6177H = c3;
                        Integer num = (Integer) c0269t3.f6163b;
                        c0270u.f6177H = c3.b(num.intValue(), 1);
                        int intValue2 = num.intValue();
                        int i14 = c0269t3.f6162a;
                        int min = Math.min(i14, intValue2);
                        int max = Math.max(i14, intValue2);
                        int i15 = ((C0268s) arrayList.get(min)).f6157e;
                        arrayList.add(intValue2, (C0268s) arrayList.remove(i14));
                        while (min <= max) {
                            C0268s c0268s2 = (C0268s) arrayList.get(min);
                            c0268s2.f6156d = min;
                            c0268s2.f6157e = i15;
                            i15 += c0268s2.f6153a.f5891B.f6200b.o();
                            min++;
                        }
                        c0270u.L(c0269t3.f6164c);
                        return true;
                    case 4:
                        Object obj5 = message.obj;
                        String str4 = AbstractC1527v.f17731a;
                        C0269t c0269t4 = (C0269t) obj5;
                        c0270u.f6177H = (m0) c0269t4.f6163b;
                        c0270u.L(c0269t4.f6164c);
                        return true;
                    case 5:
                        c0270u.O();
                        return true;
                    case 6:
                        Object obj6 = message.obj;
                        String str5 = AbstractC1527v.f17731a;
                        c0270u.I((Set) obj6);
                        return true;
                    default:
                        throw new IllegalStateException();
                }
            default:
                C1517l c1517l = (C1517l) obj;
                Iterator it = c1517l.f17698d.iterator();
                while (it.hasNext()) {
                    C1516k c1516k = (C1516k) it.next();
                    if (!c1516k.f17694d && c1516k.f17693c) {
                        C1370m c9 = c1516k.f17692b.c();
                        c1516k.f17692b = new D2.p();
                        c1516k.f17693c = false;
                        c1517l.f17697c.b(c1516k.f17691a, c9);
                    }
                    if (c1517l.f17696b.f17726a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
        }
    }
}
