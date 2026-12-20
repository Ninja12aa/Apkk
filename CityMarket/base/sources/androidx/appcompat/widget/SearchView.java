package androidx.appcompat.widget;

import E0.L;
import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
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
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import com.medallia.digital.mobilesdk.W0;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p253q.C3158c;
import p253q.X;
import p253q.d0;
import p253q.f0;
import p253q.h0;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends androidx.appcompat.widget.b implements p221o.c {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final o f11293g0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final Rect f11294A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int[] f11295B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int[] f11296C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final ImageView f11297D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Drawable f11298E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final int f11299F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final int f11300G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Intent f11301H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final Intent f11302I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final CharSequence f11303J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public View.OnFocusChangeListener f11304K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public View.OnClickListener f11305L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f11306M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f11307N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public L0.a f11308O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f11309P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public CharSequence f11310Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public boolean f11311R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public boolean f11312S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f11313T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f11314U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public CharSequence f11315V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f11316W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f11317a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public SearchableInfo f11318b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Bundle f11319c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final b f11320d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final c f11321e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final WeakHashMap<String, Drawable.ConstantState> f11322f0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final SearchAutoComplete f11323p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final View f11324q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final View f11325r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final View f11326s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ImageView f11327t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ImageView f11328u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final ImageView f11329v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ImageView f11330w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final View f11331x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public q f11332y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Rect f11333z;

    public static class SearchAutoComplete extends C3158c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f11334e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SearchView f11335f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f11336g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final a f11337h;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                SearchAutoComplete searchAutoComplete = SearchAutoComplete.this;
                if (searchAutoComplete.f11336g) {
                    ((InputMethodManager) searchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchAutoComplete, 0);
                    searchAutoComplete.f11336g = false;
                }
            }
        }

        public SearchAutoComplete(Context context) {
            this(context, null);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, R.attr.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f11337h = new a();
            this.f11334e = getThreshold();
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

        public final void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                k.b(this, 1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            o oVar = SearchView.f11293g0;
            oVar.getClass();
            o.a();
            Method method = oVar.f11351c;
            if (method != null) {
                try {
                    method.invoke(this, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            return this.f11334e <= 0 || super.enoughToFilter();
        }

        @Override // p253q.C3158c, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f11336g) {
                a aVar = this.f11337h;
                removeCallbacks(aVar);
                post(aVar);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z10, int i10, Rect rect) {
            super.onFocusChanged(z10, i10, rect);
            SearchView searchView = this.f11335f;
            searchView.y(searchView.f11307N);
            searchView.post(searchView.f11320d0);
            if (searchView.f11323p.hasFocus()) {
                searchView.n();
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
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
                        this.f11335f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i10, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z10) {
            super.onWindowFocusChanged(z10);
            if (z10 && this.f11335f.hasFocus() && getVisibility() == 0) {
                this.f11336g = true;
                Context context = getContext();
                o oVar = SearchView.f11293g0;
                if (context.getResources().getConfiguration().orientation == 2) {
                    a();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z10) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            a aVar = this.f11337h;
            if (!z10) {
                this.f11336g = false;
                removeCallbacks(aVar);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f11336g = true;
                    return;
                }
                this.f11336g = false;
                removeCallbacks(aVar);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f11335f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i10) {
            super.setThreshold(i10);
            this.f11334e = i10;
        }
    }

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            SearchView searchView = SearchView.this;
            Editable text = searchView.f11323p.getText();
            searchView.f11315V = text;
            boolean zIsEmpty = TextUtils.isEmpty(text);
            searchView.x(!zIsEmpty);
            int i13 = 8;
            if (searchView.f11314U && !searchView.f11307N && zIsEmpty) {
                searchView.f11328u.setVisibility(8);
                i13 = 0;
            }
            searchView.f11330w.setVisibility(i13);
            searchView.t();
            searchView.w();
            charSequence.toString();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SearchView.this.u();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            L0.a aVar = SearchView.this.f11308O;
            if (aVar instanceof X) {
                aVar.a(null);
            }
        }
    }

    public class d implements View.OnFocusChangeListener {
        public d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z10) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f11304K;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z10);
            }
        }
    }

    public class e implements View.OnLayoutChangeListener {
        public e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            SearchView searchView = SearchView.this;
            View view2 = searchView.f11331x;
            if (view2.getWidth() > 1) {
                Resources resources = searchView.getContext().getResources();
                int paddingLeft = searchView.f11325r.getPaddingLeft();
                Rect rect = new Rect();
                boolean z10 = h0.f34779a;
                boolean z11 = searchView.getLayoutDirection() == 1;
                int dimensionPixelSize = searchView.f11306M ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) : 0;
                SearchAutoComplete searchAutoComplete = searchView.f11323p;
                searchAutoComplete.getDropDownBackground().getPadding(rect);
                searchAutoComplete.setDropDownHorizontalOffset(z11 ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
                searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
            }
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SearchView searchView = SearchView.this;
            ImageView imageView = searchView.f11327t;
            SearchAutoComplete searchAutoComplete = searchView.f11323p;
            if (view == imageView) {
                searchView.y(false);
                searchAutoComplete.requestFocus();
                searchAutoComplete.setImeVisibility(true);
                View.OnClickListener onClickListener = searchView.f11305L;
                if (onClickListener != null) {
                    onClickListener.onClick(searchView);
                    return;
                }
                return;
            }
            if (view == searchView.f11329v) {
                searchView.o();
                return;
            }
            if (view == searchView.f11328u) {
                searchView.s();
                return;
            }
            if (view != searchView.f11330w) {
                if (view == searchAutoComplete) {
                    searchView.n();
                    return;
                }
                return;
            }
            SearchableInfo searchableInfo = searchView.f11318b0;
            if (searchableInfo == null) {
                return;
            }
            try {
                if (!searchableInfo.getVoiceSearchLaunchWebSearch()) {
                    if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                        searchView.getContext().startActivity(searchView.m(searchView.f11302I, searchableInfo));
                    }
                } else {
                    Intent intent = new Intent(searchView.f11301H);
                    ComponentName searchActivity = searchableInfo.getSearchActivity();
                    intent.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
                    searchView.getContext().startActivity(intent);
                }
            } catch (ActivityNotFoundException unused) {
                Log.w("SearchView", "Could not find voice search activity");
            }
        }
    }

    public class g implements View.OnKeyListener {
        public g() {
        }

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f11318b0 == null) {
                return false;
            }
            SearchAutoComplete searchAutoComplete = searchView.f11323p;
            if (!searchAutoComplete.isPopupShowing() || searchAutoComplete.getListSelection() == -1) {
                if (TextUtils.getTrimmedLength(searchAutoComplete.getText()) == 0 || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i10 != 66) {
                    return false;
                }
                view.cancelLongPress();
                searchView.getContext().startActivity(searchView.l("android.intent.action.SEARCH", null, null, searchAutoComplete.getText().toString()));
                return true;
            }
            if (searchView.f11318b0 == null || searchView.f11308O == null || keyEvent.getAction() != 0 || !keyEvent.hasNoModifiers()) {
                return false;
            }
            if (i10 == 66 || i10 == 84 || i10 == 61) {
                searchView.p(searchAutoComplete.getListSelection());
            } else {
                if (i10 != 21 && i10 != 22) {
                    if (i10 != 19) {
                        return false;
                    }
                    searchAutoComplete.getListSelection();
                    return false;
                }
                searchAutoComplete.setSelection(i10 == 21 ? 0 : searchAutoComplete.length());
                searchAutoComplete.setListSelection(0);
                searchAutoComplete.clearListSelection();
                searchAutoComplete.a();
            }
            return true;
        }
    }

    public class h implements TextView.OnEditorActionListener {
        public h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            SearchView.this.s();
            return true;
        }
    }

    public class i implements AdapterView.OnItemClickListener {
        public i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.p(i10);
        }
    }

    public class j implements AdapterView.OnItemSelectedListener {
        public j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.q(i10);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public static class k {
        private k() {
        }

        public static void a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        public static void b(SearchAutoComplete searchAutoComplete, int i10) {
            searchAutoComplete.setInputMethodMode(i10);
        }
    }

    public interface l {
    }

    public interface m {
    }

    public interface n {
    }

    public static class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f11349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f11350b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Method f11351c;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        public o() {
            this.f11349a = null;
            this.f11350b = null;
            this.f11351c = null;
            a();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                this.f11349a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                this.f11350b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f11351c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        public static void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }
    }

    public static class p extends M0.a {
        public static final Parcelable.Creator<p> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f11352c;

        public class a implements Parcelable.ClassLoaderCreator<p> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new p(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final p createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new p(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new p[i10];
            }
        }

        public p(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f11352c = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        public p(Parcelable parcelable) {
            super(parcelable);
        }

        public final String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f11352c + "}";
        }

        @Override // M0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Boolean.valueOf(this.f11352c));
        }
    }

    public static class q extends TouchDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f11353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rect f11354b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Rect f11355c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Rect f11356d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f11357e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f11358f;

        public q(Rect rect, Rect rect2, View view) {
            super(rect, view);
            int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f11357e = scaledTouchSlop;
            Rect rect3 = new Rect();
            this.f11354b = rect3;
            Rect rect4 = new Rect();
            this.f11356d = rect4;
            Rect rect5 = new Rect();
            this.f11355c = rect5;
            rect3.set(rect);
            rect4.set(rect);
            int i10 = -scaledTouchSlop;
            rect4.inset(i10, i10);
            rect5.set(rect2);
            this.f11353a = view;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003e  */
        @Override // android.view.TouchDelegate
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z10;
            boolean z11;
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z12 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z11 = this.f11358f;
                    if (z11 && !this.f11356d.contains(x10, y10)) {
                        z12 = z11;
                        z10 = false;
                    }
                } else if (action != 3) {
                    z10 = true;
                    z12 = false;
                } else {
                    z11 = this.f11358f;
                    this.f11358f = false;
                }
                z12 = z11;
                z10 = true;
            } else if (this.f11354b.contains(x10, y10)) {
                this.f11358f = true;
                z10 = true;
            } else {
                z10 = true;
                z12 = false;
            }
            if (!z12) {
                return false;
            }
            Rect rect = this.f11355c;
            View view = this.f11353a;
            if (!z10 || rect.contains(x10, y10)) {
                motionEvent.setLocation(x10 - rect.left, y10 - rect.top);
            } else {
                motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
            }
            return view.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        f11293g0 = Build.VERSION.SDK_INT < 29 ? new o() : null;
    }

    public SearchView(@NonNull Context context) {
        this(context, null);
    }

    public SearchView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f11333z = new Rect();
        this.f11294A = new Rect();
        this.f11295B = new int[2];
        this.f11296C = new int[2];
        this.f11320d0 = new b();
        this.f11321e0 = new c();
        this.f11322f0 = new WeakHashMap<>();
        f fVar = new f();
        g gVar = new g();
        h hVar = new h();
        i iVar = new i();
        j jVar = new j();
        a aVar = new a();
        int[] iArr = p142j.a.f30508v;
        d0 d0VarG = d0.g(context, attributeSet, iArr, i10, 0);
        L.m(this, context, iArr, attributeSet, d0VarG.f34760b, i10);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArray = d0VarG.f34760b;
        layoutInflaterFrom.inflate(typedArray.getResourceId(19, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f11323p = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f11324q = findViewById(R.id.search_edit_frame);
        View viewFindViewById = findViewById(R.id.search_plate);
        this.f11325r = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.submit_area);
        this.f11326s = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.f11327t = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.f11328u = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.f11329v = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.f11330w = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.f11297D = imageView5;
        viewFindViewById.setBackground(d0VarG.b(20));
        viewFindViewById2.setBackground(d0VarG.b(25));
        imageView.setImageDrawable(d0VarG.b(23));
        imageView2.setImageDrawable(d0VarG.b(15));
        imageView3.setImageDrawable(d0VarG.b(12));
        imageView4.setImageDrawable(d0VarG.b(28));
        imageView5.setImageDrawable(d0VarG.b(23));
        this.f11298E = d0VarG.b(22);
        f0.a(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.f11299F = typedArray.getResourceId(26, R.layout.abc_search_dropdown_item_icons_2line);
        this.f11300G = typedArray.getResourceId(13, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(aVar);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(gVar);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(typedArray.getBoolean(18, true));
        int dimensionPixelSize = typedArray.getDimensionPixelSize(2, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.f11303J = typedArray.getText(14);
        this.f11310Q = typedArray.getText(21);
        int i11 = typedArray.getInt(6, -1);
        if (i11 != -1) {
            setImeOptions(i11);
        }
        int i12 = typedArray.getInt(5, -1);
        if (i12 != -1) {
            setInputType(i12);
        }
        setFocusable(typedArray.getBoolean(1, true));
        d0VarG.h();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f11301H = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f11302I = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f11331x = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new e());
        }
        y(this.f11306M);
        v();
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        SearchAutoComplete searchAutoComplete = this.f11323p;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // p221o.c
    public final void c() {
        if (this.f11316W) {
            return;
        }
        this.f11316W = true;
        SearchAutoComplete searchAutoComplete = this.f11323p;
        int imeOptions = searchAutoComplete.getImeOptions();
        this.f11317a0 = imeOptions;
        searchAutoComplete.setImeOptions(imeOptions | 33554432);
        searchAutoComplete.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.f11312S = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f11323p;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.f11312S = false;
    }

    @Override // p221o.c
    public final void e() {
        SearchAutoComplete searchAutoComplete = this.f11323p;
        searchAutoComplete.setText("");
        searchAutoComplete.setSelection(searchAutoComplete.length());
        this.f11315V = "";
        clearFocus();
        y(true);
        searchAutoComplete.setImeOptions(this.f11317a0);
        this.f11316W = false;
    }

    public int getImeOptions() {
        return this.f11323p.getImeOptions();
    }

    public int getInputType() {
        return this.f11323p.getInputType();
    }

    public int getMaxWidth() {
        return this.f11313T;
    }

    public CharSequence getQuery() {
        return this.f11323p.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f11310Q;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f11318b0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f11303J : getContext().getText(this.f11318b0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f11300G;
    }

    public int getSuggestionRowLayout() {
        return this.f11299F;
    }

    public L0.a getSuggestionsAdapter() {
        return this.f11308O;
    }

    public final Intent l(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f11315V);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f11319c0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.f11318b0.getSearchActivity());
        return intent;
    }

    public final Intent m(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f11319c0;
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

    public final void n() {
        int i10 = Build.VERSION.SDK_INT;
        SearchAutoComplete searchAutoComplete = this.f11323p;
        if (i10 >= 29) {
            k.a(searchAutoComplete);
            return;
        }
        o oVar = f11293g0;
        oVar.getClass();
        o.a();
        Method method = oVar.f11349a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, null);
            } catch (Exception unused) {
            }
        }
        oVar.getClass();
        o.a();
        Method method2 = oVar.f11350b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete, null);
            } catch (Exception unused2) {
            }
        }
    }

    public final void o() {
        SearchAutoComplete searchAutoComplete = this.f11323p;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.f11306M) {
            clearFocus();
            y(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f11320d0);
        post(this.f11321e0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.b, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            int[] iArr = this.f11295B;
            SearchAutoComplete searchAutoComplete = this.f11323p;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.f11296C;
            getLocationInWindow(iArr2);
            int i14 = iArr[1] - iArr2[1];
            int i15 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i15;
            int height = searchAutoComplete.getHeight() + i14;
            Rect rect = this.f11333z;
            rect.set(i15, i14, width, height);
            int i16 = rect.left;
            int i17 = rect.right;
            int i18 = i13 - i11;
            Rect rect2 = this.f11294A;
            rect2.set(i16, 0, i17, i18);
            q qVar = this.f11332y;
            if (qVar == null) {
                q qVar2 = new q(rect2, rect, searchAutoComplete);
                this.f11332y = qVar2;
                setTouchDelegate(qVar2);
            } else {
                qVar.f11354b.set(rect2);
                Rect rect3 = qVar.f11356d;
                rect3.set(rect2);
                int i19 = -qVar.f11357e;
                rect3.inset(i19, i19);
                qVar.f11355c.set(rect);
            }
        }
    }

    @Override // androidx.appcompat.widget.b, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        if (this.f11307N) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            int i13 = this.f11313T;
            size = i13 > 0 ? Math.min(i13, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f11313T;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i12 = this.f11313T) > 0) {
            size = Math.min(i12, size);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof p)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        p pVar = (p) parcelable;
        super.onRestoreInstanceState(pVar.f4648a);
        y(pVar.f11352c);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        p pVar = new p(super.onSaveInstanceState());
        pVar.f11352c = this.f11307N;
        return pVar;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        post(this.f11320d0);
    }

    public final void p(int i10) {
        int position;
        String strL;
        Cursor cursor = this.f11308O.f4521c;
        if (cursor != null && cursor.moveToPosition(i10)) {
            Intent intentL = null;
            try {
                int i11 = X.f34704y;
                String strL2 = X.l(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (strL2 == null) {
                    strL2 = this.f11318b0.getSuggestIntentAction();
                }
                if (strL2 == null) {
                    strL2 = "android.intent.action.SEARCH";
                }
                String strL3 = X.l(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (strL3 == null) {
                    strL3 = this.f11318b0.getSuggestIntentData();
                }
                if (strL3 != null && (strL = X.l(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    strL3 = strL3 + W0.f24417c + Uri.encode(strL);
                }
                intentL = l(strL2, strL3 == null ? null : Uri.parse(strL3), X.l(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), X.l(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e10) {
                try {
                    position = cursor.getPosition();
                } catch (RuntimeException unused) {
                    position = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e10);
            }
            if (intentL != null) {
                try {
                    getContext().startActivity(intentL);
                } catch (RuntimeException e11) {
                    Log.e("SearchView", "Failed launch activity: " + intentL, e11);
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.f11323p;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void q(int i10) {
        Editable text = this.f11323p.getText();
        Cursor cursor = this.f11308O.f4521c;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i10)) {
            setQuery(text);
            return;
        }
        String strC = this.f11308O.c(cursor);
        if (strC != null) {
            setQuery(strC);
        } else {
            setQuery(text);
        }
    }

    public final void r(CharSequence charSequence) {
        setQuery(charSequence);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i10, Rect rect) {
        if (this.f11312S || !isFocusable()) {
            return false;
        }
        if (this.f11307N) {
            return super.requestFocus(i10, rect);
        }
        boolean zRequestFocus = this.f11323p.requestFocus(i10, rect);
        if (zRequestFocus) {
            y(false);
        }
        return zRequestFocus;
    }

    public final void s() {
        SearchAutoComplete searchAutoComplete = this.f11323p;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.f11318b0 != null) {
            getContext().startActivity(l("android.intent.action.SEARCH", null, null, text.toString()));
        }
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public void setAppSearchData(Bundle bundle) {
        this.f11319c0 = bundle;
    }

    public void setIconified(boolean z10) {
        if (z10) {
            o();
            return;
        }
        y(false);
        SearchAutoComplete searchAutoComplete = this.f11323p;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f11305L;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z10) {
        if (this.f11306M == z10) {
            return;
        }
        this.f11306M = z10;
        y(z10);
        v();
    }

    public void setImeOptions(int i10) {
        this.f11323p.setImeOptions(i10);
    }

    public void setInputType(int i10) {
        this.f11323p.setInputType(i10);
    }

    public void setMaxWidth(int i10) {
        this.f11313T = i10;
        requestLayout();
    }

    public void setOnCloseListener(l lVar) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f11304K = onFocusChangeListener;
    }

    public void setOnQueryTextListener(m mVar) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f11305L = onClickListener;
    }

    public void setOnSuggestionListener(n nVar) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f11310Q = charSequence;
        v();
    }

    public void setQueryRefinementEnabled(boolean z10) {
        this.f11311R = z10;
        L0.a aVar = this.f11308O;
        if (aVar instanceof X) {
            ((X) aVar).f34710q = z10 ? 2 : 1;
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f11318b0 = searchableInfo;
        Intent intent = null;
        SearchAutoComplete searchAutoComplete = this.f11323p;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.f11318b0.getImeOptions());
            int inputType = this.f11318b0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.f11318b0.getSuggestAuthority() != null) {
                    inputType |= 589824;
                }
            }
            searchAutoComplete.setInputType(inputType);
            L0.a aVar = this.f11308O;
            if (aVar != null) {
                aVar.a(null);
            }
            if (this.f11318b0.getSuggestAuthority() != null) {
                X x10 = new X(getContext(), this, this.f11318b0, this.f11322f0);
                this.f11308O = x10;
                searchAutoComplete.setAdapter(x10);
                ((X) this.f11308O).f34710q = this.f11311R ? 2 : 1;
            }
            v();
        }
        SearchableInfo searchableInfo2 = this.f11318b0;
        boolean z10 = false;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.f11318b0.getVoiceSearchLaunchWebSearch()) {
                intent = this.f11301H;
            } else if (this.f11318b0.getVoiceSearchLaunchRecognizer()) {
                intent = this.f11302I;
            }
            if (intent != null) {
                z10 = getContext().getPackageManager().resolveActivity(intent, 65536) != null;
            }
        }
        this.f11314U = z10;
        if (z10) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        y(this.f11307N);
    }

    public void setSubmitButtonEnabled(boolean z10) {
        this.f11309P = z10;
        y(this.f11307N);
    }

    public void setSuggestionsAdapter(L0.a aVar) {
        this.f11308O = aVar;
        this.f11323p.setAdapter(aVar);
    }

    public final void t() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f11323p.getText());
        int i10 = (!zIsEmpty || (this.f11306M && !this.f11316W)) ? 0 : 8;
        ImageView imageView = this.f11329v;
        imageView.setVisibility(i10);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public final void u() {
        int[] iArr = this.f11323p.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f11325r.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f11326s.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void v() {
        Drawable drawable;
        CharSequence queryHint = getQueryHint();
        CharSequence charSequence = queryHint;
        if (queryHint == null) {
            charSequence = "";
        }
        boolean z10 = this.f11306M;
        SearchAutoComplete searchAutoComplete = this.f11323p;
        CharSequence charSequence2 = charSequence;
        if (z10 && (drawable = this.f11298E) != null) {
            charSequence2 = charSequence;
            int textSize = (int) (((double) searchAutoComplete.getTextSize()) * 1.25d);
            drawable.setBounds(0, 0, textSize, textSize);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
            spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
            spannableStringBuilder.append(charSequence);
            charSequence2 = spannableStringBuilder;
        }
        charSequence2 = charSequence;
        searchAutoComplete.setHint(charSequence2);
    }

    public final void w() {
        this.f11326s.setVisibility(((this.f11309P || this.f11314U) && !this.f11307N && (this.f11328u.getVisibility() == 0 || this.f11330w.getVisibility() == 0)) ? 0 : 8);
    }

    public final void x(boolean z10) {
        boolean z11 = this.f11309P;
        this.f11328u.setVisibility((!z11 || !(z11 || this.f11314U) || this.f11307N || !hasFocus() || (!z10 && this.f11314U)) ? 8 : 0);
    }

    public final void y(boolean z10) {
        this.f11307N = z10;
        int i10 = 8;
        int i11 = z10 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f11323p.getText());
        this.f11327t.setVisibility(i11);
        x(!zIsEmpty);
        this.f11324q.setVisibility(z10 ? 8 : 0);
        ImageView imageView = this.f11297D;
        imageView.setVisibility((imageView.getDrawable() == null || this.f11306M) ? 8 : 0);
        t();
        if (this.f11314U && !this.f11307N && zIsEmpty) {
            this.f11328u.setVisibility(8);
            i10 = 0;
        }
        this.f11330w.setVisibility(i10);
        w();
    }
}
