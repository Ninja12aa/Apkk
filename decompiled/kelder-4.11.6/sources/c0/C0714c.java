package c0;

import B.AbstractC0020i;
import B.B0;
import D.W0;
import F2.AbstractC0143t;
import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Size;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: c0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0714c {

    /* renamed from: a, reason: collision with root package name */
    public Object f6411a;

    /* renamed from: b, reason: collision with root package name */
    public Object f6412b;

    /* renamed from: c, reason: collision with root package name */
    public Serializable f6413c;

    /* renamed from: e, reason: collision with root package name */
    public Object f6415e;

    /* renamed from: f, reason: collision with root package name */
    public Object f6416f;

    /* renamed from: g, reason: collision with root package name */
    public Object f6417g;

    /* renamed from: h, reason: collision with root package name */
    public Object f6418h;

    /* renamed from: d, reason: collision with root package name */
    public Object f6414d = new J3.c(this);

    /* renamed from: i, reason: collision with root package name */
    public Object f6419i = new ArrayList();

    public C0714c(c3.p pVar, Context context, GoogleMapOptions googleMapOptions) {
        this.f6415e = pVar;
        this.f6416f = context;
        this.f6418h = googleMapOptions;
    }

    public static void b(c3.p pVar) {
        C2.f fVar = C2.f.f819e;
        Context context = pVar.getContext();
        int c6 = fVar.c(context, C2.g.f821a);
        String b2 = AbstractC0143t.b(context, c6);
        String c7 = AbstractC0143t.c(context, c6);
        LinearLayout linearLayout = new LinearLayout(pVar.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        pVar.addView(linearLayout);
        TextView textView = new TextView(pVar.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(b2);
        linearLayout.addView(textView);
        Intent b4 = fVar.b(c6, context, null);
        if (b4 != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(c7);
            linearLayout.addView(button);
            button.setOnClickListener(new O2.d(context, b4));
        }
    }

    public C0715d a() {
        String str = ((String) this.f6411a) == null ? " mimeType" : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        if (((W0) this.f6417g) == null) {
            str = AbstractC0020i.i(str, " inputTimebase");
        }
        if (((Size) this.f6418h) == null) {
            str = AbstractC0020i.i(str, " resolution");
        }
        if (((C0716e) this.f6419i) == null) {
            str = AbstractC0020i.i(str, " dataSpace");
        }
        if (((Integer) this.f6414d) == null) {
            str = AbstractC0020i.i(str, " frameRate");
        }
        if (((Integer) this.f6416f) == null) {
            str = AbstractC0020i.i(str, " bitrate");
        }
        if (str.isEmpty()) {
            return new C0715d((String) this.f6411a, ((Integer) this.f6412b).intValue(), (W0) this.f6417g, (Size) this.f6418h, ((Integer) this.f6413c).intValue(), (C0716e) this.f6419i, ((Integer) this.f6414d).intValue(), ((Integer) this.f6415e).intValue(), ((Integer) this.f6416f).intValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public void c(int i5) {
        while (!((LinkedList) this.f6413c).isEmpty() && ((O2.f) ((LinkedList) this.f6413c).getLast()).a() >= i5) {
            ((LinkedList) this.f6413c).removeLast();
        }
    }

    public void d(Bundle bundle, O2.f fVar) {
        if (((B0) this.f6411a) != null) {
            fVar.b();
            return;
        }
        if (((LinkedList) this.f6413c) == null) {
            this.f6413c = new LinkedList();
        }
        ((LinkedList) this.f6413c).add(fVar);
        if (bundle != null) {
            Bundle bundle2 = (Bundle) this.f6412b;
            if (bundle2 == null) {
                this.f6412b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        J3.c cVar = (J3.c) this.f6414d;
        this.f6417g = cVar;
        if (cVar == null || ((B0) this.f6411a) != null) {
            return;
        }
        try {
            Context context = (Context) this.f6416f;
            synchronized (c3.r.class) {
                c3.r.a(context, null, null);
            }
            d3.h P5 = d3.e.a(context, null).P(new O2.b(context), (GoogleMapOptions) this.f6418h);
            if (P5 == null) {
                return;
            }
            ((J3.c) this.f6417g).D(new B0((c3.p) this.f6415e, P5));
            ArrayList arrayList = (ArrayList) this.f6419i;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((B0) this.f6411a).n((c3.s) it.next());
            }
            arrayList.clear();
        } catch (C2.h unused) {
        } catch (RemoteException e6) {
            throw new e3.x(e6);
        }
    }
}
