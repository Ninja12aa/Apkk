package G9;

import E9.e;
import java.io.Closeable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p136i9.c;
import p136i9.g;
import p136i9.h;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelStoreListener.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u00042\u00020\u0005B\u001d\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LG9/a;", "Li9/g;", "TModel", "Li9/c;", "LM9/a;", "Ljava/io/Closeable;", "Li9/b;", "store", "LE9/c;", "opRepo", "<init>", "(Li9/b;LE9/c;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class a<TModel extends g> implements c<TModel>, M9.a, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p136i9.b<TModel> f2426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final E9.c f2427b;

    public a(@NotNull p136i9.b<TModel> store, @NotNull E9.c opRepo) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(opRepo, "opRepo");
        this.f2426a = store;
        this.f2427b = opRepo;
    }

    @Override // p136i9.c
    public final void D(@NotNull TModel model, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.a(tag, "NORMAL")) {
            this.f2427b.b(b(model), false);
        }
    }

    @Override // p136i9.c
    public final void a(@NotNull h args, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.a(tag, "NORMAL")) {
            g gVar = args.f28815a;
            Intrinsics.d(gVar, "null cannot be cast to non-null type TModel of com.onesignal.core.internal.operations.listeners.ModelStoreListener");
            this.f2427b.b(e(gVar, args.f28816b, args.f28817c, args.f28819e), false);
        }
    }

    @Nullable
    public abstract Sb.a b(@NotNull g gVar);

    @Nullable
    public abstract Sb.c c(@NotNull g gVar);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f2426a.t(this);
    }

    @Nullable
    public abstract e e(@NotNull g gVar, @NotNull String str, @NotNull String str2, @Nullable Object obj);

    @Override // M9.a
    public final void l() {
        this.f2426a.q(this);
    }

    @Override // p136i9.c
    public final void u(@NotNull TModel model, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.a(tag, "NORMAL")) {
            this.f2427b.b(c(model), false);
        }
    }
}
