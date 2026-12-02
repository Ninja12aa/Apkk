package androidx.navigation;

import android.os.Bundle;
import androidx.annotation.IdRes;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public interface NavDirections {
    @IdRes
    int getActionId();

    @NotNull
    Bundle getArguments();
}
