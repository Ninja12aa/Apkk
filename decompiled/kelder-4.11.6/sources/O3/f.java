package O3;

import W2.u;
import X2.AbstractC0357y3;
import Y2.A;
import Y2.i8;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f2827a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2828b;

    public f(i8 i8Var) {
        ArrayList arrayList = new ArrayList();
        this.f2827a = arrayList;
        this.f2828b = i8Var.f4751S;
        arrayList.addAll(AbstractC0357y3.a(i8Var.f4752T, new u(7)));
    }

    public f(String str, A a3) {
        ArrayList arrayList = new ArrayList();
        this.f2827a = arrayList;
        arrayList.addAll(a3);
        this.f2828b = str;
    }
}
