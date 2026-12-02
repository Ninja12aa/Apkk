package B0;

import L0.C0126m;
import android.graphics.Rect;
import android.view.View;
import com.google.crypto.tink.shaded.protobuf.AbstractC0873a;
import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B0.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0050m {

    /* renamed from: a, reason: collision with root package name */
    public final Object f602a;

    public AbstractC0050m(int i6) {
        switch (i6) {
            case 3:
                this.f602a = new ReentrantReadWriteLock();
                return;
            case 4:
            default:
                this.f602a = new LinkedHashMap();
                return;
            case 5:
                this.f602a = new HashMap();
                return;
        }
    }

    public static AbstractC0050m c(L0.s sVar, int i6) {
        if (i6 != 0) {
            if (i6 == 1) {
                return new C0126m(sVar, 1);
            }
            throw new IllegalArgumentException("invalid orientation");
        }
        return new C0126m(sVar, 0);
    }

    public abstract Object a(Object obj);

    public abstract AbstractC0873a b(AbstractC0873a abstractC0873a);

    public Object d(Object obj) {
        synchronized (((HashMap) this.f602a)) {
            try {
                if (((HashMap) this.f602a).containsKey(obj)) {
                    return ((HashMap) this.f602a).get(obj);
                }
                Object a6 = a(obj);
                ((HashMap) this.f602a).put(obj, a6);
                return a6;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public boolean j() {
        o0 o0Var;
        k0 k0Var = (k0) this.f602a;
        View view = k0Var.f592c.f392z0;
        if (view != null) {
            o0.Companion.getClass();
            o0Var = m0.a(view);
        } else {
            o0Var = null;
        }
        o0 o0Var2 = k0Var.f590a;
        if (o0Var != o0Var2) {
            o0 o0Var3 = o0.VISIBLE;
            if (o0Var == o0Var3 || o0Var2 == o0Var3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public Map k() {
        return Collections.EMPTY_MAP;
    }

    public abstract AbstractC0873a l(AbstractC0880h abstractC0880h);

    public void m() {
        ((ReentrantReadWriteLock) this.f602a).writeLock().unlock();
    }

    public abstract void n(AbstractC0873a abstractC0873a);

    public AbstractC0050m(L0.s sVar) {
        new Rect();
        this.f602a = sVar;
    }

    public AbstractC0050m(Class cls) {
        this.f602a = cls;
    }

    public AbstractC0050m(k0 k0Var) {
        G5.i.f("operation", k0Var);
        this.f602a = k0Var;
    }
}
