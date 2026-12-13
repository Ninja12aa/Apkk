package s8;

import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class a implements q8.b, Serializable {
    private static final long serialVersionUID = -2529255052481744503L;

    @Override // q8.b
    public final void A(String str, Object obj, Serializable serializable) {
        B(3, str, obj, serializable);
    }

    public final void B(int i9, String str, Object obj, Object obj2) {
        if (obj2 instanceof Throwable) {
            D(i9, new Object[]{obj});
        } else {
            D(i9, new Object[]{obj, obj2});
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(int i9, String str, Object[] objArr) {
        Throwable th;
        if (objArr.length != 0) {
            Object obj = objArr[objArr.length - 1];
            if (obj instanceof Throwable) {
                th = (Throwable) obj;
                if (th != null) {
                    D(i9, objArr);
                    return;
                }
                if (objArr.length == 0) {
                    throw new IllegalStateException("non-sensical empty or null argument array");
                }
                int length = objArr.length - 1;
                Object[] objArr2 = new Object[length];
                if (length > 0) {
                    System.arraycopy(objArr, 0, objArr2, 0, length);
                }
                D(i9, objArr2);
                return;
            }
        }
        th = null;
        if (th != null) {
        }
    }

    public abstract void D(int i9, Object[] objArr);

    @Override // q8.b
    public final void a(String str, Object obj) {
        D(1, new Object[]{obj});
    }

    @Override // q8.b
    public final void b(String str, Object... objArr) {
        C(4, str, objArr);
    }

    @Override // q8.b
    public final void e(Object... objArr) {
        C(1, "pipesClientId={} didn't receive ready byte from server within StartupTimeoutMillis {}; ms elapsed {}; did read >{}<", objArr);
    }

    @Override // q8.b
    public final void f(Integer num, String str) {
        D(2, new Object[]{num});
    }

    @Override // q8.b
    public final void g(String str, Throwable th) {
        D(2, null);
    }

    @Override // q8.b
    public final void h(Object obj, String str) {
        B(1, "Error assigning value '{}' to '{}'", obj, str);
    }

    @Override // q8.b
    public final void i(String str, Throwable th) {
        D(4, null);
    }

    @Override // q8.b
    public final void j(String str, Throwable th) {
        D(1, null);
    }

    @Override // q8.b
    public final void l(String str) {
        D(3, null);
    }

    @Override // q8.b
    public final void m(String str) {
        D(2, null);
    }

    @Override // q8.b
    public final void n(String str) {
        D(5, null);
    }

    @Override // q8.b
    public final void q(String str, Object... objArr) {
        C(2, str, objArr);
    }

    @Override // q8.b
    public final void r(Object obj, Object obj2, String str) {
        B(2, str, obj, obj2);
    }

    public Object readResolve() {
        return q8.d.c(((r8.a) this).f15822a);
    }

    @Override // q8.b
    public final void s(Object obj, String str) {
        D(4, new Object[]{obj});
    }

    @Override // q8.b
    public final void u(String str) {
        D(4, null);
    }

    @Override // q8.b
    public final void w(String str, Object obj, Serializable serializable) {
        B(4, str, obj, serializable);
    }

    @Override // q8.b
    public final void x(String str, Object obj, Serializable serializable) {
        B(5, str, obj, serializable);
    }

    @Override // q8.b
    public final void y(Integer num, String str) {
        D(3, new Object[]{num});
    }

    @Override // q8.b
    public final void z(String str, Serializable serializable) {
        D(5, new Object[]{serializable});
    }
}
