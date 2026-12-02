package x1;

import P2.AbstractC0480j;
import android.os.Bundle;
import android.view.View;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import t1.s;
import u.RunnableC1758s;
import y1.C1921c;
import y1.C1922d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f14009a = new Object();

    public static Bundle b(C1921c c1921c, View view, View view2) {
        ArrayList a6;
        Bundle bundle = new Bundle();
        List<C1922d> unmodifiableList = Collections.unmodifiableList(c1921c.f14117c);
        G5.i.e("unmodifiableList(parameters)", unmodifiableList);
        for (C1922d c1922d : unmodifiableList) {
            String str = c1922d.f14120b;
            String str2 = c1922d.f14119a;
            ArrayList arrayList = c1922d.f14121c;
            if (str != null && str.length() > 0) {
                bundle.putString(str2, c1922d.f14120b);
            } else if (arrayList.size() > 0) {
                if (G5.i.a(c1922d.f14122d, "relative")) {
                    a6 = AbstractC0480j.a(view2, arrayList, 0, -1, view2.getClass().getSimpleName());
                } else {
                    a6 = AbstractC0480j.a(view, arrayList, 0, -1, view.getClass().getSimpleName());
                }
                Iterator it = a6.iterator();
                while (true) {
                    if (it.hasNext()) {
                        e eVar = (e) it.next();
                        if (eVar.a() != null) {
                            String i6 = y1.h.i(eVar.a());
                            if (i6.length() > 0) {
                                bundle.putString(str2, i6);
                                break;
                            }
                        }
                    }
                }
            }
        }
        return bundle;
    }

    public static final void c(C1921c c1921c, View view, View view2) {
        if (R1.a.b(c.class)) {
            return;
        }
        try {
            String str = c1921c.f14115a;
            Bundle b6 = b(c1921c, view, view2);
            f14009a.d(b6);
            s.c().execute(new RunnableC1758s(str, 10, b6));
        } catch (Throwable th) {
            R1.a.a(th, c.class);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0037 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016 A[Catch: all -> 0x002c, TRY_LEAVE, TryCatch #2 {all -> 0x002c, blocks: (B:3:0x0001, B:8:0x0016, B:14:0x0028, B:15:0x002e, B:26:0x003b, B:17:0x003e, B:31:0x0010, B:11:0x0024, B:23:0x0037, B:28:0x000c), top: B:2:0x0001, inners: #0, #1, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized g a() {
        g gVar;
        g gVar2;
        try {
            gVar = null;
            if (!R1.a.b(g.class)) {
                try {
                    gVar2 = g.f14025g;
                } catch (Throwable th) {
                    R1.a.a(th, g.class);
                }
                if (gVar2 == null) {
                    g gVar3 = new g();
                    if (!R1.a.b(g.class)) {
                        try {
                            g.f14025g = gVar3;
                        } catch (Throwable th2) {
                            R1.a.a(th2, g.class);
                        }
                    }
                }
                if (!R1.a.b(g.class)) {
                    try {
                        gVar = g.f14025g;
                    } catch (Throwable th3) {
                        R1.a.a(th3, g.class);
                    }
                }
                G5.i.d("null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessMatcher", gVar);
            }
            gVar2 = null;
            if (gVar2 == null) {
            }
            if (!R1.a.b(g.class)) {
            }
            G5.i.d("null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessMatcher", gVar);
        } catch (Throwable th4) {
            throw th4;
        }
        return gVar;
    }

    public void d(Bundle bundle) {
        Locale locale;
        if (!R1.a.b(this)) {
            try {
                String string = bundle.getString("_valueToSum");
                if (string != null) {
                    double d6 = 0.0d;
                    try {
                        Matcher matcher = Pattern.compile("[-+]*\\d+([.,]\\d+)*([.,]\\d+)?", 8).matcher(string);
                        if (matcher.find()) {
                            String group = matcher.group(0);
                            try {
                                locale = s.a().getResources().getConfiguration().locale;
                            } catch (Exception unused) {
                                locale = null;
                            }
                            if (locale == null) {
                                locale = Locale.getDefault();
                                G5.i.e("getDefault()", locale);
                            }
                            d6 = NumberFormat.getNumberInstance(locale).parse(group).doubleValue();
                        }
                    } catch (ParseException unused2) {
                    }
                    bundle.putDouble("_valueToSum", d6);
                }
                bundle.putString("_is_fb_codeless", "1");
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }
}
