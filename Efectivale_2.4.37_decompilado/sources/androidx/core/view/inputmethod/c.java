package androidx.core.view.inputmethod;

import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import androidx.core.util.f;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final String[] f3033a = new String[0];

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {
        static void a(EditorInfo editorInfo, CharSequence charSequence, int i6) {
            editorInfo.setInitialSurroundingSubText(charSequence, i6);
        }
    }

    public static String[] a(EditorInfo editorInfo) {
        String[] strArr;
        if (Build.VERSION.SDK_INT >= 25) {
            strArr = editorInfo.contentMimeTypes;
            if (strArr != null) {
                return strArr;
            }
            return f3033a;
        }
        Bundle bundle = editorInfo.extras;
        if (bundle == null) {
            return f3033a;
        }
        String[] stringArray = bundle.getStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
        if (stringArray == null) {
            stringArray = editorInfo.extras.getStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
        }
        if (stringArray != null) {
            return stringArray;
        }
        return f3033a;
    }

    private static boolean b(CharSequence charSequence, int i6, int i7) {
        if (i7 != 0) {
            if (i7 != 1) {
                return false;
            }
            return Character.isHighSurrogate(charSequence.charAt(i6));
        }
        return Character.isLowSurrogate(charSequence.charAt(i6));
    }

    private static boolean c(int i6) {
        int i7 = i6 & 4095;
        if (i7 != 129 && i7 != 225 && i7 != 18) {
            return false;
        }
        return true;
    }

    public static void d(EditorInfo editorInfo, String[] strArr) {
        if (Build.VERSION.SDK_INT >= 25) {
            editorInfo.contentMimeTypes = strArr;
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr);
        editorInfo.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", strArr);
    }

    public static void e(EditorInfo editorInfo, CharSequence charSequence, int i6) {
        int i7;
        int i8;
        f.f(charSequence);
        if (Build.VERSION.SDK_INT >= 30) {
            a.a(editorInfo, charSequence, i6);
            return;
        }
        int i9 = editorInfo.initialSelStart;
        int i10 = editorInfo.initialSelEnd;
        if (i9 > i10) {
            i7 = i10 - i6;
        } else {
            i7 = i9 - i6;
        }
        if (i9 > i10) {
            i8 = i9 - i6;
        } else {
            i8 = i10 - i6;
        }
        int length = charSequence.length();
        if (i6 >= 0 && i7 >= 0 && i8 <= length) {
            if (c(editorInfo.inputType)) {
                g(editorInfo, null, 0, 0);
                return;
            } else if (length <= 2048) {
                g(editorInfo, charSequence, i7, i8);
                return;
            } else {
                h(editorInfo, charSequence, i7, i8);
                return;
            }
        }
        g(editorInfo, null, 0, 0);
    }

    public static void f(EditorInfo editorInfo, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            a.a(editorInfo, charSequence, 0);
        } else {
            e(editorInfo, charSequence, 0);
        }
    }

    private static void g(EditorInfo editorInfo, CharSequence charSequence, int i6, int i7) {
        SpannableStringBuilder spannableStringBuilder;
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        if (charSequence != null) {
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
        } else {
            spannableStringBuilder = null;
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", spannableStringBuilder);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i6);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i7);
    }

    private static void h(EditorInfo editorInfo, CharSequence charSequence, int i6, int i7) {
        int i8;
        CharSequence subSequence;
        int i9 = i7 - i6;
        if (i9 > 1024) {
            i8 = 0;
        } else {
            i8 = i9;
        }
        int i10 = 2048 - i8;
        int min = Math.min(charSequence.length() - i7, i10 - Math.min(i6, (int) (i10 * 0.8d)));
        int min2 = Math.min(i6, i10 - min);
        int i11 = i6 - min2;
        if (b(charSequence, i11, 0)) {
            i11++;
            min2--;
        }
        if (b(charSequence, (i7 + min) - 1, 1)) {
            min--;
        }
        int i12 = min2 + i8 + min;
        if (i8 != i9) {
            subSequence = TextUtils.concat(charSequence.subSequence(i11, i11 + min2), charSequence.subSequence(i7, min + i7));
        } else {
            subSequence = charSequence.subSequence(i11, i12 + i11);
        }
        g(editorInfo, subSequence, min2, i8 + min2);
    }
}
