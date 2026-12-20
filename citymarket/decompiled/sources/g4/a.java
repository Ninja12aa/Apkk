package g4;

import android.R;
import android.view.View;
import android.widget.TextView;
import n5.t;

/* loaded from: classes.dex */
abstract class a {
    static void a(View view, p3.j jVar, boolean z10) {
        TextView textView;
        if (jVar == null || (textView = (TextView) n5.d.a(TextView.class, view.findViewById(R.id.text1))) == null) {
            return;
        }
        t.N(textView, jVar);
        if (z10) {
            t.J(textView, jVar, n5.a.f31544d);
        }
    }
}
