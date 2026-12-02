package okhttp3.internal.platform;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public interface ContextAwarePlatform {
    @Nullable
    Context getApplicationContext();

    void setApplicationContext(@Nullable Context context);
}
