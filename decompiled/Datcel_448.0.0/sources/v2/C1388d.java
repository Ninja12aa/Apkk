package v2;

import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import java.util.regex.Pattern;
import kotlin.jvm.internal.k;
import org.apache.tika.utils.StringUtils;

/* renamed from: v2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1388d {

    /* renamed from: a, reason: collision with root package name */
    public static final C1388d f17101a = new C1388d();

    /* JADX WARN: Removed duplicated region for block: B:18:0x005a A[Catch: all -> 0x00c5, TRY_LEAVE, TryCatch #1 {all -> 0x00c5, blocks: (B:4:0x000b, B:7:0x0011, B:12:0x0035, B:14:0x003e, B:18:0x005a, B:22:0x0076, B:26:0x0091, B:44:0x00be, B:52:0x008b, B:60:0x0070, B:68:0x0054, B:78:0x002f, B:62:0x0049, B:46:0x0081, B:33:0x009b, B:36:0x00a5, B:38:0x00ab, B:41:0x00b2, B:72:0x001d, B:75:0x0027, B:54:0x0065), top: B:3:0x000b, inners: #0, #2, #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0076 A[Catch: all -> 0x00c5, TRY_LEAVE, TryCatch #1 {all -> 0x00c5, blocks: (B:4:0x000b, B:7:0x0011, B:12:0x0035, B:14:0x003e, B:18:0x005a, B:22:0x0076, B:26:0x0091, B:44:0x00be, B:52:0x008b, B:60:0x0070, B:68:0x0054, B:78:0x002f, B:62:0x0049, B:46:0x0081, B:33:0x009b, B:36:0x00a5, B:38:0x00ab, B:41:0x00b2, B:72:0x001d, B:75:0x0027, B:54:0x0065), top: B:3:0x000b, inners: #0, #2, #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0091 A[Catch: all -> 0x00c5, TRY_LEAVE, TryCatch #1 {all -> 0x00c5, blocks: (B:4:0x000b, B:7:0x0011, B:12:0x0035, B:14:0x003e, B:18:0x005a, B:22:0x0076, B:26:0x0091, B:44:0x00be, B:52:0x008b, B:60:0x0070, B:68:0x0054, B:78:0x002f, B:62:0x0049, B:46:0x0081, B:33:0x009b, B:36:0x00a5, B:38:0x00ab, B:41:0x00b2, B:72:0x001d, B:75:0x0027, B:54:0x0065), top: B:3:0x000b, inners: #0, #2, #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean b(View view) {
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean matches;
        if (O2.a.b(C1388d.class)) {
            return false;
        }
        try {
            if (!(view instanceof TextView)) {
                return false;
            }
            C1388d c1388d = f17101a;
            TextView textView = (TextView) view;
            if (!O2.a.b(c1388d)) {
                try {
                    z8 = textView.getInputType() == 128 ? true : textView.getTransformationMethod() instanceof PasswordTransformationMethod;
                } catch (Throwable th) {
                    O2.a.a(th, c1388d);
                }
                if (!z8 && !c1388d.a((TextView) view)) {
                    TextView textView2 = (TextView) view;
                    if (!O2.a.b(c1388d)) {
                        try {
                        } catch (Throwable th2) {
                            O2.a.a(th2, c1388d);
                        }
                        if (textView2.getInputType() == 96) {
                            z9 = true;
                            if (!z9) {
                                TextView textView3 = (TextView) view;
                                if (!O2.a.b(c1388d)) {
                                    try {
                                    } catch (Throwable th3) {
                                        O2.a.a(th3, c1388d);
                                    }
                                    if (textView3.getInputType() == 112) {
                                        z10 = true;
                                        if (!z10) {
                                            TextView textView4 = (TextView) view;
                                            if (!O2.a.b(c1388d)) {
                                                try {
                                                } catch (Throwable th4) {
                                                    O2.a.a(th4, c1388d);
                                                }
                                                if (textView4.getInputType() == 3) {
                                                    z11 = true;
                                                    if (!z11) {
                                                        TextView textView5 = (TextView) view;
                                                        if (!O2.a.b(c1388d)) {
                                                            try {
                                                                if (textView5.getInputType() == 32) {
                                                                    matches = true;
                                                                } else {
                                                                    String i9 = C1389e.i(textView5);
                                                                    if (i9 != null && i9.length() != 0) {
                                                                        matches = Patterns.EMAIL_ADDRESS.matcher(i9).matches();
                                                                    }
                                                                }
                                                            } catch (Throwable th5) {
                                                                O2.a.a(th5, c1388d);
                                                            }
                                                            if (!matches) {
                                                                return false;
                                                            }
                                                        }
                                                        matches = false;
                                                        if (!matches) {
                                                        }
                                                    }
                                                }
                                            }
                                            z11 = false;
                                            if (!z11) {
                                            }
                                        }
                                    }
                                }
                                z10 = false;
                                if (!z10) {
                                }
                            }
                        }
                    }
                    z9 = false;
                    if (!z9) {
                    }
                }
                return true;
            }
            z8 = false;
            if (!z8) {
                TextView textView22 = (TextView) view;
                if (!O2.a.b(c1388d)) {
                }
                z9 = false;
                if (!z9) {
                }
            }
            return true;
        } catch (Throwable th6) {
            O2.a.a(th6, C1388d.class);
            return false;
        }
    }

    public final boolean a(TextView textView) {
        if (O2.a.b(this)) {
            return false;
        }
        try {
            String input = C1389e.i(textView);
            Pattern compile = Pattern.compile("\\s");
            k.e(compile, "compile(...)");
            k.f(input, "input");
            String replaceAll = compile.matcher(input).replaceAll(StringUtils.EMPTY);
            k.e(replaceAll, "replaceAll(...)");
            int length = replaceAll.length();
            if (length >= 12 && length <= 19) {
                int i9 = 0;
                boolean z8 = false;
                for (int i10 = length - 1; -1 < i10; i10--) {
                    char charAt = replaceAll.charAt(i10);
                    if (!Character.isDigit(charAt)) {
                        return false;
                    }
                    int digit = Character.digit((int) charAt, 10);
                    if (digit < 0) {
                        throw new IllegalArgumentException("Char " + charAt + " is not a decimal digit");
                    }
                    if (z8 && (digit = digit * 2) > 9) {
                        digit = (digit % 10) + 1;
                    }
                    i9 += digit;
                    z8 = !z8;
                }
                if (i9 % 10 == 0) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            O2.a.a(th, this);
            return false;
        }
    }
}
