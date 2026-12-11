package m;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.os.Build;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.widget.ActionMenuView;
import com.facebook.appevents.codeless.internal.Constants;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import n.InterfaceC1608l;
import n.t0;
import w0.J;

/* renamed from: m.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class MenuC1570i implements Menu {

    /* renamed from: u, reason: collision with root package name */
    public static final int[] f10783u = {1, 4, 5, 3, 2, 0};

    /* renamed from: a, reason: collision with root package name */
    public final Context f10784a;

    /* renamed from: b, reason: collision with root package name */
    public final Resources f10785b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f10786c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f10787d;

    /* renamed from: e, reason: collision with root package name */
    public i1.n f10788e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f10789f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f10790g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f10791h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f10792i;
    public final ArrayList j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f10793k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f10794l;

    /* renamed from: s, reason: collision with root package name */
    public MenuItemC1571j f10801s;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10795m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f10796n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f10797o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f10798p = false;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f10799q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public final CopyOnWriteArrayList f10800r = new CopyOnWriteArrayList();

    /* renamed from: t, reason: collision with root package name */
    public boolean f10802t = false;

    public MenuC1570i(Context context) {
        boolean z2;
        boolean z6 = false;
        this.f10784a = context;
        Resources resources = context.getResources();
        this.f10785b = resources;
        this.f10789f = new ArrayList();
        this.f10790g = new ArrayList();
        this.f10791h = true;
        this.f10792i = new ArrayList();
        this.j = new ArrayList();
        this.f10793k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = J.f12294a;
            if (Build.VERSION.SDK_INT >= 28) {
                z2 = k0.l.s(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", Constants.PLATFORM);
                z2 = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (z2) {
                z6 = true;
            }
        }
        this.f10787d = z6;
    }

    public final MenuItemC1571j a(int i5, int i6, int i7, CharSequence charSequence) {
        int i8;
        int i9 = ((-65536) & i7) >> 16;
        if (i9 < 0 || i9 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i10 = (f10783u[i9] << 16) | (65535 & i7);
        MenuItemC1571j menuItemC1571j = new MenuItemC1571j(this, i5, i6, i7, i10, charSequence);
        ArrayList arrayList = this.f10789f;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i8 = 0;
                break;
            }
            if (((MenuItemC1571j) arrayList.get(size)).f10808d <= i10) {
                i8 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i8, menuItemC1571j);
        o(true);
        return menuItemC1571j;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i5, int i6, int i7, ComponentName componentName, Intent[] intentArr, Intent intent, int i8, MenuItem[] menuItemArr) {
        int i9;
        PackageManager packageManager = this.f10784a.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = queryIntentActivityOptions != null ? queryIntentActivityOptions.size() : 0;
        if ((i8 & 1) == 0) {
            removeGroup(i5);
        }
        for (int i10 = 0; i10 < size; i10++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i10);
            int i11 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i11 < 0 ? intent : intentArr[i11]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItemC1571j a3 = a(i5, i6, i7, resolveInfo.loadLabel(packageManager));
            a3.setIcon(resolveInfo.loadIcon(packageManager));
            a3.f10811g = intent2;
            if (menuItemArr != null && (i9 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i9] = a3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(InterfaceC1576o interfaceC1576o, Context context) {
        this.f10800r.add(new WeakReference(interfaceC1576o));
        interfaceC1576o.e(context, this);
        this.f10793k = true;
    }

    public final void c(boolean z2) {
        if (this.f10798p) {
            return;
        }
        this.f10798p = true;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f10800r;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC1576o interfaceC1576o = (InterfaceC1576o) weakReference.get();
            if (interfaceC1576o == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC1576o.a(this, z2);
            }
        }
        this.f10798p = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        MenuItemC1571j menuItemC1571j = this.f10801s;
        if (menuItemC1571j != null) {
            d(menuItemC1571j);
        }
        this.f10789f.clear();
        o(true);
    }

    public final void clearHeader() {
        this.f10794l = null;
        o(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(MenuItemC1571j menuItemC1571j) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f10800r;
        boolean z2 = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f10801s == menuItemC1571j) {
            s();
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                InterfaceC1576o interfaceC1576o = (InterfaceC1576o) weakReference.get();
                if (interfaceC1576o == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z2 = interfaceC1576o.j(menuItemC1571j);
                    if (z2) {
                        break;
                    }
                }
            }
            r();
            if (z2) {
                this.f10801s = null;
            }
        }
        return z2;
    }

    public boolean e(MenuC1570i menuC1570i, MenuItem menuItem) {
        InterfaceC1608l interfaceC1608l;
        i1.n nVar = this.f10788e;
        return (nVar == null || (interfaceC1608l = ((ActionMenuView) nVar.f9994T).f5406t0) == null || !((t0) interfaceC1608l).f11213a.B0.a(menuItem)) ? false : true;
    }

    public boolean f(MenuItemC1571j menuItemC1571j) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f10800r;
        boolean z2 = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        s();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC1576o interfaceC1576o = (InterfaceC1576o) weakReference.get();
            if (interfaceC1576o == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                z2 = interfaceC1576o.d(menuItemC1571j);
                if (z2) {
                    break;
                }
            }
        }
        r();
        if (z2) {
            this.f10801s = menuItemC1571j;
        }
        return z2;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i5) {
        MenuItem findItem;
        ArrayList arrayList = this.f10789f;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            MenuItemC1571j menuItemC1571j = (MenuItemC1571j) arrayList.get(i6);
            if (menuItemC1571j.f10805a == i5) {
                return menuItemC1571j;
            }
            if (menuItemC1571j.hasSubMenu() && (findItem = menuItemC1571j.f10818o.findItem(i5)) != null) {
                return findItem;
            }
        }
        return null;
    }

    public final MenuItemC1571j g(int i5, KeyEvent keyEvent) {
        ArrayList arrayList = this.f10799q;
        arrayList.clear();
        h(arrayList, i5, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (MenuItemC1571j) arrayList.get(0);
        }
        boolean m6 = m();
        for (int i6 = 0; i6 < size; i6++) {
            MenuItemC1571j menuItemC1571j = (MenuItemC1571j) arrayList.get(i6);
            char c6 = m6 ? menuItemC1571j.j : menuItemC1571j.f10812h;
            char[] cArr = keyData.meta;
            if ((c6 == cArr[0] && (metaState & 2) == 0) || ((c6 == cArr[2] && (metaState & 2) != 0) || (m6 && c6 == '\b' && i5 == 67))) {
                return menuItemC1571j;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i5) {
        return (MenuItem) this.f10789f.get(i5);
    }

    public final void h(ArrayList arrayList, int i5, KeyEvent keyEvent) {
        boolean m6 = m();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i5 == 67) {
            ArrayList arrayList2 = this.f10789f;
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                MenuItemC1571j menuItemC1571j = (MenuItemC1571j) arrayList2.get(i6);
                if (menuItemC1571j.hasSubMenu()) {
                    menuItemC1571j.f10818o.h(arrayList, i5, keyEvent);
                }
                char c6 = m6 ? menuItemC1571j.j : menuItemC1571j.f10812h;
                if ((modifiers & 69647) == ((m6 ? menuItemC1571j.f10814k : menuItemC1571j.f10813i) & 69647) && c6 != 0) {
                    char[] cArr = keyData.meta;
                    if ((c6 == cArr[0] || c6 == cArr[2] || (m6 && c6 == '\b' && i5 == 67)) && menuItemC1571j.isEnabled()) {
                        arrayList.add(menuItemC1571j);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        ArrayList arrayList = this.f10789f;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            if (((MenuItemC1571j) arrayList.get(i5)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList k6 = k();
        if (this.f10793k) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f10800r;
            Iterator it = copyOnWriteArrayList.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                InterfaceC1576o interfaceC1576o = (InterfaceC1576o) weakReference.get();
                if (interfaceC1576o == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z2 |= interfaceC1576o.f();
                }
            }
            ArrayList arrayList = this.f10792i;
            ArrayList arrayList2 = this.j;
            if (z2) {
                arrayList.clear();
                arrayList2.clear();
                int size = k6.size();
                for (int i5 = 0; i5 < size; i5++) {
                    MenuItemC1571j menuItemC1571j = (MenuItemC1571j) k6.get(i5);
                    if ((menuItemC1571j.f10827x & 32) == 32) {
                        arrayList.add(menuItemC1571j);
                    } else {
                        arrayList2.add(menuItemC1571j);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(k());
            }
            this.f10793k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i5, KeyEvent keyEvent) {
        return g(i5, keyEvent) != null;
    }

    public final ArrayList k() {
        boolean z2 = this.f10791h;
        ArrayList arrayList = this.f10790g;
        if (!z2) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f10789f;
        int size = arrayList2.size();
        for (int i5 = 0; i5 < size; i5++) {
            MenuItemC1571j menuItemC1571j = (MenuItemC1571j) arrayList2.get(i5);
            if (menuItemC1571j.isVisible()) {
                arrayList.add(menuItemC1571j);
            }
        }
        this.f10791h = false;
        this.f10793k = true;
        return arrayList;
    }

    public boolean l() {
        return this.f10802t;
    }

    public boolean m() {
        return this.f10786c;
    }

    public boolean n() {
        return this.f10787d;
    }

    public final void o(boolean z2) {
        if (this.f10795m) {
            this.f10796n = true;
            if (z2) {
                this.f10797o = true;
                return;
            }
            return;
        }
        if (z2) {
            this.f10791h = true;
            this.f10793k = true;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f10800r;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        s();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC1576o interfaceC1576o = (InterfaceC1576o) weakReference.get();
            if (interfaceC1576o == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC1576o.b();
            }
        }
        r();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean p(android.view.MenuItem r6, m.AbstractC1572k r7, int r8) {
        /*
            r5 = this;
            m.j r6 = (m.MenuItemC1571j) r6
            r0 = 0
            if (r6 == 0) goto Laf
            boolean r1 = r6.isEnabled()
            if (r1 != 0) goto Ld
            goto Laf
        Ld:
            android.view.MenuItem$OnMenuItemClickListener r1 = r6.f10819p
            r2 = 1
            if (r1 == 0) goto L1a
            boolean r1 = r1.onMenuItemClick(r6)
            if (r1 == 0) goto L1a
        L18:
            r1 = r2
            goto L36
        L1a:
            m.i r1 = r6.f10817n
            boolean r3 = r1.e(r1, r6)
            if (r3 == 0) goto L23
            goto L18
        L23:
            android.content.Intent r3 = r6.f10811g
            if (r3 == 0) goto L35
            android.content.Context r1 = r1.f10784a     // Catch: android.content.ActivityNotFoundException -> L2d
            r1.startActivity(r3)     // Catch: android.content.ActivityNotFoundException -> L2d
            goto L18
        L2d:
            r1 = move-exception
            java.lang.String r3 = "MenuItemImpl"
            java.lang.String r4 = "Can't find activity to handle intent; ignoring"
            android.util.Log.e(r3, r4, r1)
        L35:
            r1 = r0
        L36:
            int r3 = r6.f10828y
            r3 = r3 & 8
            if (r3 == 0) goto L4b
            android.view.View r3 = r6.f10829z
            if (r3 == 0) goto L4b
            boolean r6 = r6.expandActionView()
            r1 = r1 | r6
            if (r1 == 0) goto Lae
            r5.c(r2)
            goto Lae
        L4b:
            boolean r3 = r6.hasSubMenu()
            if (r3 != 0) goto L59
            r6 = r8 & 1
            if (r6 != 0) goto Lae
            r5.c(r2)
            goto Lae
        L59:
            r8 = r8 & 4
            if (r8 != 0) goto L60
            r5.c(r0)
        L60:
            boolean r8 = r6.hasSubMenu()
            if (r8 != 0) goto L74
            m.s r8 = new m.s
            android.content.Context r3 = r5.f10784a
            r8.<init>(r3, r5, r6)
            r6.f10818o = r8
            java.lang.CharSequence r3 = r6.f10809e
            r8.setHeaderTitle(r3)
        L74:
            m.s r6 = r6.f10818o
            java.util.concurrent.CopyOnWriteArrayList r8 = r5.f10800r
            boolean r3 = r8.isEmpty()
            if (r3 == 0) goto L7f
            goto La8
        L7f:
            if (r7 == 0) goto L85
            boolean r0 = r7.g(r6)
        L85:
            java.util.Iterator r7 = r8.iterator()
        L89:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto La8
            java.lang.Object r3 = r7.next()
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3
            java.lang.Object r4 = r3.get()
            m.o r4 = (m.InterfaceC1576o) r4
            if (r4 != 0) goto La1
            r8.remove(r3)
            goto L89
        La1:
            if (r0 != 0) goto L89
            boolean r0 = r4.g(r6)
            goto L89
        La8:
            r1 = r1 | r0
            if (r1 != 0) goto Lae
            r5.c(r2)
        Lae:
            return r1
        Laf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: m.MenuC1570i.p(android.view.MenuItem, m.k, int):boolean");
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i5, int i6) {
        return p(findItem(i5), null, i6);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i5, KeyEvent keyEvent, int i6) {
        MenuItemC1571j g2 = g(i5, keyEvent);
        boolean p6 = g2 != null ? p(g2, null, i6) : false;
        if ((i6 & 2) != 0) {
            c(true);
        }
        return p6;
    }

    public final void q(int i5, CharSequence charSequence, int i6, View view) {
        if (view != null) {
            this.f10794l = null;
        } else {
            if (i5 > 0) {
                this.f10794l = this.f10785b.getText(i5);
            } else if (charSequence != null) {
                this.f10794l = charSequence;
            }
            if (i6 > 0) {
                this.f10784a.getDrawable(i6);
            }
        }
        o(false);
    }

    public final void r() {
        this.f10795m = false;
        if (this.f10796n) {
            this.f10796n = false;
            o(this.f10797o);
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i5) {
        ArrayList arrayList = this.f10789f;
        int size = arrayList.size();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 >= size) {
                i7 = -1;
                break;
            } else if (((MenuItemC1571j) arrayList.get(i7)).f10806b == i5) {
                break;
            } else {
                i7++;
            }
        }
        if (i7 >= 0) {
            int size2 = arrayList.size() - i7;
            while (true) {
                int i8 = i6 + 1;
                if (i6 >= size2 || ((MenuItemC1571j) arrayList.get(i7)).f10806b != i5) {
                    break;
                }
                if (i7 >= 0) {
                    ArrayList arrayList2 = this.f10789f;
                    if (i7 < arrayList2.size()) {
                        arrayList2.remove(i7);
                    }
                }
                i6 = i8;
            }
            o(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i5) {
        ArrayList arrayList = this.f10789f;
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                i6 = -1;
                break;
            } else if (((MenuItemC1571j) arrayList.get(i6)).f10805a == i5) {
                break;
            } else {
                i6++;
            }
        }
        if (i6 >= 0) {
            ArrayList arrayList2 = this.f10789f;
            if (i6 >= arrayList2.size()) {
                return;
            }
            arrayList2.remove(i6);
            o(true);
        }
    }

    public final void s() {
        if (this.f10795m) {
            return;
        }
        this.f10795m = true;
        this.f10796n = false;
        this.f10797o = false;
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i5, boolean z2, boolean z6) {
        ArrayList arrayList = this.f10789f;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            MenuItemC1571j menuItemC1571j = (MenuItemC1571j) arrayList.get(i6);
            if (menuItemC1571j.f10806b == i5) {
                menuItemC1571j.f10827x = (menuItemC1571j.f10827x & (-5)) | (z6 ? 4 : 0);
                menuItemC1571j.setCheckable(z2);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z2) {
        this.f10802t = z2;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i5, boolean z2) {
        ArrayList arrayList = this.f10789f;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            MenuItemC1571j menuItemC1571j = (MenuItemC1571j) arrayList.get(i6);
            if (menuItemC1571j.f10806b == i5) {
                menuItemC1571j.setEnabled(z2);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i5, boolean z2) {
        ArrayList arrayList = this.f10789f;
        int size = arrayList.size();
        boolean z6 = false;
        for (int i6 = 0; i6 < size; i6++) {
            MenuItemC1571j menuItemC1571j = (MenuItemC1571j) arrayList.get(i6);
            if (menuItemC1571j.f10806b == i5) {
                int i7 = menuItemC1571j.f10827x;
                int i8 = (i7 & (-9)) | (z2 ? 0 : 8);
                menuItemC1571j.f10827x = i8;
                if (i7 != i8) {
                    z6 = true;
                }
            }
        }
        if (z6) {
            o(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z2) {
        this.f10786c = z2;
        o(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f10789f.size();
    }

    @Override // android.view.Menu
    public final MenuItem add(int i5) {
        return a(0, 0, 0, this.f10785b.getString(i5));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i5) {
        return addSubMenu(0, 0, 0, this.f10785b.getString(i5));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i5, int i6, int i7, CharSequence charSequence) {
        return a(i5, i6, i7, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i5, int i6, int i7, CharSequence charSequence) {
        MenuItemC1571j a3 = a(i5, i6, i7, charSequence);
        s sVar = new s(this.f10784a, this, a3);
        a3.f10818o = sVar;
        sVar.setHeaderTitle(a3.f10809e);
        return sVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i5, int i6, int i7, int i8) {
        return a(i5, i6, i7, this.f10785b.getString(i8));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i5, int i6, int i7, int i8) {
        return addSubMenu(i5, i6, i7, this.f10785b.getString(i8));
    }

    public MenuC1570i j() {
        return this;
    }
}
