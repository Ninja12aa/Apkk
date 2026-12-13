package k;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.apache.tika.utils.StringUtils;

/* renamed from: k.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC0882B implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final View f13467a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13468b;

    /* renamed from: c, reason: collision with root package name */
    public Method f13469c;

    /* renamed from: d, reason: collision with root package name */
    public Context f13470d;

    public ViewOnClickListenerC0882B(View view, String str) {
        this.f13467a = view;
        this.f13468b = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        Method method;
        if (this.f13469c == null) {
            View view2 = this.f13467a;
            Context context = view2.getContext();
            while (true) {
                String str2 = this.f13468b;
                if (context == null) {
                    int id = view2.getId();
                    if (id == -1) {
                        str = StringUtils.EMPTY;
                    } else {
                        str = " with id '" + view2.getContext().getResources().getResourceEntryName(id) + "'";
                    }
                    StringBuilder l = h.e.l("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                    l.append(view2.getClass());
                    l.append(str);
                    throw new IllegalStateException(l.toString());
                }
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                        this.f13469c = method;
                        this.f13470d = context;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
        }
        try {
            this.f13469c.invoke(this.f13470d, view);
        } catch (IllegalAccessException e9) {
            throw new IllegalStateException("Could not execute non-public method for android:onClick", e9);
        } catch (InvocationTargetException e10) {
            throw new IllegalStateException("Could not execute method for android:onClick", e10);
        }
    }
}
