package p161k2;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: EmarsysSdkInitializer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.emarsys.EmarsysSdkInitializerKt", f = "EmarsysSdkInitializer.kt", l = {24}, m = "getCurrentActivity", v = 1)
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31026b;

    public f(b<? super f> bVar) {
        super(bVar);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f31025a = obj;
        this.f31026b |= Integer.MIN_VALUE;
        return h.a(this);
    }
}
