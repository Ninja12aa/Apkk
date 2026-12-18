package androidx.window.embedding;

import androidx.window.embedding.EmbeddingInterfaceCompat;
import androidx.window.reflection.Consumer2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActivityStackConsumer.kt */
/* loaded from: classes.dex */
public final class ActivityStackConsumer implements Consumer2 {
    private final EmbeddingAdapter adapter;
    private final EmbeddingInterfaceCompat.EmbeddingCallbackInterface callback;

    public ActivityStackConsumer(EmbeddingInterfaceCompat.EmbeddingCallbackInterface callback, EmbeddingAdapter adapter) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.callback = callback;
        this.adapter = adapter;
    }

    @Override // androidx.window.reflection.Consumer2
    public void accept(List value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.callback.onActivityStackChanged(this.adapter.translate$window_release(value));
    }
}
