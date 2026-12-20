package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
class l implements LayoutInflater.Factory2 {

    /* renamed from: a, reason: collision with root package name */
    final n f3617a;

    class a implements View.OnAttachStateChangeListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ u f3618a;

        a(u uVar) {
            this.f3618a = uVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment k10 = this.f3618a.k();
            this.f3618a.m();
            c0.n((ViewGroup) k10.mView.getParent(), l.this.f3617a).j();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    l(n nVar) {
        this.f3617a = nVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016a  */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        u v10;
        StringBuilder sb2;
        String str2;
        View view2;
        if (h.class.getName().equals(str)) {
            return new h(context, attributeSet, this.f3617a);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f0.c.f27744d);
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(f0.c.f27745e);
        }
        int resourceId = obtainStyledAttributes.getResourceId(f0.c.f27746f, -1);
        String string = obtainStyledAttributes.getString(f0.c.f27747g);
        obtainStyledAttributes.recycle();
        if (attributeValue == null || !j.isFragmentClass(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id2 = view != null ? view.getId() : 0;
        if (id2 == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment h02 = resourceId != -1 ? this.f3617a.h0(resourceId) : null;
        if (h02 == null && string != null) {
            h02 = this.f3617a.i0(string);
        }
        if (h02 == null && id2 != -1) {
            h02 = this.f3617a.h0(id2);
        }
        if (h02 == null) {
            h02 = this.f3617a.q0().instantiate(context.getClassLoader(), attributeValue);
            h02.mFromLayout = true;
            h02.mFragmentId = resourceId != 0 ? resourceId : id2;
            h02.mContainerId = id2;
            h02.mTag = string;
            h02.mInLayout = true;
            n nVar = this.f3617a;
            h02.mFragmentManager = nVar;
            h02.mHost = nVar.t0();
            h02.onInflate(this.f3617a.t0().f(), attributeSet, h02.mSavedFragmentState);
            v10 = this.f3617a.g(h02);
            if (n.F0(2)) {
                sb2 = new StringBuilder();
                sb2.append("Fragment ");
                sb2.append(h02);
                str2 = " has been inflated via the <fragment> tag: id=0x";
                sb2.append(str2);
                sb2.append(Integer.toHexString(resourceId));
                Log.v("FragmentManager", sb2.toString());
            }
            h02.mContainer = (ViewGroup) view;
            v10.m();
            v10.j();
            view2 = h02.mView;
            if (view2 != null) {
                throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
            }
            if (resourceId != 0) {
                view2.setId(resourceId);
            }
            if (h02.mView.getTag() == null) {
                h02.mView.setTag(string);
            }
            h02.mView.addOnAttachStateChangeListener(new a(v10));
            return h02.mView;
        }
        if (h02.mInLayout) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
        }
        h02.mInLayout = true;
        n nVar2 = this.f3617a;
        h02.mFragmentManager = nVar2;
        h02.mHost = nVar2.t0();
        h02.onInflate(this.f3617a.t0().f(), attributeSet, h02.mSavedFragmentState);
        v10 = this.f3617a.v(h02);
        if (n.F0(2)) {
            sb2 = new StringBuilder();
            sb2.append("Retained Fragment ");
            sb2.append(h02);
            str2 = " has been re-attached via the <fragment> tag: id=0x";
            sb2.append(str2);
            sb2.append(Integer.toHexString(resourceId));
            Log.v("FragmentManager", sb2.toString());
        }
        h02.mContainer = (ViewGroup) view;
        v10.m();
        v10.j();
        view2 = h02.mView;
        if (view2 != null) {
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
