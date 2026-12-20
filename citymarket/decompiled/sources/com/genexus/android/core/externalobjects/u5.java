package com.genexus.android.core.externalobjects;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import androidx.appcompat.app.c;
import com.genexus.android.core.activities.ActivityHelper;
import g3.q;
import java.io.ByteArrayOutputStream;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/* loaded from: classes.dex */
public abstract class u5 {

    private static class a extends b {

        /* renamed from: j, reason: collision with root package name */
        private final x2.m f7329j;

        public a(x2.m mVar, Activity activity, String str, String str2, String str3) {
            super(mVar, activity, 3, str, str2, str3);
            this.f7329j = mVar;
        }

        @Override // com.genexus.android.core.externalobjects.u5.b
        protected void d() {
            x2.m mVar = this.f7329j;
            if (mVar == null || !mVar.Q()) {
                x2.m mVar2 = this.f7329j;
                if (mVar2 != null && mVar2.N() && !this.f7329j.p().X0()) {
                    a(this.f7329j);
                    return;
                }
            } else {
                this.f7329j.Y(q.b.t(false));
            }
            c(this.f7329j, 0);
        }

        @Override // com.genexus.android.core.externalobjects.u5.b
        protected void e() {
            x2.m mVar = this.f7329j;
            if (mVar != null && mVar.Q()) {
                this.f7329j.Y(q.b.t(true));
            }
            b(this.f7329j);
        }
    }

    private static class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final Activity f7330a;

        /* renamed from: b, reason: collision with root package name */
        private final int f7331b;

        /* renamed from: c, reason: collision with root package name */
        private final CharSequence f7332c;

        /* renamed from: d, reason: collision with root package name */
        private final x2.m f7333d;

        /* renamed from: e, reason: collision with root package name */
        private final String f7334e;

        /* renamed from: f, reason: collision with root package name */
        private final String f7335f;

        /* renamed from: g, reason: collision with root package name */
        private Dialog f7336g = null;

        /* renamed from: h, reason: collision with root package name */
        private final DialogInterface.OnClickListener f7337h = new a();

        /* renamed from: i, reason: collision with root package name */
        private final DialogInterface.OnClickListener f7338i = new DialogInterfaceOnClickListenerC0117b();

        class a implements DialogInterface.OnClickListener {
            a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                b.this.f();
                b.this.e();
            }
        }

        /* renamed from: com.genexus.android.core.externalobjects.u5$b$b, reason: collision with other inner class name */
        class DialogInterfaceOnClickListenerC0117b implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC0117b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i10) {
                b.this.f();
                b.this.d();
            }
        }

        public b(x2.m mVar, Activity activity, int i10, String str, String str2, String str3) {
            this.f7330a = activity;
            this.f7331b = i10;
            this.f7332c = u3.g0.f34473r.r(str);
            this.f7333d = mVar;
            this.f7334e = str2;
            this.f7335f = str3;
        }

        protected final void a(x2.b bVar) {
            x2.d.g(bVar);
        }

        protected final void b(x2.b bVar) {
            x2.d.o(this.f7330a, false, bVar);
        }

        protected final void c(x2.b bVar, int i10) {
            x2.d.p(this.f7330a, false, bVar, i10);
        }

        protected void d() {
            a(this.f7333d);
        }

        protected void e() {
            b(this.f7333d);
        }

        protected void f() {
            n5.u.f31618a.c(false);
            u3.g0.f34456a.getLifecycle().k(this.f7336g);
            this.f7336g = null;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = this.f7331b;
            if (i10 != 3 && i10 != 1 && i10 != 4) {
                Context context = this.f7330a;
                if (context == null) {
                    context = u3.g0.f34456a.i();
                }
                if (context != null) {
                    u3.g0.f34468m.c(context, this.f7332c);
                    return;
                } else {
                    u3.g0.f34465j.d("Cannot show toast message, context is null");
                    return;
                }
            }
            Activity j10 = ActivityHelper.j();
            if (j10 == null || j10.isFinishing()) {
                return;
            }
            c.a aVar = new c.a(ActivityHelper.j());
            aVar.setCancelable(false);
            aVar.setMessage(this.f7332c);
            if (x3.v.d(this.f7334e)) {
                aVar.setPositiveButton(this.f7334e, this.f7337h);
            } else {
                aVar.setPositiveButton(f5.f7248b, this.f7337h);
            }
            if (this.f7331b == 3) {
                if (x3.v.d(this.f7335f)) {
                    aVar.setNegativeButton(this.f7335f, this.f7338i);
                } else {
                    aVar.setNegativeButton(f5.f7249c, this.f7338i);
                }
            }
            if (this.f7331b == 4) {
                aVar.setTitle(f5.f7250d);
            }
            this.f7336g = aVar.show();
            u3.g0.f34456a.getLifecycle().j(this.f7336g);
            n5.u.f31618a.c(true);
        }
    }

    public static boolean a(Activity activity, List list) {
        Date date;
        String str = list.size() > 0 ? (String) list.get(0) : "";
        Date date2 = null;
        Date date3 = list.size() > 1 ? u3.g0.f34473r.getDate((String) list.get(1)) : null;
        Date date4 = list.size() > 2 ? u3.g0.f34473r.getDate((String) list.get(2)) : null;
        if (list.size() > 3) {
            date = u3.g0.f34473r.b((String) list.get(3));
            if (date == null) {
                date = date3;
            } else {
                c(date3, date);
            }
        } else {
            date = null;
        }
        if (list.size() > 4) {
            date2 = u3.g0.f34473r.b((String) list.get(4));
            if (date2 == null) {
                date2 = date4;
            } else {
                c(date4, date2);
            }
        }
        String str2 = list.size() > 5 ? (String) list.get(5) : "";
        if (date != null) {
            date3 = date;
        }
        if (date2 != null) {
            date4 = date2;
        }
        return y3.t1.a(activity, str, date3, date4, str2);
    }

    public static boolean b(Activity activity, List list) {
        byte[] bArr;
        Bitmap l10;
        String str = list.size() > 0 ? (String) list.get(0) : "";
        String str2 = list.size() > 1 ? (String) list.get(1) : "";
        String str3 = list.size() > 2 ? (String) list.get(2) : "";
        String str4 = list.size() > 3 ? (String) list.get(3) : "";
        String str5 = list.size() > 4 ? (String) list.get(4) : "";
        String str6 = list.size() > 5 ? (String) list.get(5) : "";
        if (str6.isEmpty() || (l10 = u3.g0.f34462g.l(activity, str6)) == null) {
            bArr = null;
        } else {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            l10.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            bArr = byteArrayOutputStream.toByteArray();
        }
        return y3.t1.b(activity, str, str2, str4, str3, bArr, str5);
    }

    private static void c(Date date, Date date2) {
        if (date != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTime(date2);
            calendar2.set(1, calendar.get(1));
            calendar2.set(2, calendar.get(2));
            calendar2.set(5, calendar.get(5));
            calendar2.set(13, 0);
            date2.setTime(calendar2.getTime().getTime());
        }
    }

    public static void d(Activity activity) {
        com.genexus.android.core.activities.d.g(activity);
    }

    public static void e(Activity activity, List list) {
        y3.t1.J(activity, list.size() > 0 ? (String) list.get(0) : "", list.size() > 1 ? (String) list.get(1) : "");
    }

    public static void f(x2.m mVar, Activity activity, String str, String str2, String str3) {
        activity.runOnUiThread(new a(mVar, activity, str, str2, str3));
    }

    public static void g(x2.m mVar, Activity activity, String str) {
        u3.g0.f34458c.h(new b(mVar, activity, 4, str, null, null));
    }

    public static void h(x2.m mVar, Activity activity, String str, boolean z10, String str2) {
        u3.g0.f34458c.h(new b(mVar, activity, z10 ? 2 : 1, str, str2, null));
        if (z10) {
            x3.w.a(150L);
        }
    }

    public static boolean i(Activity activity, List list) {
        return y3.t1.O(activity, ((String) list.get(0)) + " " + ((String) list.get(1)), (String) list.get(3));
    }
}
