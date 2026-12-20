package U9;

import com.onesignal.features.StartupFlagsSource;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartupFlags.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LU9/r;", "", "Lcom/onesignal/features/StartupFlagsSource;", "source", "", "", "keys", "<init>", "(Lcom/onesignal/features/StartupFlagsSource;Ljava/util/Set;)V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final StartupFlagsSource f8380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Object f8381b;

    public r(@NotNull StartupFlagsSource source, @NotNull Set<String> keys) {
        Collection linkedHashSet;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(keys, "keys");
        this.f8380a = source;
        if (source == StartupFlagsSource.STORE) {
            linkedHashSet = new LinkedHashSet();
            Iterator<T> it = keys.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(b.a((String) it.next()));
            }
        } else {
            linkedHashSet = EmptySet.f31178a;
        }
        this.f8381b = linkedHashSet;
    }
}
