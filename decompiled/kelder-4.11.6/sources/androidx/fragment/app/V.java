package androidx.fragment.app;

import B.AbstractC0020i;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import io.flutter.plugins.firebase.crashlytics.Constants;

/* loaded from: classes.dex */
public final class V implements LayoutInflater.Factory2 {

    /* renamed from: S, reason: collision with root package name */
    public final j0 f5888S;

    public V(j0 j0Var) {
        this.f5888S = j0Var;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z2;
        q0 g2;
        boolean equals = Q.class.getName().equals(str);
        j0 j0Var = this.f5888S;
        if (equals) {
            return new Q(context, attributeSet, j0Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, Constants.CLASS);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, L0.a.f2329a);
            if (attributeValue == null) {
                attributeValue = obtainStyledAttributes.getString(0);
            }
            int resourceId = obtainStyledAttributes.getResourceId(1, -1);
            String string = obtainStyledAttributes.getString(2);
            obtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    z2 = H.class.isAssignableFrom(C0646b0.a(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    z2 = false;
                }
                if (z2) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    H B6 = resourceId != -1 ? j0Var.B(resourceId) : null;
                    if (B6 == null && string != null) {
                        B6 = j0Var.C(string);
                    }
                    if (B6 == null && id != -1) {
                        B6 = j0Var.B(id);
                    }
                    if (B6 == null) {
                        C0646b0 G5 = j0Var.G();
                        context.getClassLoader();
                        B6 = H.instantiate(G5.f5928a.f5990v.f5883T, attributeValue, null);
                        B6.mFromLayout = true;
                        B6.mFragmentId = resourceId != 0 ? resourceId : id;
                        B6.mContainerId = id;
                        B6.mTag = string;
                        B6.mInLayout = true;
                        B6.mFragmentManager = j0Var;
                        T t3 = j0Var.f5990v;
                        B6.mHost = t3;
                        B6.onInflate((Context) t3.f5883T, attributeSet, B6.mSavedFragmentState);
                        g2 = j0Var.a(B6);
                        if (j0.J(2)) {
                            Log.v("FragmentManager", "Fragment " + B6 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (B6.mInLayout) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        B6.mInLayout = true;
                        B6.mFragmentManager = j0Var;
                        T t6 = j0Var.f5990v;
                        B6.mHost = t6;
                        B6.onInflate((Context) t6.f5883T, attributeSet, B6.mSavedFragmentState);
                        g2 = j0Var.g(B6);
                        if (j0.J(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + B6 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    M0.c cVar = M0.d.f2465a;
                    M0.d.b(new M0.a(B6, "Attempting to use <fragment> tag to add fragment " + B6 + " to container " + viewGroup));
                    M0.d.a(B6).getClass();
                    B6.mContainer = viewGroup;
                    g2.k();
                    g2.j();
                    View view2 = B6.mView;
                    if (view2 == null) {
                        throw new IllegalStateException(AbstractC0020i.j("Fragment ", attributeValue, " did not create a view."));
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (B6.mView.getTag() == null) {
                        B6.mView.setTag(string);
                    }
                    B6.mView.addOnAttachStateChangeListener(new U(this, g2));
                    return B6.mView;
                }
            }
        }
        return null;
    }
}
