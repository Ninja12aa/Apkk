package f6;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.genexus.android.core.controls.GxTextView;
import com.genexus.android.core.controls.c1;
import k3.w;
import n5.t;

/* loaded from: classes.dex */
public final class c extends LinearLayout implements c1, d3.g, d3.j {

    /* renamed from: g, reason: collision with root package name */
    public static final a f27802g = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final d5.c f27803a;

    /* renamed from: b, reason: collision with root package name */
    private final w f27804b;

    /* renamed from: c, reason: collision with root package name */
    private final TextView f27805c;

    /* renamed from: d, reason: collision with root package name */
    private final Button f27806d;

    /* renamed from: e, reason: collision with root package name */
    private final d f27807e;

    /* renamed from: f, reason: collision with root package name */
    private final View.OnClickListener f27808f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(final Context context, d5.c cVar, w wVar) {
        super(context);
        aa.k.f(context, "context");
        aa.k.f(cVar, "coordinator");
        aa.k.f(wVar, "definition");
        this.f27803a = cVar;
        this.f27804b = wVar;
        this.f27807e = new d(context, wVar.W0());
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: f6.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c.h(context, this, view);
            }
        };
        this.f27808f = onClickListener;
        EditText editText = new EditText(context);
        this.f27805c = editText;
        editText.setEnabled(false);
        Button button = new Button(context);
        this.f27806d = button;
        button.setText(q.f27832a);
        button.setOnClickListener(onClickListener);
        addView(editText, new LinearLayout.LayoutParams(-1, -1, 1.0f));
        addView(button, new LinearLayout.LayoutParams(-2, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(Context context, final c cVar, View view) {
        aa.k.f(context, "$context");
        aa.k.f(cVar, "this$0");
        final Activity activity = (Activity) context;
        cVar.f27807e.e(activity, new Runnable() { // from class: f6.b
            @Override // java.lang.Runnable
            public final void run() {
                c.j(c.this, activity);
            }
        }, null).l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(c cVar, Activity activity) {
        aa.k.f(cVar, "this$0");
        aa.k.f(activity, "$activity");
        com.genexus.android.core.activities.b f10 = cVar.f27803a.p().f();
        if (f10 != null) {
            f10.T(cVar);
        }
        activity.startActivityForResult(cVar.f27807e.c(), 12734);
    }

    @Override // d3.g
    public void C(p3.j jVar) {
        aa.k.f(jVar, "themeClass");
        t.N(this.f27805c, jVar);
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getEditControl() {
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxTag() {
        Object tag = this.f27805c.getTag();
        aa.k.d(tag, "null cannot be cast to non-null type kotlin.String");
        return (String) tag;
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxValue() {
        return this.f27805c.getText().toString();
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        return new GxTextView(getContext(), this.f27804b);
    }

    @Override // d3.j
    public boolean k(int i10, int i11, Intent intent) {
        if (i10 != 12734) {
            return false;
        }
        if (i11 == -1) {
            String stringExtra = intent != null ? intent.getStringExtra("result") : null;
            if (stringExtra != null) {
                CharSequence text = this.f27805c.getText();
                this.f27805c.setText(stringExtra);
                if (!TextUtils.equals(text, stringExtra)) {
                    this.f27803a.x(this, true);
                }
            }
        }
        return true;
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return isEnabled();
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        this.f27806d.setEnabled(z10);
        super.setEnabled(z10);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        aa.k.f(str, "tag");
        this.f27805c.setTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        aa.k.f(str, "value");
        this.f27805c.setText(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
        aa.k.f(intent, "data");
    }
}
