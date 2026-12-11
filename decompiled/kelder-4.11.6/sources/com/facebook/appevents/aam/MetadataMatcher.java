package com.facebook.appevents.aam;

import S1.a;
import a5.o;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.appevents.codeless.internal.ViewHierarchy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MetadataMatcher {
    public static final MetadataMatcher INSTANCE = new MetadataMatcher();
    private static final int MAX_INDICATOR_LENGTH = 100;

    private MetadataMatcher() {
    }

    public static final List<String> getAroundViewIndicators(View view) {
        if (a.b(MetadataMatcher.class)) {
            return null;
        }
        try {
            l.f(view, "view");
            ArrayList arrayList = new ArrayList();
            ViewGroup parentOfView = ViewHierarchy.getParentOfView(view);
            if (parentOfView != null) {
                for (View view2 : ViewHierarchy.getChildrenOfView(parentOfView)) {
                    if (view != view2) {
                        arrayList.addAll(INSTANCE.getTextIndicators(view2));
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            a.a(MetadataMatcher.class, th);
            return null;
        }
    }

    public static final List<String> getCurrentViewIndicators(View view) {
        List list;
        if (a.b(MetadataMatcher.class)) {
            return null;
        }
        try {
            l.f(view, "view");
            ArrayList arrayList = new ArrayList();
            arrayList.add(ViewHierarchy.getHintOfView(view));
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
                    l.e(resourceName, "resourceName");
                    Pattern compile = Pattern.compile("/");
                    l.e(compile, "compile(...)");
                    o.l(0);
                    Matcher matcher = compile.matcher(resourceName);
                    if (matcher.find()) {
                        ArrayList arrayList2 = new ArrayList(10);
                        int i5 = 0;
                        do {
                            arrayList2.add(resourceName.subSequence(i5, matcher.start()).toString());
                            i5 = matcher.end();
                        } while (matcher.find());
                        arrayList2.add(resourceName.subSequence(i5, resourceName.length()).toString());
                        list = arrayList2;
                    } else {
                        list = G4.l.e(resourceName.toString());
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
                    l.e(lowerCase, "this as java.lang.String).toLowerCase()");
                    arrayList3.add(lowerCase);
                }
            }
            return arrayList3;
        } catch (Throwable th) {
            a.a(MetadataMatcher.class, th);
            return null;
        }
    }

    private final List<String> getTextIndicators(View view) {
        if (a.b(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (view instanceof EditText) {
                return arrayList;
            }
            if (view instanceof TextView) {
                String obj = ((TextView) view).getText().toString();
                if (obj.length() <= 0) {
                    return arrayList;
                }
                if (obj.length() < 100) {
                    String lowerCase = obj.toLowerCase();
                    l.e(lowerCase, "this as java.lang.String).toLowerCase()");
                    arrayList.add(lowerCase);
                    return arrayList;
                }
            } else {
                Iterator<View> it = ViewHierarchy.getChildrenOfView(view).iterator();
                while (it.hasNext()) {
                    arrayList.addAll(getTextIndicators(it.next()));
                }
            }
            return arrayList;
        } catch (Throwable th) {
            a.a(this, th);
            return null;
        }
    }

    public static final boolean matchIndicator(List<String> indicators, List<String> keys) {
        if (a.b(MetadataMatcher.class)) {
            return false;
        }
        try {
            l.f(indicators, "indicators");
            l.f(keys, "keys");
            Iterator<String> it = indicators.iterator();
            while (it.hasNext()) {
                if (INSTANCE.matchIndicator(it.next(), keys)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            a.a(MetadataMatcher.class, th);
            return false;
        }
    }

    public static final boolean matchValue(String text, String rule) {
        if (a.b(MetadataMatcher.class)) {
            return false;
        }
        try {
            l.f(text, "text");
            l.f(rule, "rule");
            Pattern compile = Pattern.compile(rule);
            l.e(compile, "compile(...)");
            return compile.matcher(text).matches();
        } catch (Throwable th) {
            a.a(MetadataMatcher.class, th);
            return false;
        }
    }

    private final boolean matchIndicator(String str, List<String> list) {
        if (!a.b(this)) {
            try {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (o.c(str, it.next())) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                a.a(this, th);
                return false;
            }
        }
        return false;
    }
}
