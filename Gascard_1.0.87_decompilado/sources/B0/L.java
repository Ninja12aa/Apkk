package B0;

import B.AbstractC0025m0;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class L implements LayoutInflater.Factory2 {

    /* renamed from: H, reason: collision with root package name */
    public final Y f421H;

    public L(Y y2) {
        this.f421H = y2;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z3;
        f0 g6;
        boolean equals = J.class.getName().equals(str);
        Y y2 = this.f421H;
        if (equals) {
            return new J(context, attributeSet, y2);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, A0.a.f25a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z3 = C.class.isAssignableFrom(Q.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z3 = false;
                }
                if (z3) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    C C6 = resourceId != -1 ? y2.C(resourceId) : null;
                    if (C6 == null && string != null) {
                        C6 = y2.D(string);
                    }
                    if (C6 == null && id != -1) {
                        C6 = y2.C(id);
                    }
                    if (C6 == null) {
                        Q H6 = y2.H();
                        context.getClassLoader();
                        C6 = H6.a(attributeValue);
                        C6.f375g0 = true;
                        C6.f383p0 = resourceId != 0 ? resourceId : id;
                        C6.f384q0 = id;
                        C6.f385r0 = string;
                        C6.h0 = true;
                        C6.f379l0 = y2;
                        G g7 = y2.f475v;
                        C6.f380m0 = g7;
                        H h6 = g7.f400Q;
                        C6.f390x0 = true;
                        if ((g7 != null ? g7.f399M : null) != null) {
                            C6.f390x0 = true;
                        }
                        g6 = y2.a(C6);
                        if (Y.K(2)) {
                            Log.v("FragmentManager", "Fragment " + C6 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else if (!C6.h0) {
                        C6.h0 = true;
                        C6.f379l0 = y2;
                        G g8 = y2.f475v;
                        C6.f380m0 = g8;
                        H h7 = g8.f400Q;
                        C6.f390x0 = true;
                        if ((g8 != null ? g8.f399M : null) != null) {
                            C6.f390x0 = true;
                        }
                        g6 = y2.g(C6);
                        if (Y.K(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + C6 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    C0.b bVar = C0.c.f674a;
                    C0.c.b(new C0.h(C6, "Attempting to use <fragment> tag to add fragment " + C6 + " to container " + viewGroup));
                    C0.c.a(C6).getClass();
                    C6.f391y0 = viewGroup;
                    g6.k();
                    g6.j();
                    View view2 = C6.f392z0;
                    if (view2 != null) {
                        if (resourceId != 0) {
                            view2.setId(resourceId);
                        }
                        if (C6.f392z0.getTag() == null) {
                            C6.f392z0.setTag(string);
                        }
                        C6.f392z0.addOnAttachStateChangeListener(new K(this, g6));
                        return C6.f392z0;
                    }
                    throw new IllegalStateException(AbstractC0025m0.D("Fragment ", attributeValue, " did not create a view."));
                }
            }
        }
        return null;
    }
}
