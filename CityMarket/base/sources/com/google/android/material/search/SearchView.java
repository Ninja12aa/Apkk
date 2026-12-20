package com.google.android.material.search;

import B6.g;
import B6.i;
import E0.InterfaceC0600v;
import E0.L;
import E0.V;
import E0.a0;
import F6.k;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.citymarket.nuevaapp.R;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.search.SearchView;
import com.google.android.material.search.a;
import com.google.android.material.search.c;
import com.google.android.material.search.e;
import com.medallia.digital.mobilesdk.C2606t1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p308t6.n;
import p308t6.s;
import p308t6.t;
import p308t6.v;
import p403z6.f;
import p403z6.h;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends FrameLayout implements CoordinatorLayout.b, p340v6.b {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final /* synthetic */ int f20169D = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f20170A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    @NonNull
    public TransitionState f20171B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public HashMap f20172C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f20173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ClippableRoundedCornerLayout f20174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f20175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f20176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FrameLayout f20177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final FrameLayout f20178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MaterialToolbar f20179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Toolbar f20180h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f20181i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final EditText f20182j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ImageButton f20183k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final View f20184l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TouchObserverFrameLayout f20185m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f20186n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final e f20187o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final p340v6.c f20188p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f20189q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final p260q6.a f20190r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final LinkedHashSet f20191s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public SearchBar f20192t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f20193u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f20194v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f20195w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f20196x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f20197y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f20198z;

    public static class Behavior extends CoordinatorLayout.c<SearchView> {
        public Behavior() {
        }

        public Behavior(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean h(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
            SearchView searchView = (SearchView) view;
            if (searchView.f20192t != null || !(view2 instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view2);
            return false;
        }
    }

    public enum TransitionState {
        HIDING,
        HIDDEN,
        SHOWING,
        SHOWN
    }

    public static class a extends M0.a {
        public static final Parcelable.Creator<a> CREATOR = new C0230a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f20199c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f20200d;

        /* JADX INFO: renamed from: com.google.android.material.search.SearchView$a$a, reason: collision with other inner class name */
        public class C0230a implements Parcelable.ClassLoaderCreator<a> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new a(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new a[i10];
            }
        }

        public a(Parcel parcel) {
            this(parcel, null);
        }

        public a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f20199c = parcel.readString();
            this.f20200d = parcel.readInt();
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // M0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f20199c);
            parcel.writeInt(this.f20200d);
        }
    }

    public interface b {
        void a();
    }

    public SearchView(@NonNull Context context) {
        this(context, null);
    }

    public SearchView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSearchViewStyle);
    }

    public SearchView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(H6.a.a(context, attributeSet, i10, R.style.Widget_Material3_SearchView), attributeSet, i10);
        this.f20188p = new p340v6.c(this);
        this.f20191s = new LinkedHashSet();
        this.f20193u = 16;
        this.f20171B = TransitionState.HIDDEN;
        Context context2 = getContext();
        TypedArray typedArrayD = s.d(context2, attributeSet, p006a6.a.f10543G, i10, R.style.Widget_Material3_SearchView, new int[0]);
        this.f20197y = typedArrayD.getColor(11, 0);
        int resourceId = typedArrayD.getResourceId(16, -1);
        int resourceId2 = typedArrayD.getResourceId(0, -1);
        String string = typedArrayD.getString(3);
        String string2 = typedArrayD.getString(4);
        String string3 = typedArrayD.getString(24);
        boolean z10 = typedArrayD.getBoolean(27, false);
        this.f20194v = typedArrayD.getBoolean(8, true);
        this.f20195w = typedArrayD.getBoolean(7, true);
        boolean z11 = typedArrayD.getBoolean(17, false);
        this.f20196x = typedArrayD.getBoolean(9, true);
        this.f20189q = typedArrayD.getBoolean(10, true);
        typedArrayD.recycle();
        LayoutInflater.from(context2).inflate(R.layout.mtrl_search_view, this);
        this.f20186n = true;
        this.f20173a = findViewById(R.id.open_search_view_scrim);
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) findViewById(R.id.open_search_view_root);
        this.f20174b = clippableRoundedCornerLayout;
        this.f20175c = findViewById(R.id.open_search_view_background);
        View viewFindViewById = findViewById(R.id.open_search_view_status_bar_spacer);
        this.f20176d = viewFindViewById;
        this.f20177e = (FrameLayout) findViewById(R.id.open_search_view_header_container);
        this.f20178f = (FrameLayout) findViewById(R.id.open_search_view_toolbar_container);
        MaterialToolbar materialToolbar = (MaterialToolbar) findViewById(R.id.open_search_view_toolbar);
        this.f20179g = materialToolbar;
        this.f20180h = (Toolbar) findViewById(R.id.open_search_view_dummy_toolbar);
        this.f20181i = (TextView) findViewById(R.id.open_search_view_search_prefix);
        EditText editText = (EditText) findViewById(R.id.open_search_view_edit_text);
        this.f20182j = editText;
        ImageButton imageButton = (ImageButton) findViewById(R.id.open_search_view_clear_button);
        this.f20183k = imageButton;
        View viewFindViewById2 = findViewById(R.id.open_search_view_divider);
        this.f20184l = viewFindViewById2;
        TouchObserverFrameLayout touchObserverFrameLayout = (TouchObserverFrameLayout) findViewById(R.id.open_search_view_content_container);
        this.f20185m = touchObserverFrameLayout;
        this.f20187o = new e(this);
        this.f20190r = new p260q6.a(context2);
        clippableRoundedCornerLayout.setOnTouchListener(new f());
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
        setUpHeaderLayout(resourceId);
        setSearchPrefixText(string3);
        if (resourceId2 != -1) {
            editText.setTextAppearance(resourceId2);
        }
        editText.setText(string);
        editText.setHint(string2);
        if (z11) {
            materialToolbar.setNavigationIcon((Drawable) null);
        } else {
            materialToolbar.setNavigationOnClickListener(new k(this, 2));
            if (z10) {
                p190m.b bVar = new p190m.b(getContext());
                int iA = p212n6.a.a(R.attr.colorOnSurface, this);
                Paint paint = bVar.f33155a;
                if (iA != paint.getColor()) {
                    paint.setColor(iA);
                    bVar.invalidateSelf();
                }
                materialToolbar.setNavigationIcon(bVar);
            }
        }
        imageButton.setOnClickListener(new p403z6.c(this, 0));
        editText.addTextChangedListener(new h(this));
        touchObserverFrameLayout.setOnTouchListener(new View.OnTouchListener() { // from class: z6.g
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                int i11 = SearchView.f20169D;
                SearchView searchView = this.f38265a;
                if (!searchView.g()) {
                    return false;
                }
                searchView.f();
                return false;
            }
        });
        v.b(materialToolbar, new I9.a(this, 27));
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById2.getLayoutParams();
        final int i11 = marginLayoutParams.leftMargin;
        final int i12 = marginLayoutParams.rightMargin;
        InterfaceC0600v interfaceC0600v = new InterfaceC0600v() { // from class: z6.e
            @Override // E0.InterfaceC0600v
            public final a0 onApplyWindowInsets(View view, a0 a0Var) {
                int i13 = SearchView.f20169D;
                int iB = a0Var.b() + i11;
                ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                marginLayoutParams2.leftMargin = iB;
                marginLayoutParams2.rightMargin = a0Var.c() + i12;
                return a0Var;
            }
        };
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        L.d.u(viewFindViewById2, interfaceC0600v);
        setUpStatusBarSpacer(getStatusBarHeight());
        L.d.u(viewFindViewById, new p155jc.h(this, 9));
    }

    public static /* synthetic */ void e(SearchView searchView, a0 a0Var) {
        searchView.getClass();
        int iD = a0Var.d();
        searchView.setUpStatusBarSpacer(iD);
        if (searchView.f20170A) {
            return;
        }
        searchView.setStatusBarSpacerEnabledInternal(iD > 0);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    /* JADX WARN: Code duplicated, block: B:16:? A[RETURN, SYNTHETIC] */
    private Window getActivityWindow() {
        Activity activity;
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                activity = (Activity) context;
                if (activity == null) {
                    return null;
                }
                return activity.getWindow();
            }
        }
        activity = null;
        if (activity == null) {
            return null;
        }
        return activity.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.f20192t;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(R.dimen.m3_searchview_elevation);
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z10) {
        this.f20176d.setVisibility(z10 ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f10) {
        View view;
        p260q6.a aVar = this.f20190r;
        if (aVar == null || (view = this.f20175c) == null) {
            return;
        }
        boolean z10 = aVar.f35200a;
        int iA = this.f20197y;
        if (z10 && p318u0.a.d(iA, C2606t1.f25309c) == aVar.f35203d) {
            iA = aVar.a(iA, f10);
        }
        view.setBackgroundColor(iA);
    }

    private void setUpHeaderLayout(int i10) {
        if (i10 != -1) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            FrameLayout frameLayout = this.f20177e;
            frameLayout.addView(layoutInflaterFrom.inflate(i10, (ViewGroup) frameLayout, false));
            frameLayout.setVisibility(0);
        }
    }

    private void setUpStatusBarSpacer(int i10) {
        View view = this.f20176d;
        if (view.getLayoutParams().height != i10) {
            view.getLayoutParams().height = i10;
            view.requestLayout();
        }
    }

    @Override // p340v6.b
    public final void a(@NonNull p079f.b bVar) {
        if (h() || this.f20192t == null) {
            return;
        }
        e eVar = this.f20187o;
        SearchBar searchBar = eVar.f20219o;
        p340v6.f fVar = eVar.f20217m;
        fVar.f36662f = bVar;
        V v10 = fVar.f36658b;
        fVar.f36675j = new Rect(v10.getLeft(), v10.getTop(), v10.getRight(), v10.getBottom());
        if (searchBar != null) {
            fVar.f36676k = v.a(v10, searchBar);
        }
        fVar.f36674i = bVar.f27119b;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f20186n) {
            this.f20185m.addView(view, i10, layoutParams);
        } else {
            super.addView(view, i10, layoutParams);
        }
    }

    @Override // p340v6.b
    public final void b() {
        if (h()) {
            return;
        }
        e eVar = this.f20187o;
        p340v6.f fVar = eVar.f20217m;
        p079f.b bVar = fVar.f36662f;
        fVar.f36662f = null;
        if (Build.VERSION.SDK_INT < 34 || this.f20192t == null || bVar == null) {
            if (this.f20171B.equals(TransitionState.HIDDEN) || this.f20171B.equals(TransitionState.HIDING)) {
                return;
            }
            eVar.j();
            return;
        }
        long totalDuration = eVar.j().getTotalDuration();
        SearchBar searchBar = eVar.f20219o;
        p340v6.f fVar2 = eVar.f20217m;
        AnimatorSet animatorSetB = fVar2.b(searchBar);
        animatorSetB.setDuration(totalDuration);
        animatorSetB.start();
        fVar2.f36674i = 0.0f;
        fVar2.f36675j = null;
        fVar2.f36676k = null;
        if (eVar.f20218n != null) {
            eVar.c(false).start();
            eVar.f20218n.resume();
        }
        eVar.f20218n = null;
    }

    @Override // p340v6.b
    public final void c(@NonNull p079f.b bVar) {
        if (h() || this.f20192t == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        e eVar = this.f20187o;
        eVar.getClass();
        float f10 = bVar.f27120c;
        if (f10 <= 0.0f) {
            return;
        }
        SearchBar searchBar = eVar.f20219o;
        float cornerSize = searchBar.getCornerSize();
        p340v6.f fVar = eVar.f20217m;
        if (fVar.f36662f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        p079f.b bVar2 = fVar.f36662f;
        fVar.f36662f = bVar;
        if (bVar2 != null) {
            if (searchBar.getVisibility() != 4) {
                searchBar.setVisibility(4);
            }
            boolean z10 = bVar.f27121d == 0;
            float interpolation = fVar.f36657a.getInterpolation(f10);
            V v10 = fVar.f36658b;
            float width = v10.getWidth();
            float height = v10.getHeight();
            if (width > 0.0f && height > 0.0f) {
                float fA = p022b6.b.a(1.0f, 0.9f, interpolation);
                float f11 = fVar.f36672g;
                float fA2 = p022b6.b.a(0.0f, Math.max(0.0f, ((width - (0.9f * width)) / 2.0f) - f11), interpolation) * (z10 ? 1 : -1);
                float fMin = Math.min(Math.max(0.0f, ((height - (fA * height)) / 2.0f) - f11), fVar.f36673h);
                float f12 = bVar.f27119b - fVar.f36674i;
                float fA3 = p022b6.b.a(0.0f, fMin, Math.abs(f12) / height) * Math.signum(f12);
                v10.setScaleX(fA);
                v10.setScaleY(fA);
                v10.setTranslationX(fA2);
                v10.setTranslationY(fA3);
                if (v10 instanceof ClippableRoundedCornerLayout) {
                    ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) v10;
                    clippableRoundedCornerLayout.a(clippableRoundedCornerLayout.getLeft(), clippableRoundedCornerLayout.getTop(), clippableRoundedCornerLayout.getRight(), clippableRoundedCornerLayout.getBottom(), p022b6.b.a(fVar.c(), cornerSize, interpolation));
                }
            }
        }
        AnimatorSet animatorSet = eVar.f20218n;
        if (animatorSet != null) {
            animatorSet.setCurrentPlayTime((long) (f10 * animatorSet.getDuration()));
            return;
        }
        SearchView searchView = eVar.f20205a;
        if (searchView.g()) {
            searchView.f();
        }
        if (searchView.f20194v) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            eVar.b(animatorSet2);
            animatorSet2.setDuration(250L);
            animatorSet2.setInterpolator(n.a(false, p022b6.b.f16264b));
            eVar.f20218n = animatorSet2;
            animatorSet2.start();
            eVar.f20218n.pause();
        }
    }

    @Override // p340v6.b
    public final void d() {
        if (h() || this.f20192t == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        e eVar = this.f20187o;
        SearchBar searchBar = eVar.f20219o;
        p340v6.f fVar = eVar.f20217m;
        if (fVar.a() != null) {
            AnimatorSet animatorSetB = fVar.b(searchBar);
            V v10 = fVar.f36658b;
            if (v10 instanceof ClippableRoundedCornerLayout) {
                ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) v10;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(clippableRoundedCornerLayout.getCornerRadius(), fVar.c());
                valueAnimatorOfFloat.addUpdateListener(new p117h6.b(clippableRoundedCornerLayout, 1));
                animatorSetB.playTogether(valueAnimatorOfFloat);
            }
            animatorSetB.setDuration(fVar.f36661e);
            animatorSetB.start();
            fVar.f36674i = 0.0f;
            fVar.f36675j = null;
            fVar.f36676k = null;
        }
        AnimatorSet animatorSet = eVar.f20218n;
        if (animatorSet != null) {
            animatorSet.reverse();
        }
        eVar.f20218n = null;
    }

    public final void f() {
        this.f20182j.post(new p357w7.n(this, 2));
    }

    public final boolean g() {
        return this.f20193u == 48;
    }

    public p340v6.f getBackHelper() {
        return this.f20187o.f20217m;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @NonNull
    public CoordinatorLayout.c<SearchView> getBehavior() {
        return new Behavior();
    }

    @NonNull
    public TransitionState getCurrentTransitionState() {
        return this.f20171B;
    }

    public int getDefaultNavigationIconResource() {
        return R.drawable.ic_arrow_back_black_24;
    }

    @NonNull
    public EditText getEditText() {
        return this.f20182j;
    }

    public CharSequence getHint() {
        return this.f20182j.getHint();
    }

    @NonNull
    public TextView getSearchPrefix() {
        return this.f20181i;
    }

    public CharSequence getSearchPrefixText() {
        return this.f20181i.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.f20193u;
    }

    @NonNull
    @SuppressLint({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.f20182j.getText();
    }

    @NonNull
    public Toolbar getToolbar() {
        return this.f20179g;
    }

    public final boolean h() {
        return this.f20171B.equals(TransitionState.HIDDEN) || this.f20171B.equals(TransitionState.HIDING);
    }

    public final void i() {
        if (this.f20196x) {
            this.f20182j.postDelayed(new p403z6.d(this, 0), 100L);
        }
    }

    public final void j(@NonNull TransitionState transitionState, boolean z10) {
        if (this.f20171B.equals(transitionState)) {
            return;
        }
        if (z10) {
            if (transitionState == TransitionState.SHOWN) {
                setModalForAccessibility(true);
            } else if (transitionState == TransitionState.HIDDEN) {
                setModalForAccessibility(false);
            }
        }
        this.f20171B = transitionState;
        Iterator it = new LinkedHashSet(this.f20191s).iterator();
        while (it.hasNext()) {
            ((b) it.next()).a();
        }
        m(transitionState);
    }

    public final void k() {
        if (this.f20171B.equals(TransitionState.SHOWN)) {
            return;
        }
        TransitionState transitionState = this.f20171B;
        TransitionState transitionState2 = TransitionState.SHOWING;
        if (transitionState.equals(transitionState2)) {
            return;
        }
        final e eVar = this.f20187o;
        SearchBar searchBar = eVar.f20219o;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = eVar.f20207c;
        SearchView searchView = eVar.f20205a;
        if (searchBar == null) {
            if (searchView.g()) {
                searchView.postDelayed(new p163k4.b(searchView, 14), 150L);
            }
            clippableRoundedCornerLayout.setVisibility(4);
            final int i10 = 1;
            clippableRoundedCornerLayout.post(new Runnable() { // from class: z6.j
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i10) {
                        case 0:
                            e eVar2 = eVar;
                            AnimatorSet animatorSetD = eVar2.d(true);
                            animatorSetD.addListener(new a(eVar2));
                            animatorSetD.start();
                            break;
                        default:
                            e eVar3 = eVar;
                            ClippableRoundedCornerLayout clippableRoundedCornerLayout2 = eVar3.f20207c;
                            clippableRoundedCornerLayout2.setTranslationY(clippableRoundedCornerLayout2.getHeight());
                            AnimatorSet animatorSetH = eVar3.h(true);
                            animatorSetH.addListener(new c(eVar3));
                            animatorSetH.start();
                            break;
                    }
                }
            });
            return;
        }
        if (searchView.g()) {
            searchView.i();
        }
        searchView.setTransitionState(transitionState2);
        Toolbar toolbar = eVar.f20211g;
        Menu menu = toolbar.getMenu();
        if (menu != null) {
            menu.clear();
        }
        if (eVar.f20219o.getMenuResId() == -1 || !searchView.f20195w) {
            toolbar.setVisibility(8);
        } else {
            toolbar.l(eVar.f20219o.getMenuResId());
            ActionMenuView actionMenuViewA = t.a(toolbar);
            if (actionMenuViewA != null) {
                for (int i11 = 0; i11 < actionMenuViewA.getChildCount(); i11++) {
                    View childAt = actionMenuViewA.getChildAt(i11);
                    childAt.setClickable(false);
                    childAt.setFocusable(false);
                    childAt.setFocusableInTouchMode(false);
                }
            }
            toolbar.setVisibility(0);
        }
        CharSequence text = eVar.f20219o.getText();
        EditText editText = eVar.f20213i;
        editText.setText(text);
        editText.setSelection(editText.getText().length());
        clippableRoundedCornerLayout.setVisibility(4);
        final int i12 = 0;
        clippableRoundedCornerLayout.post(new Runnable() { // from class: z6.j
            @Override // java.lang.Runnable
            public final void run() {
                switch (i12) {
                    case 0:
                        e eVar2 = eVar;
                        AnimatorSet animatorSetD = eVar2.d(true);
                        animatorSetD.addListener(new a(eVar2));
                        animatorSetD.start();
                        break;
                    default:
                        e eVar3 = eVar;
                        ClippableRoundedCornerLayout clippableRoundedCornerLayout2 = eVar3.f20207c;
                        clippableRoundedCornerLayout2.setTranslationY(clippableRoundedCornerLayout2.getHeight());
                        AnimatorSet animatorSetH = eVar3.h(true);
                        animatorSetH.addListener(new c(eVar3));
                        animatorSetH.start();
                        break;
                }
            }
        });
    }

    @SuppressLint({"InlinedApi"})
    public final void l(ViewGroup viewGroup, boolean z10) {
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt != this) {
                if (childAt.findViewById(this.f20174b.getId()) != null) {
                    l((ViewGroup) childAt, z10);
                } else if (z10) {
                    this.f20172C.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    WeakHashMap<View, V> weakHashMap = L.f1469a;
                    childAt.setImportantForAccessibility(4);
                } else {
                    HashMap map = this.f20172C;
                    if (map != null && map.containsKey(childAt)) {
                        int iIntValue = ((Integer) this.f20172C.get(childAt)).intValue();
                        WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                        childAt.setImportantForAccessibility(iIntValue);
                    }
                }
            }
        }
    }

    public final void m(@NonNull TransitionState transitionState) {
        v6.c.b bVar;
        if (this.f20192t == null || !this.f20189q) {
            return;
        }
        boolean zEquals = transitionState.equals(TransitionState.SHOWN);
        p340v6.c cVar = this.f20188p;
        if (zEquals) {
            v6.c.b bVar2 = cVar.f36663a;
            if (bVar2 != null) {
                bVar2.b(cVar.f36664b, cVar.f36665c, false);
                return;
            }
            return;
        }
        if (!transitionState.equals(TransitionState.HIDDEN) || (bVar = cVar.f36663a) == null) {
            return;
        }
        bVar.a(cVar.f36665c);
    }

    public final void n() {
        ImageButton imageButtonB = t.b(this.f20179g);
        if (imageButtonB == null) {
            return;
        }
        int i10 = this.f20174b.getVisibility() == 0 ? 1 : 0;
        Drawable drawableB = p334v0.a.b(imageButtonB.getDrawable());
        if (drawableB instanceof p190m.b) {
            p190m.b bVar = (p190m.b) drawableB;
            float f10 = i10;
            if (bVar.f33163i != f10) {
                bVar.f33163i = f10;
                bVar.invalidateSelf();
            }
        }
        if (drawableB instanceof p308t6.f) {
            ((p308t6.f) drawableB).a(i10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof g) {
            i.b(this, (g) background);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.f20193u = activityWindow.getAttributes().softInputMode;
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.f4648a);
        setText(aVar.f20199c);
        setVisible(aVar.f20200d == 0);
    }

    @Override // android.view.View
    @NonNull
    public final Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        Editable text = getText();
        aVar.f20199c = text == null ? null : text.toString();
        aVar.f20200d = this.f20174b.getVisibility();
        return aVar;
    }

    public void setAnimatedNavigationIcon(boolean z10) {
        this.f20194v = z10;
    }

    public void setAutoShowKeyboard(boolean z10) {
        this.f20196x = z10;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        setUpBackgroundViewElevationOverlay(f10);
    }

    public void setHint(int i10) {
        this.f20182j.setHint(i10);
    }

    public void setHint(CharSequence charSequence) {
        this.f20182j.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z10) {
        this.f20195w = z10;
    }

    public void setModalForAccessibility(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z10) {
            this.f20172C = new HashMap(viewGroup.getChildCount());
        }
        l(viewGroup, z10);
        if (z10) {
            return;
        }
        this.f20172C = null;
    }

    public void setOnMenuItemClickListener(Toolbar.h hVar) {
        this.f20179g.setOnMenuItemClickListener(hVar);
    }

    public void setSearchPrefixText(CharSequence charSequence) {
        TextView textView = this.f20181i;
        textView.setText(charSequence);
        textView.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public void setStatusBarSpacerEnabled(boolean z10) {
        this.f20170A = true;
        setStatusBarSpacerEnabledInternal(z10);
    }

    public void setText(int i10) {
        this.f20182j.setText(i10);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(CharSequence charSequence) {
        this.f20182j.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z10) {
        this.f20179g.setTouchscreenBlocksFocus(z10);
    }

    public void setTransitionState(@NonNull TransitionState transitionState) {
        j(transitionState, true);
    }

    public void setUseWindowInsetsController(boolean z10) {
        this.f20198z = z10;
    }

    public void setVisible(boolean z10) {
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.f20174b;
        boolean z11 = clippableRoundedCornerLayout.getVisibility() == 0;
        clippableRoundedCornerLayout.setVisibility(z10 ? 0 : 8);
        n();
        j(z10 ? TransitionState.SHOWN : TransitionState.HIDDEN, z11 != z10);
    }

    public void setupWithSearchBar(SearchBar searchBar) {
        this.f20192t = searchBar;
        this.f20187o.f20219o = searchBar;
        if (searchBar != null) {
            searchBar.setOnClickListener(new p403z6.c(this, 1));
            if (Build.VERSION.SDK_INT >= 34) {
                try {
                    searchBar.setHandwritingDelegatorCallback(new p403z6.d(this, 1));
                    this.f20182j.setIsHandwritingDelegate(true);
                } catch (LinkageError unused) {
                }
            }
        }
        MaterialToolbar materialToolbar = this.f20179g;
        if (materialToolbar != null && !(p334v0.a.b(materialToolbar.getNavigationIcon()) instanceof p190m.b)) {
            int defaultNavigationIconResource = getDefaultNavigationIconResource();
            if (this.f20192t == null) {
                materialToolbar.setNavigationIcon(defaultNavigationIconResource);
            } else {
                Drawable drawableMutate = p175l.a.a(getContext(), defaultNavigationIconResource).mutate();
                if (materialToolbar.getNavigationIconTint() != null) {
                    p334v0.a.C0478a.g(drawableMutate, materialToolbar.getNavigationIconTint().intValue());
                }
                materialToolbar.setNavigationIcon(new p308t6.f(this.f20192t.getNavigationIcon(), drawableMutate));
                n();
            }
        }
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
        m(getCurrentTransitionState());
    }
}
