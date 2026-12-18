package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ObsoleteCoroutinesApi;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@ObsoleteCoroutinesApi
@Metadata
/* loaded from: classes.dex */
public interface ActorScope<E> extends CoroutineScope, ReceiveChannel<E> {
}
