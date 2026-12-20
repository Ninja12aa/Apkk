package androidx.appcompat.app;

import E0.L;
import E0.V;
import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.widget.NestedScrollView;
import com.medallia.digital.mobilesdk.C2606t1;
import java.util.WeakHashMap;
import p158k.n;

/* JADX INFO: compiled from: AlertDialog.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends n implements DialogInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AlertController f11015f;

    /* JADX INFO: compiled from: AlertDialog.java */
    public static class a {

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        private final AlertController.b f11016P;
        private final int mTheme;

        public a(@NonNull Context context) {
            this(context, e.f(context, 0));
        }

        public a(@NonNull Context context, int i10) {
            this.f11016P = new AlertController.b(new ContextThemeWrapper(context, e.f(context, i10)));
            this.mTheme = i10;
        }

        @NonNull
        public e create() {
            ListAdapter dVar;
            e eVar = new e(this.f11016P.f10976a, this.mTheme);
            AlertController.b bVar = this.f11016P;
            View view = bVar.f10981f;
            AlertController alertController = eVar.f11015f;
            if (view != null) {
                alertController.f10923G = view;
            } else {
                CharSequence charSequence = bVar.f10980e;
                if (charSequence != null) {
                    alertController.f10938e = charSequence;
                    TextView textView = alertController.f10921E;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
                Drawable drawable = bVar.f10979d;
                if (drawable != null) {
                    alertController.f10919C = drawable;
                    alertController.f10918B = 0;
                    ImageView imageView = alertController.f10920D;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                        alertController.f10920D.setImageDrawable(drawable);
                    }
                }
                int i10 = bVar.f10978c;
                if (i10 != 0) {
                    alertController.f10919C = null;
                    alertController.f10918B = i10;
                    ImageView imageView2 = alertController.f10920D;
                    if (imageView2 != null) {
                        if (i10 != 0) {
                            imageView2.setVisibility(0);
                            alertController.f10920D.setImageResource(alertController.f10918B);
                        } else {
                            imageView2.setVisibility(8);
                        }
                    }
                }
            }
            CharSequence charSequence2 = bVar.f10982g;
            if (charSequence2 != null) {
                alertController.f10939f = charSequence2;
                TextView textView2 = alertController.f10922F;
                if (textView2 != null) {
                    textView2.setText(charSequence2);
                }
            }
            CharSequence charSequence3 = bVar.f10983h;
            if (charSequence3 != null || bVar.f10984i != null) {
                alertController.c(-1, charSequence3, bVar.f10985j, bVar.f10984i);
            }
            CharSequence charSequence4 = bVar.f10986k;
            if (charSequence4 != null || bVar.f10987l != null) {
                alertController.c(-2, charSequence4, bVar.f10988m, bVar.f10987l);
            }
            CharSequence charSequence5 = bVar.f10989n;
            if (charSequence5 != null || bVar.f10990o != null) {
                alertController.c(-3, charSequence5, bVar.f10991p, bVar.f10990o);
            }
            if (bVar.f10996u != null || bVar.f10972J != null || bVar.f10997v != null) {
                AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) bVar.f10977b.inflate(alertController.f10927K, (ViewGroup) null);
                if (!bVar.f10968F) {
                    int i11 = bVar.f10969G ? alertController.f10929M : alertController.f10930N;
                    if (bVar.f10972J != null) {
                        dVar = new SimpleCursorAdapter(bVar.f10976a, i11, bVar.f10972J, new String[]{bVar.f10973K}, new int[]{R.id.text1});
                    } else {
                        dVar = bVar.f10997v;
                        if (dVar == null) {
                            dVar = new AlertController.d(bVar.f10976a, i11, R.id.text1, bVar.f10996u);
                        }
                    }
                } else if (bVar.f10972J == null) {
                    dVar = new androidx.appcompat.app.a(bVar, bVar.f10976a, alertController.f10928L, R.id.text1, bVar.f10996u, recycleListView);
                } else {
                    dVar = new b(bVar, bVar.f10976a, bVar.f10972J, false, recycleListView, alertController);
                }
                alertController.f10924H = dVar;
                alertController.f10925I = bVar.f10970H;
                if (bVar.f10998w != null) {
                    recycleListView.setOnItemClickListener(new c(bVar, alertController));
                } else if (bVar.f10971I != null) {
                    recycleListView.setOnItemClickListener(new d(bVar, recycleListView, alertController));
                }
                AdapterView.OnItemSelectedListener onItemSelectedListener = bVar.f10975M;
                if (onItemSelectedListener != null) {
                    recycleListView.setOnItemSelectedListener(onItemSelectedListener);
                }
                if (bVar.f10969G) {
                    recycleListView.setChoiceMode(1);
                } else if (bVar.f10968F) {
                    recycleListView.setChoiceMode(2);
                }
                alertController.f10940g = recycleListView;
            }
            View view2 = bVar.f11000y;
            if (view2 == null) {
                int i12 = bVar.f10999x;
                if (i12 != 0) {
                    alertController.f10941h = null;
                    alertController.f10942i = i12;
                    alertController.f10947n = false;
                }
            } else if (bVar.f10966D) {
                int i13 = bVar.f11001z;
                int i14 = bVar.f10963A;
                int i15 = bVar.f10964B;
                int i16 = bVar.f10965C;
                alertController.f10941h = view2;
                alertController.f10942i = 0;
                alertController.f10947n = true;
                alertController.f10943j = i13;
                alertController.f10944k = i14;
                alertController.f10945l = i15;
                alertController.f10946m = i16;
            } else {
                alertController.f10941h = view2;
                alertController.f10942i = 0;
                alertController.f10947n = false;
            }
            eVar.setCancelable(this.f11016P.f10992q);
            if (this.f11016P.f10992q) {
                eVar.setCanceledOnTouchOutside(true);
            }
            eVar.setOnCancelListener(this.f11016P.f10993r);
            eVar.setOnDismissListener(this.f11016P.f10994s);
            DialogInterface.OnKeyListener onKeyListener = this.f11016P.f10995t;
            if (onKeyListener != null) {
                eVar.setOnKeyListener(onKeyListener);
            }
            return eVar;
        }

        @NonNull
        public Context getContext() {
            return this.f11016P.f10976a;
        }

        public a setAdapter(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f11016P;
            bVar.f10997v = listAdapter;
            bVar.f10998w = onClickListener;
            return this;
        }

        public a setCancelable(boolean z10) {
            this.f11016P.f10992q = z10;
            return this;
        }

        public a setCursor(Cursor cursor, DialogInterface.OnClickListener onClickListener, String str) {
            AlertController.b bVar = this.f11016P;
            bVar.f10972J = cursor;
            bVar.f10973K = str;
            bVar.f10998w = onClickListener;
            return this;
        }

        public a setCustomTitle(View view) {
            this.f11016P.f10981f = view;
            return this;
        }

        public a setIcon(int i10) {
            this.f11016P.f10978c = i10;
            return this;
        }

        public a setIcon(Drawable drawable) {
            this.f11016P.f10979d = drawable;
            return this;
        }

        public a setIconAttribute(int i10) {
            TypedValue typedValue = new TypedValue();
            this.f11016P.f10976a.getTheme().resolveAttribute(i10, typedValue, true);
            this.f11016P.f10978c = typedValue.resourceId;
            return this;
        }

        @Deprecated
        public a setInverseBackgroundForced(boolean z10) {
            this.f11016P.getClass();
            return this;
        }

        public a setItems(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f11016P;
            bVar.f10996u = bVar.f10976a.getResources().getTextArray(i10);
            this.f11016P.f10998w = onClickListener;
            return this;
        }

        public a setItems(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f11016P;
            bVar.f10996u = charSequenceArr;
            bVar.f10998w = onClickListener;
            return this;
        }

        public a setMessage(int i10) {
            AlertController.b bVar = this.f11016P;
            bVar.f10982g = bVar.f10976a.getText(i10);
            return this;
        }

        public a setMessage(CharSequence charSequence) {
            this.f11016P.f10982g = charSequence;
            return this;
        }

        public a setMultiChoiceItems(int i10, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.b bVar = this.f11016P;
            bVar.f10996u = bVar.f10976a.getResources().getTextArray(i10);
            AlertController.b bVar2 = this.f11016P;
            bVar2.f10971I = onMultiChoiceClickListener;
            bVar2.f10967E = zArr;
            bVar2.f10968F = true;
            return this;
        }

        public a setMultiChoiceItems(Cursor cursor, String str, String str2, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.b bVar = this.f11016P;
            bVar.f10972J = cursor;
            bVar.f10971I = onMultiChoiceClickListener;
            bVar.f10974L = str;
            bVar.f10973K = str2;
            bVar.f10968F = true;
            return this;
        }

        public a setMultiChoiceItems(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.b bVar = this.f11016P;
            bVar.f10996u = charSequenceArr;
            bVar.f10971I = onMultiChoiceClickListener;
            bVar.f10967E = zArr;
            bVar.f10968F = true;
            return this;
        }

        public a setNegativeButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f11016P;
            bVar.f10986k = bVar.f10976a.getText(i10);
            this.f11016P.f10988m = onClickListener;
            return this;
        }

        public a setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f11016P;
            bVar.f10986k = charSequence;
            bVar.f10988m = onClickListener;
            return this;
        }

        public a setNegativeButtonIcon(Drawable drawable) {
            this.f11016P.f10987l = drawable;
            return this;
        }

        public a setNeutralButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f11016P;
            bVar.f10989n = bVar.f10976a.getText(i10);
            this.f11016P.f10991p = onClickListener;
            return this;
        }

        public a setNeutralButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f11016P;
            bVar.f10989n = charSequence;
            bVar.f10991p = onClickListener;
            return this;
        }

        public a setNeutralButtonIcon(Drawable drawable) {
            this.f11016P.f10990o = drawable;
            return this;
        }

        public a setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
            this.f11016P.f10993r = onCancelListener;
            return this;
        }

        public a setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
            this.f11016P.f10994s = onDismissListener;
            return this;
        }

        public a setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
            this.f11016P.f10975M = onItemSelectedListener;
            return this;
        }

        public a setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
            this.f11016P.f10995t = onKeyListener;
            return this;
        }

        public a setPositiveButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f11016P;
            bVar.f10983h = bVar.f10976a.getText(i10);
            this.f11016P.f10985j = onClickListener;
            return this;
        }

        public a setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f11016P;
            bVar.f10983h = charSequence;
            bVar.f10985j = onClickListener;
            return this;
        }

        public a setPositiveButtonIcon(Drawable drawable) {
            this.f11016P.f10984i = drawable;
            return this;
        }

        public a setRecycleOnMeasureEnabled(boolean z10) {
            this.f11016P.getClass();
            return this;
        }

        public a setSingleChoiceItems(int i10, int i11, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f11016P;
            bVar.f10996u = bVar.f10976a.getResources().getTextArray(i10);
            AlertController.b bVar2 = this.f11016P;
            bVar2.f10998w = onClickListener;
            bVar2.f10970H = i11;
            bVar2.f10969G = true;
            return this;
        }

        public a setSingleChoiceItems(Cursor cursor, int i10, String str, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f11016P;
            bVar.f10972J = cursor;
            bVar.f10998w = onClickListener;
            bVar.f10970H = i10;
            bVar.f10973K = str;
            bVar.f10969G = true;
            return this;
        }

        public a setSingleChoiceItems(ListAdapter listAdapter, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f11016P;
            bVar.f10997v = listAdapter;
            bVar.f10998w = onClickListener;
            bVar.f10970H = i10;
            bVar.f10969G = true;
            return this;
        }

        public a setSingleChoiceItems(CharSequence[] charSequenceArr, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f11016P;
            bVar.f10996u = charSequenceArr;
            bVar.f10998w = onClickListener;
            bVar.f10970H = i10;
            bVar.f10969G = true;
            return this;
        }

        public a setTitle(int i10) {
            AlertController.b bVar = this.f11016P;
            bVar.f10980e = bVar.f10976a.getText(i10);
            return this;
        }

        public a setTitle(CharSequence charSequence) {
            this.f11016P.f10980e = charSequence;
            return this;
        }

        public a setView(int i10) {
            AlertController.b bVar = this.f11016P;
            bVar.f11000y = null;
            bVar.f10999x = i10;
            bVar.f10966D = false;
            return this;
        }

        public a setView(View view) {
            AlertController.b bVar = this.f11016P;
            bVar.f11000y = view;
            bVar.f10999x = 0;
            bVar.f10966D = false;
            return this;
        }

        @Deprecated
        public a setView(View view, int i10, int i11, int i12, int i13) {
            AlertController.b bVar = this.f11016P;
            bVar.f11000y = view;
            bVar.f10999x = 0;
            bVar.f10966D = true;
            bVar.f11001z = i10;
            bVar.f10963A = i11;
            bVar.f10964B = i12;
            bVar.f10965C = i13;
            return this;
        }

        public e show() {
            e eVarCreate = create();
            eVarCreate.show();
            return eVarCreate;
        }
    }

    public e(@NonNull Context context) {
        this(context, 0);
    }

    public e(@NonNull Context context, int i10) {
        super(context, f(context, i10));
        this.f11015f = new AlertController(getContext(), this, getWindow());
    }

    public e(@NonNull Context context, boolean z10, DialogInterface.OnCancelListener onCancelListener) {
        this(context, 0);
        setCancelable(z10);
        setOnCancelListener(onCancelListener);
    }

    public static int f(@NonNull Context context, int i10) {
        if (((i10 >>> 24) & C2606t1.f25309c) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(com.citymarket.nuevaapp.R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // p158k.n, p079f.m, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i10;
        View view;
        int i11;
        int i12;
        ListAdapter listAdapter;
        View viewFindViewById;
        super.onCreate(bundle);
        AlertController alertController = this.f11015f;
        alertController.f10935b.setContentView(alertController.f10926J);
        Window window = alertController.f10936c;
        View viewFindViewById2 = window.findViewById(com.citymarket.nuevaapp.R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(com.citymarket.nuevaapp.R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(com.citymarket.nuevaapp.R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(com.citymarket.nuevaapp.R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(com.citymarket.nuevaapp.R.id.customPanel);
        View viewInflate = alertController.f10941h;
        Context context = alertController.f10934a;
        if (viewInflate == null) {
            viewInflate = alertController.f10942i != 0 ? LayoutInflater.from(context).inflate(alertController.f10942i, viewGroup, false) : null;
        }
        boolean z10 = viewInflate != null;
        if (!z10 || !AlertController.a(viewInflate)) {
            window.setFlags(131072, 131072);
        }
        if (z10) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(com.citymarket.nuevaapp.R.id.custom);
            frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
            if (alertController.f10947n) {
                frameLayout.setPadding(alertController.f10943j, alertController.f10944k, alertController.f10945l, alertController.f10946m);
            }
            if (alertController.f10940g != null) {
                ((LinearLayout.LayoutParams) ((androidx.appcompat.widget.b.a) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(com.citymarket.nuevaapp.R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(com.citymarket.nuevaapp.R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(com.citymarket.nuevaapp.R.id.buttonPanel);
        ViewGroup viewGroupB = AlertController.b(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupB2 = AlertController.b(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupB3 = AlertController.b(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(com.citymarket.nuevaapp.R.id.scrollView);
        alertController.f10917A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        alertController.f10917A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupB2.findViewById(R.id.message);
        alertController.f10922F = textView;
        if (textView != null) {
            CharSequence charSequence = alertController.f10939f;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                alertController.f10917A.removeView(alertController.f10922F);
                if (alertController.f10940g != null) {
                    ViewGroup viewGroup2 = (ViewGroup) alertController.f10917A.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(alertController.f10917A);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(alertController.f10940g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupB2.setVisibility(8);
                }
            }
        }
        Button button = (Button) viewGroupB3.findViewById(R.id.button1);
        alertController.f10948o = button;
        AlertController.a aVar = alertController.f10933Q;
        button.setOnClickListener(aVar);
        boolean zIsEmpty = TextUtils.isEmpty(alertController.f10949p);
        int i13 = alertController.f10937d;
        if (zIsEmpty && alertController.f10951r == null) {
            alertController.f10948o.setVisibility(8);
            i10 = 0;
        } else {
            alertController.f10948o.setText(alertController.f10949p);
            Drawable drawable = alertController.f10951r;
            if (drawable != null) {
                drawable.setBounds(0, 0, i13, i13);
                alertController.f10948o.setCompoundDrawables(alertController.f10951r, null, null, null);
            }
            alertController.f10948o.setVisibility(0);
            i10 = 1;
        }
        Button button2 = (Button) viewGroupB3.findViewById(R.id.button2);
        alertController.f10952s = button2;
        button2.setOnClickListener(aVar);
        if (TextUtils.isEmpty(alertController.f10953t) && alertController.f10955v == null) {
            alertController.f10952s.setVisibility(8);
        } else {
            alertController.f10952s.setText(alertController.f10953t);
            Drawable drawable2 = alertController.f10955v;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, i13, i13);
                alertController.f10952s.setCompoundDrawables(alertController.f10955v, null, null, null);
            }
            alertController.f10952s.setVisibility(0);
            i10 |= 2;
        }
        Button button3 = (Button) viewGroupB3.findViewById(R.id.button3);
        alertController.f10956w = button3;
        button3.setOnClickListener(aVar);
        if (TextUtils.isEmpty(alertController.f10957x) && alertController.f10959z == null) {
            alertController.f10956w.setVisibility(8);
            view = null;
        } else {
            alertController.f10956w.setText(alertController.f10957x);
            Drawable drawable3 = alertController.f10959z;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, i13, i13);
                view = null;
                alertController.f10956w.setCompoundDrawables(alertController.f10959z, null, null, null);
            } else {
                view = null;
            }
            alertController.f10956w.setVisibility(0);
            i10 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(com.citymarket.nuevaapp.R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data == 0) {
            i11 = 2;
        } else if (i10 == 1) {
            Button button4 = alertController.f10948o;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
            layoutParams.gravity = 1;
            layoutParams.weight = 0.5f;
            button4.setLayoutParams(layoutParams);
            i11 = 2;
        } else {
            i11 = 2;
            if (i10 == 2) {
                Button button5 = alertController.f10952s;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (i10 == 4) {
                Button button6 = alertController.f10956w;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (i10 == 0) {
            viewGroupB3.setVisibility(8);
        }
        if (alertController.f10923G != null) {
            viewGroupB.addView(alertController.f10923G, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(com.citymarket.nuevaapp.R.id.title_template).setVisibility(8);
        } else {
            alertController.f10920D = (ImageView) window.findViewById(R.id.icon);
            if (TextUtils.isEmpty(alertController.f10938e) || !alertController.f10931O) {
                window.findViewById(com.citymarket.nuevaapp.R.id.title_template).setVisibility(8);
                alertController.f10920D.setVisibility(8);
                viewGroupB.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(com.citymarket.nuevaapp.R.id.alertTitle);
                alertController.f10921E = textView2;
                textView2.setText(alertController.f10938e);
                int i14 = alertController.f10918B;
                if (i14 != 0) {
                    alertController.f10920D.setImageResource(i14);
                } else {
                    Drawable drawable4 = alertController.f10919C;
                    if (drawable4 != null) {
                        alertController.f10920D.setImageDrawable(drawable4);
                    } else {
                        alertController.f10921E.setPadding(alertController.f10920D.getPaddingLeft(), alertController.f10920D.getPaddingTop(), alertController.f10920D.getPaddingRight(), alertController.f10920D.getPaddingBottom());
                        alertController.f10920D.setVisibility(8);
                    }
                }
            }
        }
        boolean z11 = viewGroup.getVisibility() != 8;
        int i15 = (viewGroupB == null || viewGroupB.getVisibility() == 8) ? 0 : 1;
        boolean z12 = viewGroupB3.getVisibility() != 8;
        if (!z12 && (viewFindViewById = viewGroupB2.findViewById(com.citymarket.nuevaapp.R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i15 != 0) {
            NestedScrollView nestedScrollView2 = alertController.f10917A;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = (alertController.f10939f == null && alertController.f10940g == null) ? view : viewGroupB.findViewById(com.citymarket.nuevaapp.R.id.titleDividerNoCustom);
            i12 = 0;
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            i12 = 0;
            View viewFindViewById10 = viewGroupB2.findViewById(com.citymarket.nuevaapp.R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController.RecycleListView recycleListView = alertController.f10940g;
        if (recycleListView != null) {
            recycleListView.getClass();
            if (!z12 || i15 == 0) {
                recycleListView.setPadding(recycleListView.getPaddingLeft(), i15 != 0 ? recycleListView.getPaddingTop() : recycleListView.f10960a, recycleListView.getPaddingRight(), z12 ? recycleListView.getPaddingBottom() : recycleListView.f10961b);
            }
        }
        if (!z11) {
            View view2 = alertController.f10940g;
            if (view2 == null) {
                view2 = alertController.f10917A;
            }
            if (view2 != null) {
                int i16 = i15 | (z12 ? i11 : i12);
                View viewFindViewById11 = window.findViewById(com.citymarket.nuevaapp.R.id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(com.citymarket.nuevaapp.R.id.scrollIndicatorDown);
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                L.e.d(view2, i16, 3);
                if (viewFindViewById11 != null) {
                    viewGroupB2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupB2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController.RecycleListView recycleListView2 = alertController.f10940g;
        if (recycleListView2 == null || (listAdapter = alertController.f10924H) == null) {
            return;
        }
        recycleListView2.setAdapter(listAdapter);
        int i17 = alertController.f10925I;
        if (i17 > -1) {
            recycleListView2.setItemChecked(i17, true);
            recycleListView2.setSelection(i17);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f11015f.f10917A;
        if (nestedScrollView == null || !nestedScrollView.d(keyEvent)) {
            return super.onKeyDown(i10, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i10, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f11015f.f10917A;
        if (nestedScrollView == null || !nestedScrollView.d(keyEvent)) {
            return super.onKeyUp(i10, keyEvent);
        }
        return true;
    }

    @Override // p158k.n, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        AlertController alertController = this.f11015f;
        alertController.f10938e = charSequence;
        TextView textView = alertController.f10921E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
