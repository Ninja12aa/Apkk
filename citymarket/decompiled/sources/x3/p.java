package x3;

import java.io.Serializable;

/* loaded from: classes.dex */
public class p implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f36063a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f36064b;

    public p(Integer num, Integer num2) {
        this.f36063a = num;
        this.f36064b = num2;
    }

    public boolean a(int i10) {
        Integer num;
        Integer num2 = this.f36063a;
        return (num2 == null || num2.intValue() <= i10) && ((num = this.f36064b) == null || num.intValue() >= i10);
    }

    public boolean b(p pVar) {
        Integer num;
        if (this.f36063a != null && ((num = pVar.f36063a) == null || num.intValue() < this.f36063a.intValue())) {
            return false;
        }
        if (this.f36064b == null) {
            return true;
        }
        Integer num2 = pVar.f36064b;
        return num2 != null && num2.intValue() <= this.f36064b.intValue();
    }

    public boolean c() {
        return this.f36063a == null && this.f36064b == null;
    }
}
