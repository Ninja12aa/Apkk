package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import io.flutter.plugins.firebase.crashlytics.Constants;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FragmentLayoutInflaterFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class p implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f15117a;

    /* JADX INFO: compiled from: FragmentLayoutInflaterFactory.java */
    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ z f15118a;

        public a(z zVar) {
            this.f15118a = zVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            z zVar = this.f15118a;
            ComponentCallbacksC1470g componentCallbacksC1470g = zVar.f15223c;
            zVar.k();
            SpecialEffectsController.m((ViewGroup) componentCallbacksC1470g.mView.getParent(), p.this.f15117a).l();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    public p(t tVar) {
        this.f15117a = tVar;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        z zVarG;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        t tVar = this.f15117a;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, tVar);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, Constants.CLASS);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Y0.a.f9873a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        String string = typedArrayObtainStyledAttributes.getString(2);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue != null) {
            try {
                zIsAssignableFrom = ComponentCallbacksC1470g.class.isAssignableFrom(C1477n.b(context.getClassLoader(), attributeValue));
            } catch (ClassNotFoundException unused) {
                zIsAssignableFrom = false;
            }
            if (zIsAssignableFrom) {
                int id2 = view != null ? view.getId() : 0;
                if (id2 == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                ComponentCallbacksC1470g fragment = resourceId != -1 ? tVar.D(resourceId) : null;
                if (fragment == null && string != null) {
                    fragment = tVar.E(string);
                }
                if (fragment == null && id2 != -1) {
                    fragment = tVar.D(id2);
                }
                if (fragment == null) {
                    fragment = tVar.I().a(context.getClassLoader(), attributeValue);
                    fragment.mFromLayout = true;
                    fragment.mFragmentId = resourceId != 0 ? resourceId : id2;
                    fragment.mContainerId = id2;
                    fragment.mTag = string;
                    fragment.mInLayout = true;
                    fragment.mFragmentManager = tVar;
                    o<?> oVar = tVar.f15173x;
                    fragment.mHost = oVar;
                    fragment.onInflate(oVar.f15114b, attributeSet, fragment.mSavedFragmentState);
                    zVarG = tVar.a(fragment);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Fragment " + fragment + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                    }
                } else {
                    if (fragment.mInLayout) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
                    }
                    fragment.mInLayout = true;
                    fragment.mFragmentManager = tVar;
                    o<?> oVar2 = tVar.f15173x;
                    fragment.mHost = oVar2;
                    fragment.onInflate(oVar2.f15114b, attributeSet, fragment.mSavedFragmentState);
                    zVarG = tVar.g(fragment);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        Log.v("FragmentManager", "Retained Fragment " + fragment + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                    }
                }
                ViewGroup viewGroup = (ViewGroup) view;
                FragmentStrictMode fragmentStrictMode = FragmentStrictMode.f15128a;
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Z0.b bVar = new Z0.b(fragment, viewGroup);
                FragmentStrictMode.f15128a.getClass();
                FragmentStrictMode.c(bVar);
                FragmentStrictMode.b bVarA = FragmentStrictMode.a(fragment);
                if (bVarA.f15131a.contains(FragmentStrictMode.Flag.DETECT_FRAGMENT_TAG_USAGE) && FragmentStrictMode.e(bVarA, fragment.getClass(), Z0.b.class)) {
                    FragmentStrictMode.b(bVarA, bVar);
                }
                fragment.mContainer = viewGroup;
                zVarG.k();
                zVarG.j();
                View view2 = fragment.mView;
                if (view2 == null) {
                    throw new IllegalStateException(android.support.v4.media.session.c.k("Fragment ", attributeValue, " did not create a view."));
                }
                if (resourceId != 0) {
                    view2.setId(resourceId);
                }
                if (fragment.mView.getTag() == null) {
                    fragment.mView.setTag(string);
                }
                fragment.mView.addOnAttachStateChangeListener(new a(zVarG));
                return fragment.mView;
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(@NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
