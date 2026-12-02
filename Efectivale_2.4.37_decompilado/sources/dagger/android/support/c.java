package dagger.android.support;

import android.content.Context;
import androidx.appcompat.app.k;
import dagger.android.AndroidInjector;
import dagger.android.HasAndroidInjector;
import javax.inject.Inject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class c extends k implements HasAndroidInjector {

    @Inject
    dagger.android.e androidInjector;

    @Override // dagger.android.HasAndroidInjector
    public AndroidInjector a() {
        return this.androidInjector;
    }

    @Override // androidx.fragment.app.k, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        a.b(this);
        super.onAttach(context);
    }
}
