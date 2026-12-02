package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ActionProvider;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.internal.http2.Settings;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class MenuBuilder implements SupportMenu {
    private static final int[] A = {1, 4, 5, 3, 2, 0};

    /* renamed from: a, reason: collision with root package name */
    private final Context f976a;

    /* renamed from: b, reason: collision with root package name */
    private final Resources f977b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f978c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f979d;

    /* renamed from: e, reason: collision with root package name */
    private Callback f980e;

    /* renamed from: m, reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f988m;

    /* renamed from: n, reason: collision with root package name */
    CharSequence f989n;

    /* renamed from: o, reason: collision with root package name */
    Drawable f990o;

    /* renamed from: p, reason: collision with root package name */
    View f991p;

    /* renamed from: x, reason: collision with root package name */
    private g f999x;

    /* renamed from: z, reason: collision with root package name */
    private boolean f1001z;

    /* renamed from: l, reason: collision with root package name */
    private int f987l = 0;

    /* renamed from: q, reason: collision with root package name */
    private boolean f992q = false;

    /* renamed from: r, reason: collision with root package name */
    private boolean f993r = false;

    /* renamed from: s, reason: collision with root package name */
    private boolean f994s = false;

    /* renamed from: t, reason: collision with root package name */
    private boolean f995t = false;

    /* renamed from: u, reason: collision with root package name */
    private boolean f996u = false;

    /* renamed from: v, reason: collision with root package name */
    private ArrayList f997v = new ArrayList();

    /* renamed from: w, reason: collision with root package name */
    private CopyOnWriteArrayList f998w = new CopyOnWriteArrayList();

    /* renamed from: y, reason: collision with root package name */
    private boolean f1000y = false;

    /* renamed from: f, reason: collision with root package name */
    private ArrayList f981f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private ArrayList f982g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    private boolean f983h = true;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f984i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private ArrayList f985j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    private boolean f986k = true;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @RestrictTo
    /* loaded from: classes.dex */
    public interface Callback {
        boolean a(MenuBuilder menuBuilder, MenuItem menuItem);

        void b(MenuBuilder menuBuilder);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @RestrictTo
    /* loaded from: classes.dex */
    public interface ItemInvoker {
        boolean a(g gVar);
    }

    public MenuBuilder(Context context) {
        this.f976a = context;
        this.f977b = context.getResources();
        f0(true);
    }

    private static int D(int i6) {
        int i7 = ((-65536) & i6) >> 16;
        if (i7 >= 0) {
            int[] iArr = A;
            if (i7 < iArr.length) {
                return (i6 & Settings.DEFAULT_INITIAL_WINDOW_SIZE) | (iArr[i7] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    private void P(int i6, boolean z6) {
        if (i6 >= 0 && i6 < this.f981f.size()) {
            this.f981f.remove(i6);
            if (z6) {
                M(true);
            }
        }
    }

    private void a0(int i6, CharSequence charSequence, int i7, Drawable drawable, View view) {
        Resources E = E();
        if (view != null) {
            this.f991p = view;
            this.f989n = null;
            this.f990o = null;
        } else {
            if (i6 > 0) {
                this.f989n = E.getText(i6);
            } else if (charSequence != null) {
                this.f989n = charSequence;
            }
            if (i7 > 0) {
                this.f990o = ContextCompat.e(w(), i7);
            } else if (drawable != null) {
                this.f990o = drawable;
            }
            this.f991p = null;
        }
        M(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        if (androidx.core.view.q.e(android.view.ViewConfiguration.get(r2.f976a), r2.f976a) != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void f0(boolean z6) {
        boolean z7;
        if (z6) {
            z7 = true;
            if (this.f977b.getConfiguration().keyboard != 1) {
            }
        }
        z7 = false;
        this.f979d = z7;
    }

    private g g(int i6, int i7, int i8, int i9, CharSequence charSequence, int i10) {
        return new g(this, i6, i7, i8, i9, charSequence, i10);
    }

    private void i(boolean z6) {
        if (this.f998w.isEmpty()) {
            return;
        }
        h0();
        Iterator it = this.f998w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            MenuPresenter menuPresenter = (MenuPresenter) weakReference.get();
            if (menuPresenter == null) {
                this.f998w.remove(weakReference);
            } else {
                menuPresenter.c(z6);
            }
        }
        g0();
    }

    private void j(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null && !this.f998w.isEmpty()) {
            Iterator it = this.f998w.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                MenuPresenter menuPresenter = (MenuPresenter) weakReference.get();
                if (menuPresenter == null) {
                    this.f998w.remove(weakReference);
                } else {
                    int id = menuPresenter.getId();
                    if (id > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id)) != null) {
                        menuPresenter.j(parcelable);
                    }
                }
            }
        }
    }

    private void k(Bundle bundle) {
        Parcelable m6;
        if (this.f998w.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        Iterator it = this.f998w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            MenuPresenter menuPresenter = (MenuPresenter) weakReference.get();
            if (menuPresenter == null) {
                this.f998w.remove(weakReference);
            } else {
                int id = menuPresenter.getId();
                if (id > 0 && (m6 = menuPresenter.m()) != null) {
                    sparseArray.put(id, m6);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    private boolean l(m mVar, MenuPresenter menuPresenter) {
        boolean z6 = false;
        if (this.f998w.isEmpty()) {
            return false;
        }
        if (menuPresenter != null) {
            z6 = menuPresenter.l(mVar);
        }
        Iterator it = this.f998w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            MenuPresenter menuPresenter2 = (MenuPresenter) weakReference.get();
            if (menuPresenter2 == null) {
                this.f998w.remove(weakReference);
            } else if (!z6) {
                z6 = menuPresenter2.l(mVar);
            }
        }
        return z6;
    }

    private static int p(ArrayList arrayList, int i6) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((g) arrayList.get(size)).f() <= i6) {
                return size + 1;
            }
        }
        return 0;
    }

    public View A() {
        return this.f991p;
    }

    public ArrayList B() {
        t();
        return this.f985j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean C() {
        return this.f995t;
    }

    Resources E() {
        return this.f977b;
    }

    public ArrayList G() {
        if (!this.f983h) {
            return this.f982g;
        }
        this.f982g.clear();
        int size = this.f981f.size();
        for (int i6 = 0; i6 < size; i6++) {
            g gVar = (g) this.f981f.get(i6);
            if (gVar.isVisible()) {
                this.f982g.add(gVar);
            }
        }
        this.f983h = false;
        this.f986k = true;
        return this.f982g;
    }

    public boolean H() {
        return this.f1000y;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean I() {
        return this.f978c;
    }

    public boolean J() {
        return this.f979d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void K(g gVar) {
        this.f986k = true;
        M(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void L(g gVar) {
        this.f983h = true;
        M(true);
    }

    public void M(boolean z6) {
        if (!this.f992q) {
            if (z6) {
                this.f983h = true;
                this.f986k = true;
            }
            i(z6);
            return;
        }
        this.f993r = true;
        if (z6) {
            this.f994s = true;
        }
    }

    public boolean N(MenuItem menuItem, int i6) {
        return O(menuItem, null, i6);
    }

    public boolean O(MenuItem menuItem, MenuPresenter menuPresenter, int i6) {
        boolean z6;
        g gVar = (g) menuItem;
        if (gVar == null || !gVar.isEnabled()) {
            return false;
        }
        boolean k6 = gVar.k();
        ActionProvider b7 = gVar.b();
        if (b7 != null && b7.a()) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (gVar.j()) {
            boolean expandActionView = gVar.expandActionView() | k6;
            if (expandActionView) {
                e(true);
            }
            return expandActionView;
        }
        if (!gVar.hasSubMenu() && !z6) {
            if ((i6 & 1) == 0) {
                e(true);
            }
            return k6;
        }
        if ((i6 & 4) == 0) {
            e(false);
        }
        if (!gVar.hasSubMenu()) {
            gVar.x(new m(w(), this, gVar));
        }
        m mVar = (m) gVar.getSubMenu();
        if (z6) {
            b7.e(mVar);
        }
        boolean l6 = l(mVar, menuPresenter) | k6;
        if (!l6) {
            e(true);
        }
        return l6;
    }

    public void Q(MenuPresenter menuPresenter) {
        Iterator it = this.f998w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            MenuPresenter menuPresenter2 = (MenuPresenter) weakReference.get();
            if (menuPresenter2 == null || menuPresenter2 == menuPresenter) {
                this.f998w.remove(weakReference);
            }
        }
    }

    public void R(Bundle bundle) {
        MenuItem findItem;
        if (bundle != null) {
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(v());
            int size = size();
            for (int i6 = 0; i6 < size; i6++) {
                MenuItem item = getItem(i6);
                View actionView = item.getActionView();
                if (actionView != null && actionView.getId() != -1) {
                    actionView.restoreHierarchyState(sparseParcelableArray);
                }
                if (item.hasSubMenu()) {
                    ((m) item.getSubMenu()).R(bundle);
                }
            }
            int i7 = bundle.getInt("android:menu:expandedactionview");
            if (i7 > 0 && (findItem = findItem(i7)) != null) {
                findItem.expandActionView();
            }
        }
    }

    public void S(Bundle bundle) {
        j(bundle);
    }

    public void T(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i6 = 0; i6 < size; i6++) {
            MenuItem item = getItem(i6);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).T(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(v(), sparseArray);
        }
    }

    public void U(Bundle bundle) {
        k(bundle);
    }

    public void V(Callback callback) {
        this.f980e = callback;
    }

    public MenuBuilder W(int i6) {
        this.f987l = i6;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void X(MenuItem menuItem) {
        boolean z6;
        int groupId = menuItem.getGroupId();
        int size = this.f981f.size();
        h0();
        for (int i6 = 0; i6 < size; i6++) {
            g gVar = (g) this.f981f.get(i6);
            if (gVar.getGroupId() == groupId && gVar.m() && gVar.isCheckable()) {
                if (gVar == menuItem) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                gVar.s(z6);
            }
        }
        g0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MenuBuilder Y(int i6) {
        a0(0, null, i6, null, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MenuBuilder Z(Drawable drawable) {
        a0(0, null, 0, drawable, null);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MenuItem a(int i6, int i7, int i8, CharSequence charSequence) {
        int D = D(i8);
        g g6 = g(i6, i7, i8, D, charSequence, this.f987l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f988m;
        if (contextMenuInfo != null) {
            g6.v(contextMenuInfo);
        }
        ArrayList arrayList = this.f981f;
        arrayList.add(p(arrayList, D), g6);
        M(true);
        return g6;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i6, int i7, int i8, ComponentName componentName, Intent[] intentArr, Intent intent, int i9, MenuItem[] menuItemArr) {
        int i10;
        Intent intent2;
        int i11;
        PackageManager packageManager = this.f976a.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        if (queryIntentActivityOptions != null) {
            i10 = queryIntentActivityOptions.size();
        } else {
            i10 = 0;
        }
        if ((i9 & 1) == 0) {
            removeGroup(i6);
        }
        for (int i12 = 0; i12 < i10; i12++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i12);
            int i13 = resolveInfo.specificIndex;
            if (i13 < 0) {
                intent2 = intent;
            } else {
                intent2 = intentArr[i13];
            }
            Intent intent3 = new Intent(intent2);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent3.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent4 = add(i6, i7, i8, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent3);
            if (menuItemArr != null && (i11 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i11] = intent4;
            }
        }
        return i10;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void b(MenuPresenter menuPresenter) {
        c(menuPresenter, this.f976a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MenuBuilder b0(int i6) {
        a0(i6, null, 0, null, null);
        return this;
    }

    public void c(MenuPresenter menuPresenter, Context context) {
        this.f998w.add(new WeakReference(menuPresenter));
        menuPresenter.i(context, this);
        this.f986k = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MenuBuilder c0(CharSequence charSequence) {
        a0(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.Menu
    public void clear() {
        g gVar = this.f999x;
        if (gVar != null) {
            f(gVar);
        }
        this.f981f.clear();
        M(true);
    }

    public void clearHeader() {
        this.f990o = null;
        this.f989n = null;
        this.f991p = null;
        M(false);
    }

    @Override // android.view.Menu
    public void close() {
        e(true);
    }

    public void d() {
        Callback callback = this.f980e;
        if (callback != null) {
            callback.b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public MenuBuilder d0(View view) {
        a0(0, null, 0, null, view);
        return this;
    }

    public final void e(boolean z6) {
        if (this.f996u) {
            return;
        }
        this.f996u = true;
        Iterator it = this.f998w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            MenuPresenter menuPresenter = (MenuPresenter) weakReference.get();
            if (menuPresenter == null) {
                this.f998w.remove(weakReference);
            } else {
                menuPresenter.b(this, z6);
            }
        }
        this.f996u = false;
    }

    public void e0(boolean z6) {
        this.f1001z = z6;
    }

    public boolean f(g gVar) {
        boolean z6 = false;
        if (!this.f998w.isEmpty() && this.f999x == gVar) {
            h0();
            Iterator it = this.f998w.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                MenuPresenter menuPresenter = (MenuPresenter) weakReference.get();
                if (menuPresenter == null) {
                    this.f998w.remove(weakReference);
                } else {
                    z6 = menuPresenter.e(this, gVar);
                    if (z6) {
                        break;
                    }
                }
            }
            g0();
            if (z6) {
                this.f999x = null;
            }
        }
        return z6;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i6) {
        MenuItem findItem;
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            g gVar = (g) this.f981f.get(i7);
            if (gVar.getItemId() == i6) {
                return gVar;
            }
            if (gVar.hasSubMenu() && (findItem = gVar.getSubMenu().findItem(i6)) != null) {
                return findItem;
            }
        }
        return null;
    }

    public void g0() {
        this.f992q = false;
        if (this.f993r) {
            this.f993r = false;
            M(this.f994s);
        }
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i6) {
        return (MenuItem) this.f981f.get(i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean h(MenuBuilder menuBuilder, MenuItem menuItem) {
        Callback callback = this.f980e;
        if (callback != null && callback.a(menuBuilder, menuItem)) {
            return true;
        }
        return false;
    }

    public void h0() {
        if (!this.f992q) {
            this.f992q = true;
            this.f993r = false;
            this.f994s = false;
        }
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f1001z) {
            return true;
        }
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            if (((g) this.f981f.get(i6)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i6, KeyEvent keyEvent) {
        if (r(i6, keyEvent) != null) {
            return true;
        }
        return false;
    }

    public boolean m(g gVar) {
        boolean z6 = false;
        if (this.f998w.isEmpty()) {
            return false;
        }
        h0();
        Iterator it = this.f998w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            MenuPresenter menuPresenter = (MenuPresenter) weakReference.get();
            if (menuPresenter == null) {
                this.f998w.remove(weakReference);
            } else {
                z6 = menuPresenter.f(this, gVar);
                if (z6) {
                    break;
                }
            }
        }
        g0();
        if (z6) {
            this.f999x = gVar;
        }
        return z6;
    }

    public int n(int i6) {
        return o(i6, 0);
    }

    public int o(int i6, int i7) {
        int size = size();
        if (i7 < 0) {
            i7 = 0;
        }
        while (i7 < size) {
            if (((g) this.f981f.get(i7)).getGroupId() == i6) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i6, int i7) {
        return N(findItem(i6), i7);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i6, KeyEvent keyEvent, int i7) {
        boolean z6;
        g r6 = r(i6, keyEvent);
        if (r6 != null) {
            z6 = N(r6, i7);
        } else {
            z6 = false;
        }
        if ((i7 & 2) != 0) {
            e(true);
        }
        return z6;
    }

    public int q(int i6) {
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            if (((g) this.f981f.get(i7)).getItemId() == i6) {
                return i7;
            }
        }
        return -1;
    }

    g r(int i6, KeyEvent keyEvent) {
        char numericShortcut;
        ArrayList arrayList = this.f997v;
        arrayList.clear();
        s(arrayList, i6, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (g) arrayList.get(0);
        }
        boolean I = I();
        for (int i7 = 0; i7 < size; i7++) {
            g gVar = (g) arrayList.get(i7);
            if (I) {
                numericShortcut = gVar.getAlphabeticShortcut();
            } else {
                numericShortcut = gVar.getNumericShortcut();
            }
            char[] cArr = keyData.meta;
            if ((numericShortcut == cArr[0] && (metaState & 2) == 0) || ((numericShortcut == cArr[2] && (metaState & 2) != 0) || (I && numericShortcut == '\b' && i6 == 67))) {
                return gVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public void removeGroup(int i6) {
        int n6 = n(i6);
        if (n6 >= 0) {
            int size = this.f981f.size() - n6;
            int i7 = 0;
            while (true) {
                int i8 = i7 + 1;
                if (i7 >= size || ((g) this.f981f.get(n6)).getGroupId() != i6) {
                    break;
                }
                P(n6, false);
                i7 = i8;
            }
            M(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i6) {
        P(q(i6), true);
    }

    void s(List list, int i6, KeyEvent keyEvent) {
        char numericShortcut;
        int numericModifiers;
        boolean I = I();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i6 == 67) {
            int size = this.f981f.size();
            for (int i7 = 0; i7 < size; i7++) {
                g gVar = (g) this.f981f.get(i7);
                if (gVar.hasSubMenu()) {
                    ((MenuBuilder) gVar.getSubMenu()).s(list, i6, keyEvent);
                }
                if (I) {
                    numericShortcut = gVar.getAlphabeticShortcut();
                } else {
                    numericShortcut = gVar.getNumericShortcut();
                }
                if (I) {
                    numericModifiers = gVar.getAlphabeticModifiers();
                } else {
                    numericModifiers = gVar.getNumericModifiers();
                }
                if ((modifiers & 69647) == (numericModifiers & 69647) && numericShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((numericShortcut == cArr[0] || numericShortcut == cArr[2] || (I && numericShortcut == '\b' && i6 == 67)) && gVar.isEnabled()) {
                        list.add(gVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i6, boolean z6, boolean z7) {
        int size = this.f981f.size();
        for (int i7 = 0; i7 < size; i7++) {
            g gVar = (g) this.f981f.get(i7);
            if (gVar.getGroupId() == i6) {
                gVar.t(z7);
                gVar.setCheckable(z6);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z6) {
        this.f1000y = z6;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i6, boolean z6) {
        int size = this.f981f.size();
        for (int i7 = 0; i7 < size; i7++) {
            g gVar = (g) this.f981f.get(i7);
            if (gVar.getGroupId() == i6) {
                gVar.setEnabled(z6);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i6, boolean z6) {
        int size = this.f981f.size();
        boolean z7 = false;
        for (int i7 = 0; i7 < size; i7++) {
            g gVar = (g) this.f981f.get(i7);
            if (gVar.getGroupId() == i6 && gVar.y(z6)) {
                z7 = true;
            }
        }
        if (z7) {
            M(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z6) {
        this.f978c = z6;
        M(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f981f.size();
    }

    public void t() {
        ArrayList G = G();
        if (!this.f986k) {
            return;
        }
        Iterator it = this.f998w.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            MenuPresenter menuPresenter = (MenuPresenter) weakReference.get();
            if (menuPresenter == null) {
                this.f998w.remove(weakReference);
            } else {
                z6 |= menuPresenter.d();
            }
        }
        if (z6) {
            this.f984i.clear();
            this.f985j.clear();
            int size = G.size();
            for (int i6 = 0; i6 < size; i6++) {
                g gVar = (g) G.get(i6);
                if (gVar.l()) {
                    this.f984i.add(gVar);
                } else {
                    this.f985j.add(gVar);
                }
            }
        } else {
            this.f984i.clear();
            this.f985j.clear();
            this.f985j.addAll(G());
        }
        this.f986k = false;
    }

    public ArrayList u() {
        t();
        return this.f984i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String v() {
        return "android:menu:actionviewstates";
    }

    public Context w() {
        return this.f976a;
    }

    public g x() {
        return this.f999x;
    }

    public Drawable y() {
        return this.f990o;
    }

    public CharSequence z() {
        return this.f989n;
    }

    @Override // android.view.Menu
    public MenuItem add(int i6) {
        return a(0, 0, 0, this.f977b.getString(i6));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i6) {
        return addSubMenu(0, 0, 0, this.f977b.getString(i6));
    }

    @Override // android.view.Menu
    public MenuItem add(int i6, int i7, int i8, CharSequence charSequence) {
        return a(i6, i7, i8, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i6, int i7, int i8, CharSequence charSequence) {
        g gVar = (g) a(i6, i7, i8, charSequence);
        m mVar = new m(this.f976a, this, gVar);
        gVar.x(mVar);
        return mVar;
    }

    @Override // android.view.Menu
    public MenuItem add(int i6, int i7, int i8, int i9) {
        return a(i6, i7, i8, this.f977b.getString(i9));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i6, int i7, int i8, int i9) {
        return addSubMenu(i6, i7, i8, this.f977b.getString(i9));
    }

    public MenuBuilder F() {
        return this;
    }
}
