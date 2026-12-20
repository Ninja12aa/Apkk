package P0;

import java.io.FileInputStream;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: FileStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@p077ed.e(c = "androidx.datastore.core.FileReadScope", f = "FileStorage.kt", l = {169, 178}, m = "readData$suspendImpl")
public final class J<T> extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f5610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FileInputStream f5611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f5612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K<T> f5613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5614e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(K<T> k10, p045cd.b<? super J> bVar) {
        super(bVar);
        this.f5613d = k10;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f5612c = obj;
        this.f5614e |= Integer.MIN_VALUE;
        return K.f(this.f5613d, this);
    }
}
