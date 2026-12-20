package p253q;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertController;
import java.util.Objects;

/* JADX INFO: renamed from: q.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatSpinner.java */
/* JADX INFO: loaded from: classes.dex */
public class C3180z extends Spinner {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SuppressLint({"ResourceType"})
    public static final int[] f34836i = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3159d f34837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f34838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f34839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SpinnerAdapter f34840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f34842f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34843g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f34844h;

    /* JADX INFO: renamed from: q.z$a */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    public class a extends M {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ f f34845j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view, f fVar) {
            super(view);
            this.f34845j = fVar;
        }

        @Override // p253q.M
        public final p237p.f b() {
            return this.f34845j;
        }

        @Override // p253q.M
        public final boolean c() {
            C3180z c3180z = C3180z.this;
            if (c3180z.getInternalPopup().a()) {
                return true;
            }
            c3180z.f34842f.l(c3180z.getTextDirection(), c3180z.getTextAlignment());
            return true;
        }
    }

    /* JADX INFO: renamed from: q.z$b */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    public class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            C3180z c3180z = C3180z.this;
            if (!c3180z.getInternalPopup().a()) {
                c3180z.f34842f.l(c3180z.getTextDirection(), c3180z.getTextAlignment());
            }
            ViewTreeObserver viewTreeObserver = c3180z.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* JADX INFO: renamed from: q.z$c */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    public static final class c {
        private c() {
        }

        public static void a(@NonNull ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
            if (Objects.equals(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                return;
            }
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    /* JADX INFO: renamed from: q.z$d */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    public class d implements h, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.appcompat.app.e f34848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e f34849b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f34850c;

        public d() {
        }

        @Override // p253q.C3180z.h
        public final boolean a() {
            androidx.appcompat.app.e eVar = this.f34848a;
            if (eVar != null) {
                return eVar.isShowing();
            }
            return false;
        }

        @Override // p253q.C3180z.h
        public final int b() {
            return 0;
        }

        @Override // p253q.C3180z.h
        public final void d(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // p253q.C3180z.h
        public final void dismiss() {
            androidx.appcompat.app.e eVar = this.f34848a;
            if (eVar != null) {
                eVar.dismiss();
                this.f34848a = null;
            }
        }

        @Override // p253q.C3180z.h
        public final CharSequence e() {
            return this.f34850c;
        }

        @Override // p253q.C3180z.h
        public final Drawable f() {
            return null;
        }

        @Override // p253q.C3180z.h
        public final void g(CharSequence charSequence) {
            this.f34850c = charSequence;
        }

        @Override // p253q.C3180z.h
        public final void i(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // p253q.C3180z.h
        public final void j(int i10) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // p253q.C3180z.h
        public final void k(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // p253q.C3180z.h
        public final void l(int i10, int i11) {
            if (this.f34849b == null) {
                return;
            }
            C3180z c3180z = C3180z.this;
            androidx.appcompat.app.e.a aVar = new androidx.appcompat.app.e.a(c3180z.getPopupContext());
            CharSequence charSequence = this.f34850c;
            if (charSequence != null) {
                aVar.setTitle(charSequence);
            }
            androidx.appcompat.app.e eVarCreate = aVar.setSingleChoiceItems(this.f34849b, c3180z.getSelectedItemPosition(), this).create();
            this.f34848a = eVarCreate;
            AlertController.RecycleListView recycleListView = eVarCreate.f11015f.f10940g;
            recycleListView.setTextDirection(i10);
            recycleListView.setTextAlignment(i11);
            this.f34848a.show();
        }

        @Override // p253q.C3180z.h
        public final int m() {
            return 0;
        }

        @Override // p253q.C3180z.h
        public final void o(ListAdapter listAdapter) {
            this.f34849b = (e) listAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            C3180z c3180z = C3180z.this;
            c3180z.setSelection(i10);
            if (c3180z.getOnItemClickListener() != null) {
                c3180z.performItemClick(null, i10, this.f34849b.getItemId(i10));
            }
            dismiss();
        }
    }

    /* JADX INFO: renamed from: q.z$e */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    public static class e implements ListAdapter, SpinnerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SpinnerAdapter f34852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ListAdapter f34853b;

        public e(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f34852a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f34853b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (spinnerAdapter instanceof ThemedSpinnerAdapter) {
                    c.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
                } else if (spinnerAdapter instanceof Z) {
                    Z z10 = (Z) spinnerAdapter;
                    if (z10.getDropDownViewTheme() == null) {
                        z10.b();
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public final boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f34853b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            SpinnerAdapter spinnerAdapter = this.f34852a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public final View getDropDownView(int i10, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f34852a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i10) {
            SpinnerAdapter spinnerAdapter = this.f34852a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i10);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i10) {
            SpinnerAdapter spinnerAdapter = this.f34852a;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i10);
        }

        @Override // android.widget.Adapter
        public final int getItemViewType(int i10) {
            return 0;
        }

        @Override // android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            return getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public final int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public final boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f34852a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public final boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public final boolean isEnabled(int i10) {
            ListAdapter listAdapter = this.f34853b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i10);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public final void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f34852a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public final void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f34852a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* JADX INFO: renamed from: q.z$f */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    public class f extends P implements h {

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public CharSequence f34854C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public e f34855D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public final Rect f34856E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public int f34857F;

        /* JADX INFO: renamed from: q.z$f$a */
        /* JADX INFO: compiled from: AppCompatSpinner.java */
        public class a implements AdapterView.OnItemClickListener {
            public a(C3180z c3180z) {
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                f fVar = f.this;
                C3180z.this.setSelection(i10);
                C3180z c3180z = C3180z.this;
                if (c3180z.getOnItemClickListener() != null) {
                    c3180z.performItemClick(view, i10, fVar.f34855D.getItemId(i10));
                }
                fVar.dismiss();
            }
        }

        /* JADX INFO: renamed from: q.z$f$b */
        /* JADX INFO: compiled from: AppCompatSpinner.java */
        public class b implements ViewTreeObserver.OnGlobalLayoutListener {
            public b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                f fVar = f.this;
                C3180z c3180z = C3180z.this;
                fVar.getClass();
                if (!c3180z.isAttachedToWindow() || !c3180z.getGlobalVisibleRect(fVar.f34856E)) {
                    fVar.dismiss();
                } else {
                    fVar.r();
                    fVar.show();
                }
            }
        }

        /* JADX INFO: renamed from: q.z$f$c */
        /* JADX INFO: compiled from: AppCompatSpinner.java */
        public class c implements PopupWindow.OnDismissListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f34861a;

            public c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f34861a = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                ViewTreeObserver viewTreeObserver = C3180z.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f34861a);
                }
            }
        }

        public f(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f34856E = new Rect();
            this.f34662o = C3180z.this;
            this.f34672y = true;
            this.f34673z.setFocusable(true);
            this.f34663p = new a(C3180z.this);
        }

        @Override // p253q.C3180z.h
        public final CharSequence e() {
            return this.f34854C;
        }

        @Override // p253q.C3180z.h
        public final void g(CharSequence charSequence) {
            this.f34854C = charSequence;
        }

        @Override // p253q.C3180z.h
        public final void k(int i10) {
            this.f34857F = i10;
        }

        @Override // p253q.C3180z.h
        public final void l(int i10, int i11) {
            ViewTreeObserver viewTreeObserver;
            C3173s c3173s = this.f34673z;
            boolean zIsShowing = c3173s.isShowing();
            r();
            this.f34673z.setInputMethodMode(2);
            show();
            K k10 = this.f34650c;
            k10.setChoiceMode(1);
            k10.setTextDirection(i10);
            k10.setTextAlignment(i11);
            C3180z c3180z = C3180z.this;
            int selectedItemPosition = c3180z.getSelectedItemPosition();
            K k11 = this.f34650c;
            if (c3173s.isShowing() && k11 != null) {
                k11.setListSelectionHidden(false);
                k11.setSelection(selectedItemPosition);
                if (k11.getChoiceMode() != 0) {
                    k11.setItemChecked(selectedItemPosition, true);
                }
            }
            if (zIsShowing || (viewTreeObserver = c3180z.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            this.f34673z.setOnDismissListener(new c(bVar));
        }

        @Override // p253q.P, p253q.C3180z.h
        public final void o(ListAdapter listAdapter) {
            super.o(listAdapter);
            this.f34855D = (e) listAdapter;
        }

        public final void r() {
            int i10;
            C3173s c3173s = this.f34673z;
            Drawable background = c3173s.getBackground();
            C3180z c3180z = C3180z.this;
            if (background != null) {
                background.getPadding(c3180z.f34844h);
                boolean z10 = h0.f34779a;
                int layoutDirection = c3180z.getLayoutDirection();
                Rect rect = c3180z.f34844h;
                i10 = layoutDirection == 1 ? rect.right : -rect.left;
            } else {
                Rect rect2 = c3180z.f34844h;
                rect2.right = 0;
                rect2.left = 0;
                i10 = 0;
            }
            int paddingLeft = c3180z.getPaddingLeft();
            int paddingRight = c3180z.getPaddingRight();
            int width = c3180z.getWidth();
            int i11 = c3180z.f34843g;
            if (i11 == -2) {
                int iA = c3180z.a(this.f34855D, c3173s.getBackground());
                int i12 = c3180z.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect3 = c3180z.f34844h;
                int i13 = (i12 - rect3.left) - rect3.right;
                if (iA > i13) {
                    iA = i13;
                }
                q(Math.max(iA, (width - paddingLeft) - paddingRight));
            } else if (i11 == -1) {
                q((width - paddingLeft) - paddingRight);
            } else {
                q(i11);
            }
            boolean z11 = h0.f34779a;
            this.f34653f = c3180z.getLayoutDirection() == 1 ? (((width - paddingRight) - this.f34652e) - this.f34857F) + i10 : paddingLeft + this.f34857F + i10;
        }
    }

    /* JADX INFO: renamed from: q.z$g */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    public static class g extends View.BaseSavedState {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f34863a;

        /* JADX INFO: renamed from: q.z$g$a */
        /* JADX INFO: compiled from: AppCompatSpinner.java */
        public class a implements Parcelable.Creator<g> {
            @Override // android.os.Parcelable.Creator
            public final g createFromParcel(Parcel parcel) {
                return new g(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final g[] newArray(int i10) {
                return new g[i10];
            }
        }

        public g(Parcel parcel) {
            super(parcel);
            this.f34863a = parcel.readByte() != 0;
        }

        public g(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f34863a ? (byte) 1 : (byte) 0);
        }
    }

    /* JADX INFO: renamed from: q.z$h */
    /* JADX INFO: compiled from: AppCompatSpinner.java */
    public interface h {
        boolean a();

        int b();

        void d(int i10);

        void dismiss();

        CharSequence e();

        Drawable f();

        void g(CharSequence charSequence);

        void i(Drawable drawable);

        void j(int i10);

        void k(int i10);

        void l(int i10, int i11);

        int m();

        void o(ListAdapter listAdapter);
    }

    public C3180z(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public C3180z(@NonNull Context context, int i10) {
        this(context, null, com.citymarket.nuevaapp.R.attr.spinnerStyle, i10);
    }

    public C3180z(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.citymarket.nuevaapp.R.attr.spinnerStyle);
    }

    public C3180z(@NonNull Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, -1);
    }

    public C3180z(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, attributeSet, i10, i11, null);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v7, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.view.View, q.z] */
    public C3180z(@NonNull Context context, AttributeSet attributeSet, int i10, int i11, Resources.Theme theme) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i10);
        this.f34844h = new Rect();
        Y.a(this, getContext());
        int[] iArr = p142j.a.f30509w;
        d0 d0VarG = d0.g(context, attributeSet, iArr, i10, 0);
        this.f34837a = new C3159d(this);
        TypedArray typedArray = d0VarG.f34760b;
        if (theme != null) {
            this.f34838b = new p221o.d(context, theme);
        } else {
            int resourceId = typedArray.getResourceId(4, 0);
            if (resourceId != 0) {
                this.f34838b = new p221o.d(context, resourceId);
            } else {
                this.f34838b = context;
            }
        }
        ?? r14 = -1;
        ?? r10 = 0;
        try {
            if (i11 == -1) {
                try {
                    typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f34836i, i10, 0);
                    try {
                        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(0);
                        r14 = typedArrayObtainStyledAttributes;
                        if (zHasValue) {
                            i11 = typedArrayObtainStyledAttributes.getInt(0, 0);
                            r14 = typedArrayObtainStyledAttributes;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                        r14 = typedArrayObtainStyledAttributes;
                        if (typedArrayObtainStyledAttributes != null) {
                        }
                        if (i11 != 0) {
                            d dVar = new d();
                            this.f34842f = dVar;
                            dVar.f34850c = typedArray.getString(2);
                        } else if (i11 == 1) {
                            f fVar = new f(this.f34838b, attributeSet, i10);
                            d0 d0VarG2 = d0.g(this.f34838b, attributeSet, iArr, i10, 0);
                            this.f34843g = d0VarG2.f34760b.getLayoutDimension(3, -2);
                            fVar.i(d0VarG2.b(1));
                            fVar.f34854C = typedArray.getString(2);
                            d0VarG2.h();
                            this.f34842f = fVar;
                            this.f34839c = new a(this, fVar);
                        }
                        textArray = typedArray.getTextArray(0);
                        if (textArray != null) {
                            ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                            arrayAdapter.setDropDownViewResource(com.citymarket.nuevaapp.R.layout.support_simple_spinner_dropdown_item);
                            setAdapter(arrayAdapter);
                        }
                        d0VarG.h();
                        this.f34841e = true;
                        spinnerAdapter = this.f34840d;
                        if (spinnerAdapter != null) {
                            setAdapter(spinnerAdapter);
                            this.f34840d = null;
                        }
                        this.f34837a.d(attributeSet, i10);
                    }
                } catch (Exception e11) {
                    e = e11;
                    typedArrayObtainStyledAttributes = null;
                } catch (Throwable th) {
                    th = th;
                    if (r10 != 0) {
                        r10.recycle();
                    }
                    throw th;
                }
                r14.recycle();
            }
            if (i11 != 0) {
                d dVar2 = new d();
                this.f34842f = dVar2;
                dVar2.f34850c = typedArray.getString(2);
            } else if (i11 == 1) {
                f fVar2 = new f(this.f34838b, attributeSet, i10);
                d0 d0VarG3 = d0.g(this.f34838b, attributeSet, iArr, i10, 0);
                this.f34843g = d0VarG3.f34760b.getLayoutDimension(3, -2);
                fVar2.i(d0VarG3.b(1));
                fVar2.f34854C = typedArray.getString(2);
                d0VarG3.h();
                this.f34842f = fVar2;
                this.f34839c = new a(this, fVar2);
            }
            textArray = typedArray.getTextArray(0);
            if (textArray != null) {
                ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                arrayAdapter2.setDropDownViewResource(com.citymarket.nuevaapp.R.layout.support_simple_spinner_dropdown_item);
                setAdapter(arrayAdapter2);
            }
            d0VarG.h();
            this.f34841e = true;
            spinnerAdapter = this.f34840d;
            if (spinnerAdapter != null) {
                setAdapter(spinnerAdapter);
                this.f34840d = null;
            }
            this.f34837a.d(attributeSet, i10);
        } catch (Throwable th2) {
            th = th2;
            r10 = r14;
        }
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i10 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.f34844h;
        drawable.getPadding(rect);
        return iMax2 + rect.left + rect.right;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C3159d c3159d = this.f34837a;
        if (c3159d != null) {
            c3159d.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        h hVar = this.f34842f;
        return hVar != null ? hVar.b() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        h hVar = this.f34842f;
        return hVar != null ? hVar.m() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f34842f != null ? this.f34843g : super.getDropDownWidth();
    }

    public final h getInternalPopup() {
        return this.f34842f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        h hVar = this.f34842f;
        return hVar != null ? hVar.f() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f34838b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        h hVar = this.f34842f;
        return hVar != null ? hVar.e() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3159d c3159d = this.f34837a;
        if (c3159d != null) {
            return c3159d.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3159d c3159d = this.f34837a;
        if (c3159d != null) {
            return c3159d.c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h hVar = this.f34842f;
        if (hVar == null || !hVar.a()) {
            return;
        }
        hVar.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f34842f == null || View.MeasureSpec.getMode(i10) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.getSuperState());
        if (!gVar.f34863a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new b());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        g gVar = new g(super.onSaveInstanceState());
        h hVar = this.f34842f;
        gVar.f34863a = hVar != null && hVar.a();
        return gVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar = this.f34839c;
        if (aVar == null || !aVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        h hVar = this.f34842f;
        if (hVar == null) {
            return super.performClick();
        }
        if (hVar.a()) {
            return true;
        }
        this.f34842f.l(getTextDirection(), getTextAlignment());
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f34841e) {
            this.f34840d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        h hVar = this.f34842f;
        if (hVar != null) {
            Context context = this.f34838b;
            if (context == null) {
                context = getContext();
            }
            hVar.o(new e(spinnerAdapter, context.getTheme()));
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3159d c3159d = this.f34837a;
        if (c3159d != null) {
            c3159d.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C3159d c3159d = this.f34837a;
        if (c3159d != null) {
            c3159d.f(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i10) {
        h hVar = this.f34842f;
        if (hVar == null) {
            super.setDropDownHorizontalOffset(i10);
        } else {
            hVar.k(i10);
            hVar.d(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i10) {
        h hVar = this.f34842f;
        if (hVar != null) {
            hVar.j(i10);
        } else {
            super.setDropDownVerticalOffset(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i10) {
        if (this.f34842f != null) {
            this.f34843g = i10;
        } else {
            super.setDropDownWidth(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        h hVar = this.f34842f;
        if (hVar != null) {
            hVar.i(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i10) {
        setPopupBackgroundDrawable(p175l.a.a(getPopupContext(), i10));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        h hVar = this.f34842f;
        if (hVar != null) {
            hVar.g(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3159d c3159d = this.f34837a;
        if (c3159d != null) {
            c3159d.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3159d c3159d = this.f34837a;
        if (c3159d != null) {
            c3159d.i(mode);
        }
    }
}
