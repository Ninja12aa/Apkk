package c0;

import B.RunnableC0035x;
import android.app.Notification;
import android.app.Person;
import android.graphics.drawable.Icon;
import android.icu.text.DecimalFormatSymbols;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.PrecomputedText;
import android.view.DisplayCutout;
import android.view.ViewConfiguration;
import android.widget.TextView;
import androidx.core.graphics.drawable.IconCompat;
import n.C1407A;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: c0.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0747F {
    public static void a(Notification.Builder builder, Person person) {
        builder.addPerson(person);
    }

    public static Handler b(Looper looper) {
        return Handler.createAsync(looper);
    }

    public static Handler c(Looper looper) {
        return Handler.createAsync(looper);
    }

    public static Handler d(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Handler.createAsync(looper);
        }
        return new Handler(looper);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [c0.O, java.lang.Object] */
    public static O e(Person person) {
        IconCompat iconCompat;
        CharSequence name = person.getName();
        if (person.getIcon() != null) {
            iconCompat = IconCompat.b(person.getIcon());
        } else {
            iconCompat = null;
        }
        String uri = person.getUri();
        String key = person.getKey();
        boolean isBot = person.isBot();
        boolean isImportant = person.isImportant();
        ?? obj = new Object();
        obj.f6319a = name;
        obj.f6320b = iconCompat;
        obj.f6321c = uri;
        obj.f6322d = key;
        obj.f6323e = isBot;
        obj.f6324f = isImportant;
        return obj;
    }

    public static String[] f(DecimalFormatSymbols decimalFormatSymbols) {
        return decimalFormatSymbols.getDigitStrings();
    }

    public static int g(Object obj) {
        return ((Icon) obj).getResId();
    }

    public static String h(Object obj) {
        return ((Icon) obj).getResPackage();
    }

    public static int i(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetBottom();
    }

    public static int j(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetLeft();
    }

    public static int k(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetRight();
    }

    public static int l(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetTop();
    }

    public static int m(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHoverSlop();
    }

    public static PrecomputedText.Params n(C1407A c1407a) {
        return c1407a.getTextMetricsParams();
    }

    public static int o(Object obj) {
        return ((Icon) obj).getType();
    }

    public static Uri p(Object obj) {
        return ((Icon) obj).getUri();
    }

    public static boolean q(Handler handler, RunnableC0035x runnableC0035x, long j) {
        return handler.postDelayed(runnableC0035x, "retry_token", j);
    }

    public static void r(TextView textView, int i6) {
        textView.setFirstBaselineToTopHeight(i6);
    }

    public static void s(Notification.Action.Builder builder) {
        builder.setSemanticAction(0);
    }

    public static boolean t(ViewConfiguration viewConfiguration) {
        return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
    }

    public static Person u(O o6) {
        Person.Builder name = new Person.Builder().setName(o6.f6319a);
        IconCompat iconCompat = o6.f6320b;
        Icon icon = null;
        if (iconCompat != null) {
            icon = iconCompat.h(null);
        }
        return name.setIcon(icon).setUri(o6.f6321c).setKey(o6.f6322d).setBot(o6.f6323e).setImportant(o6.f6324f).build();
    }
}
