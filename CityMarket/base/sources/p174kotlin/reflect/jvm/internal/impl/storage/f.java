package p174kotlin.reflect.jvm.internal.impl.storage;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: LockBasedStorageManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends LockBasedStorageManager.i<Object> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f32678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f32679f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(LockBasedStorageManager lockBasedStorageManager, LockBasedStorageManager lockBasedStorageManager2, Function0 function0, Function1 function1, Function1 function2) {
        super(lockBasedStorageManager2, function0);
        this.f32678e = function1;
        this.f32679f = function2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.f
    @NotNull
    public final LockBasedStorageManager.l<Object> f(boolean z10) {
        Function1 function1 = this.f32678e;
        return function1 == null ? super.f(z10) : LockBasedStorageManager.l.b(function1.invoke(Boolean.valueOf(z10)));
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.g
    public final void h(@NotNull Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "value", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5", "doPostCompute"));
        }
        this.f32679f.invoke(obj);
    }
}
