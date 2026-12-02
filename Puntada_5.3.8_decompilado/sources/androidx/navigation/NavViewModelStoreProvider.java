package androidx.navigation;

import androidx.annotation.RestrictTo;
import androidx.lifecycle.ViewModelStore;
import org.jetbrains.annotations.NotNull;

@RestrictTo
/* loaded from: classes.dex */
public interface NavViewModelStoreProvider {
    @NotNull
    ViewModelStore getViewModelStore(@NotNull String str);
}
