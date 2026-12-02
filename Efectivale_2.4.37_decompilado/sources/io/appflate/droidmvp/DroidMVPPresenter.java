package io.appflate.droidmvp;

import io.appflate.droidmvp.DroidMVPView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface DroidMVPPresenter<V extends DroidMVPView, M> {
    void attachView(V v6, M m6);

    void detachView();

    void onDestroy();
}
