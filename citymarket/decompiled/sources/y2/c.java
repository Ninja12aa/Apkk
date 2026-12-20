package y2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.genexus.android.core.controls.GxLinearLayout;
import com.genexus.android.core.controls.GxTextBlockTextView;
import com.genexus.android.websockets.WebSocketClient;
import com.google.common.net.HttpHeaders;
import i2.s;
import i2.t;
import i2.u;
import i2.w;
import java.util.List;
import u3.g0;
import y3.f0;

/* loaded from: classes.dex */
public class c extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    private final LayoutInflater f36227a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f36228b;

    /* renamed from: c, reason: collision with root package name */
    private final List f36229c;

    /* renamed from: d, reason: collision with root package name */
    private final List f36230d;

    /* renamed from: e, reason: collision with root package name */
    private final List f36231e;

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        TextView f36232a;

        /* renamed from: b, reason: collision with root package name */
        TextView f36233b;

        private b() {
        }
    }

    public c(Context context, List list, List list2, List list3) {
        this.f36227a = LayoutInflater.from(context);
        this.f36229c = list;
        this.f36230d = list2;
        this.f36231e = list3;
        this.f36228b = context;
    }

    private static boolean a(String str) {
        if (g0.f34473r.i(str)) {
            return str.equals(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED);
        }
        return true;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f36229c.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        return this.f36229c.get(i10);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00b4, code lost:
    
        if (r3.length() == 0) goto L15;
     */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View getView(int i10, View view, ViewGroup viewGroup) {
        b bVar;
        if (view == null) {
            view = this.f36227a.inflate(u.f29138h, viewGroup, false);
            bVar = new b();
            GxTextBlockTextView gxTextBlockTextView = (GxTextBlockTextView) view.findViewById(t.f29128x);
            GxTextBlockTextView gxTextBlockTextView2 = (GxTextBlockTextView) view.findViewById(t.f29083a0);
            gxTextBlockTextView.setGravity(16);
            gxTextBlockTextView2.setGravity(8388629);
            bVar.f36232a = gxTextBlockTextView;
            bVar.f36233b = gxTextBlockTextView2;
            gxTextBlockTextView.setGravity(16);
            bVar.f36233b.setGravity(8388629);
            view.setTag(bVar);
            ((ImageView) view.findViewById(t.H)).setImageResource(((Integer) y4.b.c(this.f36228b, Integer.valueOf(s.H), Integer.valueOf(s.I), Integer.valueOf(s.I))).intValue());
            f0.i(null, (GxLinearLayout) view.findViewById(t.f29104l), gxTextBlockTextView2, gxTextBlockTextView, null, null, null);
        } else {
            bVar = (b) view.getTag();
        }
        h3.a aVar = (h3.a) this.f36229c.get(i10);
        String e10 = aVar.e();
        String str = (String) this.f36230d.get(i10);
        String str2 = (String) this.f36231e.get(i10);
        TextView textView = bVar.f36232a;
        if (textView != null) {
            textView.setText(e10);
        }
        if (bVar.f36233b != null) {
            if (!aVar.g().equalsIgnoreCase("Standard")) {
                if (aVar.g().equalsIgnoreCase(HttpHeaders.RANGE)) {
                    if (!a(str) || !a(str2)) {
                        if (!a(str) && !a(str2)) {
                            str = String.format(g0.f34473r.q(w.f29188o), str, str2);
                        } else if (!a(str) && a(str2)) {
                            str = String.format(g0.f34473r.q(w.f29190p), str);
                        } else if (a(str) && !a(str2)) {
                            str = String.format(g0.f34473r.q(w.f29192q), str2);
                        }
                    }
                    str = (String) this.f36228b.getResources().getText(w.f29193q0);
                }
                bVar.f36233b.setText(str);
            }
        }
        return view;
    }
}
