package j5;

import android.content.Context;
import com.genexus.android.core.controls.o0;
import com.genexus.android.core.controls.y0;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    private static final Class[] f29699a = {Context.class, d5.c.class, k3.w.class};

    /* renamed from: b, reason: collision with root package name */
    private static final Class[] f29700b = {Context.class, k3.w.class};

    /* renamed from: c, reason: collision with root package name */
    private static final Class[] f29701c = {Context.class, d5.c.class, k3.n.class};

    /* renamed from: d, reason: collision with root package name */
    private static final x3.l f29702d = new x3.l();

    /* renamed from: e, reason: collision with root package name */
    private static final HashMap f29703e = new HashMap();

    public static void a(w wVar) {
        f29702d.put(wVar.f29705b, wVar);
    }

    public static y0 b(Context context, d5.c cVar, k3.n nVar) {
        if (nVar.W0() != null) {
            h c10 = c(context, cVar, nVar);
            if (n5.d.a(y0.class, c10) != null) {
                return (y0) c10;
            }
        }
        return new o0(context, cVar, nVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static h c(Context context, d5.c cVar, k3.w wVar) {
        String f10 = f(wVar.W0());
        w wVar2 = (w) f29702d.get(f10);
        if (wVar2 == null) {
            throw new IllegalArgumentException(String.format("User control with name %s is not registered.", f10));
        }
        h a10 = wVar2.a().a(context, cVar, wVar);
        if (a10 != null) {
            return a10;
        }
        throw new IllegalArgumentException(String.format("failed to create uc type: %s", wVar.X0()));
    }

    public static Object d(Class cls, Context context, d5.c cVar, k3.w wVar) {
        try {
            HashMap hashMap = f29703e;
            Constructor constructor = (Constructor) hashMap.get(cls);
            if (constructor == null) {
                constructor = x3.q.c(cls, f29699a);
            }
            if (constructor == null) {
                constructor = x3.q.c(cls, f29700b);
            }
            if (constructor == null && (wVar instanceof k3.n)) {
                constructor = x3.q.c(cls, f29701c);
            }
            if (constructor == null) {
                throw new IllegalArgumentException(String.format("User control class '%s' does not have an appropriate constructor.", cls.getName()));
            }
            hashMap.put(cls, constructor);
            return constructor.newInstance(constructor.getParameterTypes().length == 3 ? new Object[]{context, cVar, wVar} : new Object[]{context, wVar});
        } catch (IllegalAccessException e10) {
            e = e10;
            throw new IllegalArgumentException("Exception raised while creating UserControl.", e);
        } catch (InstantiationException e11) {
            e = e11;
            throw new IllegalArgumentException("Exception raised while creating UserControl.", e);
        } catch (InvocationTargetException e12) {
            e = e12;
            throw new IllegalArgumentException("Exception raised while creating UserControl.", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static w e(String str) {
        return (w) f29702d.get(str);
    }

    private static String f(k3.m mVar) {
        String N0 = mVar.N0();
        String k10 = mVar.k("@ScannerDisplayMode");
        return (N0.equals("Scanner") && x3.v.d(k10) && k10.equals("Inline")) ? "ScannerInline" : N0;
    }
}
