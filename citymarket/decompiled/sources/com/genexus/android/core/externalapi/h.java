package com.genexus.android.core.externalapi;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.genexus.android.core.activities.ActivityHelper;
import com.genexus.android.core.externalapi.h;
import com.genexus.android.core.externalapi.superapps.MiniAppExternalApi;
import com.genexus.android.core.externalapi.superapps.SuperAppExternalApi;
import g3.c0;
import g3.q;
import i2.b0;
import i2.d0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.apache.commons.io.IOUtils;
import u3.g0;
import x2.h1;
import x3.s;
import x3.u;

/* loaded from: classes.dex */
public abstract class h {
    private x2.b mAction;
    private String mDebugTag = null;
    private final HashMap<c, d> mHandlers = new HashMap<>();
    private final x3.b mOnPermissionRequested = new a();
    private d0 mWaitForRequestPermissionResult;

    class a implements x3.b {
        a() {
        }

        @Override // x3.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public m a(d0 d0Var) {
            h.this.mWaitForRequestPermissionResult = d0Var;
            com.genexus.android.core.activities.b k10 = com.genexus.android.core.activities.b.k(h.this.getActivity());
            if (k10 != null) {
                k10.S(h.this.mAction);
            }
            return m.f7137g;
        }
    }

    class b implements e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f7117a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String[] f7118b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String[] f7119c;

        b(d dVar, String[] strArr, String[] strArr2) {
            this.f7117a = dVar;
            this.f7118b = strArr;
            this.f7119c = strArr2;
        }

        @Override // com.genexus.android.core.externalapi.h.e
        public m a(int i10, int i11, Intent intent) {
            return ((e) this.f7117a).a(i10, i11, intent);
        }

        @Override // com.genexus.android.core.externalapi.h.d
        public m invoke(final List list) {
            if (this.f7118b == null || g0.f34478w.e(this.f7119c)) {
                h hVar = h.this;
                String[] strArr = this.f7119c;
                final d dVar = this.f7117a;
                return hVar.executeRequestingPermissions(strArr, new s() { // from class: com.genexus.android.core.externalapi.i
                    @Override // x3.s
                    public final Object run() {
                        m invoke;
                        invoke = h.d.this.invoke(list);
                        return invoke;
                    }
                });
            }
            h hVar2 = h.this;
            String[] strArr2 = this.f7118b;
            String[] strArr3 = this.f7119c;
            final d dVar2 = this.f7117a;
            return hVar2.executeRequestingPermissions(strArr2, strArr3, new s() { // from class: com.genexus.android.core.externalapi.j
                @Override // x3.s
                public final Object run() {
                    m invoke;
                    invoke = h.d.this.invoke(list);
                    return invoke;
                }
            });
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        private final String f7121a;

        /* renamed from: b, reason: collision with root package name */
        private final int f7122b;

        /* renamed from: c, reason: collision with root package name */
        private final int f7123c;

        c(String str, int i10) {
            this.f7121a = str;
            this.f7122b = i10;
            this.f7123c = (str.toLowerCase(Locale.US).hashCode() * 31) + i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f7122b == cVar.f7122b && this.f7121a.equalsIgnoreCase(cVar.f7121a);
        }

        public int hashCode() {
            return this.f7123c;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public interface d {
        m invoke(List list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public interface e extends d {
        m a(int i10, int i11, Intent intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public interface f {
        Object invoke(List list);
    }

    public h(x2.m mVar) {
        setAction(mVar);
    }

    private m h(String[] strArr, String[] strArr2, s sVar) {
        return s(strArr, strArr2, sVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ m i(f fVar, List list) {
        return m.i(fVar.invoke(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ m k(String[] strArr, final d dVar, final List list) {
        return executeRequestingPermissions(strArr, new s() { // from class: com.genexus.android.core.externalapi.g
            @Override // x3.s
            public final Object run() {
                m invoke;
                invoke = h.d.this.invoke(list);
                return invoke;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ m m(String[] strArr, String[] strArr2, final d dVar, final List list) {
        return executeRequestingPermissions(strArr, strArr2, new s() { // from class: com.genexus.android.core.externalapi.f
            @Override // x3.s
            public final Object run() {
                m invoke;
                invoke = h.d.this.invoke(list);
                return invoke;
            }
        });
    }

    private void p(String str, String str2, List list) {
        StringBuilder sb2 = new StringBuilder("CALL\n    " + str2 + "\nPARAMETERS\n");
        if (list.isEmpty()) {
            sb2.append("    None\n");
        } else {
            for (Object obj : list) {
                sb2.append("    ");
                sb2.append(obj);
                sb2.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
        g0.f34465j.h(str, sb2.toString());
    }

    private boolean q(String str, int i10) {
        for (int i11 = 0; i11 <= 10; i11++) {
            if (i11 != i10 && this.mHandlers.containsKey(new c(str, i11))) {
                return true;
            }
        }
        return false;
    }

    private m r(String[] strArr, String[] strArr2, s sVar) {
        return (m) new d0.b(getActivity()).p(false).j(this.mOnPermissionRequested).o(strArr2).m(strArr).l(sVar).i(new s() { // from class: com.genexus.android.core.externalapi.d
            @Override // x3.s
            public final Object run() {
                m mVar;
                mVar = m.f7138h;
                return mVar;
            }
        }).g().d().l();
    }

    private m s(String[] strArr, String[] strArr2, s sVar) {
        b0 b0Var = new b0(getActivity(), strArr, strArr2);
        b0Var.j(sVar);
        b0Var.g(new s() { // from class: com.genexus.android.core.externalapi.e
            @Override // x3.s
            public final Object run() {
                m mVar;
                mVar = m.f7138h;
                return mVar;
            }
        });
        b0Var.h(this.mOnPermissionRequested);
        return (m) b0Var.b();
    }

    protected static u toString(List<Object> list) {
        u uVar = new u();
        Iterator<Object> it = list.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            uVar.add(next != null ? next.toString() : "");
        }
        return uVar;
    }

    protected final void addMethodHandler(String str, int i10, d dVar) {
        this.mHandlers.put(new c(str, i10), dVar);
    }

    protected final void addMethodHandlerRequestingPermissions(String str, int i10, String[] strArr, d dVar) {
        executeWithPermissionHandlerWrapper(str, i10, null, strArr, dVar);
    }

    protected final void addPropertyHandler(String str, d dVar, d dVar2) {
        this.mHandlers.put(new c(str, 0), dVar);
        this.mHandlers.put(new c("set" + str, 1), dVar2);
    }

    protected final void addReadonlyPropertyHandler(String str, d dVar) {
        this.mHandlers.put(new c(str, 0), dVar);
    }

    protected final void addReadonlyPropertyHandlerRequestingPermission(String str, String[] strArr, d dVar) {
        addMethodHandlerRequestingPermissions(str, 0, strArr, dVar);
    }

    protected final void addSimpleMethodHandler(String str, int i10, final f fVar) {
        this.mHandlers.put(new c(str, i10), new d() { // from class: com.genexus.android.core.externalapi.a
            @Override // com.genexus.android.core.externalapi.h.d
            public final m invoke(List list) {
                m i11;
                i11 = h.i(h.f.this, list);
                return i11;
            }
        });
    }

    public m afterActivityResult(int i10, int i11, Intent intent, String str, List<Object> list) {
        d dVar = this.mHandlers.get(new c(str, list.size()));
        if (dVar instanceof e) {
            return ((e) dVar).a(i10, i11, intent);
        }
        return null;
    }

    public final m afterRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        d0 d0Var = this.mWaitForRequestPermissionResult;
        if (d0Var != null) {
            return (m) d0Var.i(i10, strArr, iArr);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002d, code lost:
    
        if (r0.contains(r5) == false) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean allowedByContext(String str) {
        boolean z10;
        if (!(this instanceof MiniAppExternalApi) || g0.f34456a.n()) {
            if ((this instanceof SuperAppExternalApi) && g0.f34456a.n()) {
                List restrictedMethods = ((o4.a) this).restrictedMethods();
                if (!restrictedMethods.isEmpty()) {
                }
            }
            z10 = true;
            if (!z10) {
                g0.f34465j.c(String.format("Context not allowed for '%s'", str));
            }
            return z10;
        }
        z10 = false;
        if (!z10) {
        }
        return z10;
    }

    public m execute(String str, List<Object> list) {
        return invokeMethod(str, list);
    }

    protected m executeRequestingPermissions(String[] strArr, s sVar) {
        return executeRequestingPermissions(null, strArr, sVar);
    }

    protected final void executeWithPermissionHandlerWrapper(String str, int i10, final String[] strArr, final String[] strArr2, final d dVar) {
        d dVar2;
        if (dVar instanceof e) {
            dVar2 = new b(dVar, strArr, strArr2);
        } else {
            if (strArr == null || g0.f34478w.e(strArr2)) {
                addMethodHandler(str, i10, new d() { // from class: com.genexus.android.core.externalapi.b
                    @Override // com.genexus.android.core.externalapi.h.d
                    public final m invoke(List list) {
                        m k10;
                        k10 = h.this.k(strArr2, dVar, list);
                        return k10;
                    }
                });
                return;
            }
            dVar2 = new d() { // from class: com.genexus.android.core.externalapi.c
                @Override // com.genexus.android.core.externalapi.h.d
                public final m invoke(List list) {
                    m m10;
                    m10 = h.this.m(strArr, strArr2, dVar, list);
                    return m10;
                }
            };
        }
        addMethodHandler(str, i10, dVar2);
    }

    public final x2.m getAction() {
        return (x2.m) n5.d.a(x2.m.class, this.mAction);
    }

    public final Activity getActivity() {
        return this.mAction.s();
    }

    public final h1 getContext() {
        return this.mAction.getContext();
    }

    public final e3.a getDefinition() {
        return this.mAction.p();
    }

    protected m invokeMethod(String str) {
        return invokeMethod(str, Collections.emptyList());
    }

    public Iterator<?> iterator() {
        return null;
    }

    public void onActionChanged(x2.b bVar, x2.b bVar2) {
    }

    public void onActivityChanged(Activity activity, Activity activity2) {
    }

    public final void setAction(x2.b bVar) {
        x2.b bVar2 = this.mAction;
        this.mAction = bVar;
        onActionChanged(bVar2, bVar);
        Activity s10 = bVar2 == null ? null : bVar2.s();
        x2.b bVar3 = this.mAction;
        Activity s11 = bVar3 != null ? bVar3.s() : null;
        if (s10 != s11) {
            onActivityChanged(s10, s11);
        }
    }

    public final void setDebugTag(String str) {
        this.mDebugTag = str;
    }

    public boolean shouldClearErrorCode(String str) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void startActivityForResult(Intent intent, int i10) {
        ActivityHelper.C(i10);
        this.mAction.s().startActivityForResult(intent, i10);
    }

    protected final void addMethodHandlerRequestingPermissions(String str, int i10, String[] strArr, String[] strArr2, d dVar) {
        executeWithPermissionHandlerWrapper(str, i10, strArr, strArr2, dVar);
    }

    public q.b execute(q qVar, c0 c0Var, String str, List<Object> list) {
        m afterActivityResult = c0Var.f(qVar) ? afterActivityResult(c0Var.d(), c0Var.l(), c0Var.b(), str, list) : c0Var.a(qVar) ? afterRequestPermissionsResult(c0Var.d(), c0Var.k(), c0Var.j()) : execute(str, list);
        if (afterActivityResult == null) {
            afterActivityResult = getAction().L();
        }
        if (afterActivityResult == null) {
            return q.b.G(null);
        }
        if (afterActivityResult.e().equals(x2.i.FAILURE)) {
            if (g0.f34473r.i(afterActivityResult.g())) {
                g0.f34465j.c(afterActivityResult.g());
            }
            return q.b.f28084g;
        }
        if (afterActivityResult.equals(m.f7137g)) {
            return q.b.f28083f;
        }
        Object h10 = afterActivityResult.h();
        return h10 == null ? q.b.G(null) : h10 instanceof q.b ? (q.b) h10 : q.b.I(h10);
    }

    protected m executeRequestingPermissions(String[] strArr, String[] strArr2, s sVar) {
        return g0.f34478w.h(new ArrayList(Arrays.asList(strArr2))) ? h(strArr, strArr2, sVar) : r(strArr, strArr2, sVar);
    }

    protected m invokeMethod(String str, List<Object> list) {
        if (!allowedByContext(str)) {
            return m.b(this);
        }
        if (!TextUtils.isEmpty(this.mDebugTag)) {
            p(this.mDebugTag, str, list);
        }
        d dVar = this.mHandlers.get(new c(str, list.size()));
        return dVar != null ? dVar.invoke(list) : !q(str, list.size()) ? m.d(this, str) : m.c(this, str, list.size());
    }
}
