package io.appflate.droidmvp;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import io.appflate.droidmvp.DroidMVPPresenter;
import io.appflate.droidmvp.DroidMVPView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class DroidMVPViewDelegate<M, V extends DroidMVPView, P extends DroidMVPPresenter<V, M>> {
    private M presentationModel;
    private String presentationModelKey;
    private P presenter;
    private final PresentationModelSerializer<M> serializer;

    public DroidMVPViewDelegate(@NonNull PresentationModelSerializer<M> presentationModelSerializer) {
        this.serializer = presentationModelSerializer;
    }

    private void checkPresentationModel() {
        if (this.presentationModel != null) {
        } else {
            throw new IllegalStateException("seems like you forgot to create presentationModel in #createPresentationModel() method, or call the #onCreate() of this delegate");
        }
    }

    private void checkPresenter() {
        if (this.presenter != null) {
        } else {
            throw new IllegalStateException("call onCreate in DroidMVPViewDelegate, because presenter is missing");
        }
    }

    @NonNull
    protected abstract M createPresentationModel();

    @NonNull
    protected abstract P createPresenter();

    public P getPresenter() {
        return this.presenter;
    }

    public void onCreate(DroidMVPView droidMVPView, @Nullable Bundle bundle) {
        String str = droidMVPView.getClass().getCanonicalName() + "$PresentationModel";
        this.presentationModelKey = str;
        M restorePresentationModel = this.serializer.restorePresentationModel(bundle, str);
        this.presentationModel = restorePresentationModel;
        if (restorePresentationModel == null) {
            this.presentationModel = createPresentationModel();
        }
        this.presenter = createPresenter();
    }

    @SuppressFBWarnings
    public void onDestroy() {
        checkPresenter();
        this.presenter.onDestroy();
    }

    @SuppressFBWarnings
    public void onSaveInstanceState(Bundle bundle) {
        this.serializer.savePresentationModel(bundle, this.presentationModelKey, this.presentationModel);
    }

    @SuppressFBWarnings
    public void onStart(V v6) {
        checkPresenter();
        checkPresentationModel();
        this.presenter.attachView(v6, this.presentationModel);
    }

    @SuppressFBWarnings
    public void onStop() {
        checkPresenter();
        this.presenter.detachView();
    }
}
