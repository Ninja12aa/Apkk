package s4;

import androidx.appcompat.app.y;
import com.genexus.android.core.activities.z;
import u3.g0;

/* loaded from: classes.dex */
public class r extends y {

    /* renamed from: a, reason: collision with root package name */
    private final n f33814a;

    public r(n nVar) {
        super(nVar.getActivity(), nVar.getTheme());
        this.f33814a = nVar;
    }

    private boolean d() {
        z c02 = this.f33814a.c0();
        return (c02 == null || c02.n() == null || !c02.n().u(this.f33814a)) ? false : true;
    }

    @Override // androidx.activity.g, android.app.Dialog
    public void onBackPressed() {
        if (d()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.activity.g, android.app.Dialog
    protected void onStart() {
        g0.f34456a.getLifecycle().j(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.y, androidx.activity.g, android.app.Dialog
    protected void onStop() {
        g0.f34456a.getLifecycle().k(this);
        super.onStop();
    }
}
