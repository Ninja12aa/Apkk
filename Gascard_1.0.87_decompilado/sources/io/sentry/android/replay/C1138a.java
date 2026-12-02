package io.sentry.android.replay;

import android.os.Build;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.replay.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1138a extends G5.j implements Function0 {

    /* renamed from: L, reason: collision with root package name */
    public static final C1138a f9511L;

    /* renamed from: M, reason: collision with root package name */
    public static final C1138a f9512M;

    /* renamed from: Q, reason: collision with root package name */
    public static final C1138a f9513Q;

    /* renamed from: X, reason: collision with root package name */
    public static final C1138a f9514X;

    /* renamed from: Y, reason: collision with root package name */
    public static final C1138a f9515Y;

    /* renamed from: Z, reason: collision with root package name */
    public static final C1138a f9516Z;

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9517H;

    static {
        int i6 = 0;
        f9511L = new C1138a(i6, 0);
        f9512M = new C1138a(i6, 1);
        f9513Q = new C1138a(i6, 2);
        f9514X = new C1138a(i6, 3);
        f9515Y = new C1138a(i6, 4);
        f9516Z = new C1138a(i6, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1138a(int i6, int i7) {
        super(i6);
        this.f9517H = i7;
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Method method;
        switch (this.f9517H) {
            case 0:
                return new O5.g("_[a-z]");
            case 1:
                Class cls = (Class) x.f9773a.getValue();
                if (cls == null) {
                    return null;
                }
                Field declaredField = cls.getDeclaredField("mViews");
                declaredField.setAccessible(true);
                return declaredField;
            case 2:
                try {
                    return Class.forName("android.view.WindowManagerGlobal");
                } catch (Throwable th) {
                    Log.w("WindowManagerSpy", th);
                    return null;
                }
            case 3:
                Class cls2 = (Class) x.f9773a.getValue();
                if (cls2 == null || (method = cls2.getMethod("getInstance", null)) == null) {
                    return null;
                }
                return method.invoke(null, null);
            case 4:
                try {
                    return Class.forName("com.android.internal.policy.DecorView");
                } catch (Throwable th2) {
                    Log.d("WindowSpy", "Unexpected exception loading DecorView on API " + Build.VERSION.SDK_INT, th2);
                    return null;
                }
            default:
                Class cls3 = (Class) C.f9495a.getValue();
                if (cls3 == null) {
                    return null;
                }
                try {
                    Field declaredField2 = cls3.getDeclaredField("mWindow");
                    declaredField2.setAccessible(true);
                    return declaredField2;
                } catch (NoSuchFieldException e5) {
                    Log.d("WindowSpy", "Unexpected exception retrieving " + cls3 + "#mWindow on API " + Build.VERSION.SDK_INT, e5);
                    return null;
                }
        }
    }
}
