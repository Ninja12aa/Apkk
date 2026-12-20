package p174kotlin.reflect.jvm.internal.impl.builtins.jvm;

import Ad.c;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p378xd.j;

/* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final a f31516f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final b f31517g = new b();

    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private b() {
        super(new LockBasedStorageManager("FallbackBuiltIns"));
        c(true);
    }

    @Override // p378xd.j
    public final c q() {
        return c.a.f183a;
    }
}
