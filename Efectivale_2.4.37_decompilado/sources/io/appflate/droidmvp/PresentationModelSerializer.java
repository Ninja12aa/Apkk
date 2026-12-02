package io.appflate.droidmvp;

import android.os.Bundle;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface PresentationModelSerializer<M> {
    M restorePresentationModel(Bundle bundle, String str);

    void savePresentationModel(Bundle bundle, String str, M m6);
}
