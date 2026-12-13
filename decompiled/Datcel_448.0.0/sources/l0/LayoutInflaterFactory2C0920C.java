package l0;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import k0.AbstractC0903a;
import m0.C0984a;

/* renamed from: l0.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class LayoutInflaterFactory2C0920C implements LayoutInflater.Factory2 {

    /* renamed from: a, reason: collision with root package name */
    public final C0930M f13742a;

    public LayoutInflaterFactory2C0920C(C0930M c0930m) {
        this.f13742a = c0930m;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z8;
        C0937U g2;
        boolean equals = FragmentContainerView.class.getName().equals(str);
        C0930M c0930m = this.f13742a;
        if (equals) {
            return new FragmentContainerView(context, attributeSet, c0930m);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0903a.f13662a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z8 = AbstractComponentCallbacksC0965x.class.isAssignableFrom(C0923F.b(attributeValue, context.getClassLoader()));
                } catch (ClassNotFoundException unused) {
                    z8 = false;
                }
                if (z8) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    AbstractComponentCallbacksC0965x B8 = resourceId != -1 ? c0930m.B(resourceId) : null;
                    if (B8 == null && string != null) {
                        B8 = c0930m.C(string);
                    }
                    if (B8 == null && id != -1) {
                        B8 = c0930m.B(id);
                    }
                    if (B8 == null) {
                        C0923F G8 = c0930m.G();
                        context.getClassLoader();
                        B8 = G8.a(attributeValue);
                        B8.f13965A = true;
                        B8.f13975K = resourceId != 0 ? resourceId : id;
                        B8.f13976L = id;
                        B8.f13977M = string;
                        B8.f13966B = true;
                        B8.f13971G = c0930m;
                        C0967z c0967z = c0930m.f13790w;
                        B8.f13972H = c0967z;
                        AbstractActivityC0918A abstractActivityC0918A = c0967z.f14014c;
                        B8.f13982S = true;
                        if ((c0967z != null ? c0967z.f14013b : null) != null) {
                            B8.f13982S = true;
                        }
                        g2 = c0930m.a(B8);
                        if (C0930M.J(2)) {
                            Log.v("FragmentManager", "Fragment " + B8 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (B8.f13966B) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        B8.f13966B = true;
                        B8.f13971G = c0930m;
                        C0967z c0967z2 = c0930m.f13790w;
                        B8.f13972H = c0967z2;
                        AbstractActivityC0918A abstractActivityC0918A2 = c0967z2.f14014c;
                        B8.f13982S = true;
                        if ((c0967z2 != null ? c0967z2.f14013b : null) != null) {
                            B8.f13982S = true;
                        }
                        g2 = c0930m.g(B8);
                        if (C0930M.J(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + B8 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    m0.c cVar = m0.d.f14238a;
                    m0.d.b(new C0984a(B8, "Attempting to use <fragment> tag to add fragment " + B8 + " to container " + viewGroup));
                    m0.d.a(B8).getClass();
                    B8.f13983T = viewGroup;
                    g2.k();
                    g2.j();
                    View view2 = B8.f13984U;
                    if (view2 == null) {
                        throw new IllegalStateException(B2.v.k("Fragment ", attributeValue, " did not create a view."));
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (B8.f13984U.getTag() == null) {
                        B8.f13984U.setTag(string);
                    }
                    B8.f13984U.addOnAttachStateChangeListener(new e2.i(this, g2));
                    return B8.f13984U;
                }
            }
        }
        return null;
    }
}
