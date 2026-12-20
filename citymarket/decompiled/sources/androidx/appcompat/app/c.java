package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AlertController;
import com.medallia.digital.mobilesdk.j3;

/* loaded from: classes.dex */
public class c extends y implements DialogInterface {

    /* renamed from: a, reason: collision with root package name */
    final AlertController f1050a;

    public static class a {
        private final AlertController.f P;
        private final int mTheme;

        public a(Context context) {
            this(context, c.f(context, 0));
        }

        public c create() {
            c cVar = new c(this.P.f990a, this.mTheme);
            this.P.a(cVar.f1050a);
            cVar.setCancelable(this.P.f1007r);
            if (this.P.f1007r) {
                cVar.setCanceledOnTouchOutside(true);
            }
            cVar.setOnCancelListener(this.P.f1008s);
            cVar.setOnDismissListener(this.P.f1009t);
            DialogInterface.OnKeyListener onKeyListener = this.P.f1010u;
            if (onKeyListener != null) {
                cVar.setOnKeyListener(onKeyListener);
            }
            return cVar;
        }

        public Context getContext() {
            return this.P.f990a;
        }

        public a setAdapter(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.P;
            fVar.f1012w = listAdapter;
            fVar.f1013x = onClickListener;
            return this;
        }

        public a setCancelable(boolean z10) {
            this.P.f1007r = z10;
            return this;
        }

        public a setCursor(Cursor cursor, DialogInterface.OnClickListener onClickListener, String str) {
            AlertController.f fVar = this.P;
            fVar.K = cursor;
            fVar.L = str;
            fVar.f1013x = onClickListener;
            return this;
        }

        public a setCustomTitle(View view) {
            this.P.f996g = view;
            return this;
        }

        public a setIcon(int i10) {
            this.P.f992c = i10;
            return this;
        }

        public a setIconAttribute(int i10) {
            TypedValue typedValue = new TypedValue();
            this.P.f990a.getTheme().resolveAttribute(i10, typedValue, true);
            this.P.f992c = typedValue.resourceId;
            return this;
        }

        @Deprecated
        public a setInverseBackgroundForced(boolean z10) {
            this.P.N = z10;
            return this;
        }

        public a setItems(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.P;
            fVar.f1011v = fVar.f990a.getResources().getTextArray(i10);
            this.P.f1013x = onClickListener;
            return this;
        }

        public a setMessage(int i10) {
            AlertController.f fVar = this.P;
            fVar.f997h = fVar.f990a.getText(i10);
            return this;
        }

        public a setMultiChoiceItems(int i10, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.f fVar = this.P;
            fVar.f1011v = fVar.f990a.getResources().getTextArray(i10);
            AlertController.f fVar2 = this.P;
            fVar2.J = onMultiChoiceClickListener;
            fVar2.F = zArr;
            fVar2.G = true;
            return this;
        }

        public a setNegativeButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.P;
            fVar.f1001l = fVar.f990a.getText(i10);
            this.P.f1003n = onClickListener;
            return this;
        }

        public a setNegativeButtonIcon(Drawable drawable) {
            this.P.f1002m = drawable;
            return this;
        }

        public a setNeutralButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.P;
            fVar.f1004o = fVar.f990a.getText(i10);
            this.P.f1006q = onClickListener;
            return this;
        }

        public a setNeutralButtonIcon(Drawable drawable) {
            this.P.f1005p = drawable;
            return this;
        }

        public a setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
            this.P.f1008s = onCancelListener;
            return this;
        }

        public a setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
            this.P.f1009t = onDismissListener;
            return this;
        }

        public a setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
            this.P.O = onItemSelectedListener;
            return this;
        }

        public a setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
            this.P.f1010u = onKeyListener;
            return this;
        }

        public a setPositiveButton(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.P;
            fVar.f998i = fVar.f990a.getText(i10);
            this.P.f1000k = onClickListener;
            return this;
        }

        public a setPositiveButtonIcon(Drawable drawable) {
            this.P.f999j = drawable;
            return this;
        }

        public a setRecycleOnMeasureEnabled(boolean z10) {
            this.P.P = z10;
            return this;
        }

        public a setSingleChoiceItems(int i10, int i11, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.P;
            fVar.f1011v = fVar.f990a.getResources().getTextArray(i10);
            AlertController.f fVar2 = this.P;
            fVar2.f1013x = onClickListener;
            fVar2.I = i11;
            fVar2.H = true;
            return this;
        }

        public a setTitle(int i10) {
            AlertController.f fVar = this.P;
            fVar.f995f = fVar.f990a.getText(i10);
            return this;
        }

        public a setView(int i10) {
            AlertController.f fVar = this.P;
            fVar.f1015z = null;
            fVar.f1014y = i10;
            fVar.E = false;
            return this;
        }

        public c show() {
            c create = create();
            create.show();
            return create;
        }

        public a(Context context, int i10) {
            this.P = new AlertController.f(new ContextThemeWrapper(context, c.f(context, i10)));
            this.mTheme = i10;
        }

        public a setIcon(Drawable drawable) {
            this.P.f993d = drawable;
            return this;
        }

        public a setItems(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.P;
            fVar.f1011v = charSequenceArr;
            fVar.f1013x = onClickListener;
            return this;
        }

        public a setMessage(CharSequence charSequence) {
            this.P.f997h = charSequence;
            return this;
        }

        public a setMultiChoiceItems(Cursor cursor, String str, String str2, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.f fVar = this.P;
            fVar.K = cursor;
            fVar.J = onMultiChoiceClickListener;
            fVar.M = str;
            fVar.L = str2;
            fVar.G = true;
            return this;
        }

        public a setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.P;
            fVar.f1001l = charSequence;
            fVar.f1003n = onClickListener;
            return this;
        }

        public a setNeutralButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.P;
            fVar.f1004o = charSequence;
            fVar.f1006q = onClickListener;
            return this;
        }

        public a setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.P;
            fVar.f998i = charSequence;
            fVar.f1000k = onClickListener;
            return this;
        }

        public a setSingleChoiceItems(Cursor cursor, int i10, String str, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.P;
            fVar.K = cursor;
            fVar.f1013x = onClickListener;
            fVar.I = i10;
            fVar.L = str;
            fVar.H = true;
            return this;
        }

        public a setTitle(CharSequence charSequence) {
            this.P.f995f = charSequence;
            return this;
        }

        public a setView(View view) {
            AlertController.f fVar = this.P;
            fVar.f1015z = view;
            fVar.f1014y = 0;
            fVar.E = false;
            return this;
        }

        public a setMultiChoiceItems(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.f fVar = this.P;
            fVar.f1011v = charSequenceArr;
            fVar.J = onMultiChoiceClickListener;
            fVar.F = zArr;
            fVar.G = true;
            return this;
        }

        public a setSingleChoiceItems(ListAdapter listAdapter, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.P;
            fVar.f1012w = listAdapter;
            fVar.f1013x = onClickListener;
            fVar.I = i10;
            fVar.H = true;
            return this;
        }

        @Deprecated
        public a setView(View view, int i10, int i11, int i12, int i13) {
            AlertController.f fVar = this.P;
            fVar.f1015z = view;
            fVar.f1014y = 0;
            fVar.E = true;
            fVar.A = i10;
            fVar.B = i11;
            fVar.C = i12;
            fVar.D = i13;
            return this;
        }

        public a setSingleChoiceItems(CharSequence[] charSequenceArr, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.P;
            fVar.f1011v = charSequenceArr;
            fVar.f1013x = onClickListener;
            fVar.I = i10;
            fVar.H = true;
            return this;
        }
    }

    protected c(Context context, int i10) {
        super(context, f(context, i10));
        this.f1050a = new AlertController(getContext(), this, getWindow());
    }

    static int f(Context context, int i10) {
        if (((i10 >>> 24) & j3.f23711c) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(f.a.f27464m, typedValue, true);
        return typedValue.resourceId;
    }

    public Button d(int i10) {
        return this.f1050a.c(i10);
    }

    public ListView e() {
        return this.f1050a.e();
    }

    @Override // androidx.appcompat.app.y, androidx.activity.g, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1050a.f();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.f1050a.h(i10, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.f1050a.i(i10, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // androidx.appcompat.app.y, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f1050a.r(charSequence);
    }
}
