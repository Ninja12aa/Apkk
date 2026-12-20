package p174kotlin.reflect.jvm.internal.impl.storage;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: LockBasedStorageManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class e extends LockBasedStorageManager.h<Object> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f32677d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(LockBasedStorageManager lockBasedStorageManager, LockBasedStorageManager lockBasedStorageManager2, Function0 function0, Object obj) {
        super(lockBasedStorageManager2, function0);
        this.f32677d = obj;
    }

    @Override // kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager.f
    @NotNull
    public final LockBasedStorageManager.l<Object> f(boolean z10) {
        return LockBasedStorageManager.l.b(this.f32677d);
    }
}
