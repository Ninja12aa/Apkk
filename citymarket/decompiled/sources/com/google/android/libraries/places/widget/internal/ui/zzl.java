package com.google.android.libraries.places.widget.internal.ui;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.core.content.a;
import com.google.android.libraries.places.internal.zzev;

/* loaded from: classes2.dex */
final class zzl implements View.OnFocusChangeListener {
    private zzl() {
    }

    /* synthetic */ zzl(zzk zzkVar) {
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z10) {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) a.getSystemService(view.getContext(), InputMethodManager.class);
            if (inputMethodManager == null) {
                return;
            }
            if (z10) {
                inputMethodManager.showSoftInput(view, 1);
            } else {
                inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        } catch (Error e10) {
            e = e10;
            zzev.zzb(e);
            throw e;
        } catch (RuntimeException e11) {
            e = e11;
            zzev.zzb(e);
            throw e;
        }
    }
}
