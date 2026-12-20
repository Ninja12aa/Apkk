package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.citymarket.nuevaapp.R;
import java.lang.ref.WeakReference;
import p158k.n;

/* JADX INFO: loaded from: classes.dex */
public class AlertController {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public NestedScrollView f10917A;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Drawable f10919C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public ImageView f10920D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public TextView f10921E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public TextView f10922F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public View f10923G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public ListAdapter f10924H;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final int f10926J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final int f10927K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final int f10928L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final int f10929M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final int f10930N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final boolean f10931O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final c f10932P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f10935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window f10936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f10938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f10939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RecycleListView f10940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f10941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10942i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10943j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10944k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10945l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10946m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Button f10948o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f10949p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Message f10950q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Drawable f10951r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Button f10952s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public CharSequence f10953t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Message f10954u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Drawable f10955v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Button f10956w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f10957x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Message f10958y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Drawable f10959z;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f10947n = false;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public int f10918B = 0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public int f10925I = -1;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final a f10933Q = new a();

    public static class RecycleListView extends ListView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10961b;

        public RecycleListView(Context context) {
            this(context, null);
        }

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p142j.a.f30507u);
            this.f10961b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, -1);
            this.f10960a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, -1);
        }
    }

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Message messageObtain;
            Message message;
            Message message2;
            Message message3;
            AlertController alertController = AlertController.this;
            if (view == alertController.f10948o && (message3 = alertController.f10950q) != null) {
                messageObtain = Message.obtain(message3);
            } else if (view != alertController.f10952s || (message2 = alertController.f10954u) == null) {
                messageObtain = (view != alertController.f10956w || (message = alertController.f10958y) == null) ? null : Message.obtain(message);
            } else {
                messageObtain = Message.obtain(message2);
            }
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            alertController.f10932P.obtainMessage(1, alertController.f10935b).sendToTarget();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public int f10963A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f10964B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f10965C;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public boolean[] f10967E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public boolean f10968F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public boolean f10969G;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public DialogInterface.OnMultiChoiceClickListener f10971I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public Cursor f10972J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public String f10973K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public String f10974L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public AdapterView.OnItemSelectedListener f10975M;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f10976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LayoutInflater f10977b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Drawable f10979d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public CharSequence f10980e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public View f10981f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public CharSequence f10982g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public CharSequence f10983h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Drawable f10984i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public DialogInterface.OnClickListener f10985j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public CharSequence f10986k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public Drawable f10987l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public DialogInterface.OnClickListener f10988m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public CharSequence f10989n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public Drawable f10990o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public DialogInterface.OnClickListener f10991p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public DialogInterface.OnCancelListener f10993r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public DialogInterface.OnDismissListener f10994s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public DialogInterface.OnKeyListener f10995t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public CharSequence[] f10996u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public ListAdapter f10997v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public DialogInterface.OnClickListener f10998w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f10999x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public View f11000y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f11001z;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f10978c = 0;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public boolean f10966D = false;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public int f10970H = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f10992q = true;

        public b(Context context) {
            this.f10976a = context;
            this.f10977b = (LayoutInflater) context.getSystemService("layout_inflater");
        }
    }

    public static final class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<DialogInterface> f11002a;

        public c(DialogInterface dialogInterface) {
            this.f11002a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == -3 || i10 == -2 || i10 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f11002a.get(), message.what);
            } else {
                if (i10 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    public static class d extends ArrayAdapter<CharSequence> {
        public d(Context context, int i10, int i11, CharSequence[] charSequenceArr) {
            super(context, i10, i11, charSequenceArr);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public final long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public final boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, n nVar, Window window) {
        this.f10934a = context;
        this.f10935b = nVar;
        this.f10936c = window;
        this.f10932P = new c(nVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, p142j.a.f30491e, R.attr.alertDialogStyle, 0);
        this.f10926J = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.f10927K = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f10928L = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f10929M = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.f10930N = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.f10931O = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.f10937d = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        nVar.d().v(1);
    }

    public static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static ViewGroup b(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public final void c(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Drawable drawable) {
        Message messageObtainMessage = onClickListener != null ? this.f10932P.obtainMessage(i10, onClickListener) : null;
        if (i10 == -3) {
            this.f10957x = charSequence;
            this.f10958y = messageObtainMessage;
            this.f10959z = drawable;
        } else if (i10 == -2) {
            this.f10953t = charSequence;
            this.f10954u = messageObtainMessage;
            this.f10955v = drawable;
        } else {
            if (i10 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f10949p = charSequence;
            this.f10950q = messageObtainMessage;
            this.f10951r = drawable;
        }
    }
}
