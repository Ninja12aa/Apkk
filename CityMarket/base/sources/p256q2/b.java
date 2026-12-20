package p256q2;

import J2.a;
import android.os.SystemClock;
import android.util.Log;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AsyncProxy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ2\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0002\u0010\u0012J\b\u0010\u0013\u001a\u00020\u0014H\u0002J)\u0010\u0015\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0010\u0010\u0010\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u0011H\u0002¢\u0006\u0002\u0010\u0016R\u0010\u0010\u0003\u001a\u00028\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/emarsys/core/api/AsyncProxy;", "T", "Ljava/lang/reflect/InvocationHandler;", "apiObject", "handlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "timeout", "", "<init>", "(Ljava/lang/Object;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;J)V", "Ljava/lang/Object;", "invoke", "", "proxy", Constants.METHOD, "Ljava/lang/reflect/Method;", "args", "", "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;", "isOnCoreSdkThread", "", "invokeMethod", "(Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b<T> implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f34886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final a f34887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f34888c;

    public b(T t10, @NotNull a handlerHolder, long j10) {
        Intrinsics.checkNotNullParameter(handlerHolder, "handlerHolder");
        this.f34886a = t10;
        this.f34887b = handlerHolder;
        this.f34888c = j10;
    }

    @Override // java.lang.reflect.InvocationHandler
    @Nullable
    public final Object invoke(@NotNull Object proxy, @NotNull final Method method, @Nullable final Object[] args) throws InterruptedException {
        T t10;
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(method, "method");
        p351w1.a aVar = c.f34889a;
        int andIncrement = aVar.f36788b.getAndIncrement();
        if (andIncrement == 0) {
            aVar.f36790d = SystemClock.uptimeMillis();
        }
        if (aVar.f36789c) {
            Log.i("CountingIdlingResource", "Resource: " + aVar.f36787a + " in-use-count incremented to: " + (andIncrement + 1));
        }
        final I i10 = new I();
        final boolean zA = Intrinsics.a(method.getReturnType(), Void.TYPE);
        if (method.getReturnType().isPrimitive()) {
            Class<?> returnType = method.getReturnType();
            if (Intrinsics.a(returnType, Boolean.TYPE)) {
                t10 = (T) Boolean.FALSE;
            } else {
                t10 = Intrinsics.a(returnType, Character.TYPE) ? (T) Character.valueOf((char) 0) : (T) 0;
            }
            i10.f31220a = t10;
        }
        if (Intrinsics.a(Thread.currentThread(), this.f34887b.f3391a.f3395a.getLooper().getThread())) {
            T t11 = this.f34886a;
            i10.f31220a = args != null ? (T) method.invoke(t11, Arrays.copyOf(args, args.length)) : (T) method.invoke(t11, null);
        } else {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            this.f34887b.a(new Runnable() { // from class: q2.a
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    Object obj = this.f34886a;
                    Method method2 = method;
                    Object[] objArr = args;
                    i10.f31220a = objArr != null ? method2.invoke(obj, Arrays.copyOf(objArr, objArr.length)) : method2.invoke(obj, null);
                    if (zA) {
                        return;
                    }
                    countDownLatch.countDown();
                }
            });
            if (!zA) {
                countDownLatch.await(this.f34888c, TimeUnit.SECONDS);
            }
        }
        if (aVar.f36788b.get() != 0) {
            int iDecrementAndGet = aVar.f36788b.decrementAndGet();
            if (iDecrementAndGet == 0) {
                aVar.f36791e = SystemClock.uptimeMillis();
            }
            if (aVar.f36789c) {
                if (iDecrementAndGet == 0) {
                    Log.i("CountingIdlingResource", "Resource: " + aVar.f36787a + " went idle! (Time spent not idle: " + (aVar.f36791e - aVar.f36790d) + ")");
                } else {
                    Log.i("CountingIdlingResource", "Resource: " + aVar.f36787a + " in-use-count decremented to: " + iDecrementAndGet);
                }
            }
            if (iDecrementAndGet <= -1) {
                throw new IllegalStateException(Dc.a.k(iDecrementAndGet, "Counter has been corrupted! counterVal="));
            }
        }
        return i10.f31220a;
    }
}
