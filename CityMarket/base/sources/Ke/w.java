package Ke;

import java.util.List;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JsonSerializersModuleValidator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LKe/w;", "", "LJe/f;", "configuration", "<init>", "(LJe/f;)V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f4494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4496c;

    public w(@NotNull Je.f configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.f4494a = configuration.f4079j;
        this.f4495b = configuration.f4078i;
        this.f4496c = configuration.f4085p != ClassDiscriminatorMode.NONE;
    }

    public final <T> void a(@NotNull p174kotlin.reflect.c<T> kClass, @NotNull Function1<? super List<? extends Ee.b<?>>, ? extends Ee.b<?>> provider) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(provider, "provider");
    }
}
