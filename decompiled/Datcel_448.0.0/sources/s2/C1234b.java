package s2;

import P7.h;
import android.content.res.Resources;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.k;
import r2.AbstractC1198l;
import v2.C1389e;

/* renamed from: s2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1234b {

    /* renamed from: a, reason: collision with root package name */
    public static final C1234b f15978a = new C1234b();

    public static final ArrayList a(View view) {
        List list;
        if (O2.a.b(C1234b.class)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(C1389e.g(view));
            Object tag = view.getTag();
            if (tag != null) {
                arrayList.add(tag.toString());
            }
            CharSequence contentDescription = view.getContentDescription();
            if (contentDescription != null) {
                arrayList.add(contentDescription.toString());
            }
            try {
                if (view.getId() != -1) {
                    String resourceName = view.getResources().getResourceName(view.getId());
                    k.e(resourceName, "resourceName");
                    Pattern compile = Pattern.compile("/");
                    k.e(compile, "compile(...)");
                    h.M(0);
                    Matcher matcher = compile.matcher(resourceName);
                    if (matcher.find()) {
                        ArrayList arrayList2 = new ArrayList(10);
                        int i9 = 0;
                        do {
                            arrayList2.add(resourceName.subSequence(i9, matcher.start()).toString());
                            i9 = matcher.end();
                        } while (matcher.find());
                        arrayList2.add(resourceName.subSequence(i9, resourceName.length()).toString());
                        list = arrayList2;
                    } else {
                        list = AbstractC1198l.m(resourceName.toString());
                    }
                    String[] strArr = (String[]) list.toArray(new String[0]);
                    if (strArr.length == 2) {
                        arrayList.add(strArr[1]);
                    }
                }
            } catch (Resources.NotFoundException unused) {
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str.length() > 0 && str.length() <= 100) {
                    String lowerCase = str.toLowerCase();
                    k.e(lowerCase, "this as java.lang.String).toLowerCase()");
                    arrayList3.add(lowerCase);
                }
            }
            return arrayList3;
        } catch (Throwable th) {
            O2.a.a(th, C1234b.class);
            return null;
        }
    }

    public static final boolean c(ArrayList indicators, ArrayList keys) {
        if (!O2.a.b(C1234b.class)) {
            try {
                k.f(indicators, "indicators");
                k.f(keys, "keys");
                Iterator it = indicators.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    C1234b c1234b = f15978a;
                    if (!O2.a.b(c1234b)) {
                        try {
                            Iterator it2 = keys.iterator();
                            while (it2.hasNext()) {
                                if (h.E(str, (String) it2.next())) {
                                    return true;
                                }
                            }
                        } catch (Throwable th) {
                            O2.a.a(th, c1234b);
                        }
                    }
                }
            } catch (Throwable th2) {
                O2.a.a(th2, C1234b.class);
                return false;
            }
        }
        return false;
    }

    public final ArrayList b(View view) {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (view instanceof EditText) {
                return arrayList;
            }
            if (view instanceof TextView) {
                String obj = ((TextView) view).getText().toString();
                if (obj.length() > 0 && obj.length() < 100) {
                    String lowerCase = obj.toLowerCase();
                    k.e(lowerCase, "this as java.lang.String).toLowerCase()");
                    arrayList.add(lowerCase);
                    return arrayList;
                }
            } else {
                Iterator it = C1389e.a(view).iterator();
                while (it.hasNext()) {
                    arrayList.addAll(b((View) it.next()));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }
}
