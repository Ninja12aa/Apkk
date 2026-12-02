package company.codeman.efectivale.base;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b5.f;
import butterknife.ButterKnife;
import io.appflate.droidmvp.DroidMVPFragment;
import io.appflate.droidmvp.DroidMVPPresenter;
import io.appflate.droidmvp.DroidMVPView;
import javax.inject.Inject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class BaseFragmentMVP<M, V extends DroidMVPView, P extends DroidMVPPresenter<V, M>> extends DroidMVPFragment<M, V, P> {
    protected Activity context;

    @Inject
    protected f preferencesHelper;

    @Inject
    P presenter;

    @Override // io.appflate.droidmvp.DroidMVPFragment
    @NonNull
    protected P createPresenter() {
        return this.presenter;
    }

    protected abstract int getFragmentLayout();

    protected abstract String getTitle();

    @Override // io.appflate.droidmvp.DroidMVPFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.context = getActivity();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(getFragmentLayout(), viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getTitle() != null) {
            ((BaseActivityMVP) this.context).setTitleActionBar(getTitle());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ButterKnife.b(this, view);
        initView(view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initView(View view) {
    }
}
