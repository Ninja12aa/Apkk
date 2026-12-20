package androidx.camera.camera2.pipe;

import O.q0;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Metadata.kt */
/* JADX INFO: loaded from: classes.dex */
public interface q {

    /* JADX INFO: compiled from: Metadata.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\tB\u001d\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/pipe/q$a;", "T", "", "", Constants.NAME, "Lkotlin/reflect/c;", S0.f24292a, "<init>", "(Ljava/lang/String;Lkotlin/reflect/c;)V", "a", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final C0176a f13359c = new C0176a(null);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public static final HashMap f13360d = new HashMap();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f13361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final p174kotlin.reflect.c<?> f13362b;

        /* JADX INFO: renamed from: androidx.camera.camera2.pipe.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Metadata.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/q$a$a;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0176a {
            private C0176a() {
            }

            public /* synthetic */ C0176a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public static a a(@NotNull String name, @NotNull p174kotlin.reflect.c type) {
                a aVar;
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(type, "type");
                HashMap map = a.f13360d;
                synchronized (map) {
                    try {
                        a.f13359c.getClass();
                        Object aVar2 = map.get(name);
                        if (aVar2 == null) {
                            aVar2 = new a(name, type, null);
                            map.put(name, aVar2);
                        }
                        aVar = (a) aVar2;
                        if (!Intrinsics.a(aVar.f13362b, type)) {
                            throw new IllegalStateException("Check failed.");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return aVar;
            }
        }

        private a(String str, p174kotlin.reflect.c<?> cVar) {
            this.f13361a = str;
            this.f13362b = cVar;
        }

        public /* synthetic */ a(String str, p174kotlin.reflect.c cVar, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, cVar);
        }

        @NotNull
        public final String toString() {
            return p183l7.h.h(new StringBuilder("Metadata.Key("), this.f13361a, ')');
        }
    }

    @Nullable
    <T> T a(@NotNull a<T> aVar);

    Object d(@NotNull a aVar, q0 q0Var);
}
