package d5;

import android.view.View;

/* loaded from: classes.dex */
public abstract class f {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final View f26174a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f26175b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f26176c;

        public a(View view) {
            this.f26174a = view;
        }
    }

    public static String a(e3.a aVar) {
        e3.h d10;
        if (aVar == null || aVar.R0().size() < 1 || (d10 = ((e3.b) aVar.R0().get(0)).d()) == null) {
            return "";
        }
        String c10 = d10.Q0().c();
        return (c10.equalsIgnoreCase("gx_sdt") || c10.equalsIgnoreCase("gx_buscomp")) ? d10.k("TypeName") : "";
    }
}
