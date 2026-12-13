package B7;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.k;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public abstract class a implements InterfaceC1572f, d, Serializable {
    private final InterfaceC1572f completion;

    public a(InterfaceC1572f interfaceC1572f) {
        this.completion = interfaceC1572f;
    }

    public InterfaceC1572f create(InterfaceC1572f completion) {
        k.f(completion, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // B7.d
    public d getCallerFrame() {
        InterfaceC1572f interfaceC1572f = this.completion;
        if (interfaceC1572f instanceof d) {
            return (d) interfaceC1572f;
        }
        return null;
    }

    public final InterfaceC1572f getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i9;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        e eVar = (e) getClass().getAnnotation(e.class);
        String str2 = null;
        if (eVar == null) {
            return null;
        }
        int v9 = eVar.v();
        if (v9 > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v9 + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            i9 = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            i9 = -1;
        }
        int i10 = i9 >= 0 ? eVar.l()[i9] : -1;
        p2.b bVar = f.f459b;
        p2.b bVar2 = f.f458a;
        if (bVar == null) {
            try {
                p2.b bVar3 = new p2.b(Class.class.getDeclaredMethod("getModule", new Class[0]), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]), 1);
                f.f459b = bVar3;
                bVar = bVar3;
            } catch (Exception unused2) {
                f.f459b = bVar2;
                bVar = bVar2;
            }
        }
        if (bVar != bVar2 && (method = (Method) bVar.f14912b) != null && (invoke = method.invoke(getClass(), new Object[0])) != null && (method2 = (Method) bVar.f14913c) != null && (invoke2 = method2.invoke(invoke, new Object[0])) != null) {
            Method method3 = (Method) bVar.f14914d;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, new Object[0]) : null;
            if (invoke3 instanceof String) {
                str2 = (String) invoke3;
            }
        }
        if (str2 == null) {
            str = eVar.c();
        } else {
            str = str2 + '/' + eVar.c();
        }
        return new StackTraceElement(str, eVar.m(), eVar.f(), i10);
    }

    public abstract Object invokeSuspend(Object obj);

    @Override // z7.InterfaceC1572f
    public final void resumeWith(Object obj) {
        InterfaceC1572f interfaceC1572f = this;
        while (true) {
            a aVar = (a) interfaceC1572f;
            InterfaceC1572f interfaceC1572f2 = aVar.completion;
            k.c(interfaceC1572f2);
            try {
                obj = aVar.invokeSuspend(obj);
                if (obj == A7.a.f168a) {
                    return;
                }
            } catch (Throwable th) {
                obj = p8.a.e(th);
            }
            aVar.releaseIntercepted();
            if (!(interfaceC1572f2 instanceof a)) {
                interfaceC1572f2.resumeWith(obj);
                return;
            }
            interfaceC1572f = interfaceC1572f2;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public InterfaceC1572f create(Object obj, InterfaceC1572f completion) {
        k.f(completion, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
