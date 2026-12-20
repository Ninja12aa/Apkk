package e;

import aa.k;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: e.a$a, reason: collision with other inner class name */
    public static final class C0194a {

        /* renamed from: a, reason: collision with root package name */
        private final Object f26501a;

        public C0194a(Object obj) {
            this.f26501a = obj;
        }

        public final Object a() {
            return this.f26501a;
        }
    }

    public abstract Intent a(Context context, Object obj);

    public C0194a b(Context context, Object obj) {
        k.f(context, "context");
        return null;
    }

    public abstract Object c(int i10, Intent intent);
}
