package com.airbnb.lottie;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.s;
import com.airbnb.lottie.LottieAnimationView;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import k1.a0;
import k1.b0;
import k1.c0;
import k1.d0;
import k1.e0;
import k1.f0;
import k1.r;
import k1.v;
import k1.x;
import k1.y;

/* loaded from: classes.dex */
public class LottieAnimationView extends s {

    /* renamed from: o, reason: collision with root package name */
    private static final String f6035o = "LottieAnimationView";

    /* renamed from: p, reason: collision with root package name */
    private static final v f6036p = new v() { // from class: k1.g
        @Override // k1.v
        public final void a(Object obj) {
            LottieAnimationView.Q((Throwable) obj);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final v f6037a;

    /* renamed from: b, reason: collision with root package name */
    private final v f6038b;

    /* renamed from: c, reason: collision with root package name */
    private v f6039c;

    /* renamed from: d, reason: collision with root package name */
    private int f6040d;

    /* renamed from: e, reason: collision with root package name */
    private final o f6041e;

    /* renamed from: f, reason: collision with root package name */
    private String f6042f;

    /* renamed from: g, reason: collision with root package name */
    private int f6043g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f6044h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f6045i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f6046j;

    /* renamed from: k, reason: collision with root package name */
    private final Set f6047k;

    /* renamed from: l, reason: collision with root package name */
    private final Set f6048l;

    /* renamed from: m, reason: collision with root package name */
    private p f6049m;

    /* renamed from: n, reason: collision with root package name */
    private k1.i f6050n;

    private static class a extends View.BaseSavedState {
        public static final Parcelable.Creator<a> CREATOR = new C0107a();

        /* renamed from: a, reason: collision with root package name */
        String f6051a;

        /* renamed from: b, reason: collision with root package name */
        int f6052b;

        /* renamed from: c, reason: collision with root package name */
        float f6053c;

        /* renamed from: d, reason: collision with root package name */
        boolean f6054d;

        /* renamed from: e, reason: collision with root package name */
        String f6055e;

        /* renamed from: f, reason: collision with root package name */
        int f6056f;

        /* renamed from: g, reason: collision with root package name */
        int f6057g;

        /* renamed from: com.airbnb.lottie.LottieAnimationView$a$a, reason: collision with other inner class name */
        class C0107a implements Parcelable.Creator {
            C0107a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public a[] newArray(int i10) {
                return new a[i10];
            }
        }

        private a(Parcel parcel) {
            super(parcel);
            this.f6051a = parcel.readString();
            this.f6053c = parcel.readFloat();
            this.f6054d = parcel.readInt() == 1;
            this.f6055e = parcel.readString();
            this.f6056f = parcel.readInt();
            this.f6057g = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f6051a);
            parcel.writeFloat(this.f6053c);
            parcel.writeInt(this.f6054d ? 1 : 0);
            parcel.writeString(this.f6055e);
            parcel.writeInt(this.f6056f);
            parcel.writeInt(this.f6057g);
        }

        /* synthetic */ a(Parcel parcel, com.airbnb.lottie.a aVar) {
            this(parcel);
        }

        a(Parcelable parcelable) {
            super(parcelable);
        }
    }

    private enum b {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    private static class c implements v {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference f6065a;

        public c(LottieAnimationView lottieAnimationView) {
            this.f6065a = new WeakReference(lottieAnimationView);
        }

        @Override // k1.v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Throwable th) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f6065a.get();
            if (lottieAnimationView == null) {
                return;
            }
            if (lottieAnimationView.f6040d != 0) {
                lottieAnimationView.setImageResource(lottieAnimationView.f6040d);
            }
            (lottieAnimationView.f6039c == null ? LottieAnimationView.f6036p : lottieAnimationView.f6039c).a(th);
        }
    }

    private static class d implements v {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference f6066a;

        public d(LottieAnimationView lottieAnimationView) {
            this.f6066a = new WeakReference(lottieAnimationView);
        }

        @Override // k1.v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(k1.i iVar) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) this.f6066a.get();
            if (lottieAnimationView == null) {
                return;
            }
            lottieAnimationView.setComposition(iVar);
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.f6037a = new d(this);
        this.f6038b = new c(this);
        this.f6040d = 0;
        this.f6041e = new o();
        this.f6044h = false;
        this.f6045i = false;
        this.f6046j = true;
        this.f6047k = new HashSet();
        this.f6048l = new HashSet();
        M(null, b0.f29920a);
    }

    private void E() {
        p pVar = this.f6049m;
        if (pVar != null) {
            pVar.j(this.f6037a);
            this.f6049m.i(this.f6038b);
        }
    }

    private void G() {
        this.f6050n = null;
        this.f6041e.t();
    }

    private p K(final String str) {
        return isInEditMode() ? new p(new Callable() { // from class: k1.h
            @Override // java.util.concurrent.Callable
            public final Object call() {
                y O;
                O = LottieAnimationView.this.O(str);
                return O;
            }
        }, true) : this.f6046j ? r.k(getContext(), str) : r.l(getContext(), str, null);
    }

    private p L(final int i10) {
        return isInEditMode() ? new p(new Callable() { // from class: k1.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                y P;
                P = LottieAnimationView.this.P(i10);
                return P;
            }
        }, true) : this.f6046j ? r.t(getContext(), i10) : r.u(getContext(), i10, null);
    }

    private void M(AttributeSet attributeSet, int i10) {
        String string;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, c0.f29921a, i10, 0);
        this.f6046j = obtainStyledAttributes.getBoolean(c0.f29924d, true);
        boolean hasValue = obtainStyledAttributes.hasValue(c0.f29935o);
        boolean hasValue2 = obtainStyledAttributes.hasValue(c0.f29930j);
        boolean hasValue3 = obtainStyledAttributes.hasValue(c0.f29940t);
        if (hasValue && hasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (hasValue) {
            int resourceId = obtainStyledAttributes.getResourceId(c0.f29935o, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (hasValue2) {
            String string2 = obtainStyledAttributes.getString(c0.f29930j);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (hasValue3 && (string = obtainStyledAttributes.getString(c0.f29940t)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(obtainStyledAttributes.getResourceId(c0.f29929i, 0));
        if (obtainStyledAttributes.getBoolean(c0.f29923c, false)) {
            this.f6045i = true;
        }
        if (obtainStyledAttributes.getBoolean(c0.f29933m, false)) {
            this.f6041e.W0(-1);
        }
        if (obtainStyledAttributes.hasValue(c0.f29938r)) {
            setRepeatMode(obtainStyledAttributes.getInt(c0.f29938r, 1));
        }
        if (obtainStyledAttributes.hasValue(c0.f29937q)) {
            setRepeatCount(obtainStyledAttributes.getInt(c0.f29937q, -1));
        }
        if (obtainStyledAttributes.hasValue(c0.f29939s)) {
            setSpeed(obtainStyledAttributes.getFloat(c0.f29939s, 1.0f));
        }
        if (obtainStyledAttributes.hasValue(c0.f29925e)) {
            setClipToCompositionBounds(obtainStyledAttributes.getBoolean(c0.f29925e, true));
        }
        if (obtainStyledAttributes.hasValue(c0.f29927g)) {
            setDefaultFontFileExtension(obtainStyledAttributes.getString(c0.f29927g));
        }
        setImageAssetsFolder(obtainStyledAttributes.getString(c0.f29932l));
        X(obtainStyledAttributes.getFloat(c0.f29934n, 0.0f), obtainStyledAttributes.hasValue(c0.f29934n));
        J(obtainStyledAttributes.getBoolean(c0.f29928h, false));
        if (obtainStyledAttributes.hasValue(c0.f29926f)) {
            A(new p1.e("**"), x.K, new x1.c(new e0(g.a.a(getContext(), obtainStyledAttributes.getResourceId(c0.f29926f, -1)).getDefaultColor())));
        }
        if (obtainStyledAttributes.hasValue(c0.f29936p)) {
            int i11 = c0.f29936p;
            d0 d0Var = d0.AUTOMATIC;
            int i12 = obtainStyledAttributes.getInt(i11, d0Var.ordinal());
            if (i12 >= d0.values().length) {
                i12 = d0Var.ordinal();
            }
            setRenderMode(d0.values()[i12]);
        }
        if (obtainStyledAttributes.hasValue(c0.f29922b)) {
            int i13 = c0.f29922b;
            k1.a aVar = k1.a.AUTOMATIC;
            int i14 = obtainStyledAttributes.getInt(i13, aVar.ordinal());
            if (i14 >= d0.values().length) {
                i14 = aVar.ordinal();
            }
            setAsyncUpdates(k1.a.values()[i14]);
        }
        setIgnoreDisabledSystemAnimations(obtainStyledAttributes.getBoolean(c0.f29931k, false));
        if (obtainStyledAttributes.hasValue(c0.f29941u)) {
            setUseCompositionFrameRate(obtainStyledAttributes.getBoolean(c0.f29941u, false));
        }
        obtainStyledAttributes.recycle();
        this.f6041e.a1(Boolean.valueOf(w1.l.f(getContext()) != 0.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ y O(String str) {
        return this.f6046j ? r.m(getContext(), str) : r.n(getContext(), str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ y P(int i10) {
        return this.f6046j ? r.v(getContext(), i10) : r.w(getContext(), i10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Q(Throwable th) {
        if (!w1.l.k(th)) {
            throw new IllegalStateException("Unable to parse composition", th);
        }
        w1.f.d("Unable to load composition.", th);
    }

    private void W() {
        boolean N = N();
        setImageDrawable(null);
        setImageDrawable(this.f6041e);
        if (N) {
            this.f6041e.w0();
        }
    }

    private void X(float f10, boolean z10) {
        if (z10) {
            this.f6047k.add(b.SET_PROGRESS);
        }
        this.f6041e.U0(f10);
    }

    private void setCompositionTask(p pVar) {
        this.f6047k.add(b.SET_ANIMATION);
        G();
        E();
        this.f6049m = pVar.d(this.f6037a).c(this.f6038b);
    }

    public void A(p1.e eVar, Object obj, x1.c cVar) {
        this.f6041e.q(eVar, obj, cVar);
    }

    public void J(boolean z10) {
        this.f6041e.y(z10);
    }

    public boolean N() {
        return this.f6041e.a0();
    }

    public void R() {
        this.f6045i = false;
        this.f6041e.s0();
    }

    public void S() {
        this.f6047k.add(b.PLAY_OPTION);
        this.f6041e.t0();
    }

    public void T() {
        this.f6047k.add(b.PLAY_OPTION);
        this.f6041e.w0();
    }

    public void U(InputStream inputStream, String str) {
        setCompositionTask(r.o(inputStream, str));
    }

    public void V(String str, String str2) {
        U(new ByteArrayInputStream(str.getBytes()), str2);
    }

    public k1.a getAsyncUpdates() {
        return this.f6041e.D();
    }

    public boolean getAsyncUpdatesEnabled() {
        return this.f6041e.E();
    }

    public boolean getClipToCompositionBounds() {
        return this.f6041e.G();
    }

    public k1.i getComposition() {
        return this.f6050n;
    }

    public long getDuration() {
        k1.i iVar = this.f6050n;
        if (iVar != null) {
            return (long) iVar.d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.f6041e.K();
    }

    public String getImageAssetsFolder() {
        return this.f6041e.M();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f6041e.O();
    }

    public float getMaxFrame() {
        return this.f6041e.P();
    }

    public float getMinFrame() {
        return this.f6041e.Q();
    }

    public a0 getPerformanceTracker() {
        return this.f6041e.R();
    }

    public float getProgress() {
        return this.f6041e.S();
    }

    public d0 getRenderMode() {
        return this.f6041e.T();
    }

    public int getRepeatCount() {
        return this.f6041e.U();
    }

    public int getRepeatMode() {
        return this.f6041e.V();
    }

    public float getSpeed() {
        return this.f6041e.W();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof o) && ((o) drawable).T() == d0.SOFTWARE) {
            this.f6041e.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        o oVar = this.f6041e;
        if (drawable2 == oVar) {
            super.invalidateDrawable(oVar);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f6045i) {
            return;
        }
        this.f6041e.t0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        int i10;
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.getSuperState());
        this.f6042f = aVar.f6051a;
        Set set = this.f6047k;
        b bVar = b.SET_ANIMATION;
        if (!set.contains(bVar) && !TextUtils.isEmpty(this.f6042f)) {
            setAnimation(this.f6042f);
        }
        this.f6043g = aVar.f6052b;
        if (!this.f6047k.contains(bVar) && (i10 = this.f6043g) != 0) {
            setAnimation(i10);
        }
        if (!this.f6047k.contains(b.SET_PROGRESS)) {
            X(aVar.f6053c, false);
        }
        if (!this.f6047k.contains(b.PLAY_OPTION) && aVar.f6054d) {
            S();
        }
        if (!this.f6047k.contains(b.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(aVar.f6055e);
        }
        if (!this.f6047k.contains(b.SET_REPEAT_MODE)) {
            setRepeatMode(aVar.f6056f);
        }
        if (this.f6047k.contains(b.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(aVar.f6057g);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.f6051a = this.f6042f;
        aVar.f6052b = this.f6043g;
        aVar.f6053c = this.f6041e.S();
        aVar.f6054d = this.f6041e.b0();
        aVar.f6055e = this.f6041e.M();
        aVar.f6056f = this.f6041e.V();
        aVar.f6057g = this.f6041e.U();
        return aVar;
    }

    public void setAnimation(int i10) {
        this.f6043g = i10;
        this.f6042f = null;
        setCompositionTask(L(i10));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        V(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.f6046j ? r.x(getContext(), str) : r.y(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z10) {
        this.f6041e.y0(z10);
    }

    public void setAsyncUpdates(k1.a aVar) {
        this.f6041e.z0(aVar);
    }

    public void setCacheComposition(boolean z10) {
        this.f6046j = z10;
    }

    public void setClipToCompositionBounds(boolean z10) {
        this.f6041e.A0(z10);
    }

    public void setComposition(k1.i iVar) {
        if (k1.e.f29948a) {
            Log.v(f6035o, "Set Composition \n" + iVar);
        }
        this.f6041e.setCallback(this);
        this.f6050n = iVar;
        this.f6044h = true;
        boolean B0 = this.f6041e.B0(iVar);
        this.f6044h = false;
        if (getDrawable() != this.f6041e || B0) {
            if (!B0) {
                W();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator it = this.f6048l.iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                throw null;
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.f6041e.C0(str);
    }

    public void setFailureListener(v vVar) {
        this.f6039c = vVar;
    }

    public void setFallbackResource(int i10) {
        this.f6040d = i10;
    }

    public void setFontAssetDelegate(k1.b bVar) {
        this.f6041e.D0(bVar);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.f6041e.E0(map);
    }

    public void setFrame(int i10) {
        this.f6041e.F0(i10);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z10) {
        this.f6041e.G0(z10);
    }

    public void setImageAssetDelegate(k1.c cVar) {
        this.f6041e.H0(cVar);
    }

    public void setImageAssetsFolder(String str) {
        this.f6041e.I0(str);
    }

    @Override // androidx.appcompat.widget.s, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        E();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.s, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        E();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.s, android.widget.ImageView
    public void setImageResource(int i10) {
        E();
        super.setImageResource(i10);
    }

    public void setMaintainOriginalImageBounds(boolean z10) {
        this.f6041e.J0(z10);
    }

    public void setMaxFrame(int i10) {
        this.f6041e.K0(i10);
    }

    public void setMaxProgress(float f10) {
        this.f6041e.M0(f10);
    }

    public void setMinAndMaxFrame(String str) {
        this.f6041e.O0(str);
    }

    public void setMinFrame(int i10) {
        this.f6041e.P0(i10);
    }

    public void setMinProgress(float f10) {
        this.f6041e.R0(f10);
    }

    public void setOutlineMasksAndMattes(boolean z10) {
        this.f6041e.S0(z10);
    }

    public void setPerformanceTrackingEnabled(boolean z10) {
        this.f6041e.T0(z10);
    }

    public void setProgress(float f10) {
        X(f10, true);
    }

    public void setRenderMode(d0 d0Var) {
        this.f6041e.V0(d0Var);
    }

    public void setRepeatCount(int i10) {
        this.f6047k.add(b.SET_REPEAT_COUNT);
        this.f6041e.W0(i10);
    }

    public void setRepeatMode(int i10) {
        this.f6047k.add(b.SET_REPEAT_MODE);
        this.f6041e.X0(i10);
    }

    public void setSafeMode(boolean z10) {
        this.f6041e.Y0(z10);
    }

    public void setSpeed(float f10) {
        this.f6041e.Z0(f10);
    }

    public void setTextDelegate(f0 f0Var) {
        this.f6041e.b1(f0Var);
    }

    public void setUseCompositionFrameRate(boolean z10) {
        this.f6041e.c1(z10);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        o oVar;
        if (!this.f6044h && drawable == (oVar = this.f6041e) && oVar.a0()) {
            R();
        } else if (!this.f6044h && (drawable instanceof o)) {
            o oVar2 = (o) drawable;
            if (oVar2.a0()) {
                oVar2.s0();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    public void w(Animator.AnimatorListener animatorListener) {
        this.f6041e.p(animatorListener);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6037a = new d(this);
        this.f6038b = new c(this);
        this.f6040d = 0;
        this.f6041e = new o();
        this.f6044h = false;
        this.f6045i = false;
        this.f6046j = true;
        this.f6047k = new HashSet();
        this.f6048l = new HashSet();
        M(attributeSet, b0.f29920a);
    }

    public void setAnimation(String str) {
        this.f6042f = str;
        this.f6043g = 0;
        setCompositionTask(K(str));
    }

    public void setMaxFrame(String str) {
        this.f6041e.L0(str);
    }

    public void setMinFrame(String str) {
        this.f6041e.Q0(str);
    }
}
