package hc;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class a implements ic.a {

    /* renamed from: a, reason: collision with root package name */
    private AbstractC0225a f28753a = new c();

    /* renamed from: hc.a$a, reason: collision with other inner class name */
    static abstract class AbstractC0225a {
        AbstractC0225a() {
        }

        public abstract void a();

        public abstract AbstractC0225a b();

        public abstract Object c(Object obj);

        public abstract boolean d();

        public abstract Object e(Object obj, Object obj2);
    }

    static final class b extends AbstractC0225a {

        /* renamed from: a, reason: collision with root package name */
        private final HashMap f28754a = new HashMap();

        b() {
        }

        @Override // hc.a.AbstractC0225a
        public void a() {
            this.f28754a.clear();
        }

        @Override // hc.a.AbstractC0225a
        public AbstractC0225a b() {
            return this;
        }

        @Override // hc.a.AbstractC0225a
        public Object c(Object obj) {
            return this.f28754a.get(obj);
        }

        @Override // hc.a.AbstractC0225a
        public boolean d() {
            return false;
        }

        @Override // hc.a.AbstractC0225a
        public Object e(Object obj, Object obj2) {
            return this.f28754a.put(obj, obj2);
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("LargeContainer");
            for (Map.Entry entry : this.f28754a.entrySet()) {
                stringBuffer.append("\nkey == ");
                stringBuffer.append(entry.getKey());
                stringBuffer.append("; value == ");
                stringBuffer.append(entry.getValue());
            }
            return stringBuffer.toString();
        }
    }

    static final class c extends AbstractC0225a {

        /* renamed from: a, reason: collision with root package name */
        final Object[] f28755a = new Object[20];

        /* renamed from: b, reason: collision with root package name */
        int f28756b = 0;

        c() {
        }

        @Override // hc.a.AbstractC0225a
        public void a() {
            for (int i10 = 0; i10 < this.f28756b * 2; i10 += 2) {
                Object[] objArr = this.f28755a;
                objArr[i10] = null;
                objArr[i10 + 1] = null;
            }
            this.f28756b = 0;
        }

        @Override // hc.a.AbstractC0225a
        public AbstractC0225a b() {
            b bVar = new b();
            for (int i10 = 0; i10 < this.f28756b * 2; i10 += 2) {
                Object[] objArr = this.f28755a;
                bVar.e(objArr[i10], objArr[i10 + 1]);
            }
            return bVar;
        }

        @Override // hc.a.AbstractC0225a
        public Object c(Object obj) {
            for (int i10 = 0; i10 < this.f28756b * 2; i10 += 2) {
                if (this.f28755a[i10].equals(obj)) {
                    return this.f28755a[i10 + 1];
                }
            }
            return null;
        }

        @Override // hc.a.AbstractC0225a
        public boolean d() {
            return this.f28756b == 10;
        }

        @Override // hc.a.AbstractC0225a
        public Object e(Object obj, Object obj2) {
            int i10 = 0;
            while (true) {
                int i11 = this.f28756b;
                if (i10 >= i11 * 2) {
                    Object[] objArr = this.f28755a;
                    objArr[i11 * 2] = obj;
                    objArr[(i11 * 2) + 1] = obj2;
                    this.f28756b = i11 + 1;
                    return null;
                }
                if (this.f28755a[i10].equals(obj)) {
                    Object[] objArr2 = this.f28755a;
                    int i12 = i10 + 1;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = obj2;
                    return obj3;
                }
                i10 += 2;
            }
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("SmallContainer - fNumEntries == ");
            stringBuffer.append(this.f28756b);
            for (int i10 = 0; i10 < 20; i10 += 2) {
                stringBuffer.append("\nfAugmentations[");
                stringBuffer.append(i10);
                stringBuffer.append("] == ");
                stringBuffer.append(this.f28755a[i10]);
                stringBuffer.append("; fAugmentations[");
                int i11 = i10 + 1;
                stringBuffer.append(i11);
                stringBuffer.append("] == ");
                stringBuffer.append(this.f28755a[i11]);
            }
            return stringBuffer.toString();
        }
    }

    @Override // ic.a
    public Object h(String str) {
        return this.f28753a.c(str);
    }

    @Override // ic.a
    public void i() {
        this.f28753a.a();
    }

    @Override // ic.a
    public Object j(String str, Object obj) {
        Object e10 = this.f28753a.e(str, obj);
        if (e10 == null && this.f28753a.d()) {
            this.f28753a = this.f28753a.b();
        }
        return e10;
    }

    public String toString() {
        return this.f28753a.toString();
    }
}
