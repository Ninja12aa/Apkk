package G1;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.preference.PreferenceManager;
import android.util.AttributeSet;
import android.view.View;
import i.AbstractC1040a;
import java.lang.reflect.Field;
import java.util.UUID;
import n.C1434o;
import n.K;
import n.t0;
import n0.AbstractC1471s;
import n0.z;
import t1.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public int f1079a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1080b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1081c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1082d;

    /* renamed from: e, reason: collision with root package name */
    public Object f1083e;

    /* renamed from: f, reason: collision with root package name */
    public Object f1084f;

    public n(Long l4, Long l6) {
        UUID randomUUID = UUID.randomUUID();
        G5.i.e("randomUUID()", randomUUID);
        this.f1080b = l4;
        this.f1081c = l6;
        this.f1083e = randomUUID;
    }

    public void a() {
        View view = (View) this.f1080b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((t0) this.f1082d) != null) {
                if (((t0) this.f1084f) == null) {
                    this.f1084f = new Object();
                }
                t0 t0Var = (t0) this.f1084f;
                t0Var.f12009c = null;
                t0Var.f12008b = false;
                t0Var.f12010d = null;
                t0Var.f12007a = false;
                Field field = z.f12105a;
                ColorStateList b6 = AbstractC1471s.b(view);
                if (b6 != null) {
                    t0Var.f12008b = true;
                    t0Var.f12009c = b6;
                }
                PorterDuff.Mode c6 = AbstractC1471s.c(view);
                if (c6 != null) {
                    t0Var.f12007a = true;
                    t0Var.f12010d = c6;
                }
                if (t0Var.f12008b || t0Var.f12007a) {
                    C1434o.c(background, t0Var, view.getDrawableState());
                    return;
                }
            }
            t0 t0Var2 = (t0) this.f1083e;
            if (t0Var2 != null) {
                C1434o.c(background, t0Var2, view.getDrawableState());
                return;
            }
            t0 t0Var3 = (t0) this.f1082d;
            if (t0Var3 != null) {
                C1434o.c(background, t0Var3, view.getDrawableState());
            }
        }
    }

    public void b(AttributeSet attributeSet, int i6) {
        ColorStateList f2;
        View view = (View) this.f1080b;
        Context context = view.getContext();
        int[] iArr = AbstractC1040a.f7700t;
        e3.m O6 = e3.m.O(context, attributeSet, iArr, i6);
        TypedArray typedArray = (TypedArray) O6.f7338Q;
        View view2 = (View) this.f1080b;
        z.d(view2, view2.getContext(), iArr, attributeSet, (TypedArray) O6.f7338Q, i6);
        try {
            if (typedArray.hasValue(0)) {
                this.f1079a = typedArray.getResourceId(0, -1);
                C1434o c1434o = (C1434o) this.f1081c;
                Context context2 = view.getContext();
                int i7 = this.f1079a;
                synchronized (c1434o) {
                    f2 = c1434o.f11991a.f(context2, i7);
                }
                if (f2 != null) {
                    d(f2);
                }
            }
            if (typedArray.hasValue(1)) {
                AbstractC1471s.d(view, O6.I(1));
            }
            if (typedArray.hasValue(2)) {
                AbstractC1471s.e(view, K.c(typedArray.getInt(2, -1), null));
            }
            O6.R();
        } catch (Throwable th) {
            O6.R();
            throw th;
        }
    }

    public void c(int i6) {
        ColorStateList colorStateList;
        this.f1079a = i6;
        C1434o c1434o = (C1434o) this.f1081c;
        if (c1434o != null) {
            Context context = ((View) this.f1080b).getContext();
            synchronized (c1434o) {
                colorStateList = c1434o.f11991a.f(context, i6);
            }
        } else {
            colorStateList = null;
        }
        d(colorStateList);
        a();
    }

    public void d(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((t0) this.f1082d) == null) {
                this.f1082d = new Object();
            }
            t0 t0Var = (t0) this.f1082d;
            t0Var.f12009c = colorStateList;
            t0Var.f12008b = true;
        } else {
            this.f1082d = null;
        }
        a();
    }

    public void e(ColorStateList colorStateList) {
        if (((t0) this.f1083e) == null) {
            this.f1083e = new Object();
        }
        t0 t0Var = (t0) this.f1083e;
        t0Var.f12009c = colorStateList;
        t0Var.f12008b = true;
        a();
    }

    public void f(PorterDuff.Mode mode) {
        if (((t0) this.f1083e) == null) {
            this.f1083e = new Object();
        }
        t0 t0Var = (t0) this.f1083e;
        t0Var.f12010d = mode;
        t0Var.f12007a = true;
        a();
    }

    public void g() {
        long j;
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(s.a()).edit();
        Long l4 = (Long) this.f1080b;
        long j6 = 0;
        if (l4 != null) {
            j = l4.longValue();
        } else {
            j = 0;
        }
        edit.putLong("com.facebook.appevents.SessionInfo.sessionStartTime", j);
        Long l6 = (Long) this.f1081c;
        if (l6 != null) {
            j6 = l6.longValue();
        }
        edit.putLong("com.facebook.appevents.SessionInfo.sessionEndTime", j6);
        edit.putInt("com.facebook.appevents.SessionInfo.interruptionCount", this.f1079a);
        edit.putString("com.facebook.appevents.SessionInfo.sessionId", ((UUID) this.f1083e).toString());
        edit.apply();
        p pVar = (p) this.f1084f;
        if (pVar != null && pVar != null) {
            SharedPreferences.Editor edit2 = PreferenceManager.getDefaultSharedPreferences(s.a()).edit();
            edit2.putString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", pVar.f1089c);
            edit2.putBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", pVar.f1088b);
            edit2.apply();
        }
    }

    public n(View view) {
        C1434o c1434o;
        this.f1079a = -1;
        this.f1080b = view;
        PorterDuff.Mode mode = C1434o.f11989b;
        synchronized (C1434o.class) {
            try {
                if (C1434o.f11990c == null) {
                    C1434o.b();
                }
                c1434o = C1434o.f11990c;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f1081c = c1434o;
    }
}
