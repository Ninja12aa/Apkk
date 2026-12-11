package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import h0.C1434e;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import mx.kelder.R;

/* renamed from: androidx.fragment.app.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0666p {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f6046a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f6047b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f6048c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6049d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f6050e;

    public C0666p(ViewGroup container) {
        kotlin.jvm.internal.l.f(container, "container");
        this.f6046a = container;
        this.f6047b = new ArrayList();
        this.f6048c = new ArrayList();
    }

    public static void f(C1434e c1434e, View view) {
        Field field = w0.I.f12291a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            c1434e.put(transitionName, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = viewGroup.getChildAt(i5);
                if (childAt.getVisibility() == 0) {
                    f(c1434e, childAt);
                }
            }
        }
    }

    public static final C0666p j(ViewGroup container, j0 fragmentManager) {
        kotlin.jvm.internal.l.f(container, "container");
        kotlin.jvm.internal.l.f(fragmentManager, "fragmentManager");
        kotlin.jvm.internal.l.e(fragmentManager.H(), "fragmentManager.specialEffectsControllerFactory");
        Object tag = container.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof C0666p) {
            return (C0666p) tag;
        }
        C0666p c0666p = new C0666p(container);
        container.setTag(R.id.special_effects_controller_view_tag, c0666p);
        return c0666p;
    }

    public static void m(C1434e c1434e, Collection collection) {
        Set entrySet = c1434e.entrySet();
        C0.O o6 = new C0.O(3, collection);
        Iterator it = ((androidx.datastore.preferences.protobuf.d0) entrySet).iterator();
        while (it.hasNext()) {
            if (!((Boolean) o6.invoke(it.next())).booleanValue()) {
                it.remove();
            }
        }
    }

    public final void a(F0 operation) {
        kotlin.jvm.internal.l.f(operation, "operation");
        if (operation.f5859i) {
            int i5 = operation.f5851a;
            View requireView = operation.f5853c.requireView();
            kotlin.jvm.internal.l.e(requireView, "operation.fragment.requireView()");
            android.support.v4.media.session.a.a(i5, requireView, this.f6046a);
            operation.f5859i = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0473, code lost:
    
        if (r6.f5860k.isEmpty() != false) goto L226;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0495, code lost:
    
        if (r6.f5851a != 3) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0497, code lost:
    
        r6.f5859i = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x049c, code lost:
    
        r6.j.add(new androidx.fragment.app.C0657h(r4));
        r8 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0479, code lost:
    
        if (androidx.fragment.app.j0.J(r16) == false) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x047b, code lost:
    
        android.util.Log.v(r15, "Ignoring Animator set on " + r5 + " as this Fragment was involved in a Transition.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0467, code lost:
    
        r1.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x04a9, code lost:
    
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x04b1, code lost:
    
        if (r1.hasNext() == false) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x04b3, code lost:
    
        r3 = (androidx.fragment.app.C0653f) r1.next();
        r4 = r3.f5995a;
        r5 = r4.f5853c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x04bf, code lost:
    
        if (r2 != false) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x04dc, code lost:
    
        if (r8 == false) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x04f9, code lost:
    
        r4.j.add(new androidx.fragment.app.C0651e(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x04e2, code lost:
    
        if (androidx.fragment.app.j0.J(r16) == false) goto L245;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x04e4, code lost:
    
        android.util.Log.v(r15, "Ignoring Animation set on " + r5 + " as Animations cannot run alongside Animators.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x04c5, code lost:
    
        if (androidx.fragment.app.j0.J(r16) == false) goto L247;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x04c7, code lost:
    
        android.util.Log.v(r15, "Ignoring Animation set on " + r5 + " as Animations cannot run alongside Transitions.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0504, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x01c5, code lost:
    
        r4 = new java.util.ArrayList();
        r11 = new java.util.ArrayList();
        r9 = new h0.C1434e(0);
        r13 = new java.util.ArrayList<>();
        r17 = new java.util.ArrayList();
        r18 = true;
        r15 = new h0.C1434e(0);
        r19 = r13;
        r13 = new h0.C1434e(0);
        r20 = r6.iterator();
        r21 = r2;
        r2 = r6;
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x01f9, code lost:
    
        if (r20.hasNext() == false) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x01fb, code lost:
    
        r8 = ((androidx.fragment.app.C0665o) r20.next()).f6031d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0205, code lost:
    
        if (r8 == null) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0207, code lost:
    
        if (r3 == null) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0209, code lost:
    
        if (r12 == null) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x020b, code lost:
    
        r6 = r7.s(r7.f(r8));
        r8 = r12.f5853c;
        r10 = r8.getSharedElementSourceNames();
        kotlin.jvm.internal.l.e(r10, "lastIn.fragment.sharedElementSourceNames");
        r1 = r3.f5853c;
        r23 = r2;
        r2 = r1.getSharedElementSourceNames();
        r24 = r4;
        kotlin.jvm.internal.l.e(r2, "firstOut.fragment.sharedElementSourceNames");
        r4 = r1.getSharedElementTargetNames();
        r25 = r7;
        kotlin.jvm.internal.l.e(r4, "firstOut.fragment.sharedElementTargetNames");
        r7 = r4.size();
        r26 = r11;
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x023f, code lost:
    
        if (r11 >= r7) goto L254;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0241, code lost:
    
        r17 = r7;
        r7 = r10.indexOf(r4.get(r11));
        r19 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x024e, code lost:
    
        if (r7 == (-1)) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0250, code lost:
    
        r10.set(r7, r2.get(r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0050, code lost:
    
        r3 = (androidx.fragment.app.F0) r3;
        r2 = r28.listIterator(r28.size());
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0257, code lost:
    
        r11 = r11 + 1;
        r7 = r17;
        r4 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x025e, code lost:
    
        r2 = r8.getSharedElementTargetNames();
        kotlin.jvm.internal.l.e(r2, "lastIn.fragment.sharedElementTargetNames");
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0267, code lost:
    
        if (r29 != false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0269, code lost:
    
        r1.getExitTransitionCallback();
        r8.getEnterTransitionCallback();
        r4 = new F4.h(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0284, code lost:
    
        if (r4.f1646S != null) goto L249;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0288, code lost:
    
        if (r4.f1647T != null) goto L250;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x028a, code lost:
    
        r4 = r10.size();
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x028f, code lost:
    
        if (r11 >= r4) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0291, code lost:
    
        r7 = r10.get(r11);
        r17 = r4;
        kotlin.jvm.internal.l.e(r7, "exitingNames[i]");
        r4 = r2.get(r11);
        kotlin.jvm.internal.l.e(r4, "enteringNames[i]");
        r9.put((java.lang.String) r7, r4);
        r11 = r11 + 1;
        r4 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x02b8, code lost:
    
        if (androidx.fragment.app.j0.J(r16) == false) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x02ba, code lost:
    
        android.util.Log.v("FragmentManager", ">>> entering view names <<<");
        r4 = r2.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x02c9, code lost:
    
        if (r4.hasNext() == false) goto L258;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0060, code lost:
    
        if (r2.hasPrevious() == false) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x02cb, code lost:
    
        android.util.Log.v("FragmentManager", "Name: " + r4.next());
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x02e5, code lost:
    
        android.util.Log.v("FragmentManager", ">>> exiting view names <<<");
        r4 = r10.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x02f2, code lost:
    
        if (r4.hasNext() == false) goto L259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x02f4, code lost:
    
        android.util.Log.v("FragmentManager", "Name: " + ((java.lang.String) r4.next()));
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x030e, code lost:
    
        r1 = r1.mView;
        kotlin.jvm.internal.l.e(r1, "firstOut.fragment.mView");
        f(r15, r1);
        r15.l(r10);
        r9.l(r15.keySet());
        r1 = r8.mView;
        kotlin.jvm.internal.l.e(r1, "lastIn.fragment.mView");
        f(r13, r1);
        r13.l(r2);
        r13.l(r9.values());
        r1 = androidx.fragment.app.t0.f6075a;
        r1 = r9.f9899U - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x033d, code lost:
    
        if ((-1) >= r1) goto L260;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0062, code lost:
    
        r12 = r2.previous();
        r13 = (androidx.fragment.app.F0) r12;
        r16 = r8;
        r8 = r13.f5853c.mView;
        kotlin.jvm.internal.l.e(r8, "operation.fragment.mView");
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0349, code lost:
    
        if (r13.containsKey((java.lang.String) r9.i(r1)) != false) goto L262;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x034b, code lost:
    
        r9.g(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x034e, code lost:
    
        r1 = r1 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0350, code lost:
    
        m(r15, r9.keySet());
        m(r13, r9.values());
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x0362, code lost:
    
        if (r9.isEmpty() == false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0364, code lost:
    
        android.util.Log.i("FragmentManager", "Ignoring shared elements transition " + r6 + " between " + r3 + " and " + r12 + " as there are no matching elements in both the entering and exiting fragment. In order to run a SharedElementTransition, both fragments involved must have the element.");
        r24.clear();
        r26.clear();
        r19 = r2;
        r17 = r10;
        r2 = r23;
        r4 = r24;
        r7 = r25;
        r11 = r26;
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0078, code lost:
    
        if (r8.getAlpha() != r16) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x03a0, code lost:
    
        r19 = r2;
        r17 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x03a4, code lost:
    
        r2 = r23;
        r4 = r24;
        r7 = r25;
        r11 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x03b2, code lost:
    
        throw new java.lang.ClassCastException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x03b8, code lost:
    
        throw new java.lang.ClassCastException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0276, code lost:
    
        r1.getEnterTransitionCallback();
        r8.getExitTransitionCallback();
        r4 = new F4.h(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x03b9, code lost:
    
        r23 = r2;
        r24 = r4;
        r25 = r7;
        r26 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x03c3, code lost:
    
        r23 = r2;
        r24 = r4;
        r25 = r7;
        r26 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x03cb, code lost:
    
        if (r6 != null) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x03d1, code lost:
    
        if (r23.isEmpty() == false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x03d5, code lost:
    
        r1 = r23.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x03dd, code lost:
    
        if (r1.hasNext() == false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007e, code lost:
    
        if (r8.getVisibility() != 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x03e7, code lost:
    
        if (((androidx.fragment.app.C0665o) r1.next()).f6029b != null) goto L263;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x03ea, code lost:
    
        r15 = "FragmentManager";
        r1 = new androidx.fragment.app.C0664n(r23, r3, r12, r25, r6, r24, r26, r9, r19, r17, r15, r13, r29);
        r2 = r23.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0406, code lost:
    
        if (r2.hasNext() == false) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0408, code lost:
    
        ((androidx.fragment.app.C0665o) r2.next()).f5995a.j.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x009b, code lost:
    
        r8 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0081, code lost:
    
        r8 = r8.getVisibility();
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x0085, code lost:
    
        if (r8 == 0) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0087, code lost:
    
        if (r8 == 4) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0089, code lost:
    
        if (r8 != 8) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x0095, code lost:
    
        throw new java.lang.IllegalArgumentException(android.support.v4.media.session.a.l(r8, "Unknown visibility "));
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0098, code lost:
    
        if (r13.f5851a != 2) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x009e, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x009f, code lost:
    
        r12 = (androidx.fragment.app.F0) r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a7, code lost:
    
        if (androidx.fragment.app.j0.J(2) == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a9, code lost:
    
        android.util.Log.v("FragmentManager", "Executing operations from " + r3 + " to " + r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c2, code lost:
    
        r2 = new java.util.ArrayList();
        r6 = new java.util.ArrayList();
        r7 = ((androidx.fragment.app.F0) G4.k.q(r28)).f5853c;
        r8 = r28.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00dc, code lost:
    
        if (r8.hasNext() == false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00de, code lost:
    
        r9 = ((androidx.fragment.app.F0) r8.next()).f5853c.mAnimationInfo;
        r13 = r7.mAnimationInfo;
        r9.f5832b = r13.f5832b;
        r9.f5833c = r13.f5833c;
        r9.f5834d = r13.f5834d;
        r9.f5835e = r13.f5835e;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ff, code lost:
    
        r16 = r4;
        r4 = r28.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0105, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x010a, code lost:
    
        if (r4.hasNext() == false) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x010c, code lost:
    
        r7 = (androidx.fragment.app.F0) r4.next();
        r2.add(new androidx.fragment.app.C0653f(r7, r29));
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x011c, code lost:
    
        if (r29 == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x011e, code lost:
    
        if (r7 != r3) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0120, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0125, code lost:
    
        r6.add(new androidx.fragment.app.C0665o(r7, r29, r8));
        r7.f5854d.add(new androidx.fragment.app.D0(r27, r7, r15));
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0122, code lost:
    
        if (r7 != r12) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0136, code lost:
    
        r4 = new java.util.ArrayList();
        r6 = r6.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0143, code lost:
    
        if (r6.hasNext() == false) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0145, code lost:
    
        r7 = r6.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0150, code lost:
    
        if (((androidx.fragment.app.C0665o) r7).a() != false) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0152, code lost:
    
        r4.add(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0156, code lost:
    
        r6 = new java.util.ArrayList();
        r4 = r4.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0163, code lost:
    
        if (r4.hasNext() == false) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0165, code lost:
    
        r7 = r4.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0170, code lost:
    
        if (((androidx.fragment.app.C0665o) r7).b() == null) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0172, code lost:
    
        r6.add(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0176, code lost:
    
        r4 = r6.iterator();
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x017f, code lost:
    
        if (r4.hasNext() == false) goto L219;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0181, code lost:
    
        r9 = (androidx.fragment.app.C0665o) r4.next();
        r11 = r9.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x018b, code lost:
    
        if (r7 == null) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x018d, code lost:
    
        if (r11 != r7) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01ba, code lost:
    
        throw new java.lang.IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + r9.f5995a.f5853c + " returned Transition " + r9.f6029b + " which uses a different Transition type than other Fragments.").toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01bb, code lost:
    
        r7 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01bd, code lost:
    
        if (r7 != null) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01bf, code lost:
    
        r21 = r2;
        r18 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x03d3, code lost:
    
        r15 = "FragmentManager";
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0416, code lost:
    
        r1 = new java.util.ArrayList();
        r2 = new java.util.ArrayList();
        r3 = r21.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0428, code lost:
    
        if (r3.hasNext() == false) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x042a, code lost:
    
        G4.q.j(r2, ((androidx.fragment.app.C0653f) r3.next()).f5995a.f5860k);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0438, code lost:
    
        r2 = r2.isEmpty();
        r3 = r21.iterator();
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0445, code lost:
    
        if (r3.hasNext() == false) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0447, code lost:
    
        r4 = (androidx.fragment.app.C0653f) r3.next();
        r5 = r27.f6046a.getContext();
        r6 = r4.f5995a;
        kotlin.jvm.internal.l.e(r5, "context");
        r5 = r4.b(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x045e, code lost:
    
        if (r5 != null) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0465, code lost:
    
        if (((android.animation.AnimatorSet) r5.f5871b) != null) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x046b, code lost:
    
        r5 = r6.f5853c;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.util.ArrayList r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 1285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0666p.b(java.util.ArrayList, boolean):void");
    }

    public final void c(ArrayList operations) {
        kotlin.jvm.internal.l.f(operations, "operations");
        ArrayList arrayList = new ArrayList();
        Iterator it = operations.iterator();
        while (it.hasNext()) {
            G4.q.j(arrayList, ((F0) it.next()).f5860k);
        }
        List t3 = G4.k.t(G4.k.v(arrayList));
        int size = t3.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((E0) t3.get(i5)).c(this.f6046a);
        }
        int size2 = operations.size();
        for (int i6 = 0; i6 < size2; i6++) {
            a((F0) operations.get(i6));
        }
        List t6 = G4.k.t(operations);
        int size3 = t6.size();
        for (int i7 = 0; i7 < size3; i7++) {
            F0 f02 = (F0) t6.get(i7);
            if (f02.f5860k.isEmpty()) {
                f02.b();
            }
        }
    }

    public final void d(int i5, int i6, q0 q0Var) {
        synchronized (this.f6047b) {
            try {
                H h6 = q0Var.f6056c;
                kotlin.jvm.internal.l.e(h6, "fragmentStateManager.fragment");
                F0 g2 = g(h6);
                if (g2 == null) {
                    H h7 = q0Var.f6056c;
                    g2 = h7.mTransitioning ? h(h7) : null;
                }
                if (g2 != null) {
                    g2.d(i5, i6);
                    return;
                }
                F0 f02 = new F0(i5, i6, q0Var);
                this.f6047b.add(f02);
                f02.f5854d.add(new D0(this, f02, 0));
                f02.f5854d.add(new D0(this, f02, 2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0198 A[Catch: all -> 0x005d, TRY_LEAVE, TryCatch #0 {all -> 0x005d, blocks: (B:12:0x0017, B:14:0x0020, B:15:0x002f, B:17:0x0035, B:19:0x0041, B:20:0x0060, B:23:0x0072, B:26:0x0076, B:30:0x006f, B:34:0x007c, B:35:0x008b, B:37:0x0092, B:39:0x009e, B:40:0x00b4, B:43:0x00cb, B:46:0x00cf, B:51:0x00c6, B:52:0x00c8, B:54:0x00d5, B:58:0x00e6, B:60:0x00f6, B:61:0x00fd, B:62:0x0108, B:64:0x010e, B:66:0x011c, B:68:0x0120, B:72:0x0141, B:78:0x0127, B:79:0x012b, B:81:0x0131, B:90:0x014c, B:91:0x0155, B:93:0x015b, B:95:0x0167, B:99:0x0171, B:100:0x0190, B:102:0x0198, B:104:0x017a, B:106:0x0184), top: B:11:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0148 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0171 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:12:0x0017, B:14:0x0020, B:15:0x002f, B:17:0x0035, B:19:0x0041, B:20:0x0060, B:23:0x0072, B:26:0x0076, B:30:0x006f, B:34:0x007c, B:35:0x008b, B:37:0x0092, B:39:0x009e, B:40:0x00b4, B:43:0x00cb, B:46:0x00cf, B:51:0x00c6, B:52:0x00c8, B:54:0x00d5, B:58:0x00e6, B:60:0x00f6, B:61:0x00fd, B:62:0x0108, B:64:0x010e, B:66:0x011c, B:68:0x0120, B:72:0x0141, B:78:0x0127, B:79:0x012b, B:81:0x0131, B:90:0x014c, B:91:0x0155, B:93:0x015b, B:95:0x0167, B:99:0x0171, B:100:0x0190, B:102:0x0198, B:104:0x017a, B:106:0x0184), top: B:11:0x0017 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e() {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0666p.e():void");
    }

    public final F0 g(H h6) {
        Object obj;
        Iterator it = this.f6047b.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            F0 f02 = (F0) obj;
            if (kotlin.jvm.internal.l.a(f02.f5853c, h6) && !f02.f5855e) {
                break;
            }
        }
        return (F0) obj;
    }

    public final F0 h(H h6) {
        Object obj;
        Iterator it = this.f6048c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            F0 f02 = (F0) obj;
            if (kotlin.jvm.internal.l.a(f02.f5853c, h6) && !f02.f5855e) {
                break;
            }
        }
        return (F0) obj;
    }

    public final void i() {
        String str;
        String str2;
        if (j0.J(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean isAttachedToWindow = this.f6046a.isAttachedToWindow();
        synchronized (this.f6047b) {
            try {
                n();
                l(this.f6047b);
                Iterator it = G4.k.u(this.f6048c).iterator();
                while (it.hasNext()) {
                    F0 f02 = (F0) it.next();
                    if (j0.J(2)) {
                        if (isAttachedToWindow) {
                            str2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                        } else {
                            str2 = "Container " + this.f6046a + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str2 + "Cancelling running operation " + f02);
                    }
                    f02.a(this.f6046a);
                }
                Iterator it2 = G4.k.u(this.f6047b).iterator();
                while (it2.hasNext()) {
                    F0 f03 = (F0) it2.next();
                    if (j0.J(2)) {
                        if (isAttachedToWindow) {
                            str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                        } else {
                            str = "Container " + this.f6046a + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str + "Cancelling pending operation " + f03);
                    }
                    f03.a(this.f6046a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k() {
        Object obj;
        synchronized (this.f6047b) {
            try {
                n();
                ArrayList arrayList = this.f6047b;
                ListIterator listIterator = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        obj = null;
                        break;
                    }
                    obj = listIterator.previous();
                    F0 f02 = (F0) obj;
                    View view = f02.f5853c.mView;
                    kotlin.jvm.internal.l.e(view, "operation.fragment.mView");
                    char c6 = 4;
                    if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                        int visibility = view.getVisibility();
                        if (visibility == 0) {
                            c6 = 2;
                        } else if (visibility != 4) {
                            if (visibility != 8) {
                                throw new IllegalArgumentException("Unknown visibility " + visibility);
                            }
                            c6 = 3;
                        }
                    }
                    if (f02.f5851a == 2 && c6 != 2) {
                        break;
                    }
                }
                F0 f03 = (F0) obj;
                H h6 = f03 != null ? f03.f5853c : null;
                this.f6050e = h6 != null ? h6.isPostponed() : false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            F0 f02 = (F0) arrayList.get(i5);
            if (!f02.f5858h) {
                f02.f5858h = true;
                int i6 = f02.f5852b;
                q0 q0Var = f02.f5861l;
                if (i6 == 2) {
                    H h6 = q0Var.f6056c;
                    kotlin.jvm.internal.l.e(h6, "fragmentStateManager.fragment");
                    View findFocus = h6.mView.findFocus();
                    if (findFocus != null) {
                        h6.setFocusedView(findFocus);
                        if (j0.J(2)) {
                            Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + h6);
                        }
                    }
                    View requireView = f02.f5853c.requireView();
                    kotlin.jvm.internal.l.e(requireView, "this.fragment.requireView()");
                    if (requireView.getParent() == null) {
                        q0Var.b();
                        requireView.setAlpha(0.0f);
                    }
                    if (requireView.getAlpha() == 0.0f && requireView.getVisibility() == 0) {
                        requireView.setVisibility(4);
                    }
                    requireView.setAlpha(h6.getPostOnViewCreatedAlpha());
                } else if (i6 == 3) {
                    H h7 = q0Var.f6056c;
                    kotlin.jvm.internal.l.e(h7, "fragmentStateManager.fragment");
                    View requireView2 = h7.requireView();
                    kotlin.jvm.internal.l.e(requireView2, "fragment.requireView()");
                    if (j0.J(2)) {
                        Log.v("FragmentManager", "Clearing focus " + requireView2.findFocus() + " on view " + requireView2 + " for Fragment " + h7);
                    }
                    requireView2.clearFocus();
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            G4.q.j(arrayList2, ((F0) it.next()).f5860k);
        }
        List t3 = G4.k.t(G4.k.v(arrayList2));
        int size2 = t3.size();
        for (int i7 = 0; i7 < size2; i7++) {
            E0 e02 = (E0) t3.get(i7);
            e02.getClass();
            ViewGroup container = this.f6046a;
            kotlin.jvm.internal.l.f(container, "container");
            if (!e02.f5849a) {
                e02.e(container);
            }
            e02.f5849a = true;
        }
    }

    public final void n() {
        Iterator it = this.f6047b.iterator();
        while (it.hasNext()) {
            F0 f02 = (F0) it.next();
            int i5 = 2;
            if (f02.f5852b == 2) {
                View requireView = f02.f5853c.requireView();
                kotlin.jvm.internal.l.e(requireView, "fragment.requireView()");
                int visibility = requireView.getVisibility();
                if (visibility != 0) {
                    i5 = 4;
                    if (visibility != 4) {
                        if (visibility != 8) {
                            throw new IllegalArgumentException(android.support.v4.media.session.a.l(visibility, "Unknown visibility "));
                        }
                        i5 = 3;
                    }
                }
                f02.d(i5, 1);
            }
        }
    }
}
