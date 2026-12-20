package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.actions.SearchIntents;
import com.google.common.primitives.Ints;
import com.medallia.digital.mobilesdk.o2;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class SearchView extends v0 implements androidx.appcompat.view.c {

    /* renamed from: a0, reason: collision with root package name */
    static final o f1597a0;
    private boolean A;
    a0.a B;
    private boolean C;
    private CharSequence D;
    private boolean E;
    private boolean F;
    private int G;
    private boolean H;
    private CharSequence I;
    private CharSequence J;
    private boolean K;
    private int L;
    SearchableInfo M;
    private Bundle N;
    private final Runnable O;
    private Runnable P;
    private final WeakHashMap Q;
    private final View.OnClickListener R;
    View.OnKeyListener S;
    private final TextView.OnEditorActionListener T;
    private final AdapterView.OnItemClickListener U;
    private final AdapterView.OnItemSelectedListener V;
    private TextWatcher W;

    /* renamed from: a, reason: collision with root package name */
    final SearchAutoComplete f1598a;

    /* renamed from: b, reason: collision with root package name */
    private final View f1599b;

    /* renamed from: c, reason: collision with root package name */
    private final View f1600c;

    /* renamed from: d, reason: collision with root package name */
    private final View f1601d;

    /* renamed from: e, reason: collision with root package name */
    final ImageView f1602e;

    /* renamed from: f, reason: collision with root package name */
    final ImageView f1603f;

    /* renamed from: g, reason: collision with root package name */
    final ImageView f1604g;

    /* renamed from: h, reason: collision with root package name */
    final ImageView f1605h;

    /* renamed from: i, reason: collision with root package name */
    private final View f1606i;

    /* renamed from: j, reason: collision with root package name */
    private q f1607j;

    /* renamed from: k, reason: collision with root package name */
    private Rect f1608k;

    /* renamed from: l, reason: collision with root package name */
    private Rect f1609l;

    /* renamed from: m, reason: collision with root package name */
    private int[] f1610m;

    /* renamed from: n, reason: collision with root package name */
    private int[] f1611n;

    /* renamed from: o, reason: collision with root package name */
    private final ImageView f1612o;

    /* renamed from: p, reason: collision with root package name */
    private final Drawable f1613p;

    /* renamed from: q, reason: collision with root package name */
    private final int f1614q;

    /* renamed from: r, reason: collision with root package name */
    private final int f1615r;

    /* renamed from: s, reason: collision with root package name */
    private final Intent f1616s;

    /* renamed from: t, reason: collision with root package name */
    private final Intent f1617t;

    /* renamed from: u, reason: collision with root package name */
    private final CharSequence f1618u;

    /* renamed from: v, reason: collision with root package name */
    private m f1619v;

    /* renamed from: w, reason: collision with root package name */
    View.OnFocusChangeListener f1620w;

    /* renamed from: x, reason: collision with root package name */
    private n f1621x;

    /* renamed from: y, reason: collision with root package name */
    private View.OnClickListener f1622y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f1623z;

    public static class SearchAutoComplete extends androidx.appcompat.widget.e {

        /* renamed from: a, reason: collision with root package name */
        private int f1624a;

        /* renamed from: b, reason: collision with root package name */
        private SearchView f1625b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f1626c;

        /* renamed from: d, reason: collision with root package name */
        final Runnable f1627d;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.G();
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, f.a.f27465n);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i10 = configuration.screenWidthDp;
            int i11 = configuration.screenHeightDp;
            if (i10 >= 960 && i11 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i10 < 600) {
                return (i10 < 640 || i11 < 480) ? 160 : 192;
            }
            return 192;
        }

        boolean A() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        void G() {
            if (this.f1626c) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f1626c = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f1624a <= 0 || super.enoughToFilter();
        }

        void m() {
            if (Build.VERSION.SDK_INT < 29) {
                SearchView.f1597a0.c(this);
                return;
            }
            k.b(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        @Override // androidx.appcompat.widget.e, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f1626c) {
                removeCallbacks(this.f1627d);
                post(this.f1627d);
            }
            return onCreateInputConnection;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z10, int i10, Rect rect) {
            super.onFocusChanged(z10, i10, rect);
            this.f1625b.Z();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
            if (i10 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f1625b.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i10, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z10) {
            super.onWindowFocusChanged(z10);
            if (z10 && this.f1625b.hasFocus() && getVisibility() == 0) {
                this.f1626c = true;
                if (SearchView.M(getContext())) {
                    m();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence) {
        }

        void setImeVisibility(boolean z10) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z10) {
                this.f1626c = false;
                removeCallbacks(this.f1627d);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f1626c = true;
                    return;
                }
                this.f1626c = false;
                removeCallbacks(this.f1627d);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        void setSearchView(SearchView searchView) {
            this.f1625b = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i10) {
            super.setThreshold(i10);
            this.f1624a = i10;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f1627d = new a();
            this.f1624a = getThreshold();
        }
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            SearchView.this.Y(charSequence);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.f0();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.a aVar = SearchView.this.B;
            if (aVar instanceof f1) {
                aVar.a(null);
            }
        }
    }

    class d implements View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f1620w;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z10);
            }
        }
    }

    class e implements View.OnLayoutChangeListener {
        e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            SearchView.this.q();
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f1602e) {
                searchView.V();
                return;
            }
            if (view == searchView.f1604g) {
                searchView.R();
                return;
            }
            if (view == searchView.f1603f) {
                searchView.W();
            } else if (view == searchView.f1605h) {
                searchView.a0();
            } else if (view == searchView.f1598a) {
                searchView.E();
            }
        }
    }

    class g implements View.OnKeyListener {
        g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i10, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.M == null) {
                return false;
            }
            if (searchView.f1598a.isPopupShowing() && SearchView.this.f1598a.getListSelection() != -1) {
                return SearchView.this.X(view, i10, keyEvent);
            }
            if (SearchView.this.f1598a.A() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i10 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.P(0, null, searchView2.f1598a.getText().toString());
            return true;
        }
    }

    class h implements TextView.OnEditorActionListener {
        h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            SearchView.this.W();
            return true;
        }
    }

    class i implements AdapterView.OnItemClickListener {
        i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            SearchView.this.S(i10, 0, null);
        }
    }

    class j implements AdapterView.OnItemSelectedListener {
        j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i10, long j10) {
            SearchView.this.T(i10);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    static class k {
        static void a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        static void b(SearchAutoComplete searchAutoComplete, int i10) {
            searchAutoComplete.setInputMethodMode(i10);
        }
    }

    public interface l {
    }

    public interface m {
        boolean a(String str);

        boolean b(String str);
    }

    public interface n {
        boolean a(int i10);

        boolean b(int i10);
    }

    private static class o {

        /* renamed from: a, reason: collision with root package name */
        private Method f1639a;

        /* renamed from: b, reason: collision with root package name */
        private Method f1640b;

        /* renamed from: c, reason: collision with root package name */
        private Method f1641c;

        o() {
            this.f1639a = null;
            this.f1640b = null;
            this.f1641c = null;
            d();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.f1639a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.f1640b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f1641c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        private static void d() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        void a(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f1640b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        void b(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f1639a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        void c(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f1641c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    static class p extends b0.a {
        public static final Parcelable.Creator<p> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        boolean f1642a;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public p createFromParcel(Parcel parcel) {
                return new p(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public p createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new p(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public p[] newArray(int i10) {
                return new p[i10];
            }
        }

        public p(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1642a = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f1642a + "}";
        }

        @Override // b0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Boolean.valueOf(this.f1642a));
        }

        p(Parcelable parcelable) {
            super(parcelable);
        }
    }

    private static class q extends TouchDelegate {

        /* renamed from: a, reason: collision with root package name */
        private final View f1643a;

        /* renamed from: b, reason: collision with root package name */
        private final Rect f1644b;

        /* renamed from: c, reason: collision with root package name */
        private final Rect f1645c;

        /* renamed from: d, reason: collision with root package name */
        private final Rect f1646d;

        /* renamed from: e, reason: collision with root package name */
        private final int f1647e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f1648f;

        public q(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f1647e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f1644b = new Rect();
            this.f1646d = new Rect();
            this.f1645c = new Rect();
            a(rect, rect2);
            this.f1643a = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.f1644b.set(rect);
            this.f1646d.set(rect);
            Rect rect3 = this.f1646d;
            int i10 = this.f1647e;
            rect3.inset(-i10, -i10);
            this.f1645c.set(rect2);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z10;
            float f10;
            int i10;
            boolean z11;
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z12 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z11 = this.f1648f;
                    if (z11 && !this.f1646d.contains(x10, y10)) {
                        z12 = z11;
                        z10 = false;
                    }
                } else {
                    if (action == 3) {
                        z11 = this.f1648f;
                        this.f1648f = false;
                    }
                    z10 = true;
                    z12 = false;
                }
                z12 = z11;
                z10 = true;
            } else {
                if (this.f1644b.contains(x10, y10)) {
                    this.f1648f = true;
                    z10 = true;
                }
                z10 = true;
                z12 = false;
            }
            if (!z12) {
                return false;
            }
            if (!z10 || this.f1645c.contains(x10, y10)) {
                Rect rect = this.f1645c;
                f10 = x10 - rect.left;
                i10 = y10 - rect.top;
            } else {
                f10 = this.f1643a.getWidth() / 2;
                i10 = this.f1643a.getHeight() / 2;
            }
            motionEvent.setLocation(f10, i10);
            return this.f1643a.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        f1597a0 = Build.VERSION.SDK_INT < 29 ? new o() : null;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private void A() {
        this.f1598a.dismissDropDown();
    }

    private void G(View view, Rect rect) {
        view.getLocationInWindow(this.f1610m);
        getLocationInWindow(this.f1611n);
        int[] iArr = this.f1610m;
        int i10 = iArr[1];
        int[] iArr2 = this.f1611n;
        int i11 = i10 - iArr2[1];
        int i12 = iArr[0] - iArr2[0];
        rect.set(i12, i11, view.getWidth() + i12, view.getHeight() + i11);
    }

    private CharSequence J(CharSequence charSequence) {
        if (!this.f1623z || this.f1613p == null) {
            return charSequence;
        }
        int textSize = (int) (this.f1598a.getTextSize() * 1.25d);
        this.f1613p.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f1613p), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private boolean K() {
        SearchableInfo searchableInfo = this.M;
        if (searchableInfo == null || !searchableInfo.getVoiceSearchEnabled()) {
            return false;
        }
        Intent intent = this.M.getVoiceSearchLaunchWebSearch() ? this.f1616s : this.M.getVoiceSearchLaunchRecognizer() ? this.f1617t : null;
        return (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
    }

    static boolean M(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private boolean N() {
        return (this.C || this.H) && !L();
    }

    private void O(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e10) {
            Log.e("SearchView", "Failed launch activity: " + intent, e10);
        }
    }

    private boolean Q(int i10, int i11, String str) {
        Cursor b10 = this.B.b();
        if (b10 == null || !b10.moveToPosition(i10)) {
            return false;
        }
        O(t(b10, i11, str));
        return true;
    }

    private void b0() {
        post(this.O);
    }

    private void c0(int i10) {
        CharSequence c10;
        Editable text = this.f1598a.getText();
        Cursor b10 = this.B.b();
        if (b10 == null) {
            return;
        }
        if (!b10.moveToPosition(i10) || (c10 = this.B.c(b10)) == null) {
            setQuery(text);
        } else {
            setQuery(c10);
        }
    }

    private void e0() {
        boolean z10 = true;
        boolean z11 = !TextUtils.isEmpty(this.f1598a.getText());
        if (!z11 && (!this.f1623z || this.K)) {
            z10 = false;
        }
        this.f1604g.setVisibility(z10 ? 0 : 8);
        Drawable drawable = this.f1604g.getDrawable();
        if (drawable != null) {
            drawable.setState(z11 ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    private void g0() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f1598a;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(J(queryHint));
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(f.d.f27491e);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(f.d.f27492f);
    }

    private void h0() {
        this.f1598a.setThreshold(this.M.getSuggestThreshold());
        this.f1598a.setImeOptions(this.M.getImeOptions());
        int inputType = this.M.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.M.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.f1598a.setInputType(inputType);
        a0.a aVar = this.B;
        if (aVar != null) {
            aVar.a(null);
        }
        if (this.M.getSuggestAuthority() != null) {
            f1 f1Var = new f1(getContext(), this, this.M, this.Q);
            this.B = f1Var;
            this.f1598a.setAdapter(f1Var);
            ((f1) this.B).x(this.E ? 2 : 1);
        }
    }

    private void i0() {
        this.f1601d.setVisibility((N() && (this.f1603f.getVisibility() == 0 || this.f1605h.getVisibility() == 0)) ? 0 : 8);
    }

    private void j0(boolean z10) {
        this.f1603f.setVisibility((this.C && N() && hasFocus() && (z10 || !this.H)) ? 0 : 8);
    }

    private void k0(boolean z10) {
        this.A = z10;
        int i10 = 8;
        int i11 = z10 ? 0 : 8;
        boolean isEmpty = TextUtils.isEmpty(this.f1598a.getText());
        this.f1602e.setVisibility(i11);
        j0(!isEmpty);
        this.f1599b.setVisibility(z10 ? 8 : 0);
        if (this.f1612o.getDrawable() != null && !this.f1623z) {
            i10 = 0;
        }
        this.f1612o.setVisibility(i10);
        e0();
        l0(isEmpty);
        i0();
    }

    private void l0(boolean z10) {
        int i10 = 8;
        if (this.H && !L() && z10) {
            this.f1603f.setVisibility(8);
            i10 = 0;
        }
        this.f1605h.setVisibility(i10);
    }

    private Intent s(String str, Uri uri, String str2, String str3, int i10, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.J);
        if (str3 != null) {
            intent.putExtra(SearchIntents.EXTRA_QUERY, str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.N;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i10 != 0) {
            intent.putExtra("action_key", i10);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.M.getSearchActivity());
        return intent;
    }

    private void setQuery(CharSequence charSequence) {
        this.f1598a.setText(charSequence);
        this.f1598a.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    private Intent t(Cursor cursor, int i10, String str) {
        int i11;
        String o10;
        try {
            String o11 = f1.o(cursor, "suggest_intent_action");
            if (o11 == null) {
                o11 = this.M.getSuggestIntentAction();
            }
            if (o11 == null) {
                o11 = "android.intent.action.SEARCH";
            }
            String str2 = o11;
            String o12 = f1.o(cursor, "suggest_intent_data");
            if (o12 == null) {
                o12 = this.M.getSuggestIntentData();
            }
            if (o12 != null && (o10 = f1.o(cursor, "suggest_intent_data_id")) != null) {
                o12 = o12 + o2.f23978c + Uri.encode(o10);
            }
            return s(str2, o12 == null ? null : Uri.parse(o12), f1.o(cursor, "suggest_intent_extra_data"), f1.o(cursor, "suggest_intent_query"), i10, str);
        } catch (RuntimeException e10) {
            try {
                i11 = cursor.getPosition();
            } catch (RuntimeException unused) {
                i11 = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + i11 + " returned exception.", e10);
            return null;
        }
    }

    private Intent u(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.N;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    private Intent w(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    void E() {
        if (Build.VERSION.SDK_INT >= 29) {
            k.a(this.f1598a);
            return;
        }
        o oVar = f1597a0;
        oVar.b(this.f1598a);
        oVar.a(this.f1598a);
    }

    public boolean L() {
        return this.A;
    }

    void P(int i10, String str, String str2) {
        getContext().startActivity(s("android.intent.action.SEARCH", null, null, str2, i10, str));
    }

    void R() {
        if (!TextUtils.isEmpty(this.f1598a.getText())) {
            this.f1598a.setText("");
            this.f1598a.requestFocus();
            this.f1598a.setImeVisibility(true);
        } else if (this.f1623z) {
            clearFocus();
            k0(true);
        }
    }

    boolean S(int i10, int i11, String str) {
        n nVar = this.f1621x;
        if (nVar != null && nVar.b(i10)) {
            return false;
        }
        Q(i10, 0, null);
        this.f1598a.setImeVisibility(false);
        A();
        return true;
    }

    boolean T(int i10) {
        n nVar = this.f1621x;
        if (nVar != null && nVar.a(i10)) {
            return false;
        }
        c0(i10);
        return true;
    }

    protected void U(CharSequence charSequence) {
        setQuery(charSequence);
    }

    void V() {
        k0(false);
        this.f1598a.requestFocus();
        this.f1598a.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f1622y;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    void W() {
        Editable text = this.f1598a.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        m mVar = this.f1619v;
        if (mVar == null || !mVar.b(text.toString())) {
            if (this.M != null) {
                P(0, null, text.toString());
            }
            this.f1598a.setImeVisibility(false);
            A();
        }
    }

    boolean X(View view, int i10, KeyEvent keyEvent) {
        if (this.M != null && this.B != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i10 == 66 || i10 == 84 || i10 == 61) {
                return S(this.f1598a.getListSelection(), 0, null);
            }
            if (i10 == 21 || i10 == 22) {
                this.f1598a.setSelection(i10 == 21 ? 0 : this.f1598a.length());
                this.f1598a.setListSelection(0);
                this.f1598a.clearListSelection();
                this.f1598a.m();
                return true;
            }
            if (i10 == 19) {
                this.f1598a.getListSelection();
                return false;
            }
        }
        return false;
    }

    void Y(CharSequence charSequence) {
        Editable text = this.f1598a.getText();
        this.J = text;
        boolean isEmpty = TextUtils.isEmpty(text);
        j0(!isEmpty);
        l0(isEmpty);
        e0();
        i0();
        if (this.f1619v != null && !TextUtils.equals(charSequence, this.I)) {
            this.f1619v.a(charSequence.toString());
        }
        this.I = charSequence.toString();
    }

    void Z() {
        k0(L());
        b0();
        if (this.f1598a.hasFocus()) {
            E();
        }
    }

    void a0() {
        Intent u10;
        SearchableInfo searchableInfo = this.M;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                u10 = w(this.f1616s, searchableInfo);
            } else if (!searchableInfo.getVoiceSearchLaunchRecognizer()) {
                return;
            } else {
                u10 = u(this.f1617t, searchableInfo);
            }
            getContext().startActivity(u10);
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.F = true;
        super.clearFocus();
        this.f1598a.clearFocus();
        this.f1598a.setImeVisibility(false);
        this.F = false;
    }

    public void d0(CharSequence charSequence, boolean z10) {
        this.f1598a.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f1598a;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.J = charSequence;
        }
        if (!z10 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        W();
    }

    void f0() {
        int[] iArr = this.f1598a.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f1600c.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f1601d.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public int getImeOptions() {
        return this.f1598a.getImeOptions();
    }

    public int getInputType() {
        return this.f1598a.getInputType();
    }

    public int getMaxWidth() {
        return this.G;
    }

    public CharSequence getQuery() {
        return this.f1598a.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.D;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.M;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f1618u : getContext().getText(this.M.getHintId());
    }

    int getSuggestionCommitIconResId() {
        return this.f1615r;
    }

    int getSuggestionRowLayout() {
        return this.f1614q;
    }

    public a0.a getSuggestionsAdapter() {
        return this.B;
    }

    @Override // androidx.appcompat.view.c
    public void h() {
        if (this.K) {
            return;
        }
        this.K = true;
        int imeOptions = this.f1598a.getImeOptions();
        this.L = imeOptions;
        this.f1598a.setImeOptions(imeOptions | 33554432);
        this.f1598a.setText("");
        setIconified(false);
    }

    @Override // androidx.appcompat.view.c
    public void j() {
        d0("", false);
        clearFocus();
        k0(true);
        this.f1598a.setImeOptions(this.L);
        this.K = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.O);
        post(this.P);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.v0, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            G(this.f1598a, this.f1608k);
            Rect rect = this.f1609l;
            Rect rect2 = this.f1608k;
            rect.set(rect2.left, 0, rect2.right, i13 - i11);
            q qVar = this.f1607j;
            if (qVar != null) {
                qVar.a(this.f1609l, this.f1608k);
                return;
            }
            q qVar2 = new q(this.f1609l, this.f1608k, this.f1598a);
            this.f1607j = qVar2;
            setTouchDelegate(qVar2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
    
        if (r0 <= 0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    @Override // androidx.appcompat.widget.v0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i10, int i11) {
        int i12;
        int mode;
        if (L()) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode2 = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 0) {
                size = this.G;
                if (size <= 0) {
                    size = getPreferredWidth();
                }
            } else if (mode2 == 1073741824) {
                i12 = this.G;
            }
            mode = View.MeasureSpec.getMode(i11);
            int size2 = View.MeasureSpec.getSize(i11);
            if (mode != Integer.MIN_VALUE) {
                size2 = Math.min(getPreferredHeight(), size2);
            } else if (mode == 0) {
                size2 = getPreferredHeight();
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, Ints.MAX_POWER_OF_TWO), View.MeasureSpec.makeMeasureSpec(size2, Ints.MAX_POWER_OF_TWO));
        }
        i12 = this.G;
        if (i12 <= 0) {
            i12 = getPreferredWidth();
        }
        size = Math.min(i12, size);
        mode = View.MeasureSpec.getMode(i11);
        int size22 = View.MeasureSpec.getSize(i11);
        if (mode != Integer.MIN_VALUE) {
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, Ints.MAX_POWER_OF_TWO), View.MeasureSpec.makeMeasureSpec(size22, Ints.MAX_POWER_OF_TWO));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof p)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        p pVar = (p) parcelable;
        super.onRestoreInstanceState(pVar.getSuperState());
        k0(pVar.f1642a);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        p pVar = new p(super.onSaveInstanceState());
        pVar.f1642a = L();
        return pVar;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        b0();
    }

    void q() {
        if (this.f1606i.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f1600c.getPaddingLeft();
            Rect rect = new Rect();
            boolean b10 = u1.b(this);
            int dimensionPixelSize = this.f1623z ? resources.getDimensionPixelSize(f.d.f27489c) + resources.getDimensionPixelSize(f.d.f27490d) : 0;
            this.f1598a.getDropDownBackground().getPadding(rect);
            int i10 = rect.left;
            this.f1598a.setDropDownHorizontalOffset(b10 ? -i10 : paddingLeft - (i10 + dimensionPixelSize));
            this.f1598a.setDropDownWidth((((this.f1606i.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i10, Rect rect) {
        if (this.F || !isFocusable()) {
            return false;
        }
        if (L()) {
            return super.requestFocus(i10, rect);
        }
        boolean requestFocus = this.f1598a.requestFocus(i10, rect);
        if (requestFocus) {
            k0(false);
        }
        return requestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.N = bundle;
    }

    public void setIconified(boolean z10) {
        if (z10) {
            R();
        } else {
            V();
        }
    }

    public void setIconifiedByDefault(boolean z10) {
        if (this.f1623z == z10) {
            return;
        }
        this.f1623z = z10;
        k0(z10);
        g0();
    }

    public void setImeOptions(int i10) {
        this.f1598a.setImeOptions(i10);
    }

    public void setInputType(int i10) {
        this.f1598a.setInputType(i10);
    }

    public void setMaxWidth(int i10) {
        this.G = i10;
        requestLayout();
    }

    public void setOnCloseListener(l lVar) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f1620w = onFocusChangeListener;
    }

    public void setOnQueryTextListener(m mVar) {
        this.f1619v = mVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f1622y = onClickListener;
    }

    public void setOnSuggestionListener(n nVar) {
        this.f1621x = nVar;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.D = charSequence;
        g0();
    }

    public void setQueryRefinementEnabled(boolean z10) {
        this.E = z10;
        a0.a aVar = this.B;
        if (aVar instanceof f1) {
            ((f1) aVar).x(z10 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.M = searchableInfo;
        if (searchableInfo != null) {
            h0();
            g0();
        }
        boolean K = K();
        this.H = K;
        if (K) {
            this.f1598a.setPrivateImeOptions("nm");
        }
        k0(L());
    }

    public void setSubmitButtonEnabled(boolean z10) {
        this.C = z10;
        k0(L());
    }

    public void setSuggestionsAdapter(a0.a aVar) {
        this.B = aVar;
        this.f1598a.setAdapter(aVar);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, f.a.K);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1608k = new Rect();
        this.f1609l = new Rect();
        this.f1610m = new int[2];
        this.f1611n = new int[2];
        this.O = new b();
        this.P = new c();
        this.Q = new WeakHashMap();
        f fVar = new f();
        this.R = fVar;
        this.S = new g();
        h hVar = new h();
        this.T = hVar;
        i iVar = new i();
        this.U = iVar;
        j jVar = new j();
        this.V = jVar;
        this.W = new a();
        k1 v10 = k1.v(context, attributeSet, f.j.f27680p2, i10, 0);
        androidx.core.view.k0.q0(this, context, f.j.f27680p2, attributeSet, v10.r(), i10, 0);
        LayoutInflater.from(context).inflate(v10.n(f.j.f27730z2, f.g.f27571t), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(f.f.J);
        this.f1598a = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f1599b = findViewById(f.f.F);
        View findViewById = findViewById(f.f.I);
        this.f1600c = findViewById;
        View findViewById2 = findViewById(f.f.P);
        this.f1601d = findViewById2;
        ImageView imageView = (ImageView) findViewById(f.f.D);
        this.f1602e = imageView;
        ImageView imageView2 = (ImageView) findViewById(f.f.G);
        this.f1603f = imageView2;
        ImageView imageView3 = (ImageView) findViewById(f.f.E);
        this.f1604g = imageView3;
        ImageView imageView4 = (ImageView) findViewById(f.f.K);
        this.f1605h = imageView4;
        ImageView imageView5 = (ImageView) findViewById(f.f.H);
        this.f1612o = imageView5;
        androidx.core.view.k0.w0(findViewById, v10.g(f.j.A2));
        androidx.core.view.k0.w0(findViewById2, v10.g(f.j.E2));
        imageView.setImageDrawable(v10.g(f.j.D2));
        imageView2.setImageDrawable(v10.g(f.j.f27720x2));
        imageView3.setImageDrawable(v10.g(f.j.f27705u2));
        imageView4.setImageDrawable(v10.g(f.j.G2));
        imageView5.setImageDrawable(v10.g(f.j.D2));
        this.f1613p = v10.g(f.j.C2);
        o1.a(imageView, getResources().getString(f.h.f27589p));
        this.f1614q = v10.n(f.j.F2, f.g.f27570s);
        this.f1615r = v10.n(f.j.f27710v2, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.W);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.S);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(v10.a(f.j.f27725y2, true));
        int f10 = v10.f(f.j.f27690r2, -1);
        if (f10 != -1) {
            setMaxWidth(f10);
        }
        this.f1618u = v10.p(f.j.f27715w2);
        this.D = v10.p(f.j.B2);
        int k10 = v10.k(f.j.f27700t2, -1);
        if (k10 != -1) {
            setImeOptions(k10);
        }
        int k11 = v10.k(f.j.f27695s2, -1);
        if (k11 != -1) {
            setInputType(k11);
        }
        setFocusable(v10.a(f.j.f27685q2, true));
        v10.w();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f1616s = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f1617t = intent2;
        intent2.addFlags(268435456);
        View findViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f1606i = findViewById3;
        if (findViewById3 != null) {
            findViewById3.addOnLayoutChangeListener(new e());
        }
        k0(this.f1623z);
        g0();
    }
}
