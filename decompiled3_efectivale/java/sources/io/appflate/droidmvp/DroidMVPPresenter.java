package io.appflate.droidmvp;

import io.appflate.droidmvp.DroidMVPView;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface DroidMVPPresenter<V extends DroidMVPView, M> {
    void attachView(V v6, M m6);

    void detachView();

    void onDestroy();
}
