package k;

import U.L;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.linn.datcel.R;
import java.util.WeakHashMap;
import q.C1144w0;

/* renamed from: k.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogInterfaceC0895e extends z implements DialogInterface {

    /* renamed from: f, reason: collision with root package name */
    public final C0894d f13564f;

    public DialogInterfaceC0895e(ContextThemeWrapper contextThemeWrapper, int i9) {
        super(contextThemeWrapper, h(contextThemeWrapper, i9));
        this.f13564f = new C0894d(getContext(), this, getWindow());
    }

    public static int h(Context context, int i9) {
        if (((i9 >>> 24) & 255) >= 1) {
            return i9;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02c8  */
    @Override // k.z, f.m, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        int i9;
        int i10;
        int i11;
        boolean z8;
        int i12;
        boolean z9;
        AlertController$RecycleListView alertController$RecycleListView;
        AlertController$RecycleListView alertController$RecycleListView2;
        ListAdapter listAdapter;
        View findViewById;
        super.onCreate(bundle);
        C0894d c0894d = this.f13564f;
        c0894d.f13541b.setContentView(c0894d.f13563z);
        Window window = c0894d.f13542c;
        View findViewById2 = window.findViewById(R.id.parentPanel);
        View findViewById3 = findViewById2.findViewById(R.id.topPanel);
        View findViewById4 = findViewById2.findViewById(R.id.contentPanel);
        View findViewById5 = findViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) findViewById2.findViewById(R.id.customPanel);
        View view = c0894d.f13546g;
        if (view == null) {
            view = null;
        }
        boolean z10 = view != null;
        if (!z10 || !C0894d.a(view)) {
            window.setFlags(131072, 131072);
        }
        if (z10) {
            i9 = 2;
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (c0894d.f13547h) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (c0894d.f13545f != null) {
                ((LinearLayout.LayoutParams) ((C1144w0) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            i9 = 2;
            viewGroup.setVisibility(8);
        }
        View findViewById6 = viewGroup.findViewById(R.id.topPanel);
        View findViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View findViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup b9 = C0894d.b(findViewById6, findViewById3);
        ViewGroup b10 = C0894d.b(findViewById7, findViewById4);
        ViewGroup b11 = C0894d.b(findViewById8, findViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        c0894d.f13555r = nestedScrollView;
        nestedScrollView.setFocusable(false);
        c0894d.f13555r.setNestedScrollingEnabled(false);
        TextView textView = (TextView) b10.findViewById(android.R.id.message);
        c0894d.f13559v = textView;
        if (textView != null) {
            String str = c0894d.f13544e;
            if (str != null) {
                textView.setText(str);
            } else {
                textView.setVisibility(8);
                c0894d.f13555r.removeView(c0894d.f13559v);
                if (c0894d.f13545f != null) {
                    ViewGroup viewGroup2 = (ViewGroup) c0894d.f13555r.getParent();
                    int indexOfChild = viewGroup2.indexOfChild(c0894d.f13555r);
                    viewGroup2.removeViewAt(indexOfChild);
                    viewGroup2.addView(c0894d.f13545f, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    b10.setVisibility(8);
                }
            }
        }
        Button button = (Button) b11.findViewById(android.R.id.button1);
        c0894d.f13548i = button;
        com.google.android.material.datepicker.j jVar = c0894d.f13539F;
        button.setOnClickListener(jVar);
        if (TextUtils.isEmpty(c0894d.f13549j)) {
            c0894d.f13548i.setVisibility(8);
            i10 = 0;
        } else {
            c0894d.f13548i.setText(c0894d.f13549j);
            c0894d.f13548i.setVisibility(0);
            i10 = 1;
        }
        Button button2 = (Button) b11.findViewById(android.R.id.button2);
        c0894d.l = button2;
        button2.setOnClickListener(jVar);
        if (TextUtils.isEmpty(c0894d.m)) {
            c0894d.l.setVisibility(8);
        } else {
            c0894d.l.setText(c0894d.m);
            c0894d.l.setVisibility(0);
            i10 |= 2;
        }
        Button button3 = (Button) b11.findViewById(android.R.id.button3);
        c0894d.f13552o = button3;
        button3.setOnClickListener(jVar);
        if (TextUtils.isEmpty(c0894d.f13553p)) {
            c0894d.f13552o.setVisibility(8);
        } else {
            c0894d.f13552o.setText(c0894d.f13553p);
            c0894d.f13552o.setVisibility(0);
            i10 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        c0894d.f13540a.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i10 != 1) {
                i11 = i9;
                if (i10 == i11) {
                    Button button4 = c0894d.l;
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
                    layoutParams.gravity = 1;
                    layoutParams.weight = 0.5f;
                    button4.setLayoutParams(layoutParams);
                } else if (i10 == 4) {
                    Button button5 = c0894d.f13552o;
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                    layoutParams2.gravity = 1;
                    layoutParams2.weight = 0.5f;
                    button5.setLayoutParams(layoutParams2);
                }
                if (i10 == 0) {
                    b11.setVisibility(8);
                }
                if (c0894d.f13560w == null) {
                    b9.addView(c0894d.f13560w, 0, new ViewGroup.LayoutParams(-1, -2));
                    window.findViewById(R.id.title_template).setVisibility(8);
                } else {
                    c0894d.f13557t = (ImageView) window.findViewById(android.R.id.icon);
                    if (TextUtils.isEmpty(c0894d.f13543d) || !c0894d.f13537D) {
                        window.findViewById(R.id.title_template).setVisibility(8);
                        c0894d.f13557t.setVisibility(8);
                        b9.setVisibility(8);
                    } else {
                        TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                        c0894d.f13558u = textView2;
                        textView2.setText(c0894d.f13543d);
                        Drawable drawable = c0894d.f13556s;
                        if (drawable != null) {
                            c0894d.f13557t.setImageDrawable(drawable);
                        } else {
                            c0894d.f13558u.setPadding(c0894d.f13557t.getPaddingLeft(), c0894d.f13557t.getPaddingTop(), c0894d.f13557t.getPaddingRight(), c0894d.f13557t.getPaddingBottom());
                            c0894d.f13557t.setVisibility(8);
                        }
                    }
                }
                z8 = viewGroup.getVisibility() == 8;
                i12 = (b9 != null || b9.getVisibility() == 8) ? 0 : 1;
                z9 = b11.getVisibility() == 8;
                if (!z9 && (findViewById = b10.findViewById(R.id.textSpacerNoButtons)) != null) {
                    findViewById.setVisibility(0);
                }
                if (i12 == 0) {
                    NestedScrollView nestedScrollView2 = c0894d.f13555r;
                    if (nestedScrollView2 != null) {
                        nestedScrollView2.setClipToPadding(true);
                    }
                    View findViewById9 = (c0894d.f13544e == null && c0894d.f13545f == null) ? null : b9.findViewById(R.id.titleDividerNoCustom);
                    if (findViewById9 != null) {
                        findViewById9.setVisibility(0);
                    }
                } else {
                    View findViewById10 = b10.findViewById(R.id.textSpacerNoTitle);
                    if (findViewById10 != null) {
                        findViewById10.setVisibility(0);
                    }
                }
                alertController$RecycleListView = c0894d.f13545f;
                if (alertController$RecycleListView != null && (!z9 || i12 == 0)) {
                    alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i12 == 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.f8550a, alertController$RecycleListView.getPaddingRight(), !z9 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.f8551b);
                }
                if (!z8) {
                    View view2 = c0894d.f13545f;
                    if (view2 == null) {
                        view2 = c0894d.f13555r;
                    }
                    if (view2 != null) {
                        int i13 = i12 | (z9 ? i11 : 0);
                        View findViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                        View findViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                        WeakHashMap weakHashMap = L.f6624a;
                        U.E.b(view2, i13, 3);
                        if (findViewById11 != null) {
                            b10.removeView(findViewById11);
                        }
                        if (findViewById12 != null) {
                            b10.removeView(findViewById12);
                        }
                    }
                }
                alertController$RecycleListView2 = c0894d.f13545f;
                if (alertController$RecycleListView2 != null || (listAdapter = c0894d.f13561x) == null) {
                }
                alertController$RecycleListView2.setAdapter(listAdapter);
                int i14 = c0894d.f13562y;
                if (i14 > -1) {
                    alertController$RecycleListView2.setItemChecked(i14, true);
                    alertController$RecycleListView2.setSelection(i14);
                    return;
                }
                return;
            }
            Button button6 = c0894d.f13548i;
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
            layoutParams3.gravity = 1;
            layoutParams3.weight = 0.5f;
            button6.setLayoutParams(layoutParams3);
        }
        i11 = i9;
        if (i10 == 0) {
        }
        if (c0894d.f13560w == null) {
        }
        if (viewGroup.getVisibility() == 8) {
        }
        if (b9 != null) {
        }
        if (b11.getVisibility() == 8) {
        }
        if (!z9) {
            findViewById.setVisibility(0);
        }
        if (i12 == 0) {
        }
        alertController$RecycleListView = c0894d.f13545f;
        if (alertController$RecycleListView != null) {
            alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i12 == 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.f8550a, alertController$RecycleListView.getPaddingRight(), !z9 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.f8551b);
        }
        if (!z8) {
        }
        alertController$RecycleListView2 = c0894d.f13545f;
        if (alertController$RecycleListView2 != null) {
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i9, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f13564f.f13555r;
        if (nestedScrollView == null || !nestedScrollView.i(keyEvent)) {
            return super.onKeyDown(i9, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i9, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f13564f.f13555r;
        if (nestedScrollView == null || !nestedScrollView.i(keyEvent)) {
            return super.onKeyUp(i9, keyEvent);
        }
        return true;
    }

    @Override // k.z, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        C0894d c0894d = this.f13564f;
        c0894d.f13543d = charSequence;
        TextView textView = c0894d.f13558u;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
