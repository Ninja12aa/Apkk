package io.appflate.droidmvp;

import io.appflate.droidmvp.DroidMVPView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class SimpleDroidMVPPresenter<V extends DroidMVPView, M> implements DroidMVPPresenter<V, M> {
    private V mvpView;
    private M presentationModel;

    @Override // io.appflate.droidmvp.DroidMVPPresenter
    public void attachView(V v6, M m6) {
        this.mvpView = v6;
        this.presentationModel = m6;
    }

    @Override // io.appflate.droidmvp.DroidMVPPresenter
    public void detachView() {
        this.mvpView = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public V getMvpView() {
        return this.mvpView;
    }

    public M getPresentationModel() {
        return this.presentationModel;
    }

    @Override // io.appflate.droidmvp.DroidMVPPresenter
    public void onDestroy() {
    }
}
