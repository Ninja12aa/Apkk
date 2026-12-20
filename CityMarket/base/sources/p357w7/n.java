package p357w7;

import E0.L;
import E0.c0;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.google.android.material.search.SearchBar;
import com.google.android.material.search.SearchView;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import p270r0.a;
import p381y0.c;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f36857b;

    public /* synthetic */ n(Object obj, int i10) {
        this.f36856a = i10;
        this.f36857b = obj;
    }

    public /* synthetic */ n(c.d dVar, String str) {
        this.f36856a = 1;
        this.f36857b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0 c0VarG;
        switch (this.f36856a) {
            case 0:
                o.a aVar = (o.a) this.f36857b;
                Map<String, String> mapUnmodifiableMap = null;
                aVar.f36866b.set(null);
                synchronized (aVar) {
                    if (aVar.f36865a.isMarked()) {
                        e reference = aVar.f36865a.getReference();
                        synchronized (reference) {
                            mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(reference.f36822a));
                        }
                        AtomicMarkableReference<e> atomicMarkableReference = aVar.f36865a;
                        atomicMarkableReference.set(atomicMarkableReference.getReference(), false);
                    }
                }
                if (mapUnmodifiableMap != null) {
                    o oVar = o.this;
                    oVar.f36858a.h(oVar.f36860c, mapUnmodifiableMap, aVar.f36867c);
                    return;
                }
                return;
            case 1:
                c.C0499c c0499c = ((c.d) this.f36857b).f37641a;
                if (c0499c == null) {
                    return;
                }
                c0499c.f37640b.getClass();
                return;
            default:
                SearchView searchView = (SearchView) this.f36857b;
                EditText editText = searchView.f20182j;
                editText.clearFocus();
                SearchBar searchBar = searchView.f20192t;
                if (searchBar != null) {
                    searchBar.requestFocus();
                }
                if (searchView.f20198z && (c0VarG = L.g(editText)) != null) {
                    c0VarG.f1561a.a();
                    return;
                }
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.b(editText.getContext(), InputMethodManager.class);
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
                    return;
                }
                return;
        }
    }
}
