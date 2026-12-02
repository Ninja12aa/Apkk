package y1;

import G5.i;
import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f14131a = new Object();

    /* JADX WARN: Removed duplicated region for block: B:17:0x005a A[Catch: all -> 0x00c5, TRY_LEAVE, TryCatch #1 {all -> 0x00c5, blocks: (B:4:0x000d, B:6:0x0011, B:11:0x0035, B:13:0x003e, B:17:0x005a, B:21:0x0076, B:25:0x0091, B:43:0x00be, B:51:0x008b, B:59:0x0070, B:67:0x0054, B:77:0x002f, B:61:0x0049, B:45:0x0081, B:32:0x009b, B:35:0x00a5, B:37:0x00ab, B:40:0x00b2, B:71:0x001d, B:74:0x0027, B:53:0x0065), top: B:3:0x000d, inners: #0, #2, #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0076 A[Catch: all -> 0x00c5, TRY_LEAVE, TryCatch #1 {all -> 0x00c5, blocks: (B:4:0x000d, B:6:0x0011, B:11:0x0035, B:13:0x003e, B:17:0x005a, B:21:0x0076, B:25:0x0091, B:43:0x00be, B:51:0x008b, B:59:0x0070, B:67:0x0054, B:77:0x002f, B:61:0x0049, B:45:0x0081, B:32:0x009b, B:35:0x00a5, B:37:0x00ab, B:40:0x00b2, B:71:0x001d, B:74:0x0027, B:53:0x0065), top: B:3:0x000d, inners: #0, #2, #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0091 A[Catch: all -> 0x00c5, TRY_LEAVE, TryCatch #1 {all -> 0x00c5, blocks: (B:4:0x000d, B:6:0x0011, B:11:0x0035, B:13:0x003e, B:17:0x005a, B:21:0x0076, B:25:0x0091, B:43:0x00be, B:51:0x008b, B:59:0x0070, B:67:0x0054, B:77:0x002f, B:61:0x0049, B:45:0x0081, B:32:0x009b, B:35:0x00a5, B:37:0x00ab, B:40:0x00b2, B:71:0x001d, B:74:0x0027, B:53:0x0065), top: B:3:0x000d, inners: #0, #2, #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean b(View view) {
        boolean z3;
        boolean z4;
        boolean z6;
        boolean z7;
        boolean matches;
        g gVar = f14131a;
        if (R1.a.b(g.class)) {
            return false;
        }
        try {
            if (!(view instanceof TextView)) {
                return false;
            }
            TextView textView = (TextView) view;
            if (!R1.a.b(gVar)) {
                try {
                    if (textView.getInputType() == 128) {
                        z3 = true;
                    } else {
                        z3 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
                    }
                } catch (Throwable th) {
                    R1.a.a(th, gVar);
                }
                if (!z3 && !gVar.a((TextView) view)) {
                    TextView textView2 = (TextView) view;
                    if (!R1.a.b(gVar)) {
                        try {
                        } catch (Throwable th2) {
                            R1.a.a(th2, gVar);
                        }
                        if (textView2.getInputType() == 96) {
                            z4 = true;
                            if (!z4) {
                                TextView textView3 = (TextView) view;
                                if (!R1.a.b(gVar)) {
                                    try {
                                    } catch (Throwable th3) {
                                        R1.a.a(th3, gVar);
                                    }
                                    if (textView3.getInputType() == 112) {
                                        z6 = true;
                                        if (!z6) {
                                            TextView textView4 = (TextView) view;
                                            if (!R1.a.b(gVar)) {
                                                try {
                                                } catch (Throwable th4) {
                                                    R1.a.a(th4, gVar);
                                                }
                                                if (textView4.getInputType() == 3) {
                                                    z7 = true;
                                                    if (!z7) {
                                                        TextView textView5 = (TextView) view;
                                                        if (!R1.a.b(gVar)) {
                                                            try {
                                                                if (textView5.getInputType() == 32) {
                                                                    matches = true;
                                                                } else {
                                                                    String i6 = h.i(textView5);
                                                                    if (i6 != null && i6.length() != 0) {
                                                                        matches = Patterns.EMAIL_ADDRESS.matcher(i6).matches();
                                                                    }
                                                                }
                                                            } catch (Throwable th5) {
                                                                R1.a.a(th5, gVar);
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
                                            z7 = false;
                                            if (!z7) {
                                            }
                                        }
                                    }
                                }
                                z6 = false;
                                if (!z6) {
                                }
                            }
                        }
                    }
                    z4 = false;
                    if (!z4) {
                    }
                }
                return true;
            }
            z3 = false;
            if (!z3) {
                TextView textView22 = (TextView) view;
                if (!R1.a.b(gVar)) {
                }
                z4 = false;
                if (!z4) {
                }
            }
            return true;
        } catch (Throwable th6) {
            R1.a.a(th6, g.class);
            return false;
        }
    }

    public final boolean a(TextView textView) {
        if (R1.a.b(this)) {
            return false;
        }
        try {
            String i6 = h.i(textView);
            Pattern compile = Pattern.compile("\\s");
            i.e("compile(...)", compile);
            i.f("input", i6);
            String replaceAll = compile.matcher(i6).replaceAll("");
            i.e("replaceAll(...)", replaceAll);
            int length = replaceAll.length();
            if (length >= 12 && length <= 19) {
                int i7 = 0;
                boolean z3 = false;
                for (int i8 = length - 1; -1 < i8; i8--) {
                    char charAt = replaceAll.charAt(i8);
                    if (!Character.isDigit(charAt)) {
                        return false;
                    }
                    int digit = Character.digit((int) charAt, 10);
                    if (digit >= 0) {
                        if (z3 && (digit = digit * 2) > 9) {
                            digit = (digit % 10) + 1;
                        }
                        i7 += digit;
                        z3 = !z3;
                    } else {
                        throw new IllegalArgumentException("Char " + charAt + " is not a decimal digit");
                    }
                }
                if (i7 % 10 == 0) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            R1.a.a(th, this);
            return false;
        }
    }
}
