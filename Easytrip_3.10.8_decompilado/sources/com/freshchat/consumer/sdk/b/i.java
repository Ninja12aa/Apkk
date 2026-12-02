package com.freshchat.consumer.sdk.b;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.IBinder;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.SearchView;
import com.freshchat.consumer.sdk.j.ah;
import com.freshchat.consumer.sdk.j.aq;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.j.aw;
import com.freshchat.consumer.sdk.j.p;
import com.freshchat.consumer.sdk.j.q;

/* loaded from: classes3.dex */
public class i {
    public static void a(Context context, int i) {
        if (context == null || i == 0) {
            return;
        }
        e(context, context.getString(i));
    }

    public static void a(Context context, IBinder iBinder) {
        ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(iBinder, 0);
    }

    public static void a(Context context, View view) {
        if (view != null) {
            a(context, view.getWindowToken());
        }
    }

    public static void a(Context context, View view, int i, int i2) {
        if (view == null) {
            return;
        }
        a(context, view, i, view.getPaddingTop(), i2, view.getPaddingBottom());
    }

    public static void a(Context context, View view, int i, int i2, int i3, int i4) {
        if (view == null) {
            return;
        }
        if (p.aD(context)) {
            i3 = i;
            i = i3;
        }
        view.setPadding(i, i2, i3, i4);
    }

    public static void a(Context context, final View view, final View view2) {
        if (context == null) {
            return;
        }
        int integer = context.getResources().getInteger(R.integer.config_shortAnimTime);
        view2.setAlpha(0.0f);
        view2.setVisibility(0);
        long j = integer;
        view2.animate().alpha(1.0f).setDuration(j).setListener(new AnimatorListenerAdapter() { // from class: com.freshchat.consumer.sdk.b.i.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                view2.setVisibility(0);
            }
        });
        view.animate().alpha(0.0f).setDuration(j).setListener(new AnimatorListenerAdapter() { // from class: com.freshchat.consumer.sdk.b.i.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                view.setVisibility(8);
            }
        });
    }

    public static void a(Context context, EditText editText) {
        int textDirection;
        int i;
        if (editText == null || aw.fH()) {
            return;
        }
        String obj = editText.getText().toString();
        boolean a = as.a(obj);
        if (a) {
            textDirection = 0;
            editText.setTextAlignment(0);
        } else {
            editText.setTextAlignment(5);
            textDirection = ah.getTextDirection();
        }
        editText.setTextDirection(textDirection);
        if (a) {
            boolean c = as.c(obj, true);
            boolean aD = p.aD(context);
            if (c) {
                if (!aD) {
                    i = 8388629;
                    editText.setGravity(i);
                    return;
                }
                editText.setGravity(8388631);
            }
            if (!aD) {
                i = 8388627;
                editText.setGravity(i);
                return;
            }
            editText.setGravity(8388631);
        }
    }

    public static void a(Context context, TextView textView, int i) {
        int j;
        if (context == null || textView == null || i == 0 || (j = aq.j(context, i)) <= 0) {
            return;
        }
        if (aw.fa()) {
            textView.setTextAppearance(j);
        } else {
            textView.setTextAppearance(context, j);
        }
    }

    public static void a(Context context, c cVar) {
        if (context == null || cVar == null) {
            return;
        }
        Toast.makeText(context, cVar.toString(), 1).show();
    }

    public static void a(View view, int i, int i2) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = i2;
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
    }

    public static void a(SearchView searchView, ActionBar actionBar) {
        if (searchView == null || actionBar == null) {
            return;
        }
        try {
            TypedArray obtainStyledAttributes = actionBar.getThemedContext().getTheme().obtainStyledAttributes(new int[]{com.freshchat.consumer.sdk.R.attr.actionBarItemBackground});
            if (obtainStyledAttributes != null && obtainStyledAttributes.getIndexCount() != 0) {
                int resourceId = obtainStyledAttributes.getResourceId(0, -1);
                if (resourceId > 0) {
                    searchView.setBackgroundResource(resourceId);
                }
                obtainStyledAttributes.recycle();
            }
        } catch (Exception e) {
            q.a(e);
        }
    }

    public static boolean a(View view, MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        return new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2).contains((int) rawX, (int) rawY);
    }

    public static AlertDialog.Builder b(Context context, int i) {
        if (i == 0) {
            i = com.freshchat.consumer.sdk.R.attr.freshchatAlertDialog;
        }
        return aw.eS() ? new AlertDialog.Builder(context, aq.j(context, i)) : new AlertDialog.Builder(context);
    }

    public static void b(View view) {
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public static void b(View view, int i) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
    }

    public static void c(View view) {
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public static int ca(Context context) {
        if (context == null) {
            return 0;
        }
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        int o = identifier > 0 ? aq.o(context, identifier) : 0;
        return o <= 0 ? aq.o(context, com.freshchat.consumer.sdk.R.dimen.freshchat_status_bar_height) : o;
    }

    public static int cb(Context context) {
        if (context == null) {
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        int complexToDimensionPixelSize = context.getTheme().resolveAttribute(androidx.appcompat.R.attr.actionBarSize, typedValue, true) ? TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()) : 0;
        return complexToDimensionPixelSize <= 0 ? aq.o(context, com.freshchat.consumer.sdk.R.dimen.freshchat_action_bar_height) : complexToDimensionPixelSize;
    }

    public static void e(Context context, String str) {
        if (context == null || as.isEmpty(str)) {
            return;
        }
        Toast.makeText(context, str, 1).show();
    }

    public static void e(View view) {
        if (f(view)) {
            view.requestFocus();
        }
    }

    public static boolean f(View view) {
        return view != null && view.getVisibility() == 0;
    }

    public static AlertDialog.Builder m(Context context) {
        return b(context, 0);
    }
}
