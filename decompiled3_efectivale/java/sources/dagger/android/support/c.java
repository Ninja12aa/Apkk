package dagger.android.support;

import android.content.Context;
import androidx.appcompat.app.k;
import dagger.android.AndroidInjector;
import dagger.android.HasAndroidInjector;
import javax.inject.Inject;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
