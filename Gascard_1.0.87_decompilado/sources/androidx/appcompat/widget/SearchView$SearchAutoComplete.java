package androidx.appcompat.widget;

import B0.RunnableC0053p;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import com.google.android.libraries.barhopper.RecognitionOptions;
import n.AbstractC1433n;
import n.o0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class SearchView$SearchAutoComplete extends AbstractC1433n {

    /* renamed from: a0, reason: collision with root package name */
    public int f5653a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f5654b0;

    /* renamed from: c0, reason: collision with root package name */
    public final RunnableC0053p f5655c0;

    public SearchView$SearchAutoComplete(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5655c0 = new RunnableC0053p(29, this);
        this.f5653a0 = getThreshold();
    }

    private int getSearchViewTextMinWidthDp() {
        Configuration configuration = getResources().getConfiguration();
        int i6 = configuration.screenWidthDp;
        int i7 = configuration.screenHeightDp;
        if (i6 >= 960 && i7 >= 720 && configuration.orientation == 2) {
            return RecognitionOptions.QR_CODE;
        }
        if (i6 < 600) {
            if (i6 < 640 || i7 < 480) {
                return 160;
            }
            return 192;
        }
        return 192;
    }

    @Override // android.widget.AutoCompleteTextView
    public final boolean enoughToFilter() {
        if (this.f5653a0 > 0 && !super.enoughToFilter()) {
            return false;
        }
        return true;
    }

    @Override // n.AbstractC1433n, android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (this.f5654b0) {
            RunnableC0053p runnableC0053p = this.f5655c0;
            removeCallbacks(runnableC0053p);
            post(runnableC0053p);
        }
        return onCreateInputConnection;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z3, int i6, Rect rect) {
        super.onFocusChanged(z3, i6, rect);
        throw null;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final boolean onKeyPreIme(int i6, KeyEvent keyEvent) {
        if (i6 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                if (keyDispatcherState != null) {
                    keyDispatcherState.startTracking(keyEvent, this);
                }
                return true;
            }
            if (keyEvent.getAction() == 1) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.handleUpEvent(keyEvent);
                }
                if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                    throw null;
                }
            }
        }
        return super.onKeyPreIme(i6, keyEvent);
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        if (!z3) {
        } else {
            throw null;
        }
    }

    public void setImeVisibility(boolean z3) {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        RunnableC0053p runnableC0053p = this.f5655c0;
        if (!z3) {
            this.f5654b0 = false;
            removeCallbacks(runnableC0053p);
            inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
        } else {
            if (inputMethodManager.isActive(this)) {
                this.f5654b0 = false;
                removeCallbacks(runnableC0053p);
                inputMethodManager.showSoftInput(this, 0);
                return;
            }
            this.f5654b0 = true;
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setThreshold(int i6) {
        super.setThreshold(i6);
        this.f5653a0 = i6;
    }

    @Override // android.widget.AutoCompleteTextView
    public final void performCompletion() {
    }

    @Override // android.widget.AutoCompleteTextView
    public final void replaceText(CharSequence charSequence) {
    }

    public void setSearchView(o0 o0Var) {
    }
}
