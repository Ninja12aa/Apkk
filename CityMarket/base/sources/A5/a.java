package A5;

import O5.C0978d;
import O5.o;
import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.util.LinkedList;
import p227o5.C3128e;
import p227o5.C3129f;
import p275r5.B;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T extends o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LinkedList f125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f126d = new d(this);

    public static void b(@NonNull C0978d c0978d) {
        C3128e c3128e = C3128e.f33900e;
        Context context = c0978d.getContext();
        int iC = c3128e.c(context, C3129f.f33902a);
        String strB = B.b(context, iC);
        String strC = B.c(context, iC);
        LinearLayout linearLayout = new LinearLayout(c0978d.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        c0978d.addView(linearLayout);
        TextView textView = new TextView(c0978d.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(strB);
        linearLayout.addView(textView);
        Intent intentB = c3128e.b(context, iC, null);
        if (intentB != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(strC);
            linearLayout.addView(button);
            button.setOnClickListener(new f(context, intentB));
        }
    }

    public abstract void a(@NonNull d dVar);

    public final void c(int i10) {
        while (!this.f125c.isEmpty() && ((i) this.f125c.getLast()).d() >= i10) {
            this.f125c.removeLast();
        }
    }

    public final void d(Bundle bundle, i iVar) {
        if (this.f123a != null) {
            iVar.e();
            return;
        }
        if (this.f125c == null) {
            this.f125c = new LinkedList();
        }
        this.f125c.add(iVar);
        if (bundle != null) {
            Bundle bundle2 = this.f124b;
            if (bundle2 == null) {
                this.f124b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        a(this.f126d);
    }
}
