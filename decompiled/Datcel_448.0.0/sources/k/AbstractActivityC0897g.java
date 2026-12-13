package k;

import I.AbstractC0057f;
import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.P;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import l0.AbstractActivityC0918A;
import q.C1137t;
import q.M0;
import q.b1;
import q.g1;
import x.C1429g;

/* renamed from: k.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractActivityC0897g extends AbstractActivityC0918A implements InterfaceC0898h {

    /* renamed from: K, reason: collision with root package name */
    public x f13566K;

    @Override // f.l, android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        s();
        x xVar = (x) r();
        xVar.v();
        ((ViewGroup) xVar.f13624N.findViewById(R.id.content)).addView(view, layoutParams);
        xVar.f13658z.a(xVar.f13657y.getCallback());
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Configuration configuration;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        x xVar = (x) r();
        xVar.f13637b0 = true;
        int i17 = xVar.f13640f0;
        if (i17 == -100) {
            i17 = m.f13572b;
        }
        int B8 = xVar.B(context, i17);
        if (m.b(context) && m.b(context)) {
            if (Build.VERSION.SDK_INT < 33) {
                synchronized (m.f13579v) {
                    try {
                        Q.d dVar = m.f13573c;
                        if (dVar == null) {
                            if (m.f13574d == null) {
                                m.f13574d = Q.d.a(AbstractC0057f.e(context));
                            }
                            if (!m.f13574d.f5373a.f5374a.isEmpty()) {
                                m.f13573c = m.f13574d;
                            }
                        } else if (!dVar.equals(m.f13574d)) {
                            Q.d dVar2 = m.f13573c;
                            m.f13574d = dVar2;
                            AbstractC0057f.d(context, dVar2.f5373a.f5374a.toLanguageTags());
                        }
                    } finally {
                    }
                }
            } else if (!m.f13576f) {
                m.f13571a.execute(new L1.f(context, 2));
            }
        }
        Q.d o8 = x.o(context);
        if (context instanceof ContextThemeWrapper) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(x.s(context, B8, o8, null, false));
            } catch (IllegalStateException unused) {
            }
            super.attachBaseContext(context);
        }
        if (context instanceof o.c) {
            try {
                ((o.c) context).a(x.s(context, B8, o8, null, false));
            } catch (IllegalStateException unused2) {
            }
            super.attachBaseContext(context);
        }
        if (x.f13610w0) {
            Configuration configuration2 = new Configuration();
            configuration2.uiMode = -1;
            configuration2.fontScale = 0.0f;
            Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
            Configuration configuration4 = context.getResources().getConfiguration();
            configuration3.uiMode = configuration4.uiMode;
            if (configuration3.equals(configuration4)) {
                configuration = null;
            } else {
                configuration = new Configuration();
                configuration.fontScale = 0.0f;
                if (configuration3.diff(configuration4) != 0) {
                    float f9 = configuration3.fontScale;
                    float f10 = configuration4.fontScale;
                    if (f9 != f10) {
                        configuration.fontScale = f10;
                    }
                    int i18 = configuration3.mcc;
                    int i19 = configuration4.mcc;
                    if (i18 != i19) {
                        configuration.mcc = i19;
                    }
                    int i20 = configuration3.mnc;
                    int i21 = configuration4.mnc;
                    if (i20 != i21) {
                        configuration.mnc = i21;
                    }
                    int i22 = Build.VERSION.SDK_INT;
                    r.a(configuration3, configuration4, configuration);
                    int i23 = configuration3.touchscreen;
                    int i24 = configuration4.touchscreen;
                    if (i23 != i24) {
                        configuration.touchscreen = i24;
                    }
                    int i25 = configuration3.keyboard;
                    int i26 = configuration4.keyboard;
                    if (i25 != i26) {
                        configuration.keyboard = i26;
                    }
                    int i27 = configuration3.keyboardHidden;
                    int i28 = configuration4.keyboardHidden;
                    if (i27 != i28) {
                        configuration.keyboardHidden = i28;
                    }
                    int i29 = configuration3.navigation;
                    int i30 = configuration4.navigation;
                    if (i29 != i30) {
                        configuration.navigation = i30;
                    }
                    int i31 = configuration3.navigationHidden;
                    int i32 = configuration4.navigationHidden;
                    if (i31 != i32) {
                        configuration.navigationHidden = i32;
                    }
                    int i33 = configuration3.orientation;
                    int i34 = configuration4.orientation;
                    if (i33 != i34) {
                        configuration.orientation = i34;
                    }
                    int i35 = configuration3.screenLayout & 15;
                    int i36 = configuration4.screenLayout & 15;
                    if (i35 != i36) {
                        configuration.screenLayout |= i36;
                    }
                    int i37 = configuration3.screenLayout & 192;
                    int i38 = configuration4.screenLayout & 192;
                    if (i37 != i38) {
                        configuration.screenLayout |= i38;
                    }
                    int i39 = configuration3.screenLayout & 48;
                    int i40 = configuration4.screenLayout & 48;
                    if (i39 != i40) {
                        configuration.screenLayout |= i40;
                    }
                    int i41 = configuration3.screenLayout & 768;
                    int i42 = configuration4.screenLayout & 768;
                    if (i41 != i42) {
                        configuration.screenLayout |= i42;
                    }
                    if (i22 >= 26) {
                        i9 = configuration3.colorMode;
                        int i43 = i9 & 3;
                        i10 = configuration4.colorMode;
                        if (i43 != (i10 & 3)) {
                            i15 = configuration.colorMode;
                            i16 = configuration4.colorMode;
                            configuration.colorMode = i15 | (i16 & 3);
                        }
                        i11 = configuration3.colorMode;
                        int i44 = i11 & 12;
                        i12 = configuration4.colorMode;
                        if (i44 != (i12 & 12)) {
                            i13 = configuration.colorMode;
                            i14 = configuration4.colorMode;
                            configuration.colorMode = i13 | (i14 & 12);
                        }
                    }
                    int i45 = configuration3.uiMode & 15;
                    int i46 = configuration4.uiMode & 15;
                    if (i45 != i46) {
                        configuration.uiMode |= i46;
                    }
                    int i47 = configuration3.uiMode & 48;
                    int i48 = configuration4.uiMode & 48;
                    if (i47 != i48) {
                        configuration.uiMode |= i48;
                    }
                    int i49 = configuration3.screenWidthDp;
                    int i50 = configuration4.screenWidthDp;
                    if (i49 != i50) {
                        configuration.screenWidthDp = i50;
                    }
                    int i51 = configuration3.screenHeightDp;
                    int i52 = configuration4.screenHeightDp;
                    if (i51 != i52) {
                        configuration.screenHeightDp = i52;
                    }
                    int i53 = configuration3.smallestScreenWidthDp;
                    int i54 = configuration4.smallestScreenWidthDp;
                    if (i53 != i54) {
                        configuration.smallestScreenWidthDp = i54;
                    }
                    int i55 = configuration3.densityDpi;
                    int i56 = configuration4.densityDpi;
                    if (i55 != i56) {
                        configuration.densityDpi = i56;
                    }
                }
            }
            Configuration s5 = x.s(context, B8, o8, configuration, true);
            o.c cVar = new o.c(context, com.linn.datcel.R.style.Theme_AppCompat_Empty);
            cVar.a(s5);
            try {
                if (context.getTheme() != null) {
                    Resources.Theme theme = cVar.getTheme();
                    if (Build.VERSION.SDK_INT >= 29) {
                        K.j.a(theme);
                    } else {
                        synchronized (K.b.f3992e) {
                            if (!K.b.f3994g) {
                                try {
                                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);
                                    K.b.f3993f = declaredMethod;
                                    declaredMethod.setAccessible(true);
                                } catch (NoSuchMethodException e9) {
                                    Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e9);
                                }
                                K.b.f3994g = true;
                            }
                            Method method = K.b.f3993f;
                            if (method != null) {
                                try {
                                    method.invoke(theme, new Object[0]);
                                } catch (IllegalAccessException | InvocationTargetException e10) {
                                    Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e10);
                                    K.b.f3993f = null;
                                }
                            }
                        }
                    }
                }
            } catch (NullPointerException unused3) {
            }
            context = cVar;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public final void closeOptionsMenu() {
        ((x) r()).z();
        if (getWindow().hasFeature(0)) {
            super.closeOptionsMenu();
        }
    }

    @Override // I.AbstractActivityC0059h, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getKeyCode();
        ((x) r()).z();
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public final View findViewById(int i9) {
        x xVar = (x) r();
        xVar.v();
        return xVar.f13657y.findViewById(i9);
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        x xVar = (x) r();
        if (xVar.f13613C == null) {
            xVar.z();
            C0890J c0890j = xVar.f13612B;
            xVar.f13613C = new o.h(c0890j != null ? c0890j.I() : xVar.f13656x);
        }
        return xVar.f13613C;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        int i9 = g1.f15295a;
        return super.getResources();
    }

    @Override // android.app.Activity
    public final void invalidateOptionsMenu() {
        x xVar = (x) r();
        if (xVar.f13612B != null) {
            xVar.z();
            xVar.f13612B.getClass();
            xVar.A(0);
        }
    }

    @Override // f.l, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        x xVar = (x) r();
        if (xVar.f13628S && xVar.f13623M) {
            xVar.z();
            C0890J c0890j = xVar.f13612B;
            if (c0890j != null) {
                c0890j.L(c0890j.f13495b.getResources().getBoolean(com.linn.datcel.R.bool.abc_action_bar_embed_tabs));
            }
        }
        C1137t a2 = C1137t.a();
        Context context = xVar.f13656x;
        synchronized (a2) {
            M0 m02 = a2.f15377a;
            synchronized (m02) {
                C1429g c1429g = (C1429g) m02.f15177b.get(context);
                if (c1429g != null) {
                    c1429g.a();
                }
            }
        }
        xVar.f13639e0 = new Configuration(xVar.f13656x.getResources().getConfiguration());
        xVar.m(false, false);
    }

    @Override // l0.AbstractActivityC0918A, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        r().e();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i9, KeyEvent keyEvent) {
        Window window;
        if (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) {
            return super.onKeyDown(i9, keyEvent);
        }
        return true;
    }

    @Override // l0.AbstractActivityC0918A, f.l, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i9, MenuItem menuItem) {
        Intent a2;
        if (!super.onMenuItemSelected(i9, menuItem)) {
            x xVar = (x) r();
            xVar.z();
            C0890J c0890j = xVar.f13612B;
            if (menuItem.getItemId() != 16908332 || c0890j == null || (((b1) c0890j.f13499f).f15246b & 4) == 0 || (a2 = AbstractC0057f.a(this)) == null) {
                return false;
            }
            if (!shouldUpRecreateTask(a2)) {
                navigateUpTo(a2);
                return true;
            }
            ArrayList arrayList = new ArrayList();
            Intent a4 = AbstractC0057f.a(this);
            if (a4 == null) {
                a4 = AbstractC0057f.a(this);
            }
            if (a4 != null) {
                ComponentName component = a4.getComponent();
                if (component == null) {
                    component = a4.resolveActivity(getPackageManager());
                }
                int size = arrayList.size();
                try {
                    Intent b9 = AbstractC0057f.b(this, component);
                    while (b9 != null) {
                        arrayList.add(size, b9);
                        b9 = AbstractC0057f.b(this, b9.getComponent());
                    }
                    arrayList.add(a4);
                } catch (PackageManager.NameNotFoundException e9) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e9);
                }
            }
            if (arrayList.isEmpty()) {
                throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
            }
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            startActivities(intentArr, null);
            try {
                finishAffinity();
            } catch (IllegalStateException unused) {
                finish();
            }
        }
        return true;
    }

    @Override // android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((x) r()).v();
    }

    @Override // l0.AbstractActivityC0918A, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        x xVar = (x) r();
        xVar.z();
        C0890J c0890j = xVar.f13612B;
        if (c0890j != null) {
            c0890j.f13512u = true;
        }
    }

    @Override // l0.AbstractActivityC0918A, android.app.Activity
    public final void onStart() {
        super.onStart();
        ((x) r()).m(true, false);
    }

    @Override // l0.AbstractActivityC0918A, android.app.Activity
    public final void onStop() {
        super.onStop();
        x xVar = (x) r();
        xVar.z();
        C0890J c0890j = xVar.f13612B;
        if (c0890j != null) {
            c0890j.f13512u = false;
            Q6.b bVar = c0890j.f13511t;
            if (bVar != null) {
                bVar.b();
            }
        }
    }

    @Override // android.app.Activity
    public final void onTitleChanged(CharSequence charSequence, int i9) {
        super.onTitleChanged(charSequence, i9);
        r().l(charSequence);
    }

    @Override // android.app.Activity
    public final void openOptionsMenu() {
        ((x) r()).z();
        if (getWindow().hasFeature(0)) {
            super.openOptionsMenu();
        }
    }

    public final m r() {
        if (this.f13566K == null) {
            ExecutorC0901k executorC0901k = m.f13571a;
            this.f13566K = new x(this, null, this, this);
        }
        return this.f13566K;
    }

    public final void s() {
        P.f(getWindow().getDecorView(), this);
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.k.f(decorView, "<this>");
        decorView.setTag(com.linn.datcel.R.id.view_tree_view_model_store_owner, this);
        s8.k.r(getWindow().getDecorView(), this);
        B2.x.u(getWindow().getDecorView(), this);
    }

    @Override // f.l, android.app.Activity
    public final void setContentView(int i9) {
        s();
        r().i(i9);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i9) {
        super.setTheme(i9);
        ((x) r()).f13641g0 = i9;
    }

    @Override // f.l, android.app.Activity
    public void setContentView(View view) {
        s();
        r().j(view);
    }

    @Override // f.l, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        s();
        r().k(view, layoutParams);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
    }
}
