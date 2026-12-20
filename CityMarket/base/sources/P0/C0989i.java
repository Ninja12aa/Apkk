package P0;

import java.io.Serializable;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: renamed from: P0.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataMigrationInitializer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@p077ed.e(c = "androidx.datastore.core.DataMigrationInitializer$Companion", f = "DataMigrationInitializer.kt", l = {42, 57}, m = "runMigrations")
public final class C0989i<T> extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Serializable f5709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f5710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f5711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0991k.a f5712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5713e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0989i(C0991k.a aVar, p045cd.b<? super C0989i> bVar) {
        super(bVar);
        this.f5712d = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f5711c = obj;
        this.f5713e |= Integer.MIN_VALUE;
        return C0991k.a.a(this.f5712d, null, null, this);
    }
}
