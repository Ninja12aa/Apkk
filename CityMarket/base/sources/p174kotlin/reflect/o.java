package p174kotlin.reflect;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: KTypeParameter.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface o extends e {
    @NotNull
    String getName();

    @NotNull
    List<n> getUpperBounds();

    @NotNull
    KVariance o();
}
