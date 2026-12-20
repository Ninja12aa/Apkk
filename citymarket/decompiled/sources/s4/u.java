package s4;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.genexus.android.core.controls.v0;
import com.google.android.gms.common.internal.ImagesContract;

/* loaded from: classes.dex */
public class u extends Fragment implements l, m {

    /* renamed from: a, reason: collision with root package name */
    private v0 f33824a;

    public static u l(String str) {
        u uVar = new u();
        Bundle bundle = new Bundle();
        bundle.putString(ImagesContract.URL, str);
        uVar.setArguments(bundle);
        return uVar;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String string = getArguments().getString(ImagesContract.URL);
        v0 v0Var = new v0(layoutInflater.getContext());
        this.f33824a = v0Var;
        v0Var.setOpenLinksInNewWindow(false);
        this.f33824a.E(string);
        return this.f33824a;
    }

    @Override // s4.l
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        v0 v0Var = this.f33824a;
        if (v0Var == null || i10 != 4 || !v0Var.canGoBack()) {
            return false;
        }
        this.f33824a.goBack();
        return true;
    }
}
