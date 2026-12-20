package p403z6;

import E0.L;
import E0.c0;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.google.android.material.search.SearchView;
import p270r0.a;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchView f38261b;

    public /* synthetic */ d(SearchView searchView, int i10) {
        this.f38260a = i10;
        this.f38261b = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0 c0VarG;
        switch (this.f38260a) {
            case 0:
                SearchView searchView = this.f38261b;
                EditText editText = searchView.f20182j;
                if (editText.requestFocus()) {
                    editText.sendAccessibilityEvent(8);
                }
                if (searchView.f20198z && (c0VarG = L.g(editText)) != null) {
                    c0VarG.f1561a.d();
                } else {
                    ((InputMethodManager) a.b.b(editText.getContext(), InputMethodManager.class)).showSoftInput(editText, 1);
                }
                break;
            default:
                this.f38261b.k();
                break;
        }
    }
}
