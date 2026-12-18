package b5;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.google.android.material.textfield.TextInputLayout;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleEditText;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class j {
    public static /* synthetic */ void a(InputMethodManager inputMethodManager, EditText editText) {
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(editText, 1);
        }
    }

    public static void b(Context context, LinearLayout linearLayout, TextInputLayout textInputLayout, EfectivaleEditText efectivaleEditText) {
        linearLayout.setVisibility(8);
        efectivaleEditText.setTextColor(ContextCompat.c(context, R.color.black));
        efectivaleEditText.setHighlightColor(ContextCompat.c(context, R.color.black));
        efectivaleEditText.getBackground().setColorFilter(ContextCompat.c(context, R.color.black), PorterDuff.Mode.SRC_ATOP);
        textInputLayout.setHintTextAppearance(R.style.CustomTextInputLayoutHint);
    }

    public static void c(Context context, LinearLayout linearLayout, TextInputLayout textInputLayout, EfectivaleEditText efectivaleEditText) {
        linearLayout.setVisibility(0);
        efectivaleEditText.setTextColor(ContextCompat.c(context, R.color.pinkish));
        efectivaleEditText.setHighlightColor(ContextCompat.c(context, R.color.pinkish));
        efectivaleEditText.getBackground().setColorFilter(ContextCompat.c(context, R.color.pinkish), PorterDuff.Mode.SRC_ATOP);
        textInputLayout.setHintTextAppearance(R.style.CustomTextInputLayoutError);
    }

    public static void d(final EditText editText) {
        if (editText != null) {
            final InputMethodManager inputMethodManager = (InputMethodManager) editText.getContext().getSystemService("input_method");
            editText.requestFocus();
            editText.postDelayed(new Runnable() { // from class: b5.i
                @Override // java.lang.Runnable
                public final void run() {
                    j.a(inputMethodManager, editText);
                }
            }, 200L);
        }
    }
}
