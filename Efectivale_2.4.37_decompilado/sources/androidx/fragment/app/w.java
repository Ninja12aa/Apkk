package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.strictmode.FragmentStrictMode;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class w implements LayoutInflater.Factory2 {

    /* renamed from: b, reason: collision with root package name */
    final FragmentManager f3712b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(FragmentManager fragmentManager) {
        this.f3712b = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        f0 x6;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f3712b);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u.c.f15230a);
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(u.c.f15231b);
        }
        int resourceId = obtainStyledAttributes.getResourceId(u.c.f15232c, -1);
        String string = obtainStyledAttributes.getString(u.c.f15233d);
        obtainStyledAttributes.recycle();
        if (attributeValue == null || !u.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment j02 = resourceId != -1 ? this.f3712b.j0(resourceId) : null;
        if (j02 == null && string != null) {
            j02 = this.f3712b.k0(string);
        }
        if (j02 == null && id != -1) {
            j02 = this.f3712b.j0(id);
        }
        if (j02 == null) {
            j02 = this.f3712b.v0().a(context.getClassLoader(), attributeValue);
            j02.mFromLayout = true;
            j02.mFragmentId = resourceId != 0 ? resourceId : id;
            j02.mContainerId = id;
            j02.mTag = string;
            j02.mInLayout = true;
            FragmentManager fragmentManager = this.f3712b;
            j02.mFragmentManager = fragmentManager;
            j02.mHost = fragmentManager.x0();
            j02.onInflate(this.f3712b.x0().f(), attributeSet, j02.mSavedFragmentState);
            x6 = this.f3712b.j(j02);
            if (FragmentManager.K0(2)) {
                j02.toString();
                Integer.toHexString(resourceId);
            }
        } else if (!j02.mInLayout) {
            j02.mInLayout = true;
            FragmentManager fragmentManager2 = this.f3712b;
            j02.mFragmentManager = fragmentManager2;
            j02.mHost = fragmentManager2.x0();
            j02.onInflate(this.f3712b.x0().f(), attributeSet, j02.mSavedFragmentState);
            x6 = this.f3712b.x(j02);
            if (FragmentManager.K0(2)) {
                j02.toString();
                Integer.toHexString(resourceId);
            }
        } else {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        FragmentStrictMode.i(j02, viewGroup);
        j02.mContainer = viewGroup;
        x6.m();
        x6.j();
        View view2 = j02.mView;
        if (view2 != null) {
            if (resourceId != 0) {
                view2.setId(resourceId);
            }
            if (j02.mView.getTag() == null) {
                j02.mView.setTag(string);
            }
            j02.mView.addOnAttachStateChangeListener(new a(x6));
            return j02.mView;
        }
        throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements View.OnAttachStateChangeListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ f0 f3713b;

        a(f0 f0Var) {
            this.f3713b = f0Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment k6 = this.f3713b.k();
            this.f3713b.m();
            p0.r((ViewGroup) k6.mView.getParent(), w.this.f3712b).n();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
