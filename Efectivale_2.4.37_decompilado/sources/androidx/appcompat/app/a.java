package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AlertController;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a extends j implements DialogInterface {

    /* renamed from: i, reason: collision with root package name */
    final AlertController f749i;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.appcompat.app.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0009a {

        /* renamed from: a, reason: collision with root package name */
        private final AlertController.AlertParams f750a;

        /* renamed from: b, reason: collision with root package name */
        private final int f751b;

        public C0009a(Context context) {
            this(context, a.j(context, 0));
        }

        public a a() {
            a aVar = new a(this.f750a.f620a, this.f751b);
            this.f750a.a(aVar.f749i);
            aVar.setCancelable(this.f750a.f637r);
            if (this.f750a.f637r) {
                aVar.setCanceledOnTouchOutside(true);
            }
            aVar.setOnCancelListener(this.f750a.f638s);
            aVar.setOnDismissListener(this.f750a.f639t);
            DialogInterface.OnKeyListener onKeyListener = this.f750a.f640u;
            if (onKeyListener != null) {
                aVar.setOnKeyListener(onKeyListener);
            }
            return aVar;
        }

        public Context b() {
            return this.f750a.f620a;
        }

        public C0009a c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f750a;
            alertParams.f642w = listAdapter;
            alertParams.f643x = onClickListener;
            return this;
        }

        public C0009a d(boolean z6) {
            this.f750a.f637r = z6;
            return this;
        }

        public C0009a e(View view) {
            this.f750a.f626g = view;
            return this;
        }

        public C0009a f(Drawable drawable) {
            this.f750a.f623d = drawable;
            return this;
        }

        public C0009a g(CharSequence charSequence) {
            this.f750a.f627h = charSequence;
            return this;
        }

        public C0009a h(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f750a;
            alertParams.f631l = charSequence;
            alertParams.f633n = onClickListener;
            return this;
        }

        public C0009a i(DialogInterface.OnKeyListener onKeyListener) {
            this.f750a.f640u = onKeyListener;
            return this;
        }

        public C0009a j(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f750a;
            alertParams.f628i = charSequence;
            alertParams.f630k = onClickListener;
            return this;
        }

        public C0009a k(ListAdapter listAdapter, int i6, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f750a;
            alertParams.f642w = listAdapter;
            alertParams.f643x = onClickListener;
            alertParams.I = i6;
            alertParams.H = true;
            return this;
        }

        public C0009a l(CharSequence charSequence) {
            this.f750a.f625f = charSequence;
            return this;
        }

        public C0009a m(View view) {
            AlertController.AlertParams alertParams = this.f750a;
            alertParams.f645z = view;
            alertParams.f644y = 0;
            alertParams.E = false;
            return this;
        }

        public a n() {
            a a7 = a();
            a7.show();
            return a7;
        }

        public C0009a(Context context, int i6) {
            this.f750a = new AlertController.AlertParams(new ContextThemeWrapper(context, a.j(context, i6)));
            this.f751b = i6;
        }
    }

    protected a(Context context, int i6) {
        super(context, j(context, i6));
        this.f749i = new AlertController(getContext(), this, getWindow());
    }

    static int j(Context context, int i6) {
        if (((i6 >>> 24) & 255) >= 1) {
            return i6;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(c.a.f5435l, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView i() {
        return this.f749i.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.j, androidx.activity.g, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f749i.e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (this.f749i.f(i6, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i6, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i6, KeyEvent keyEvent) {
        if (this.f749i.g(i6, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i6, keyEvent);
    }

    @Override // androidx.appcompat.app.j, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f749i.p(charSequence);
    }
}
