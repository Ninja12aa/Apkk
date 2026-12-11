package com.facebook.appevents.codeless.internal;

import S1.a;
import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class SensitiveUserDataUtils {
    public static final SensitiveUserDataUtils INSTANCE = new SensitiveUserDataUtils();

    private SensitiveUserDataUtils() {
    }

    private final boolean isCreditCard(TextView textView) {
        if (a.b(this)) {
            return false;
        }
        try {
            String input = ViewHierarchy.getTextOfView(textView);
            Pattern compile = Pattern.compile("\\s");
            l.e(compile, "compile(...)");
            l.f(input, "input");
            String replaceAll = compile.matcher(input).replaceAll(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
            l.e(replaceAll, "replaceAll(...)");
            int length = replaceAll.length();
            if (length >= 12 && length <= 19) {
                int i5 = 0;
                boolean z2 = false;
                for (int i6 = length - 1; -1 < i6; i6--) {
                    char charAt = replaceAll.charAt(i6);
                    if (!Character.isDigit(charAt)) {
                        return false;
                    }
                    int digit = Character.digit((int) charAt, 10);
                    if (digit < 0) {
                        throw new IllegalArgumentException("Char " + charAt + " is not a decimal digit");
                    }
                    if (z2 && (digit = digit * 2) > 9) {
                        digit = (digit % 10) + 1;
                    }
                    i5 += digit;
                    z2 = !z2;
                }
                if (i5 % 10 == 0) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            a.a(this, th);
            return false;
        }
    }

    private final boolean isEmail(TextView textView) {
        if (a.b(this)) {
            return false;
        }
        try {
            if (textView.getInputType() == 32) {
                return true;
            }
            String textOfView = ViewHierarchy.getTextOfView(textView);
            if (textOfView != null && textOfView.length() != 0) {
                return Patterns.EMAIL_ADDRESS.matcher(textOfView).matches();
            }
            return false;
        } catch (Throwable th) {
            a.a(this, th);
            return false;
        }
    }

    private final boolean isPassword(TextView textView) {
        if (a.b(this)) {
            return false;
        }
        try {
            if (textView.getInputType() == 128) {
                return true;
            }
            return textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        } catch (Throwable th) {
            a.a(this, th);
            return false;
        }
    }

    private final boolean isPersonName(TextView textView) {
        if (a.b(this)) {
            return false;
        }
        try {
            return textView.getInputType() == 96;
        } catch (Throwable th) {
            a.a(this, th);
            return false;
        }
    }

    private final boolean isPhoneNumber(TextView textView) {
        if (a.b(this)) {
            return false;
        }
        try {
            return textView.getInputType() == 3;
        } catch (Throwable th) {
            a.a(this, th);
            return false;
        }
    }

    private final boolean isPostalAddress(TextView textView) {
        if (a.b(this)) {
            return false;
        }
        try {
            return textView.getInputType() == 112;
        } catch (Throwable th) {
            a.a(this, th);
            return false;
        }
    }

    public static final boolean isSensitiveUserData(View view) {
        if (a.b(SensitiveUserDataUtils.class)) {
            return false;
        }
        try {
            if (!(view instanceof TextView)) {
                return false;
            }
            SensitiveUserDataUtils sensitiveUserDataUtils = INSTANCE;
            if (sensitiveUserDataUtils.isPassword((TextView) view) || sensitiveUserDataUtils.isCreditCard((TextView) view) || sensitiveUserDataUtils.isPersonName((TextView) view) || sensitiveUserDataUtils.isPostalAddress((TextView) view) || sensitiveUserDataUtils.isPhoneNumber((TextView) view)) {
                return true;
            }
            return sensitiveUserDataUtils.isEmail((TextView) view);
        } catch (Throwable th) {
            a.a(SensitiveUserDataUtils.class, th);
            return false;
        }
    }
}
