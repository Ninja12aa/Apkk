package io.appflate.droidmvp;

import android.os.Bundle;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface PresentationModelSerializer<M> {
    M restorePresentationModel(Bundle bundle, String str);

    void savePresentationModel(Bundle bundle, String str, M m6);
}
