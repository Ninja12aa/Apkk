package u2;

import a.AbstractC0345a;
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
import q2.s;
import v2.C1385a;
import v2.C1386b;
import v2.C1389e;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f16493a = new c();

    public static Bundle b(C1385a c1385a, View view, View view2) {
        Bundle bundle = new Bundle();
        List<C1386b> unmodifiableList = Collections.unmodifiableList(c1385a.f17087c);
        kotlin.jvm.internal.k.e(unmodifiableList, "unmodifiableList(parameters)");
        for (C1386b c1386b : unmodifiableList) {
            String str = c1386b.f17090b;
            String str2 = c1386b.f17089a;
            if (str == null || str.length() <= 0) {
                ArrayList arrayList = c1386b.f17091c;
                if (arrayList.size() > 0) {
                    Iterator it = (kotlin.jvm.internal.k.a(c1386b.f17092d, "relative") ? AbstractC0345a.f(view2, arrayList, 0, -1, view2.getClass().getSimpleName()) : AbstractC0345a.f(view, arrayList, 0, -1, view.getClass().getSimpleName())).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            e eVar = (e) it.next();
                            if (eVar.a() != null) {
                                String i9 = C1389e.i(eVar.a());
                                if (i9.length() > 0) {
                                    bundle.putString(str2, i9);
                                    break;
                                }
                            }
                        }
                    }
                }
            } else {
                bundle.putString(str2, c1386b.f17090b);
            }
        }
        return bundle;
    }

    public static final void c(C1385a c1385a, View view, View view2) {
        if (O2.a.b(c.class)) {
            return;
        }
        try {
            String str = c1385a.f17085a;
            Bundle b9 = b(c1385a, view, view2);
            f16493a.d(b9);
            s.c().execute(new s2.d(2, str, b9));
        } catch (Throwable th) {
            O2.a.a(th, c.class);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0037 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016 A[Catch: all -> 0x002c, TRY_LEAVE, TryCatch #2 {all -> 0x002c, blocks: (B:3:0x0001, B:8:0x0016, B:14:0x0028, B:15:0x002e, B:17:0x003e, B:26:0x003b, B:31:0x0010, B:11:0x0024, B:23:0x0037, B:28:0x000c), top: B:2:0x0001, inners: #0, #1, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized g a() {
        g gVar;
        g gVar2;
        try {
            gVar = null;
            if (!O2.a.b(g.class)) {
                try {
                    gVar2 = g.f16509g;
                } catch (Throwable th) {
                    O2.a.a(th, g.class);
                }
                if (gVar2 == null) {
                    g gVar3 = new g();
                    if (!O2.a.b(g.class)) {
                        try {
                            g.f16509g = gVar3;
                        } catch (Throwable th2) {
                            O2.a.a(th2, g.class);
                        }
                    }
                }
                if (!O2.a.b(g.class)) {
                    try {
                        gVar = g.f16509g;
                    } catch (Throwable th3) {
                        O2.a.a(th3, g.class);
                    }
                }
                kotlin.jvm.internal.k.d(gVar, "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessMatcher");
            }
            gVar2 = null;
            if (gVar2 == null) {
            }
            if (!O2.a.b(g.class)) {
            }
            kotlin.jvm.internal.k.d(gVar, "null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessMatcher");
        } catch (Throwable th4) {
            throw th4;
        }
        return gVar;
    }

    public void d(Bundle bundle) {
        Locale locale;
        if (O2.a.b(this)) {
            return;
        }
        try {
            String string = bundle.getString("_valueToSum");
            if (string != null) {
                double d4 = 0.0d;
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
                            kotlin.jvm.internal.k.e(locale, "getDefault()");
                        }
                        d4 = NumberFormat.getNumberInstance(locale).parse(group).doubleValue();
                    }
                } catch (ParseException unused2) {
                }
                bundle.putDouble("_valueToSum", d4);
            }
            bundle.putString("_is_fb_codeless", "1");
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }
}
