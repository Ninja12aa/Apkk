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
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements CollapsibleActionView {

    /* renamed from: t0, reason: collision with root package name */
    static final l f1297t0;
    private final View A;
    private m B;
    private Rect C;
    private Rect D;
    private int[] E;
    private int[] F;
    private final ImageView G;
    private final Drawable H;
    private final int I;
    private final int J;
    private final Intent K;
    private final Intent L;
    private final CharSequence M;
    private OnQueryTextListener N;
    private OnCloseListener O;
    View.OnFocusChangeListener P;
    private OnSuggestionListener Q;
    private View.OnClickListener R;
    private boolean S;
    private boolean T;
    androidx.cursoradapter.widget.a U;
    private boolean V;
    private CharSequence W;

    /* renamed from: a0, reason: collision with root package name */
    private boolean f1298a0;

    /* renamed from: b0, reason: collision with root package name */
    private boolean f1299b0;

    /* renamed from: c0, reason: collision with root package name */
    private int f1300c0;

    /* renamed from: d0, reason: collision with root package name */
    private boolean f1301d0;

    /* renamed from: e0, reason: collision with root package name */
    private CharSequence f1302e0;

    /* renamed from: f0, reason: collision with root package name */
    private CharSequence f1303f0;

    /* renamed from: g0, reason: collision with root package name */
    private boolean f1304g0;

    /* renamed from: h0, reason: collision with root package name */
    private int f1305h0;

    /* renamed from: i0, reason: collision with root package name */
    SearchableInfo f1306i0;

    /* renamed from: j0, reason: collision with root package name */
    private Bundle f1307j0;

    /* renamed from: k0, reason: collision with root package name */
    private final Runnable f1308k0;

    /* renamed from: l0, reason: collision with root package name */
    private Runnable f1309l0;

    /* renamed from: m0, reason: collision with root package name */
    private final WeakHashMap f1310m0;

    /* renamed from: n0, reason: collision with root package name */
    private final View.OnClickListener f1311n0;

    /* renamed from: o0, reason: collision with root package name */
    View.OnKeyListener f1312o0;

    /* renamed from: p0, reason: collision with root package name */
    private final TextView.OnEditorActionListener f1313p0;

    /* renamed from: q0, reason: collision with root package name */
    private final AdapterView.OnItemClickListener f1314q0;

    /* renamed from: r0, reason: collision with root package name */
    private final AdapterView.OnItemSelectedListener f1315r0;

    /* renamed from: s, reason: collision with root package name */
    final SearchAutoComplete f1316s;

    /* renamed from: s0, reason: collision with root package name */
    private TextWatcher f1317s0;

    /* renamed from: t, reason: collision with root package name */
    private final View f1318t;

    /* renamed from: u, reason: collision with root package name */
    private final View f1319u;

    /* renamed from: v, reason: collision with root package name */
    private final View f1320v;

    /* renamed from: w, reason: collision with root package name */
    final ImageView f1321w;

    /* renamed from: x, reason: collision with root package name */
    final ImageView f1322x;

    /* renamed from: y, reason: collision with root package name */
    final ImageView f1323y;

    /* renamed from: z, reason: collision with root package name */
    final ImageView f1324z;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnCloseListener {
        boolean onClose();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnQueryTextListener {
        boolean onQueryTextChange(String str);

        boolean onQueryTextSubmit(String str);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnSuggestionListener {
        boolean a(int i6);

        boolean b(int i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: f, reason: collision with root package name */
        boolean f1325f;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f1325f + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeValue(Boolean.valueOf(this.f1325f));
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1325f = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @RestrictTo
    /* loaded from: classes.dex */
    public static class SearchAutoComplete extends androidx.appcompat.widget.c {

        /* renamed from: h, reason: collision with root package name */
        private int f1326h;

        /* renamed from: i, reason: collision with root package name */
        private SearchView f1327i;

        /* renamed from: j, reason: collision with root package name */
        private boolean f1328j;

        /* renamed from: k, reason: collision with root package name */
        final Runnable f1329k;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.d();
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, c.a.f5436m);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i6 = configuration.screenWidthDp;
            int i7 = configuration.screenHeightDp;
            if (i6 >= 960 && i7 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i6 < 600) {
                if (i6 < 640 || i7 < 480) {
                    return 160;
                }
                return 192;
            }
            return 192;
        }

        void b() {
            if (Build.VERSION.SDK_INT >= 29) {
                k.b(this, 1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            SearchView.f1297t0.c(this);
        }

        boolean c() {
            if (TextUtils.getTrimmedLength(getText()) == 0) {
                return true;
            }
            return false;
        }

        void d() {
            if (this.f1328j) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f1328j = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            if (this.f1326h > 0 && !super.enoughToFilter()) {
                return false;
            }
            return true;
        }

        @Override // androidx.appcompat.widget.c, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f1328j) {
                removeCallbacks(this.f1329k);
                post(this.f1329k);
            }
            return onCreateInputConnection;
        }

        @Override // android.view.View
        protected void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        protected void onFocusChanged(boolean z6, int i6, Rect rect) {
            super.onFocusChanged(z6, i6, rect);
            this.f1327i.X();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i6, KeyEvent keyEvent) {
            if (i6 == 4) {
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
                        this.f1327i.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i6, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z6) {
            super.onWindowFocusChanged(z6);
            if (z6 && this.f1327i.hasFocus() && getVisibility() == 0) {
                this.f1328j = true;
                if (SearchView.K(getContext())) {
                    b();
                }
            }
        }

        void setImeVisibility(boolean z6) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z6) {
                this.f1328j = false;
                removeCallbacks(this.f1329k);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (inputMethodManager.isActive(this)) {
                    this.f1328j = false;
                    removeCallbacks(this.f1329k);
                    inputMethodManager.showSoftInput(this, 0);
                    return;
                }
                this.f1328j = true;
            }
        }

        void setSearchView(SearchView searchView) {
            this.f1327i = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i6) {
            super.setThreshold(i6);
            this.f1326h = i6;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i6) {
            super(context, attributeSet, i6);
            this.f1329k = new a();
            this.f1326h = getThreshold();
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        protected void replaceText(CharSequence charSequence) {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.d0();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            androidx.cursoradapter.widget.a aVar = SearchView.this.U;
            if (aVar instanceof k0) {
                aVar.a(null);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class d implements View.OnFocusChangeListener {
        d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z6) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.P;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z6);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class e implements View.OnLayoutChangeListener {
        e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
            SearchView.this.z();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f1321w) {
                searchView.T();
                return;
            }
            if (view == searchView.f1323y) {
                searchView.P();
                return;
            }
            if (view == searchView.f1322x) {
                searchView.U();
            } else if (view == searchView.f1324z) {
                searchView.Y();
            } else if (view == searchView.f1316s) {
                searchView.F();
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class g implements View.OnKeyListener {
        g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i6, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f1306i0 == null) {
                return false;
            }
            if (searchView.f1316s.isPopupShowing() && SearchView.this.f1316s.getListSelection() != -1) {
                return SearchView.this.V(view, i6, keyEvent);
            }
            if (SearchView.this.f1316s.c() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i6 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.N(0, null, searchView2.f1316s.getText().toString());
            return true;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class h implements TextView.OnEditorActionListener {
        h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
            SearchView.this.U();
            return true;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class i implements AdapterView.OnItemClickListener {
        i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i6, long j6) {
            SearchView.this.Q(i6, 0, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class k {
        @DoNotInline
        static void a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        @DoNotInline
        static void b(SearchAutoComplete searchAutoComplete, int i6) {
            searchAutoComplete.setInputMethodMode(i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class l {

        /* renamed from: a, reason: collision with root package name */
        private Method f1341a;

        /* renamed from: b, reason: collision with root package name */
        private Method f1342b;

        /* renamed from: c, reason: collision with root package name */
        private Method f1343c;

        l() {
            this.f1341a = null;
            this.f1342b = null;
            this.f1343c = null;
            d();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                this.f1341a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                this.f1342b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f1343c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        private static void d() {
            if (Build.VERSION.SDK_INT < 29) {
            } else {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        void a(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f1342b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        void b(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f1341a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        void c(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f1343c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class m extends TouchDelegate {

        /* renamed from: a, reason: collision with root package name */
        private final View f1344a;

        /* renamed from: b, reason: collision with root package name */
        private final Rect f1345b;

        /* renamed from: c, reason: collision with root package name */
        private final Rect f1346c;

        /* renamed from: d, reason: collision with root package name */
        private final Rect f1347d;

        /* renamed from: e, reason: collision with root package name */
        private final int f1348e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f1349f;

        public m(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f1348e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f1345b = new Rect();
            this.f1347d = new Rect();
            this.f1346c = new Rect();
            a(rect, rect2);
            this.f1344a = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.f1345b.set(rect);
            this.f1347d.set(rect);
            Rect rect3 = this.f1347d;
            int i6 = this.f1348e;
            rect3.inset(-i6, -i6);
            this.f1346c.set(rect2);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z6;
            boolean z7;
            int x6 = (int) motionEvent.getX();
            int y6 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z8 = true;
            if (action != 0) {
                if (action != 1 && action != 2) {
                    if (action == 3) {
                        z7 = this.f1349f;
                        this.f1349f = false;
                    }
                    z6 = true;
                    z8 = false;
                } else {
                    z7 = this.f1349f;
                    if (z7 && !this.f1347d.contains(x6, y6)) {
                        z8 = z7;
                        z6 = false;
                    }
                }
                z8 = z7;
                z6 = true;
            } else {
                if (this.f1345b.contains(x6, y6)) {
                    this.f1349f = true;
                    z6 = true;
                }
                z6 = true;
                z8 = false;
            }
            if (!z8) {
                return false;
            }
            if (z6 && !this.f1346c.contains(x6, y6)) {
                motionEvent.setLocation(this.f1344a.getWidth() / 2, this.f1344a.getHeight() / 2);
            } else {
                Rect rect = this.f1346c;
                motionEvent.setLocation(x6 - rect.left, y6 - rect.top);
            }
            return this.f1344a.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        l lVar;
        if (Build.VERSION.SDK_INT < 29) {
            lVar = new l();
        } else {
            lVar = null;
        }
        f1297t0 = lVar;
    }

    public SearchView(@NonNull Context context) {
        this(context, null);
    }

    private Intent A(String str, Uri uri, String str2, String str3, int i6, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f1303f0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f1307j0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i6 != 0) {
            intent.putExtra("action_key", i6);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f1306i0.getSearchActivity());
        return intent;
    }

    private Intent B(Cursor cursor, int i6, String str) {
        int i7;
        Uri parse;
        String n6;
        try {
            String n7 = k0.n(cursor, "suggest_intent_action");
            if (n7 == null) {
                n7 = this.f1306i0.getSuggestIntentAction();
            }
            if (n7 == null) {
                n7 = "android.intent.action.SEARCH";
            }
            String str2 = n7;
            String n8 = k0.n(cursor, "suggest_intent_data");
            if (n8 == null) {
                n8 = this.f1306i0.getSuggestIntentData();
            }
            if (n8 != null && (n6 = k0.n(cursor, "suggest_intent_data_id")) != null) {
                n8 = n8 + "/" + Uri.encode(n6);
            }
            if (n8 == null) {
                parse = null;
            } else {
                parse = Uri.parse(n8);
            }
            return A(str2, parse, k0.n(cursor, "suggest_intent_extra_data"), k0.n(cursor, "suggest_intent_query"), i6, str);
        } catch (RuntimeException e6) {
            try {
                i7 = cursor.getPosition();
            } catch (RuntimeException unused) {
                i7 = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + i7 + " returned exception.", e6);
            return null;
        }
    }

    private Intent C(Intent intent, SearchableInfo searchableInfo) {
        String str;
        String str2;
        String str3;
        int i6;
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f1307j0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        if (searchableInfo.getVoiceLanguageModeId() != 0) {
            str = resources.getString(searchableInfo.getVoiceLanguageModeId());
        } else {
            str = "free_form";
        }
        String str4 = null;
        if (searchableInfo.getVoicePromptTextId() != 0) {
            str2 = resources.getString(searchableInfo.getVoicePromptTextId());
        } else {
            str2 = null;
        }
        if (searchableInfo.getVoiceLanguageId() != 0) {
            str3 = resources.getString(searchableInfo.getVoiceLanguageId());
        } else {
            str3 = null;
        }
        if (searchableInfo.getVoiceMaxResults() != 0) {
            i6 = searchableInfo.getVoiceMaxResults();
        } else {
            i6 = 1;
        }
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", str);
        intent3.putExtra("android.speech.extra.PROMPT", str2);
        intent3.putExtra("android.speech.extra.LANGUAGE", str3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", i6);
        if (searchActivity != null) {
            str4 = searchActivity.flattenToShortString();
        }
        intent3.putExtra("calling_package", str4);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    private Intent D(Intent intent, SearchableInfo searchableInfo) {
        String flattenToShortString;
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        if (searchActivity == null) {
            flattenToShortString = null;
        } else {
            flattenToShortString = searchActivity.flattenToShortString();
        }
        intent2.putExtra("calling_package", flattenToShortString);
        return intent2;
    }

    private void E() {
        this.f1316s.dismissDropDown();
    }

    private void G(View view, Rect rect) {
        view.getLocationInWindow(this.E);
        getLocationInWindow(this.F);
        int[] iArr = this.E;
        int i6 = iArr[1];
        int[] iArr2 = this.F;
        int i7 = i6 - iArr2[1];
        int i8 = iArr[0] - iArr2[0];
        rect.set(i8, i7, view.getWidth() + i8, view.getHeight() + i7);
    }

    private CharSequence H(CharSequence charSequence) {
        if (this.S && this.H != null) {
            int textSize = (int) (this.f1316s.getTextSize() * 1.25d);
            this.H.setBounds(0, 0, textSize, textSize);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
            spannableStringBuilder.setSpan(new ImageSpan(this.H), 1, 2, 33);
            spannableStringBuilder.append(charSequence);
            return spannableStringBuilder;
        }
        return charSequence;
    }

    private boolean I() {
        Intent intent;
        SearchableInfo searchableInfo = this.f1306i0;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            if (this.f1306i0.getVoiceSearchLaunchWebSearch()) {
                intent = this.K;
            } else if (this.f1306i0.getVoiceSearchLaunchRecognizer()) {
                intent = this.L;
            } else {
                intent = null;
            }
            if (intent != null && getContext().getPackageManager().resolveActivity(intent, 65536) != null) {
                return true;
            }
        }
        return false;
    }

    static boolean K(Context context) {
        if (context.getResources().getConfiguration().orientation == 2) {
            return true;
        }
        return false;
    }

    private boolean L() {
        if ((this.V || this.f1301d0) && !J()) {
            return true;
        }
        return false;
    }

    private void M(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e6) {
            Log.e("SearchView", "Failed launch activity: " + intent, e6);
        }
    }

    private boolean O(int i6, int i7, String str) {
        Cursor b7 = this.U.b();
        if (b7 != null && b7.moveToPosition(i6)) {
            M(B(b7, i7, str));
            return true;
        }
        return false;
    }

    private void Z() {
        post(this.f1308k0);
    }

    private void a0(int i6) {
        Editable text = this.f1316s.getText();
        Cursor b7 = this.U.b();
        if (b7 == null) {
            return;
        }
        if (b7.moveToPosition(i6)) {
            CharSequence convertToString = this.U.convertToString(b7);
            if (convertToString != null) {
                setQuery(convertToString);
                return;
            } else {
                setQuery(text);
                return;
            }
        }
        setQuery(text);
    }

    private void c0() {
        boolean z6;
        int[] iArr;
        boolean isEmpty = TextUtils.isEmpty(this.f1316s.getText());
        int i6 = 0;
        if (isEmpty && (!this.S || this.f1304g0)) {
            z6 = false;
        } else {
            z6 = true;
        }
        ImageView imageView = this.f1323y;
        if (!z6) {
            i6 = 8;
        }
        imageView.setVisibility(i6);
        Drawable drawable = this.f1323y.getDrawable();
        if (drawable != null) {
            if (!isEmpty) {
                iArr = ViewGroup.ENABLED_STATE_SET;
            } else {
                iArr = ViewGroup.EMPTY_STATE_SET;
            }
            drawable.setState(iArr);
        }
    }

    private void e0() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f1316s;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(H(queryHint));
    }

    private void f0() {
        this.f1316s.setThreshold(this.f1306i0.getSuggestThreshold());
        this.f1316s.setImeOptions(this.f1306i0.getImeOptions());
        int inputType = this.f1306i0.getInputType();
        int i6 = 1;
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f1306i0.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.f1316s.setInputType(inputType);
        androidx.cursoradapter.widget.a aVar = this.U;
        if (aVar != null) {
            aVar.a(null);
        }
        if (this.f1306i0.getSuggestAuthority() != null) {
            k0 k0Var = new k0(getContext(), this, this.f1306i0, this.f1310m0);
            this.U = k0Var;
            this.f1316s.setAdapter(k0Var);
            k0 k0Var2 = (k0) this.U;
            if (this.f1298a0) {
                i6 = 2;
            }
            k0Var2.w(i6);
        }
    }

    private void g0() {
        int i6;
        if (L() && (this.f1322x.getVisibility() == 0 || this.f1324z.getVisibility() == 0)) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        this.f1320v.setVisibility(i6);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(c.d.f5463e);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(c.d.f5464f);
    }

    private void h0(boolean z6) {
        int i6;
        if (this.V && L() && hasFocus() && (z6 || !this.f1301d0)) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        this.f1322x.setVisibility(i6);
    }

    private void i0(boolean z6) {
        int i6;
        int i7;
        this.T = z6;
        int i8 = 8;
        if (z6) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        boolean isEmpty = TextUtils.isEmpty(this.f1316s.getText());
        this.f1321w.setVisibility(i6);
        h0(!isEmpty);
        View view = this.f1318t;
        if (z6) {
            i7 = 8;
        } else {
            i7 = 0;
        }
        view.setVisibility(i7);
        if (this.G.getDrawable() != null && !this.S) {
            i8 = 0;
        }
        this.G.setVisibility(i8);
        c0();
        j0(isEmpty);
        g0();
    }

    private void j0(boolean z6) {
        int i6 = 8;
        if (this.f1301d0 && !J() && z6) {
            this.f1322x.setVisibility(8);
            i6 = 0;
        }
        this.f1324z.setVisibility(i6);
    }

    private void setQuery(CharSequence charSequence) {
        int length;
        this.f1316s.setText(charSequence);
        SearchAutoComplete searchAutoComplete = this.f1316s;
        if (TextUtils.isEmpty(charSequence)) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        searchAutoComplete.setSelection(length);
    }

    void F() {
        if (Build.VERSION.SDK_INT >= 29) {
            k.a(this.f1316s);
            return;
        }
        l lVar = f1297t0;
        lVar.b(this.f1316s);
        lVar.a(this.f1316s);
    }

    public boolean J() {
        return this.T;
    }

    void N(int i6, String str, String str2) {
        getContext().startActivity(A("android.intent.action.SEARCH", null, null, str2, i6, str));
    }

    void P() {
        if (TextUtils.isEmpty(this.f1316s.getText())) {
            if (this.S) {
                OnCloseListener onCloseListener = this.O;
                if (onCloseListener == null || !onCloseListener.onClose()) {
                    clearFocus();
                    i0(true);
                    return;
                }
                return;
            }
            return;
        }
        this.f1316s.setText("");
        this.f1316s.requestFocus();
        this.f1316s.setImeVisibility(true);
    }

    boolean Q(int i6, int i7, String str) {
        OnSuggestionListener onSuggestionListener = this.Q;
        if (onSuggestionListener != null && onSuggestionListener.b(i6)) {
            return false;
        }
        O(i6, 0, null);
        this.f1316s.setImeVisibility(false);
        E();
        return true;
    }

    boolean R(int i6) {
        OnSuggestionListener onSuggestionListener = this.Q;
        if (onSuggestionListener != null && onSuggestionListener.a(i6)) {
            return false;
        }
        a0(i6);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void S(CharSequence charSequence) {
        setQuery(charSequence);
    }

    void T() {
        i0(false);
        this.f1316s.requestFocus();
        this.f1316s.setImeVisibility(true);
        View.OnClickListener onClickListener = this.R;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    void U() {
        Editable text = this.f1316s.getText();
        if (text != null && TextUtils.getTrimmedLength(text) > 0) {
            OnQueryTextListener onQueryTextListener = this.N;
            if (onQueryTextListener == null || !onQueryTextListener.onQueryTextSubmit(text.toString())) {
                if (this.f1306i0 != null) {
                    N(0, null, text.toString());
                }
                this.f1316s.setImeVisibility(false);
                E();
            }
        }
    }

    boolean V(View view, int i6, KeyEvent keyEvent) {
        int length;
        if (this.f1306i0 != null && this.U != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i6 != 66 && i6 != 84 && i6 != 61) {
                if (i6 != 21 && i6 != 22) {
                    if (i6 == 19) {
                        this.f1316s.getListSelection();
                        return false;
                    }
                } else {
                    if (i6 == 21) {
                        length = 0;
                    } else {
                        length = this.f1316s.length();
                    }
                    this.f1316s.setSelection(length);
                    this.f1316s.setListSelection(0);
                    this.f1316s.clearListSelection();
                    this.f1316s.b();
                    return true;
                }
            } else {
                return Q(this.f1316s.getListSelection(), 0, null);
            }
        }
        return false;
    }

    void W(CharSequence charSequence) {
        Editable text = this.f1316s.getText();
        this.f1303f0 = text;
        boolean isEmpty = TextUtils.isEmpty(text);
        h0(!isEmpty);
        j0(isEmpty);
        c0();
        g0();
        if (this.N != null && !TextUtils.equals(charSequence, this.f1302e0)) {
            this.N.onQueryTextChange(charSequence.toString());
        }
        this.f1302e0 = charSequence.toString();
    }

    void X() {
        i0(J());
        Z();
        if (this.f1316s.hasFocus()) {
            F();
        }
    }

    void Y() {
        SearchableInfo searchableInfo = this.f1306i0;
        if (searchableInfo != null) {
            try {
                if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                    getContext().startActivity(D(this.K, searchableInfo));
                } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                    getContext().startActivity(C(this.L, searchableInfo));
                }
            } catch (ActivityNotFoundException unused) {
                Log.w("SearchView", "Could not find voice search activity");
            }
        }
    }

    public void b0(CharSequence charSequence, boolean z6) {
        this.f1316s.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f1316s;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f1303f0 = charSequence;
        }
        if (z6 && !TextUtils.isEmpty(charSequence)) {
            U();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f1299b0 = true;
        super.clearFocus();
        this.f1316s.clearFocus();
        this.f1316s.setImeVisibility(false);
        this.f1299b0 = false;
    }

    void d0() {
        int[] iArr;
        if (this.f1316s.hasFocus()) {
            iArr = ViewGroup.FOCUSED_STATE_SET;
        } else {
            iArr = ViewGroup.EMPTY_STATE_SET;
        }
        Drawable background = this.f1319u.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f1320v.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public int getImeOptions() {
        return this.f1316s.getImeOptions();
    }

    public int getInputType() {
        return this.f1316s.getInputType();
    }

    public int getMaxWidth() {
        return this.f1300c0;
    }

    public CharSequence getQuery() {
        return this.f1316s.getText();
    }

    @Nullable
    public CharSequence getQueryHint() {
        CharSequence charSequence = this.W;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f1306i0;
        if (searchableInfo != null && searchableInfo.getHintId() != 0) {
            return getContext().getText(this.f1306i0.getHintId());
        }
        return this.M;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSuggestionCommitIconResId() {
        return this.J;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSuggestionRowLayout() {
        return this.I;
    }

    public androidx.cursoradapter.widget.a getSuggestionsAdapter() {
        return this.U;
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    public void onActionViewCollapsed() {
        b0("", false);
        clearFocus();
        i0(true);
        this.f1316s.setImeOptions(this.f1305h0);
        this.f1304g0 = false;
    }

    @Override // androidx.appcompat.view.CollapsibleActionView
    public void onActionViewExpanded() {
        if (this.f1304g0) {
            return;
        }
        this.f1304g0 = true;
        int imeOptions = this.f1316s.getImeOptions();
        this.f1305h0 = imeOptions;
        this.f1316s.setImeOptions(imeOptions | 33554432);
        this.f1316s.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f1308k0);
        post(this.f1309l0);
        super.onDetachedFromWindow();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        super.onLayout(z6, i6, i7, i8, i9);
        if (z6) {
            G(this.f1316s, this.C);
            Rect rect = this.D;
            Rect rect2 = this.C;
            rect.set(rect2.left, 0, rect2.right, i9 - i7);
            m mVar = this.B;
            if (mVar == null) {
                m mVar2 = new m(this.D, this.C, this.f1316s);
                this.B = mVar2;
                setTouchDelegate(mVar2);
                return;
            }
            mVar.a(this.D, this.C);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i6, int i7) {
        int i8;
        if (J()) {
            super.onMeasure(i6, i7);
            return;
        }
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode == 1073741824 && (i8 = this.f1300c0) > 0) {
                    size = Math.min(i8, size);
                }
            } else {
                size = this.f1300c0;
                if (size <= 0) {
                    size = getPreferredWidth();
                }
            }
        } else {
            int i9 = this.f1300c0;
            size = i9 > 0 ? Math.min(i9, size) : Math.min(getPreferredWidth(), size);
        }
        int mode2 = View.MeasureSpec.getMode(i7);
        int size2 = View.MeasureSpec.getSize(i7);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 0) {
                size2 = getPreferredHeight();
            }
        } else {
            size2 = Math.min(getPreferredHeight(), size2);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        i0(savedState.f1325f);
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f1325f = J();
        return savedState;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z6) {
        super.onWindowFocusChanged(z6);
        Z();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i6, Rect rect) {
        if (this.f1299b0 || !isFocusable()) {
            return false;
        }
        if (!J()) {
            boolean requestFocus = this.f1316s.requestFocus(i6, rect);
            if (requestFocus) {
                i0(false);
            }
            return requestFocus;
        }
        return super.requestFocus(i6, rect);
    }

    @RestrictTo
    public void setAppSearchData(Bundle bundle) {
        this.f1307j0 = bundle;
    }

    public void setIconified(boolean z6) {
        if (z6) {
            P();
        } else {
            T();
        }
    }

    public void setIconifiedByDefault(boolean z6) {
        if (this.S == z6) {
            return;
        }
        this.S = z6;
        i0(z6);
        e0();
    }

    public void setImeOptions(int i6) {
        this.f1316s.setImeOptions(i6);
    }

    public void setInputType(int i6) {
        this.f1316s.setInputType(i6);
    }

    public void setMaxWidth(int i6) {
        this.f1300c0 = i6;
        requestLayout();
    }

    public void setOnCloseListener(OnCloseListener onCloseListener) {
        this.O = onCloseListener;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.P = onFocusChangeListener;
    }

    public void setOnQueryTextListener(OnQueryTextListener onQueryTextListener) {
        this.N = onQueryTextListener;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.R = onClickListener;
    }

    public void setOnSuggestionListener(OnSuggestionListener onSuggestionListener) {
        this.Q = onSuggestionListener;
    }

    public void setQueryHint(@Nullable CharSequence charSequence) {
        this.W = charSequence;
        e0();
    }

    public void setQueryRefinementEnabled(boolean z6) {
        int i6;
        this.f1298a0 = z6;
        androidx.cursoradapter.widget.a aVar = this.U;
        if (aVar instanceof k0) {
            k0 k0Var = (k0) aVar;
            if (z6) {
                i6 = 2;
            } else {
                i6 = 1;
            }
            k0Var.w(i6);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f1306i0 = searchableInfo;
        if (searchableInfo != null) {
            f0();
            e0();
        }
        boolean I = I();
        this.f1301d0 = I;
        if (I) {
            this.f1316s.setPrivateImeOptions("nm");
        }
        i0(J());
    }

    public void setSubmitButtonEnabled(boolean z6) {
        this.V = z6;
        i0(J());
    }

    public void setSuggestionsAdapter(androidx.cursoradapter.widget.a aVar) {
        this.U = aVar;
        this.f1316s.setAdapter(aVar);
    }

    void z() {
        int i6;
        int i7;
        if (this.A.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f1319u.getPaddingLeft();
            Rect rect = new Rect();
            boolean b7 = a1.b(this);
            if (this.S) {
                i6 = resources.getDimensionPixelSize(c.d.f5461c) + resources.getDimensionPixelSize(c.d.f5462d);
            } else {
                i6 = 0;
            }
            this.f1316s.getDropDownBackground().getPadding(rect);
            if (b7) {
                i7 = -rect.left;
            } else {
                i7 = paddingLeft - (rect.left + i6);
            }
            this.f1316s.setDropDownHorizontalOffset(i7);
            this.f1316s.setDropDownWidth((((this.A.getWidth() + rect.left) + rect.right) + i6) - paddingLeft);
        }
    }

    public SearchView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, c.a.G);
    }

    public SearchView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.C = new Rect();
        this.D = new Rect();
        this.E = new int[2];
        this.F = new int[2];
        this.f1308k0 = new b();
        this.f1309l0 = new c();
        this.f1310m0 = new WeakHashMap();
        f fVar = new f();
        this.f1311n0 = fVar;
        this.f1312o0 = new g();
        h hVar = new h();
        this.f1313p0 = hVar;
        i iVar = new i();
        this.f1314q0 = iVar;
        j jVar = new j();
        this.f1315r0 = jVar;
        this.f1317s0 = new a();
        int[] iArr = c.j.f5588f2;
        p0 v6 = p0.v(context, attributeSet, iArr, i6, 0);
        ViewCompat.n0(this, context, iArr, attributeSet, v6.r(), i6, 0);
        LayoutInflater.from(context).inflate(v6.n(c.j.f5638p2, c.g.f5541r), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(c.f.D);
        this.f1316s = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f1318t = findViewById(c.f.f5523z);
        View findViewById = findViewById(c.f.C);
        this.f1319u = findViewById;
        View findViewById2 = findViewById(c.f.J);
        this.f1320v = findViewById2;
        ImageView imageView = (ImageView) findViewById(c.f.f5521x);
        this.f1321w = imageView;
        ImageView imageView2 = (ImageView) findViewById(c.f.A);
        this.f1322x = imageView2;
        ImageView imageView3 = (ImageView) findViewById(c.f.f5522y);
        this.f1323y = imageView3;
        ImageView imageView4 = (ImageView) findViewById(c.f.E);
        this.f1324z = imageView4;
        ImageView imageView5 = (ImageView) findViewById(c.f.B);
        this.G = imageView5;
        ViewCompat.t0(findViewById, v6.g(c.j.f5643q2));
        ViewCompat.t0(findViewById2, v6.g(c.j.f5663u2));
        int i7 = c.j.f5658t2;
        imageView.setImageDrawable(v6.g(i7));
        imageView2.setImageDrawable(v6.g(c.j.f5628n2));
        imageView3.setImageDrawable(v6.g(c.j.f5613k2));
        imageView4.setImageDrawable(v6.g(c.j.f5673w2));
        imageView5.setImageDrawable(v6.g(i7));
        this.H = v6.g(c.j.f5653s2);
        u0.a(imageView, getResources().getString(c.h.f5555l));
        this.I = v6.n(c.j.f5668v2, c.g.f5540q);
        this.J = v6.n(c.j.f5618l2, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.f1317s0);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.f1312o0);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(v6.a(c.j.f5633o2, true));
        int f6 = v6.f(c.j.f5598h2, -1);
        if (f6 != -1) {
            setMaxWidth(f6);
        }
        this.M = v6.p(c.j.f5623m2);
        this.W = v6.p(c.j.f5648r2);
        int k6 = v6.k(c.j.f5608j2, -1);
        if (k6 != -1) {
            setImeOptions(k6);
        }
        int k7 = v6.k(c.j.f5603i2, -1);
        if (k7 != -1) {
            setInputType(k7);
        }
        setFocusable(v6.a(c.j.f5593g2, true));
        v6.w();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.K = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.L = intent2;
        intent2.addFlags(268435456);
        View findViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.A = findViewById3;
        if (findViewById3 != null) {
            findViewById3.addOnLayoutChangeListener(new e());
        }
        i0(this.S);
        e0();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            SearchView.this.W(charSequence);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class j implements AdapterView.OnItemSelectedListener {
        j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i6, long j6) {
            SearchView.this.R(i6);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }
}
