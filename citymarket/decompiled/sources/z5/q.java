package z5;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Locale;
import q5.q0;
import q5.s0;

/* loaded from: classes.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    private final Activity f36857a;

    /* renamed from: b, reason: collision with root package name */
    private final TextView f36858b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f36859c;

    /* renamed from: d, reason: collision with root package name */
    private View.OnClickListener f36860d = new a();

    /* renamed from: e, reason: collision with root package name */
    private View.OnClickListener f36861e = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            q.this.b();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            q.this.a();
        }
    }

    public q(Activity activity, boolean z10) {
        this.f36857a = activity;
        activity.setTitle(s0.f32959g);
        this.f36858b = (TextView) activity.findViewById(q0.f32945e);
        Button button = (Button) activity.findViewById(q0.f32942b);
        Button button2 = (Button) activity.findViewById(q0.f32941a);
        button.setOnClickListener(this.f36860d);
        button2.setOnClickListener(this.f36861e);
        if (z10) {
            return;
        }
        button.setVisibility(8);
        button2.setVisibility(8);
    }

    public void a() {
        this.f36857a.setResult(0);
        this.f36857a.finish();
    }

    public void b() {
        if (this.f36859c) {
            Intent intent = new Intent();
            intent.putExtra(FirebaseAnalytics.Param.LOCATION, this.f36858b.getText().toString());
            this.f36857a.setResult(-1, intent);
            this.f36857a.finish();
        }
    }

    public void c(i4.m mVar) {
        this.f36859c = true;
        this.f36858b.setText(String.format(Locale.US, "%.5f, %.5f", Double.valueOf(mVar.b()), Double.valueOf(mVar.a())));
    }
}
