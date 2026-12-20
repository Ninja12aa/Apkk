package p253q;

import E.z;
import L0.c;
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
import androidx.appcompat.widget.SearchView;
import com.medallia.digital.mobilesdk.W0;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: SuggestionsAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class X extends c implements View.OnClickListener {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f34704y = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final SearchView f34705l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final SearchableInfo f34706m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Context f34707n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final WeakHashMap<String, Drawable.ConstantState> f34708o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f34709p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f34710q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ColorStateList f34711r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f34712s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f34713t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f34714u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f34715v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f34716w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f34717x;

    /* JADX INFO: compiled from: SuggestionsAdapter.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f34718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextView f34719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ImageView f34720c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ImageView f34721d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ImageView f34722e;

        public a(View view) {
            this.f34718a = (TextView) view.findViewById(R.id.text1);
            this.f34719b = (TextView) view.findViewById(R.id.text2);
            this.f34720c = (ImageView) view.findViewById(R.id.icon1);
            this.f34721d = (ImageView) view.findViewById(R.id.icon2);
            this.f34722e = (ImageView) view.findViewById(com.citymarket.nuevaapp.R.id.edit_query);
        }
    }

    public X(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), (Cursor) null, true);
        this.f34710q = 1;
        this.f34712s = -1;
        this.f34713t = -1;
        this.f34714u = -1;
        this.f34715v = -1;
        this.f34716w = -1;
        this.f34717x = -1;
        this.f34705l = searchView;
        this.f34706m = searchableInfo;
        this.f34709p = searchView.getSuggestionCommitIconResId();
        this.f34707n = context;
        this.f34708o = weakHashMap;
    }

    public static String l(Cursor cursor, int i10) {
        if (i10 == -1) {
            return null;
        }
        try {
            return cursor.getString(i10);
        } catch (Exception e10) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e10);
            return null;
        }
    }

    @Override // L0.a, L0.b.a
    public final void a(Cursor cursor) {
        try {
            super.a(cursor);
            if (cursor != null) {
                this.f34712s = cursor.getColumnIndex("suggest_text_1");
                this.f34713t = cursor.getColumnIndex("suggest_text_2");
                this.f34714u = cursor.getColumnIndex("suggest_text_2_url");
                this.f34715v = cursor.getColumnIndex("suggest_icon_1");
                this.f34716w = cursor.getColumnIndex("suggest_icon_2");
                this.f34717x = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e10) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e10);
        }
    }

    @Override // L0.a, L0.b.a
    public final String c(Cursor cursor) {
        String strL;
        String strL2;
        if (cursor == null) {
            return null;
        }
        String strL3 = l(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (strL3 != null) {
            return strL3;
        }
        SearchableInfo searchableInfo = this.f34706m;
        if (searchableInfo.shouldRewriteQueryFromData() && (strL2 = l(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return strL2;
        }
        if (!searchableInfo.shouldRewriteQueryFromText() || (strL = l(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return strL;
    }

    @Override // L0.a, L0.b.a
    public final Cursor d(CharSequence charSequence) {
        String string = charSequence == null ? "" : charSequence.toString();
        SearchView searchView = this.f34705l;
        if (searchView.getVisibility() == 0 && searchView.getWindowVisibility() == 0) {
            try {
                Cursor cursorK = k(this.f34706m, string);
                if (cursorK != null) {
                    cursorK.getCount();
                    return cursorK;
                }
            } catch (RuntimeException e10) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e10);
            }
        }
        return null;
    }

    @Override // L0.a
    public final void e(View view, Cursor cursor) {
        int i10;
        Drawable drawableJ;
        CharSequence charSequenceL;
        a aVar = (a) view.getTag();
        int i11 = this.f34717x;
        int i12 = i11 != -1 ? cursor.getInt(i11) : 0;
        TextView textView = aVar.f34718a;
        if (textView != null) {
            String strL = l(cursor, this.f34712s);
            textView.setText(strL);
            if (TextUtils.isEmpty(strL)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
            }
        }
        Context context = this.f34707n;
        TextView textView2 = aVar.f34719b;
        if (textView2 != null) {
            String strL2 = l(cursor, this.f34714u);
            if (strL2 != null) {
                if (this.f34711r == null) {
                    TypedValue typedValue = new TypedValue();
                    context.getTheme().resolveAttribute(com.citymarket.nuevaapp.R.attr.textColorSearchUrl, typedValue, true);
                    this.f34711r = context.getResources().getColorStateList(typedValue.resourceId);
                }
                SpannableString spannableString = new SpannableString(strL2);
                spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f34711r, null), 0, strL2.length(), 33);
                charSequenceL = spannableString;
            } else {
                charSequenceL = l(cursor, this.f34713t);
            }
            if (TextUtils.isEmpty(charSequenceL)) {
                if (textView != null) {
                    textView.setSingleLine(false);
                    textView.setMaxLines(2);
                }
            } else if (textView != null) {
                textView.setSingleLine(true);
                textView.setMaxLines(1);
            }
            textView2.setText(charSequenceL);
            if (TextUtils.isEmpty(charSequenceL)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
            }
        }
        ImageView imageView = aVar.f34720c;
        if (imageView != null) {
            int i13 = this.f34715v;
            if (i13 == -1) {
                drawableJ = null;
            } else {
                drawableJ = j(cursor.getString(i13));
                if (drawableJ == null) {
                    ComponentName searchActivity = this.f34706m.getSearchActivity();
                    String strFlattenToShortString = searchActivity.flattenToShortString();
                    WeakHashMap<String, Drawable.ConstantState> weakHashMap = this.f34708o;
                    if (weakHashMap.containsKey(strFlattenToShortString)) {
                        Drawable.ConstantState constantState = weakHashMap.get(strFlattenToShortString);
                        drawableJ = constantState == null ? null : constantState.newDrawable(context.getResources());
                    } else {
                        PackageManager packageManager = context.getPackageManager();
                        try {
                            ActivityInfo activityInfo = packageManager.getActivityInfo(searchActivity, 128);
                            int iconResource = activityInfo.getIconResource();
                            if (iconResource != 0) {
                                Drawable drawable = packageManager.getDrawable(searchActivity.getPackageName(), iconResource, activityInfo.applicationInfo);
                                if (drawable == null) {
                                    StringBuilder sbK = z.k(iconResource, "Invalid icon resource ", " for ");
                                    sbK.append(searchActivity.flattenToShortString());
                                    Log.w("SuggestionsAdapter", sbK.toString());
                                    drawableJ = null;
                                } else {
                                    drawableJ = drawable;
                                }
                            } else {
                                drawableJ = null;
                            }
                        } catch (PackageManager.NameNotFoundException e10) {
                            Log.w("SuggestionsAdapter", e10.toString());
                        }
                        weakHashMap.put(strFlattenToShortString, drawableJ == null ? null : drawableJ.getConstantState());
                    }
                    if (drawableJ == null) {
                        drawableJ = context.getPackageManager().getDefaultActivityIcon();
                    }
                }
            }
            imageView.setImageDrawable(drawableJ);
            if (drawableJ == null) {
                imageView.setVisibility(4);
            } else {
                imageView.setVisibility(0);
                drawableJ.setVisible(false, false);
                drawableJ.setVisible(true, false);
            }
        }
        ImageView imageView2 = aVar.f34721d;
        if (imageView2 == null) {
            i10 = 1;
        } else {
            int i14 = this.f34716w;
            Drawable drawableJ2 = i14 == -1 ? null : j(cursor.getString(i14));
            imageView2.setImageDrawable(drawableJ2);
            if (drawableJ2 == null) {
                imageView2.setVisibility(8);
                i10 = 1;
            } else {
                imageView2.setVisibility(0);
                drawableJ2.setVisible(false, false);
                i10 = 1;
                drawableJ2.setVisible(true, false);
            }
        }
        int i15 = this.f34710q;
        ImageView imageView3 = aVar.f34722e;
        if (i15 != 2 && (i15 != i10 || (i12 & 1) == 0)) {
            imageView3.setVisibility(8);
            return;
        }
        imageView3.setVisibility(0);
        imageView3.setTag(textView.getText());
        imageView3.setOnClickListener(this);
    }

    @Override // L0.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e10);
            View viewG = g(this.f34707n, this.f4521c, viewGroup);
            if (viewG != null) {
                ((a) viewG.getTag()).f34718a.setText(e10.toString());
            }
            return viewG;
        }
    }

    @Override // L0.a, android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e10);
            View viewH = h(this.f34707n, this.f4521c, viewGroup);
            ((a) viewH.getTag()).f34718a.setText(e10.toString());
            return viewH;
        }
    }

    @Override // L0.c, L0.a
    public final View h(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewH = super.h(context, cursor, viewGroup);
        viewH.setTag(new a(viewH));
        ((ImageView) viewH.findViewById(com.citymarket.nuevaapp.R.id.edit_query)).setImageResource(this.f34709p);
        return viewH;
    }

    public final Drawable i(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f34707n.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x010c  */
    public final Drawable j(String str) {
        WeakHashMap<String, Drawable.ConstantState> weakHashMap = this.f34708o;
        Context context = this.f34707n;
        Drawable drawableI = null;
        if (str != null && !str.isEmpty() && !"0".equals(str)) {
            try {
                int i10 = Integer.parseInt(str);
                String str2 = "android.resource://" + context.getPackageName() + W0.f24417c + i10;
                Drawable.ConstantState constantState = weakHashMap.get(str2);
                Drawable drawableNewDrawable = constantState == null ? null : constantState.newDrawable();
                if (drawableNewDrawable != null) {
                    return drawableNewDrawable;
                }
                Drawable drawableB = p270r0.a.C0448a.b(context, i10);
                if (drawableB != null) {
                    weakHashMap.put(str2, drawableB.getConstantState());
                }
                return drawableB;
            } catch (Resources.NotFoundException unused) {
                Log.w("SuggestionsAdapter", "Icon resource not found: ".concat(str));
                return null;
            } catch (NumberFormatException unused2) {
                Drawable.ConstantState constantState2 = weakHashMap.get(str);
                Drawable drawableNewDrawable2 = constantState2 == null ? null : constantState2.newDrawable();
                if (drawableNewDrawable2 != null) {
                    return drawableNewDrawable2;
                }
                Uri uri = Uri.parse(str);
                try {
                    if ("android.resource".equals(uri.getScheme())) {
                        try {
                            drawableI = i(uri);
                        } catch (Resources.NotFoundException unused3) {
                            throw new FileNotFoundException("Resource does not exist: " + uri);
                        }
                    } else {
                        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream == null) {
                            throw new FileNotFoundException("Failed to open " + uri);
                        }
                        try {
                            Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e10) {
                                Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e10);
                            }
                            drawableI = drawableCreateFromStream;
                        } catch (Throwable th) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException e11) {
                                Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e11);
                            }
                            throw th;
                        }
                    }
                } catch (FileNotFoundException e12) {
                    Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e12.getMessage());
                    if (drawableI != null) {
                        weakHashMap.put(str, drawableI.getConstantState());
                    }
                    return drawableI;
                }
                if (drawableI != null) {
                    weakHashMap.put(str, drawableI.getConstantState());
                }
            }
        }
        return drawableI;
    }

    public final Cursor k(SearchableInfo searchableInfo, String str) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        builderFragment.appendQueryParameter("limit", String.valueOf(50));
        return this.f34707n.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Cursor cursor = this.f4521c;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        Cursor cursor = this.f4521c;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f34705l.r((CharSequence) tag);
        }
    }
}
