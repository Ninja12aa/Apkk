package K4;

import B.B0;
import X2.AbstractC0323t;
import com.google.firebase.messaging.Constants;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class a implements I4.f, d, Serializable {
    private final I4.f completion;

    public a(I4.f fVar) {
        this.completion = fVar;
    }

    public I4.f create(I4.f completion) {
        l.f(completion, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // K4.d
    public d getCallerFrame() {
        I4.f fVar = this.completion;
        if (fVar instanceof d) {
            return (d) fVar;
        }
        return null;
    }

    public final I4.f getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i5;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        e eVar = (e) getClass().getAnnotation(e.class);
        String str2 = null;
        if (eVar == null || eVar.v() < 1) {
            return null;
        }
        try {
            Field declaredField = getClass().getDeclaredField(Constants.ScionAnalytics.PARAM_LABEL);
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            i5 = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            i5 = -1;
        }
        int i6 = i5 >= 0 ? eVar.l()[i5] : -1;
        B0 b02 = f.f2321b;
        B0 b03 = f.f2320a;
        if (b02 == null) {
            try {
                B0 b04 = new B0(Class.class.getDeclaredMethod("getModule", new Class[0]), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod(io.flutter.plugins.firebase.analytics.Constants.NAME, new Class[0]), 7);
                f.f2321b = b04;
                b02 = b04;
            } catch (Exception unused2) {
                f.f2321b = b03;
                b02 = b03;
            }
        }
        if (b02 != b03 && (method = (Method) b02.f63T) != null && (invoke = method.invoke(getClass(), new Object[0])) != null && (method2 = (Method) b02.f64U) != null && (invoke2 = method2.invoke(invoke, new Object[0])) != null) {
            Method method3 = (Method) b02.f65V;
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
        return new StackTraceElement(str, eVar.m(), eVar.f(), i6);
    }

    public abstract Object invokeSuspend(Object obj);

    @Override // I4.f
    public final void resumeWith(Object obj) {
        I4.f fVar = this;
        while (true) {
            a aVar = (a) fVar;
            I4.f fVar2 = aVar.completion;
            l.c(fVar2);
            try {
                obj = aVar.invokeSuspend(obj);
                if (obj == J4.a.f2168S) {
                    return;
                }
            } catch (Throwable th) {
                obj = AbstractC0323t.a(th);
            }
            aVar.releaseIntercepted();
            if (!(fVar2 instanceof a)) {
                fVar2.resumeWith(obj);
                return;
            }
            fVar = fVar2;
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

    public I4.f create(Object obj, I4.f completion) {
        l.f(completion, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
