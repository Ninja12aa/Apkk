package androidx.appcompat.widget;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class k0 extends androidx.cursoradapter.widget.b implements View.OnClickListener {
    private int A;
    private int B;

    /* renamed from: o, reason: collision with root package name */
    private final SearchView f1545o;

    /* renamed from: p, reason: collision with root package name */
    private final SearchableInfo f1546p;

    /* renamed from: q, reason: collision with root package name */
    private final Context f1547q;

    /* renamed from: r, reason: collision with root package name */
    private final WeakHashMap f1548r;

    /* renamed from: s, reason: collision with root package name */
    private final int f1549s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f1550t;

    /* renamed from: u, reason: collision with root package name */
    private int f1551u;

    /* renamed from: v, reason: collision with root package name */
    private ColorStateList f1552v;

    /* renamed from: w, reason: collision with root package name */
    private int f1553w;

    /* renamed from: x, reason: collision with root package name */
    private int f1554x;

    /* renamed from: y, reason: collision with root package name */
    private int f1555y;

    /* renamed from: z, reason: collision with root package name */
    private int f1556z;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final TextView f1557a;

        /* renamed from: b, reason: collision with root package name */
        public final TextView f1558b;

        /* renamed from: c, reason: collision with root package name */
        public final ImageView f1559c;

        /* renamed from: d, reason: collision with root package name */
        public final ImageView f1560d;

        /* renamed from: e, reason: collision with root package name */
        public final ImageView f1561e;

        public a(View view) {
            this.f1557a = (TextView) view.findViewById(R.id.text1);
            this.f1558b = (TextView) view.findViewById(R.id.text2);
            this.f1559c = (ImageView) view.findViewById(R.id.icon1);
            this.f1560d = (ImageView) view.findViewById(R.id.icon2);
            this.f1561e = (ImageView) view.findViewById(c.f.f5514q);
        }
    }

    public k0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f1550t = false;
        this.f1551u = 1;
        this.f1553w = -1;
        this.f1554x = -1;
        this.f1555y = -1;
        this.f1556z = -1;
        this.A = -1;
        this.B = -1;
        this.f1545o = searchView;
        this.f1546p = searchableInfo;
        this.f1549s = searchView.getSuggestionCommitIconResId();
        this.f1547q = context;
        this.f1548r = weakHashMap;
    }

    private void A(Cursor cursor) {
        Bundle bundle;
        if (cursor != null) {
            bundle = cursor.getExtras();
        } else {
            bundle = null;
        }
        if (bundle != null) {
            bundle.getBoolean("in_progress");
        }
    }

    private Drawable j(String str) {
        Drawable.ConstantState constantState = (Drawable.ConstantState) this.f1548r.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    private CharSequence k(CharSequence charSequence) {
        if (this.f1552v == null) {
            TypedValue typedValue = new TypedValue();
            this.f1547q.getTheme().resolveAttribute(c.a.J, typedValue, true);
            this.f1552v = this.f1547q.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f1552v, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    private Drawable l(ComponentName componentName) {
        PackageManager packageManager = this.f1547q.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable == null) {
                Log.w("SuggestionsAdapter", "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
                return null;
            }
            return drawable;
        } catch (PackageManager.NameNotFoundException e6) {
            Log.w("SuggestionsAdapter", e6.toString());
            return null;
        }
    }

    private Drawable m(ComponentName componentName) {
        String flattenToShortString = componentName.flattenToShortString();
        Drawable.ConstantState constantState = null;
        if (this.f1548r.containsKey(flattenToShortString)) {
            Drawable.ConstantState constantState2 = (Drawable.ConstantState) this.f1548r.get(flattenToShortString);
            if (constantState2 == null) {
                return null;
            }
            return constantState2.newDrawable(this.f1547q.getResources());
        }
        Drawable l6 = l(componentName);
        if (l6 != null) {
            constantState = l6.getConstantState();
        }
        this.f1548r.put(flattenToShortString, constantState);
        return l6;
    }

    public static String n(Cursor cursor, String str) {
        return v(cursor, cursor.getColumnIndex(str));
    }

    private Drawable o() {
        Drawable m6 = m(this.f1546p.getSearchActivity());
        if (m6 != null) {
            return m6;
        }
        return this.f1547q.getPackageManager().getDefaultActivityIcon();
    }

    private Drawable p(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return q(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream openInputStream = this.f1547q.getContentResolver().openInputStream(uri);
            if (openInputStream != null) {
                try {
                    Drawable createFromStream = Drawable.createFromStream(openInputStream, null);
                    try {
                        return createFromStream;
                    } catch (IOException e6) {
                        return createFromStream;
                    }
                } finally {
                    try {
                        openInputStream.close();
                    } catch (IOException e62) {
                        Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e62);
                    }
                }
            }
            throw new FileNotFoundException("Failed to open " + uri);
        } catch (FileNotFoundException e7) {
            Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e7.getMessage());
            return null;
        }
        Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e7.getMessage());
        return null;
    }

    private Drawable r(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int parseInt = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f1547q.getPackageName() + "/" + parseInt;
            Drawable j6 = j(str2);
            if (j6 != null) {
                return j6;
            }
            Drawable e6 = ContextCompat.e(this.f1547q, parseInt);
            z(str2, e6);
            return e6;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable j7 = j(str);
            if (j7 != null) {
                return j7;
            }
            Drawable p6 = p(Uri.parse(str));
            z(str, p6);
            return p6;
        }
    }

    private Drawable s(Cursor cursor) {
        int i6 = this.f1556z;
        if (i6 == -1) {
            return null;
        }
        Drawable r6 = r(cursor.getString(i6));
        if (r6 != null) {
            return r6;
        }
        return o();
    }

    private Drawable t(Cursor cursor) {
        int i6 = this.A;
        if (i6 == -1) {
            return null;
        }
        return r(cursor.getString(i6));
    }

    private static String v(Cursor cursor, int i6) {
        if (i6 == -1) {
            return null;
        }
        try {
            return cursor.getString(i6);
        } catch (Exception e6) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e6);
            return null;
        }
    }

    private void x(ImageView imageView, Drawable drawable, int i6) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i6);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    private void y(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    private void z(String str, Drawable drawable) {
        if (drawable != null) {
            this.f1548r.put(str, drawable.getConstantState());
        }
    }

    @Override // androidx.cursoradapter.widget.a, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    public void a(Cursor cursor) {
        if (this.f1550t) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.a(cursor);
            if (cursor != null) {
                this.f1553w = cursor.getColumnIndex("suggest_text_1");
                this.f1554x = cursor.getColumnIndex("suggest_text_2");
                this.f1555y = cursor.getColumnIndex("suggest_text_2_url");
                this.f1556z = cursor.getColumnIndex("suggest_icon_1");
                this.A = cursor.getColumnIndex("suggest_icon_2");
                this.B = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e6) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e6);
        }
    }

    @Override // androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    public Cursor c(CharSequence charSequence) {
        String charSequence2;
        if (charSequence == null) {
            charSequence2 = "";
        } else {
            charSequence2 = charSequence.toString();
        }
        if (this.f1545o.getVisibility() == 0 && this.f1545o.getWindowVisibility() == 0) {
            try {
                Cursor u6 = u(this.f1546p, charSequence2, 50);
                if (u6 != null) {
                    u6.getCount();
                    return u6;
                }
            } catch (RuntimeException e6) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e6);
            }
        }
        return null;
    }

    @Override // androidx.cursoradapter.widget.a, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    public CharSequence convertToString(Cursor cursor) {
        String n6;
        String n7;
        if (cursor == null) {
            return null;
        }
        String n8 = n(cursor, "suggest_intent_query");
        if (n8 != null) {
            return n8;
        }
        if (this.f1546p.shouldRewriteQueryFromData() && (n7 = n(cursor, "suggest_intent_data")) != null) {
            return n7;
        }
        if (!this.f1546p.shouldRewriteQueryFromText() || (n6 = n(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return n6;
    }

    @Override // androidx.cursoradapter.widget.a
    public void d(View view, Context context, Cursor cursor) {
        int i6;
        CharSequence v6;
        a aVar = (a) view.getTag();
        int i7 = this.B;
        if (i7 != -1) {
            i6 = cursor.getInt(i7);
        } else {
            i6 = 0;
        }
        if (aVar.f1557a != null) {
            y(aVar.f1557a, v(cursor, this.f1553w));
        }
        if (aVar.f1558b != null) {
            String v7 = v(cursor, this.f1555y);
            if (v7 != null) {
                v6 = k(v7);
            } else {
                v6 = v(cursor, this.f1554x);
            }
            if (TextUtils.isEmpty(v6)) {
                TextView textView = aVar.f1557a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.f1557a.setMaxLines(2);
                }
            } else {
                TextView textView2 = aVar.f1557a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.f1557a.setMaxLines(1);
                }
            }
            y(aVar.f1558b, v6);
        }
        ImageView imageView = aVar.f1559c;
        if (imageView != null) {
            x(imageView, s(cursor), 4);
        }
        ImageView imageView2 = aVar.f1560d;
        if (imageView2 != null) {
            x(imageView2, t(cursor), 8);
        }
        int i8 = this.f1551u;
        if (i8 != 2 && (i8 != 1 || (i6 & 1) == 0)) {
            aVar.f1561e.setVisibility(8);
            return;
        }
        aVar.f1561e.setVisibility(0);
        aVar.f1561e.setTag(aVar.f1557a.getText());
        aVar.f1561e.setOnClickListener(this);
    }

    @Override // androidx.cursoradapter.widget.b, androidx.cursoradapter.widget.a
    public View g(Context context, Cursor cursor, ViewGroup viewGroup) {
        View g6 = super.g(context, cursor, viewGroup);
        g6.setTag(new a(g6));
        ((ImageView) g6.findViewById(c.f.f5514q)).setImageResource(this.f1549s);
        return g6;
    }

    @Override // androidx.cursoradapter.widget.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i6, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i6, view, viewGroup);
        } catch (RuntimeException e6) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e6);
            View f6 = f(this.f1547q, b(), viewGroup);
            if (f6 != null) {
                ((a) f6.getTag()).f1557a.setText(e6.toString());
            }
            return f6;
        }
    }

    @Override // androidx.cursoradapter.widget.a, android.widget.Adapter
    public View getView(int i6, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i6, view, viewGroup);
        } catch (RuntimeException e6) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e6);
            View g6 = g(this.f1547q, b(), viewGroup);
            if (g6 != null) {
                ((a) g6.getTag()).f1557a.setText(e6.toString());
            }
            return g6;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        A(b());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        A(b());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f1545o.S((CharSequence) tag);
        }
    }

    Drawable q(Uri uri) {
        int parseInt;
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            try {
                Resources resourcesForApplication = this.f1547q.getPackageManager().getResourcesForApplication(authority);
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments != null) {
                    int size = pathSegments.size();
                    if (size == 1) {
                        try {
                            parseInt = Integer.parseInt(pathSegments.get(0));
                        } catch (NumberFormatException unused) {
                            throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                        }
                    } else if (size == 2) {
                        parseInt = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
                    } else {
                        throw new FileNotFoundException("More than two path segments: " + uri);
                    }
                    if (parseInt != 0) {
                        return resourcesForApplication.getDrawable(parseInt);
                    }
                    throw new FileNotFoundException("No resource found for: " + uri);
                }
                throw new FileNotFoundException("No path: " + uri);
            } catch (PackageManager.NameNotFoundException unused2) {
                throw new FileNotFoundException("No package found for authority: " + uri);
            }
        }
        throw new FileNotFoundException("No authority: " + uri);
    }

    Cursor u(SearchableInfo searchableInfo, String str, int i6) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            fragment.appendEncodedPath(suggestPath);
        }
        fragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            fragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i6 > 0) {
            fragment.appendQueryParameter("limit", String.valueOf(i6));
        }
        return this.f1547q.getContentResolver().query(fragment.build(), null, suggestSelection, strArr2, null);
    }

    public void w(int i6) {
        this.f1551u = i6;
    }
}
