package x5;

import G5.i;
import O2.J7;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import v.u;
import w5.EnumC1877a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: x5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1901a implements v5.e, InterfaceC1904d, Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final v5.e f14080H;

    public AbstractC1901a(v5.e eVar) {
        this.f14080H = eVar;
    }

    public InterfaceC1904d d() {
        v5.e eVar = this.f14080H;
        if (eVar instanceof InterfaceC1904d) {
            return (InterfaceC1904d) eVar;
        }
        return null;
    }

    public v5.e e(Object obj, v5.e eVar) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public StackTraceElement g() {
        int i6;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        Object obj;
        Integer num;
        int i7;
        InterfaceC1905e interfaceC1905e = (InterfaceC1905e) getClass().getAnnotation(InterfaceC1905e.class);
        String str2 = null;
        if (interfaceC1905e == null) {
            return null;
        }
        int v6 = interfaceC1905e.v();
        if (v6 <= 1) {
            int i8 = -1;
            try {
                Field declaredField = getClass().getDeclaredField("label");
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(this);
                if (obj2 instanceof Integer) {
                    num = (Integer) obj2;
                } else {
                    num = null;
                }
                if (num != null) {
                    i7 = num.intValue();
                } else {
                    i7 = 0;
                }
                i6 = i7 - 1;
            } catch (Exception unused) {
                i6 = -1;
            }
            if (i6 >= 0) {
                i8 = interfaceC1905e.l()[i6];
            }
            u uVar = AbstractC1906f.f14085b;
            u uVar2 = AbstractC1906f.f14084a;
            if (uVar == null) {
                try {
                    u uVar3 = new u(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                    AbstractC1906f.f14085b = uVar3;
                    uVar = uVar3;
                } catch (Exception unused2) {
                    AbstractC1906f.f14085b = uVar2;
                    uVar = uVar2;
                }
            }
            if (uVar != uVar2 && (method = (Method) uVar.f13680a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = (Method) uVar.f13681b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
                Method method3 = (Method) uVar.f13682c;
                if (method3 != null) {
                    obj = method3.invoke(invoke2, null);
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str2 = (String) obj;
                }
            }
            if (str2 == null) {
                str = interfaceC1905e.c();
            } else {
                str = str2 + '/' + interfaceC1905e.c();
            }
            return new StackTraceElement(str, interfaceC1905e.m(), interfaceC1905e.f(), i8);
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v6 + ". Please update the Kotlin standard library.").toString());
    }

    public abstract Object h(Object obj);

    @Override // v5.e
    public final void resumeWith(Object obj) {
        v5.e eVar = this;
        while (true) {
            AbstractC1901a abstractC1901a = (AbstractC1901a) eVar;
            v5.e eVar2 = abstractC1901a.f14080H;
            i.c(eVar2);
            try {
                obj = abstractC1901a.h(obj);
                if (obj == EnumC1877a.COROUTINE_SUSPENDED) {
                    return;
                }
            } catch (Throwable th) {
                obj = J7.a(th);
            }
            abstractC1901a.j();
            if (eVar2 instanceof AbstractC1901a) {
                eVar = eVar2;
            } else {
                eVar2.resumeWith(obj);
                return;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object g6 = g();
        if (g6 == null) {
            g6 = getClass().getName();
        }
        sb.append(g6);
        return sb.toString();
    }

    public void j() {
    }
}
