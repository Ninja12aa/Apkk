package P0;

import com.google.mlkit.common.MlKitException;
import java.io.FileOutputStream;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: FileStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@p077ed.e(c = "androidx.datastore.core.FileWriteScope", f = "FileStorage.kt", l = {MlKitException.CODE_SCANNER_CANCELLED}, m = "writeData")
public final class Q extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FileOutputStream f5645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FileOutputStream f5646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f5647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S<Object> f5648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5649e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(S<Object> s10, p045cd.b<? super Q> bVar) {
        super(bVar);
        this.f5648d = s10;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f5647c = obj;
        this.f5649e |= Integer.MIN_VALUE;
        return this.f5648d.a(null, this);
    }
}
