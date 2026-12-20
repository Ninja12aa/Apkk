package androidx.appcompat.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* loaded from: classes.dex */
public class e1 extends androidx.core.view.b {

    /* renamed from: d, reason: collision with root package name */
    private int f1790d;

    /* renamed from: e, reason: collision with root package name */
    private final a f1791e;

    /* renamed from: f, reason: collision with root package name */
    final Context f1792f;

    /* renamed from: g, reason: collision with root package name */
    String f1793g;

    private class a implements MenuItem.OnMenuItemClickListener {
        a() {
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            e1 e1Var = e1.this;
            Intent b10 = d.d(e1Var.f1792f, e1Var.f1793g).b(menuItem.getItemId());
            if (b10 == null) {
                return true;
            }
            String action = b10.getAction();
            if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action)) {
                e1.this.m(b10);
            }
            e1.this.f1792f.startActivity(b10);
            return true;
        }
    }

    public e1(Context context) {
        super(context);
        this.f1790d = 4;
        this.f1791e = new a();
        this.f1793g = "share_history.xml";
        this.f1792f = context;
    }

    @Override // androidx.core.view.b
    public boolean a() {
        return true;
    }

    @Override // androidx.core.view.b
    public View c() {
        ActivityChooserView activityChooserView = new ActivityChooserView(this.f1792f);
        if (!activityChooserView.isInEditMode()) {
            activityChooserView.setActivityChooserModel(d.d(this.f1792f, this.f1793g));
        }
        TypedValue typedValue = new TypedValue();
        this.f1792f.getTheme().resolveAttribute(f.a.f27458g, typedValue, true);
        activityChooserView.setExpandActivityOverflowButtonDrawable(g.a.b(this.f1792f, typedValue.resourceId));
        activityChooserView.setProvider(this);
        activityChooserView.setDefaultActionButtonContentDescription(f.h.f27591r);
        activityChooserView.setExpandActivityOverflowButtonContentDescription(f.h.f27590q);
        return activityChooserView;
    }

    @Override // androidx.core.view.b
    public void f(SubMenu subMenu) {
        subMenu.clear();
        d d10 = d.d(this.f1792f, this.f1793g);
        PackageManager packageManager = this.f1792f.getPackageManager();
        int f10 = d10.f();
        int min = Math.min(f10, this.f1790d);
        for (int i10 = 0; i10 < min; i10++) {
            ResolveInfo e10 = d10.e(i10);
            subMenu.add(0, i10, i10, e10.loadLabel(packageManager)).setIcon(e10.loadIcon(packageManager)).setOnMenuItemClickListener(this.f1791e);
        }
        if (min < f10) {
            SubMenu addSubMenu = subMenu.addSubMenu(0, min, min, this.f1792f.getString(f.h.f27575b));
            for (int i11 = 0; i11 < f10; i11++) {
                ResolveInfo e11 = d10.e(i11);
                addSubMenu.add(0, i11, i11, e11.loadLabel(packageManager)).setIcon(e11.loadIcon(packageManager)).setOnMenuItemClickListener(this.f1791e);
            }
        }
    }

    public void l(Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            if ("android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action)) {
                m(intent);
            }
        }
        d.d(this.f1792f, this.f1793g).p(intent);
    }

    void m(Intent intent) {
        intent.addFlags(134742016);
    }
}
