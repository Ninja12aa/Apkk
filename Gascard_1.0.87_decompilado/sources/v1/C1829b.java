package v1;

import G5.i;
import O2.U7;
import android.content.res.Resources;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import y1.h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: v1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1829b {

    /* renamed from: a, reason: collision with root package name */
    public static final C1829b f13694a = new Object();

    public static final ArrayList a(View view) {
        List list;
        if (R1.a.b(C1829b.class)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(h.g(view));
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
                    i.e("resourceName", resourceName);
                    Pattern compile = Pattern.compile("/");
                    i.e("compile(...)", compile);
                    O5.h.p(0);
                    Matcher matcher = compile.matcher(resourceName);
                    if (!matcher.find()) {
                        list = U7.a(resourceName.toString());
                    } else {
                        ArrayList arrayList2 = new ArrayList(10);
                        int i6 = 0;
                        do {
                            arrayList2.add(resourceName.subSequence(i6, matcher.start()).toString());
                            i6 = matcher.end();
                        } while (matcher.find());
                        arrayList2.add(resourceName.subSequence(i6, resourceName.length()).toString());
                        list = arrayList2;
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
                    i.e("this as java.lang.String).toLowerCase()", lowerCase);
                    arrayList3.add(lowerCase);
                }
            }
            return arrayList3;
        } catch (Throwable th) {
            R1.a.a(th, C1829b.class);
            return null;
        }
    }

    public static final boolean c(ArrayList arrayList, ArrayList arrayList2) {
        if (!R1.a.b(C1829b.class)) {
            try {
                i.f("indicators", arrayList);
                i.f("keys", arrayList2);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    C1829b c1829b = f13694a;
                    if (!R1.a.b(c1829b)) {
                        try {
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                if (O5.h.h(str, (String) it2.next(), false)) {
                                    return true;
                                }
                            }
                        } catch (Throwable th) {
                            R1.a.a(th, c1829b);
                        }
                    }
                }
            } catch (Throwable th2) {
                R1.a.a(th2, C1829b.class);
                return false;
            }
        }
        return false;
    }

    public final ArrayList b(View view) {
        if (R1.a.b(this)) {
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
                    i.e("this as java.lang.String).toLowerCase()", lowerCase);
                    arrayList.add(lowerCase);
                    return arrayList;
                }
            } else {
                Iterator it = h.a(view).iterator();
                while (it.hasNext()) {
                    arrayList.addAll(b((View) it.next()));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }
}
