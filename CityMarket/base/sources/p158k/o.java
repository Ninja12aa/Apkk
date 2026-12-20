package p158k;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.datastore.preferences.protobuf.C1443e;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p080f0.h;
import p253q.C3158c;
import p253q.C3160e;
import p253q.C3161f;
import p253q.C3175u;
import p253q.D;

/* JADX INFO: compiled from: AppCompatViewInflater.java */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class<?>[] f30929b = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f30930c = {R.attr.onClick};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f30931d = {R.attr.accessibilityHeading};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f30932e = {R.attr.accessibilityPaneTitle};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f30933f = {R.attr.screenReaderFocusable};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f30934g = {"android.widget.", "android.view.", "android.webkit."};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final h<String, Constructor<? extends View>> f30935h = new h<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f30936a = new Object[2];

    /* JADX INFO: compiled from: AppCompatViewInflater.java */
    public static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f30937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f30938b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Method f30939c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Context f30940d;

        public a(@NonNull View view, @NonNull String str) {
            this.f30937a = view;
            this.f30938b = str;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(@NonNull View view) {
            String str;
            Method method;
            if (this.f30939c != null) {
                break;
            }
            View view2 = this.f30937a;
            Context context = view2.getContext();
            while (true) {
                String str2 = this.f30938b;
                if (context == null) {
                    int id2 = view2.getId();
                    if (id2 == -1) {
                        str = "";
                    } else {
                        str = " with id '" + view2.getContext().getResources().getResourceEntryName(id2) + "'";
                    }
                    StringBuilder sbQ = C1443e.q("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                    sbQ.append(view2.getClass());
                    sbQ.append(str);
                    throw new IllegalStateException(sbQ.toString());
                }
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                        this.f30939c = method;
                        this.f30940d = context;
                        break;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            try {
                this.f30939c.invoke(this.f30940d, view);
            } catch (IllegalAccessException e10) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e10);
            } catch (InvocationTargetException e11) {
                throw new IllegalStateException("Could not execute method for android:onClick", e11);
            }
        }
    }

    @NonNull
    public C3158c a(Context context, AttributeSet attributeSet) {
        return new C3158c(context, attributeSet);
    }

    @NonNull
    public C3160e b(Context context, AttributeSet attributeSet) {
        return new C3160e(context, attributeSet);
    }

    @NonNull
    public C3161f c(Context context, AttributeSet attributeSet) {
        return new C3161f(context, attributeSet);
    }

    @NonNull
    public C3175u d(Context context, AttributeSet attributeSet) {
        return new C3175u(context, attributeSet);
    }

    @NonNull
    public D e(Context context, AttributeSet attributeSet) {
        return new D(context, attributeSet);
    }

    public final View f(Context context, String str, String str2) {
        String strConcat;
        h<String, Constructor<? extends View>> hVar = f30935h;
        Constructor<? extends View> constructor = hVar.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    strConcat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                strConcat = str;
            }
            constructor = Class.forName(strConcat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f30929b);
            hVar.put(str, constructor);
        }
        constructor.setAccessible(true);
        return constructor.newInstance(this.f30936a);
    }
}
