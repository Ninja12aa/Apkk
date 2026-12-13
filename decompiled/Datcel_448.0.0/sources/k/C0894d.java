package k;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.linn.datcel.R;
import j.AbstractC0847a;
import java.lang.ref.WeakReference;

/* renamed from: k.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0894d {

    /* renamed from: A, reason: collision with root package name */
    public final int f13534A;

    /* renamed from: B, reason: collision with root package name */
    public final int f13535B;

    /* renamed from: C, reason: collision with root package name */
    public final int f13536C;

    /* renamed from: D, reason: collision with root package name */
    public final boolean f13537D;

    /* renamed from: E, reason: collision with root package name */
    public final J2.F f13538E;

    /* renamed from: a, reason: collision with root package name */
    public final Context f13540a;

    /* renamed from: b, reason: collision with root package name */
    public final DialogInterfaceC0895e f13541b;

    /* renamed from: c, reason: collision with root package name */
    public final Window f13542c;

    /* renamed from: d, reason: collision with root package name */
    public CharSequence f13543d;

    /* renamed from: e, reason: collision with root package name */
    public String f13544e;

    /* renamed from: f, reason: collision with root package name */
    public AlertController$RecycleListView f13545f;

    /* renamed from: g, reason: collision with root package name */
    public View f13546g;

    /* renamed from: i, reason: collision with root package name */
    public Button f13548i;

    /* renamed from: j, reason: collision with root package name */
    public CharSequence f13549j;

    /* renamed from: k, reason: collision with root package name */
    public Message f13550k;
    public Button l;
    public CharSequence m;

    /* renamed from: n, reason: collision with root package name */
    public Message f13551n;

    /* renamed from: o, reason: collision with root package name */
    public Button f13552o;

    /* renamed from: p, reason: collision with root package name */
    public CharSequence f13553p;

    /* renamed from: q, reason: collision with root package name */
    public Message f13554q;

    /* renamed from: r, reason: collision with root package name */
    public NestedScrollView f13555r;

    /* renamed from: s, reason: collision with root package name */
    public Drawable f13556s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f13557t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f13558u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f13559v;

    /* renamed from: w, reason: collision with root package name */
    public View f13560w;

    /* renamed from: x, reason: collision with root package name */
    public ListAdapter f13561x;

    /* renamed from: z, reason: collision with root package name */
    public final int f13563z;

    /* renamed from: h, reason: collision with root package name */
    public boolean f13547h = false;

    /* renamed from: y, reason: collision with root package name */
    public int f13562y = -1;

    /* renamed from: F, reason: collision with root package name */
    public final com.google.android.material.datepicker.j f13539F = new com.google.android.material.datepicker.j(this, 1);

    public C0894d(Context context, DialogInterfaceC0895e dialogInterfaceC0895e, Window window) {
        this.f13540a = context;
        this.f13541b = dialogInterfaceC0895e;
        this.f13542c = window;
        J2.F f9 = new J2.F();
        f9.f3484b = new WeakReference(dialogInterfaceC0895e);
        this.f13538E = f9;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC0847a.f13280e, R.attr.alertDialogStyle, 0);
        this.f13563z = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.getResourceId(2, 0);
        this.f13534A = obtainStyledAttributes.getResourceId(4, 0);
        obtainStyledAttributes.getResourceId(5, 0);
        this.f13535B = obtainStyledAttributes.getResourceId(7, 0);
        this.f13536C = obtainStyledAttributes.getResourceId(3, 0);
        this.f13537D = obtainStyledAttributes.getBoolean(6, true);
        obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        dialogInterfaceC0895e.e().h(1);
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

    public final void c(int i9, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Message obtainMessage = onClickListener != null ? this.f13538E.obtainMessage(i9, onClickListener) : null;
        if (i9 == -3) {
            this.f13553p = charSequence;
            this.f13554q = obtainMessage;
        } else if (i9 == -2) {
            this.m = charSequence;
            this.f13551n = obtainMessage;
        } else {
            if (i9 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f13549j = charSequence;
            this.f13550k = obtainMessage;
        }
    }
}
