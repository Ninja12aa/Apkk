package p383y2;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ClientIdContentResolver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\n\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/emarsys/core/contentresolver/clientid/ClientIdContentResolver;", "", "emarsysContentResolver", "Lcom/emarsys/core/contentresolver/EmarsysContentResolver;", "crypto", "Lcom/emarsys/core/crypto/ClientIdentificationCrypto;", "sharedPackageNames", "", "", "<init>", "(Lcom/emarsys/core/contentresolver/EmarsysContentResolver;Lcom/emarsys/core/crypto/ClientIdentificationCrypto;Ljava/util/List;)V", "resolveClientId", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p367x2.a f37794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p399z2.a f37795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final List<String> f37796c;

    public a(@NotNull p367x2.a emarsysContentResolver, @NotNull p399z2.a crypto, @Nullable List<String> list) {
        Intrinsics.checkNotNullParameter(emarsysContentResolver, "emarsysContentResolver");
        Intrinsics.checkNotNullParameter(crypto, "crypto");
        this.f37794a = emarsysContentResolver;
        this.f37795b = crypto;
        this.f37796c = list;
    }
}
