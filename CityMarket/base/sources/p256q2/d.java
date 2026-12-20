package p256q2;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p098g3.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogExceptionProxy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0010\u0010\f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\rH\u0096\u0002¢\u0006\u0002\u0010\u000eR\u0010\u0010\u0003\u001a\u00028\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/emarsys/core/api/LogExceptionProxy;", "T", "Ljava/lang/reflect/InvocationHandler;", "apiObject", "<init>", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "invoke", "", "proxy", Constants.METHOD, "Ljava/lang/reflect/Method;", "args", "", "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d<T> implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f34890a;

    public d(T t10) {
        this.f34890a = t10;
    }

    @Override // java.lang.reflect.InvocationHandler
    @Nullable
    public final Object invoke(@NotNull Object proxy, @NotNull Method method, @Nullable Object[] args) {
        Object objInvoke;
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(method, "method");
        if (method.getReturnType().isPrimitive()) {
            Class<?> returnType = method.getReturnType();
            if (Intrinsics.a(returnType, Boolean.TYPE)) {
                objInvoke = Boolean.FALSE;
            } else {
                objInvoke = Intrinsics.a(returnType, Character.TYPE) ? Character.valueOf((char) 0) : 0;
            }
        } else {
            objInvoke = null;
        }
        T t10 = this.f34890a;
        try {
            objInvoke = args != null ? method.invoke(t10, Arrays.copyOf(args, args.length)) : method.invoke(t10, null);
        } catch (Exception e10) {
            if (!(e10 instanceof InvocationTargetException) || ((InvocationTargetException) e10).getCause() == null) {
                f3.d.a aVar = p083f3.d.f27256h;
                b bVar = new b(e10, null, 2, null);
                aVar.getClass();
                f3.d.a.b(bVar);
            } else {
                f3.d.a aVar2 = p083f3.d.f27256h;
                Intrinsics.checkNotNullParameter(e10, "<this>");
                Throwable cause = e10.getCause();
                while (true) {
                    if ((cause != null ? cause.getCause() : null) == null || Intrinsics.a(cause.getCause(), cause)) {
                        break;
                    }
                    cause = cause.getCause();
                }
                b bVar2 = new b(cause, null, 2, null);
                aVar2.getClass();
                f3.d.a.b(bVar2);
            }
        }
        return objInvoke;
    }
}
