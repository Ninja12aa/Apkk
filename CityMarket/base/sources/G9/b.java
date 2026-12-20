package G9;

import E9.c;
import java.io.Closeable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p136i9.d;
import p136i9.e;
import p136i9.g;
import p136i9.h;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SingletonModelStoreListener.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u00042\u00020\u0005B\u001d\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LG9/b;", "Li9/g;", "TModel", "Li9/e;", "LM9/a;", "Ljava/io/Closeable;", "Li9/d;", "store", "LE9/c;", "opRepo", "<init>", "(Li9/d;LE9/c;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class b<TModel extends g> implements e<TModel>, M9.a, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final d<TModel> f2428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c f2429b;

    public b(@NotNull d<TModel> store, @NotNull c opRepo) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(opRepo, "opRepo");
        this.f2428a = store;
        this.f2429b = opRepo;
    }

    @Override // p136i9.e
    public final void a(@NotNull h args, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.a(tag, "NORMAL")) {
            g gVar = args.f28815a;
            Intrinsics.d(gVar, "null cannot be cast to non-null type TModel of com.onesignal.core.internal.operations.listeners.SingletonModelStoreListener");
            E9.e eVarC = c(gVar, args.f28816b, args.f28817c, args.f28819e);
            if (eVarC != null) {
                this.f2429b.b(eVarC, false);
            }
        }
    }

    @Nullable
    public abstract void b(@NotNull g gVar);

    @Nullable
    public abstract E9.e c(@NotNull g gVar, @NotNull String str, @NotNull String str2, @Nullable Object obj);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f2428a.t(this);
    }

    @Override // p136i9.e
    public final void j(@NotNull TModel model, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.a(tag, "NORMAL")) {
            b(model);
        }
    }

    @Override // M9.a
    public final void l() {
        this.f2428a.q(this);
    }
}
