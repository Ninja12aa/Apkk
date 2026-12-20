package p364x;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: CoroutineAdapters.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "androidx.camera.camera2.adapter.CoroutineAdaptersKt", f = "CoroutineAdapters.kt", l = {199}, m = "awaitUntil", v = 1)
public final class r<T> extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f37275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37276b;

    public r(b<? super r> bVar) {
        super(bVar);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f37275a = obj;
        this.f37276b |= Integer.MIN_VALUE;
        return t.b(null, 0L, this);
    }
}
