package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class b implements m {

    /* renamed from: a, reason: collision with root package name */
    protected Context f1334a;

    /* renamed from: b, reason: collision with root package name */
    protected Context f1335b;

    /* renamed from: c, reason: collision with root package name */
    protected g f1336c;

    /* renamed from: d, reason: collision with root package name */
    protected LayoutInflater f1337d;

    /* renamed from: e, reason: collision with root package name */
    protected LayoutInflater f1338e;

    /* renamed from: f, reason: collision with root package name */
    private m.a f1339f;

    /* renamed from: g, reason: collision with root package name */
    private int f1340g;

    /* renamed from: h, reason: collision with root package name */
    private int f1341h;

    /* renamed from: i, reason: collision with root package name */
    protected n f1342i;

    /* renamed from: j, reason: collision with root package name */
    private int f1343j;

    public b(Context context, int i10, int i11) {
        this.f1334a = context;
        this.f1337d = LayoutInflater.from(context);
        this.f1340g = i10;
        this.f1341h = i11;
    }

    protected void b(View view, int i10) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f1342i).addView(view, i10);
    }

    public abstract void c(i iVar, n.a aVar);

    @Override // androidx.appcompat.view.menu.m
    public boolean collapseItemActionView(g gVar, i iVar) {
        return false;
    }

    public n.a d(ViewGroup viewGroup) {
        return (n.a) this.f1337d.inflate(this.f1341h, viewGroup, false);
    }

    protected boolean e(ViewGroup viewGroup, int i10) {
        viewGroup.removeViewAt(i10);
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean expandItemActionView(g gVar, i iVar) {
        return false;
    }

    public m.a f() {
        return this.f1339f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View g(i iVar, View view, ViewGroup viewGroup) {
        n.a d10 = view instanceof n.a ? (n.a) view : d(viewGroup);
        c(iVar, d10);
        return (View) d10;
    }

    @Override // androidx.appcompat.view.menu.m
    public int getId() {
        return this.f1343j;
    }

    public n h(ViewGroup viewGroup) {
        if (this.f1342i == null) {
            n nVar = (n) this.f1337d.inflate(this.f1340g, viewGroup, false);
            this.f1342i = nVar;
            nVar.initialize(this.f1336c);
            updateMenuView(true);
        }
        return this.f1342i;
    }

    public void i(int i10) {
        this.f1343j = i10;
    }

    @Override // androidx.appcompat.view.menu.m
    public void initForMenu(Context context, g gVar) {
        this.f1335b = context;
        this.f1338e = LayoutInflater.from(context);
        this.f1336c = gVar;
    }

    public abstract boolean j(int i10, i iVar);

    @Override // androidx.appcompat.view.menu.m
    public void onCloseMenu(g gVar, boolean z10) {
        m.a aVar = this.f1339f;
        if (aVar != null) {
            aVar.onCloseMenu(gVar, z10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.appcompat.view.menu.g] */
    @Override // androidx.appcompat.view.menu.m
    public boolean onSubMenuSelected(r rVar) {
        m.a aVar = this.f1339f;
        r rVar2 = rVar;
        if (aVar == null) {
            return false;
        }
        if (rVar == null) {
            rVar2 = this.f1336c;
        }
        return aVar.a(rVar2);
    }

    @Override // androidx.appcompat.view.menu.m
    public void setCallback(m.a aVar) {
        this.f1339f = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.m
    public void updateMenuView(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) this.f1342i;
        if (viewGroup == null) {
            return;
        }
        g gVar = this.f1336c;
        int i10 = 0;
        if (gVar != null) {
            gVar.flagActionItems();
            ArrayList<i> visibleItems = this.f1336c.getVisibleItems();
            int size = visibleItems.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                i iVar = visibleItems.get(i12);
                if (j(i11, iVar)) {
                    View childAt = viewGroup.getChildAt(i11);
                    i itemData = childAt instanceof n.a ? ((n.a) childAt).getItemData() : null;
                    View g10 = g(iVar, childAt, viewGroup);
                    if (iVar != itemData) {
                        g10.setPressed(false);
                        g10.jumpDrawablesToCurrentState();
                    }
                    if (g10 != childAt) {
                        b(g10, i11);
                    }
                    i11++;
                }
            }
            i10 = i11;
        }
        while (i10 < viewGroup.getChildCount()) {
            if (!e(viewGroup, i10)) {
                i10++;
            }
        }
    }
}
