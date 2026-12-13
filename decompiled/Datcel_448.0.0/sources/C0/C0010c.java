package C0;

import U.AbstractC0295u;
import android.app.ActivityOptions;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.media.Spatializer;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import g5.AbstractC0763f;
import g5.C0764g;
import g5.C0771n;
import j5.AbstractC0876n;
import j5.AbstractC0877o;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import o4.C1035e;
import p7.C1073K;
import q6.AbstractC1168b;
import q6.C1169c;
import q6.C1172f;
import r2.AbstractC1198l;
import u.BinderC1274b;
import w0.AbstractC1404c;
import y0.AbstractC1506a;
import y0.C1523r;
import y0.C1525t;

/* renamed from: C0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0010c implements a1.s {

    /* renamed from: a, reason: collision with root package name */
    public boolean f818a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f819b;

    /* renamed from: c, reason: collision with root package name */
    public Object f820c;

    /* renamed from: d, reason: collision with root package name */
    public Object f821d;

    public C0010c(Z5.b bVar, int i9) {
        switch (i9) {
            case 4:
                this.f819b = bVar;
                this.f820c = new ArrayList();
                this.f821d = new int[5];
                return;
            default:
                int i10 = bVar.f8178b;
                if (i10 < 21 || (i10 & 3) != 1) {
                    throw V5.e.a();
                }
                this.f819b = bVar;
                return;
        }
    }

    public static float c(int[] iArr, int i9) {
        return ((i9 - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static void d(int[] iArr) {
        for (int i9 = 0; i9 < iArr.length; i9++) {
            iArr[i9] = 0;
        }
    }

    public static boolean i(int[] iArr) {
        int i9 = 0;
        for (int i10 = 0; i10 < 5; i10++) {
            int i11 = iArr[i10];
            if (i11 == 0) {
                return false;
            }
            i9 += i11;
        }
        if (i9 < 7) {
            return false;
        }
        float f9 = i9 / 7.0f;
        float f10 = f9 / 2.0f;
        return Math.abs(f9 - ((float) iArr[0])) < f10 && Math.abs(f9 - ((float) iArr[1])) < f10 && Math.abs((f9 * 3.0f) - ((float) iArr[2])) < 3.0f * f10 && Math.abs(f9 - ((float) iArr[3])) < f10 && Math.abs(f9 - ((float) iArr[4])) < f10;
    }

    public static void u(l5.h hVar) {
        if (hVar.e() && hVar.c() && hVar.d()) {
            if (!hVar.d() || hVar.f14182b == 0) {
                throw new IllegalArgumentException("Can't combine startAt(), startAfter(), endAt(), endBefore(), and limit(). Use limitToFirst() or limitToLast() instead");
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a2, code lost:
    
        if (r2.AbstractC1198l.l(r5.f14183c) != false) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void x(l5.h hVar) {
        if (!hVar.f14187g.equals(o5.n.f14688a)) {
            if (hVar.f14187g.equals(o5.u.f14698a)) {
                if (hVar.e()) {
                    if (!hVar.e()) {
                        throw new IllegalArgumentException("Cannot get index start value if start has not been set");
                    }
                }
                if (hVar.c()) {
                    if (!hVar.c()) {
                        throw new IllegalArgumentException("Cannot get index end value if start has not been set");
                    }
                    if (AbstractC1198l.l(hVar.f14185e)) {
                        return;
                    }
                    throw new IllegalArgumentException("When using orderByPriority(), values provided to startAt(), startAfter(), endAt(), endBefore(), or equalTo() must be valid priorities.");
                }
                return;
            }
            return;
        }
        if (hVar.e()) {
            if (!hVar.e()) {
                throw new IllegalArgumentException("Cannot get index start value if start has not been set");
            }
            o5.s sVar = hVar.f14183c;
            if (!hVar.e()) {
                throw new IllegalArgumentException("Cannot get index start name if start has not been set");
            }
            o5.c cVar = hVar.f14184d;
            o5.c cVar2 = o5.c.f14660b;
            if (cVar == null) {
                cVar = cVar2;
            }
            if (!com.google.android.gms.common.internal.D.j(cVar, cVar2) || !(sVar instanceof o5.w)) {
                throw new IllegalArgumentException("You must use startAt(String value), startAfter(String value), endAt(String value), endBefore(String value) or equalTo(String value) in combination with orderByKey(). Other type of values or using the version with 2 parameters is not supported");
            }
        }
        if (hVar.c()) {
            if (!hVar.c()) {
                throw new IllegalArgumentException("Cannot get index end value if start has not been set");
            }
            o5.s sVar2 = hVar.f14185e;
            if (!hVar.c()) {
                throw new IllegalArgumentException("Cannot get index end name if start has not been set");
            }
            o5.c cVar3 = hVar.f14186f;
            o5.c cVar4 = o5.c.f14661c;
            if (cVar3 == null) {
                cVar3 = cVar4;
            }
            if (!cVar3.equals(cVar4) || !(sVar2 instanceof o5.w)) {
                throw new IllegalArgumentException("You must use startAt(String value), startAfter(String value), endAt(String value), endBefore(String value) or equalTo(String value) in combination with orderByKey(). Other type of values or using the version with 2 parameters is not supported");
            }
        }
    }

    public void a(AbstractC0763f abstractC0763f) {
        g5.N n2 = g5.N.f12164b;
        synchronized (n2.f12165a) {
            try {
                List list = (List) n2.f12165a.get(abstractC0763f);
                if (list == null) {
                    list = new ArrayList();
                    n2.f12165a.put(abstractC0763f, list);
                }
                list.add(abstractC0763f);
                if (!abstractC0763f.e().c()) {
                    AbstractC0763f a2 = abstractC0763f.a(l5.i.a(abstractC0763f.e().f14189a));
                    List list2 = (List) n2.f12165a.get(a2);
                    if (list2 == null) {
                        list2 = new ArrayList();
                        n2.f12165a.put(a2, list2);
                    }
                    list2.add(abstractC0763f);
                }
                boolean z8 = true;
                abstractC0763f.f12191c = true;
                AbstractC0876n.c(!abstractC0763f.f12189a.get());
                if (abstractC0763f.f12190b != null) {
                    z8 = false;
                }
                AbstractC0876n.c(z8);
                abstractC0763f.f12190b = n2;
            } catch (Throwable th) {
                throw th;
            }
        }
        ((C0771n) this.f819b).q(new b5.o(this, abstractC0763f, 1));
    }

    public l5.g b() {
        Intent intent = (Intent) this.f819b;
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f818a);
        ((C1073K) this.f820c).getClass();
        intent.putExtras(new Bundle());
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
        int i9 = Build.VERSION.SDK_INT;
        LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
        String languageTag = adjustedDefault.size() > 0 ? adjustedDefault.get(0).toLanguageTag() : null;
        if (!TextUtils.isEmpty(languageTag)) {
            Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (!bundleExtra.containsKey("Accept-Language")) {
                bundleExtra.putString("Accept-Language", languageTag);
                intent.putExtra("com.android.browser.headers", bundleExtra);
            }
        }
        if (i9 >= 34) {
            if (((ActivityOptions) this.f821d) == null) {
                this.f821d = ActivityOptions.makeBasic();
            }
            AbstractC0295u.j((ActivityOptions) this.f821d);
        }
        if (i9 >= 36) {
            if (((ActivityOptions) this.f821d) == null) {
                this.f821d = ActivityOptions.makeBasic();
            }
            V.f.f((ActivityOptions) this.f821d, !intent.getBooleanExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", false));
        }
        ActivityOptions activityOptions = (ActivityOptions) this.f821d;
        return new l5.g(16, intent, activityOptions != null ? activityOptions.toBundle() : null);
    }

    public int e(int i9, int i10, int i11) {
        boolean z8 = this.f818a;
        Z5.b bVar = (Z5.b) this.f819b;
        return z8 ? bVar.b(i10, i9) : bVar.b(i9, i10) ? (i11 << 1) | 1 : i11 << 1;
    }

    public C0010c f(String str, String str2) {
        return g(str2, str != null ? new o5.w(str, o5.k.f14683e) : o5.k.f14683e);
    }

    public C0010c g(String str, o5.s sVar) {
        AbstractC0877o.b(str);
        if (!sVar.o() && !sVar.isEmpty()) {
            throw new IllegalArgumentException("Can only use simple values for endAt()");
        }
        o5.c b9 = str != null ? o5.c.b(str) : null;
        l5.h hVar = (l5.h) this.f821d;
        if (hVar.c()) {
            throw new IllegalArgumentException("Can't call endAt() or equalTo() multiple times");
        }
        AbstractC0876n.c(sVar.o() || sVar.isEmpty());
        AbstractC0876n.c(!(sVar instanceof o5.p));
        l5.h a2 = hVar.a();
        a2.f14185e = sVar;
        a2.f14186f = b9;
        u(a2);
        x(a2);
        AbstractC0876n.c(a2.f());
        return new C0010c((C0771n) this.f819b, (C0764g) this.f820c, a2, this.f818a);
    }

    @Override // a1.s
    public void h(a1.C c3) {
        ((a1.s) this.f819b).h(c3);
    }

    @Override // a1.s
    public void j() {
        ((a1.s) this.f819b).j();
        if (!this.f818a) {
            return;
        }
        int i9 = 0;
        while (true) {
            SparseArray sparseArray = (SparseArray) this.f821d;
            if (i9 >= sparseArray.size()) {
                return;
            }
            ((x1.m) sparseArray.valueAt(i9)).f17474i = true;
            i9++;
        }
    }

    public l5.i k() {
        return new l5.i((C0764g) this.f820c, (l5.h) this.f821d);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00ef  */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v4, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean l(int i9, int i10, int[] iArr) {
        boolean z8;
        float c3;
        ?? r16;
        char c9;
        int i11;
        char c10;
        ArrayList arrayList;
        r6.c cVar;
        float f9;
        float f10;
        int i12;
        int i13;
        int i14;
        boolean z9 = false;
        char c11 = 2;
        char c12 = 3;
        int i15 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int c13 = (int) c(iArr, i10);
        int i16 = iArr[2];
        Z5.b bVar = (Z5.b) this.f819b;
        int i17 = bVar.f8178b;
        int[] iArr2 = (int[]) this.f821d;
        d(iArr2);
        int i18 = i9;
        while (i18 >= 0 && bVar.b(c13, i18)) {
            iArr2[2] = iArr2[2] + 1;
            i18--;
        }
        float f11 = Float.NaN;
        if (i18 < 0) {
            z8 = false;
        } else {
            while (i18 >= 0 && !bVar.b(c13, i18)) {
                z8 = z9;
                int i19 = iArr2[1];
                if (i19 > i16) {
                    break;
                }
                iArr2[1] = i19 + 1;
                i18--;
                z9 = z8 ? 1 : 0;
            }
            z8 = z9;
            if (i18 >= 0 && iArr2[1] <= i16) {
                while (i18 >= 0 && bVar.b(c13, i18)) {
                    int i20 = iArr2[z8 ? 1 : 0];
                    if (i20 > i16) {
                        break;
                    }
                    iArr2[z8 ? 1 : 0] = i20 + 1;
                    i18--;
                }
                if (iArr2[z8 ? 1 : 0] <= i16) {
                    int i21 = i9 + 1;
                    while (i21 < i17 && bVar.b(c13, i21)) {
                        iArr2[2] = iArr2[2] + 1;
                        i21++;
                    }
                    if (i21 != i17) {
                        while (i21 < i17 && !bVar.b(c13, i21)) {
                            int i22 = iArr2[3];
                            if (i22 >= i16) {
                                break;
                            }
                            iArr2[3] = i22 + 1;
                            i21++;
                        }
                        if (i21 != i17 && iArr2[3] < i16) {
                            while (i21 < i17 && bVar.b(c13, i21)) {
                                int i23 = iArr2[4];
                                if (i23 >= i16) {
                                    break;
                                }
                                iArr2[4] = i23 + 1;
                                i21++;
                            }
                            int i24 = iArr2[4];
                            if (i24 < i16 && Math.abs(((((iArr2[z8 ? 1 : 0] + iArr2[1]) + iArr2[2]) + iArr2[3]) + i24) - i15) * 5 < i15 * 2 && i(iArr2)) {
                                c3 = c(iArr2, i21);
                                r16 = z8;
                                if (!Float.isNaN(c3)) {
                                    int i25 = (int) c3;
                                    int i26 = iArr[2];
                                    d(iArr2);
                                    int i27 = c13;
                                    while (i27 >= 0 && bVar.b(i27, i25)) {
                                        iArr2[2] = iArr2[2] + 1;
                                        i27--;
                                    }
                                    int i28 = bVar.f8177a;
                                    if (i27 < 0) {
                                        c9 = 2;
                                    } else {
                                        while (i27 >= 0 && !bVar.b(i27, i25)) {
                                            c9 = c11;
                                            int i29 = iArr2[1];
                                            if (i29 > i26) {
                                                break;
                                            }
                                            iArr2[1] = i29 + 1;
                                            i27--;
                                            c11 = c9;
                                        }
                                        c9 = c11;
                                        if (i27 >= 0 && iArr2[1] <= i26) {
                                            while (i27 >= 0 && bVar.b(i27, i25)) {
                                                int i30 = iArr2[r16];
                                                if (i30 > i26) {
                                                    break;
                                                }
                                                iArr2[r16] = i30 + 1;
                                                i27--;
                                            }
                                            if (iArr2[r16] <= i26) {
                                                int i31 = c13 + 1;
                                                while (i31 < i28 && bVar.b(i31, i25)) {
                                                    iArr2[c9] = iArr2[c9] + 1;
                                                    i31++;
                                                }
                                                if (i31 != i28) {
                                                    while (i31 < i28 && !bVar.b(i31, i25)) {
                                                        int i32 = iArr2[3];
                                                        if (i32 >= i26) {
                                                            break;
                                                        }
                                                        iArr2[3] = i32 + 1;
                                                        i31++;
                                                    }
                                                    if (i31 != i28 && iArr2[3] < i26) {
                                                        while (i31 < i28 && bVar.b(i31, i25)) {
                                                            int i33 = iArr2[4];
                                                            if (i33 >= i26) {
                                                                break;
                                                            }
                                                            iArr2[4] = i33 + 1;
                                                            i31++;
                                                        }
                                                        int i34 = iArr2[4];
                                                        if (i34 < i26 && Math.abs(((((iArr2[r16] + iArr2[1]) + iArr2[c9]) + iArr2[3]) + i34) - i15) * 5 < i15 && i(iArr2)) {
                                                            f11 = c(iArr2, i31);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (!Float.isNaN(f11)) {
                                        int i35 = (int) f11;
                                        d(iArr2);
                                        int i36 = r16;
                                        while (i25 >= i36 && i35 >= i36 && bVar.b(i35 - i36, i25 - i36)) {
                                            iArr2[c9] = iArr2[c9] + 1;
                                            i36++;
                                        }
                                        if (iArr2[c9] != 0) {
                                            while (i25 >= i36 && i35 >= i36 && !bVar.b(i35 - i36, i25 - i36)) {
                                                iArr2[1] = iArr2[1] + 1;
                                                i36++;
                                            }
                                            if (iArr2[1] != 0) {
                                                while (i25 >= i36 && i35 >= i36 && bVar.b(i35 - i36, i25 - i36)) {
                                                    iArr2[r16] = iArr2[r16] + 1;
                                                    i36++;
                                                }
                                                if (iArr2[r16] != 0) {
                                                    int i37 = 1;
                                                    while (true) {
                                                        int i38 = i25 + i37;
                                                        i11 = bVar.f8178b;
                                                        c10 = c12;
                                                        if (i38 >= i11 || (i14 = i35 + i37) >= i28 || !bVar.b(i14, i38)) {
                                                            break;
                                                        }
                                                        iArr2[c9] = iArr2[c9] + 1;
                                                        i37++;
                                                        c12 = c10;
                                                    }
                                                    while (true) {
                                                        int i39 = i25 + i37;
                                                        if (i39 >= i11 || (i13 = i35 + i37) >= i28 || bVar.b(i13, i39)) {
                                                            break;
                                                        }
                                                        iArr2[c10] = iArr2[c10] + 1;
                                                        i37++;
                                                    }
                                                    if (iArr2[c10] != 0) {
                                                        while (true) {
                                                            int i40 = i25 + i37;
                                                            if (i40 >= i11 || (i12 = i35 + i37) >= i28 || !bVar.b(i12, i40)) {
                                                                break;
                                                            }
                                                            iArr2[4] = iArr2[4] + 1;
                                                            i37++;
                                                        }
                                                        if (iArr2[4] != 0) {
                                                            int i41 = r16;
                                                            int i42 = i41;
                                                            while (true) {
                                                                if (i41 < 5) {
                                                                    int i43 = iArr2[i41];
                                                                    if (i43 == 0) {
                                                                        break;
                                                                    }
                                                                    i42 += i43;
                                                                    i41++;
                                                                } else if (i42 >= 7) {
                                                                    float f12 = i42 / 7.0f;
                                                                    float f13 = f12 / 1.333f;
                                                                    if (Math.abs(f12 - iArr2[r16]) < f13 && Math.abs(f12 - iArr2[1]) < f13 && Math.abs((f12 * 3.0f) - iArr2[c9]) < 3.0f * f13 && Math.abs(f12 - iArr2[c10]) < f13 && Math.abs(f12 - iArr2[4]) < f13) {
                                                                        float f14 = i15 / 7.0f;
                                                                        int i44 = r16;
                                                                        while (true) {
                                                                            arrayList = (ArrayList) this.f820c;
                                                                            if (i44 >= arrayList.size()) {
                                                                                arrayList.add(new r6.c(1, f11, c3, f14));
                                                                                return true;
                                                                            }
                                                                            cVar = (r6.c) arrayList.get(i44);
                                                                            if (Math.abs(c3 - cVar.f7105b) <= f14) {
                                                                                f9 = cVar.f7104a;
                                                                                if (Math.abs(f11 - f9) <= f14) {
                                                                                    f10 = cVar.f15744c;
                                                                                    float abs = Math.abs(f14 - f10);
                                                                                    if (abs <= 1.0f || abs <= f10) {
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    continue;
                                                                                }
                                                                            }
                                                                            i44++;
                                                                        }
                                                                        int i45 = cVar.f15745d;
                                                                        int i46 = i45 + 1;
                                                                        float f15 = i45;
                                                                        float f16 = i46;
                                                                        arrayList.set(i44, new r6.c(i46, ((f9 * f15) + f11) / f16, ((cVar.f7105b * f15) + c3) / f16, ((f15 * f10) + f14) / f16));
                                                                        return true;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                return r16;
                            }
                        }
                    }
                }
            }
        }
        c3 = Float.NaN;
        r16 = z8;
        if (!Float.isNaN(c3)) {
        }
        return r16;
    }

    public boolean m() {
        ArrayList arrayList = (ArrayList) this.f820c;
        int size = arrayList.size();
        Iterator it = arrayList.iterator();
        float f9 = 0.0f;
        int i9 = 0;
        float f10 = 0.0f;
        while (it.hasNext()) {
            r6.c cVar = (r6.c) it.next();
            if (cVar.f15745d >= 2) {
                i9++;
                f10 += cVar.f15744c;
            }
        }
        if (i9 >= 3) {
            float f11 = f10 / size;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                f9 += Math.abs(((r6.c) it2.next()).f15744c - f11);
            }
            if (f9 <= f10 * 0.05f) {
                return true;
            }
        }
        return false;
    }

    public C1169c n() {
        C1169c c1169c = (C1169c) this.f821d;
        if (c1169c != null) {
            return c1169c;
        }
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < 6; i11++) {
            i10 = e(i11, 8, i10);
        }
        int e9 = e(8, 7, e(8, 8, e(7, 8, i10)));
        for (int i12 = 5; i12 >= 0; i12--) {
            e9 = e(8, i12, e9);
        }
        int i13 = ((Z5.b) this.f819b).f8178b;
        int i14 = i13 - 7;
        for (int i15 = i13 - 1; i15 >= i14; i15--) {
            i9 = e(8, i15, i9);
        }
        for (int i16 = i13 - 8; i16 < i13; i16++) {
            i9 = e(i16, 8, i9);
        }
        C1169c a2 = C1169c.a(e9, i9);
        if (a2 == null) {
            a2 = C1169c.a(e9 ^ 21522, i9 ^ 21522);
        }
        this.f821d = a2;
        if (a2 != null) {
            return a2;
        }
        throw V5.e.a();
    }

    public C1172f o() {
        C1172f c1172f = (C1172f) this.f820c;
        if (c1172f != null) {
            return c1172f;
        }
        int i9 = ((Z5.b) this.f819b).f8178b;
        int i10 = (i9 - 17) / 4;
        if (i10 <= 6) {
            return C1172f.c(i10);
        }
        int i11 = i9 - 11;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 5; i14 >= 0; i14--) {
            for (int i15 = i9 - 9; i15 >= i11; i15--) {
                i13 = e(i15, i14, i13);
            }
        }
        C1172f b9 = C1172f.b(i13);
        if (b9 != null && (b9.f15630a * 4) + 17 == i9) {
            this.f820c = b9;
            return b9;
        }
        for (int i16 = 5; i16 >= 0; i16--) {
            for (int i17 = i9 - 9; i17 >= i11; i17--) {
                i12 = e(i16, i17, i12);
            }
        }
        C1172f b10 = C1172f.b(i12);
        if (b10 == null || (b10.f15630a * 4) + 17 != i9) {
            throw V5.e.a();
        }
        this.f820c = b10;
        return b10;
    }

    public void p() {
        if (((C1169c) this.f821d) == null) {
            return;
        }
        int i9 = B.j.e(8)[((C1169c) this.f821d).f15614b];
        Z5.b bVar = (Z5.b) this.f819b;
        int i10 = 0;
        while (true) {
            int i11 = bVar.f8178b;
            if (i10 >= i11) {
                return;
            }
            for (int i12 = 0; i12 < i11; i12++) {
                if (AbstractC1168b.a(i9, i10, i12)) {
                    bVar.a(i12, i10);
                }
            }
            i10++;
        }
    }

    public void q(AbstractC0763f abstractC0763f) {
        g5.N n2 = g5.N.f12164b;
        synchronized (n2.f12165a) {
            try {
                List list = (List) n2.f12165a.get(abstractC0763f);
                if (list != null && !list.isEmpty()) {
                    if (abstractC0763f.e().c()) {
                        HashSet hashSet = new HashSet();
                        for (int size = list.size() - 1; size >= 0; size--) {
                            AbstractC0763f abstractC0763f2 = (AbstractC0763f) list.get(size);
                            if (!hashSet.contains(abstractC0763f2.e())) {
                                hashSet.add(abstractC0763f2.e());
                                abstractC0763f2.h();
                            }
                        }
                    } else {
                        ((AbstractC0763f) list.get(0)).h();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ((C0771n) this.f819b).q(new b5.o(this, abstractC0763f, 0));
    }

    public void r() {
        if (this.f818a) {
            ((C1525t) this.f821d).c(new A6.m(this, 1));
            this.f818a = false;
        }
    }

    public C0010c s(String str, String str2) {
        return t(str2, str != null ? new o5.w(str, o5.k.f14683e) : o5.k.f14683e);
    }

    public C0010c t(String str, o5.s sVar) {
        AbstractC0877o.b(str);
        if (!sVar.o() && !sVar.isEmpty()) {
            throw new IllegalArgumentException("Can only use simple values for startAt() and startAfter()");
        }
        l5.h hVar = (l5.h) this.f821d;
        if (hVar.e()) {
            throw new IllegalArgumentException("Can't call startAt(), startAfte(), or equalTo() multiple times");
        }
        o5.c b9 = str != null ? str.equals("[MIN_NAME]") ? o5.c.f14660b : str.equals("[MAX_KEY]") ? o5.c.f14661c : o5.c.b(str) : null;
        AbstractC0876n.c(sVar.o() || sVar.isEmpty());
        AbstractC0876n.c(!(sVar instanceof o5.p));
        l5.h a2 = hVar.a();
        a2.f14183c = sVar;
        a2.f14184d = b9;
        u(a2);
        x(a2);
        AbstractC0876n.c(a2.f());
        return new C0010c((C0771n) this.f819b, (C0764g) this.f820c, a2, this.f818a);
    }

    public void v() {
        if (this.f818a) {
            throw new IllegalArgumentException("You can't combine multiple orderBy calls!");
        }
    }

    @Override // a1.s
    public a1.I w(int i9, int i10) {
        a1.s sVar = (a1.s) this.f819b;
        if (i10 != 3) {
            this.f818a = true;
            return sVar.w(i9, i10);
        }
        SparseArray sparseArray = (SparseArray) this.f821d;
        x1.m mVar = (x1.m) sparseArray.get(i9);
        if (mVar != null) {
            return mVar;
        }
        x1.m mVar2 = new x1.m(sVar.w(i9, i10), (x1.j) this.f820c);
        sparseArray.put(i9, mVar2);
        return mVar2;
    }

    public C0010c(a1.s sVar, x1.j jVar) {
        this.f819b = sVar;
        this.f820c = jVar;
        this.f821d = new SparseArray();
    }

    public C0010c(Context context, Looper looper, Looper looper2, I i9, C1523r c1523r) {
        this.f819b = context.getApplicationContext();
        this.f821d = c1523r.a(looper, null);
        this.f820c = new C0008b(this, c1523r.a(looper2, null), i9);
    }

    public C0010c(C0771n c0771n, C0764g c0764g, l5.h hVar, boolean z8) {
        this.f819b = c0771n;
        this.f820c = c0764g;
        this.f821d = hVar;
        this.f818a = z8;
        AbstractC0876n.b("Validation of queries failed.", hVar.f());
    }

    public C0010c(C0771n c0771n, C0764g c0764g) {
        this.f819b = c0771n;
        this.f820c = c0764g;
        this.f821d = l5.h.f14180i;
        this.f818a = false;
    }

    public C0010c() {
        this.f819b = new Intent("android.intent.action.VIEW");
        this.f820c = new C1073K();
        this.f818a = true;
    }

    public C0010c(C1035e c1035e) {
        Intent intent = new Intent("android.intent.action.VIEW");
        this.f819b = intent;
        this.f820c = new C1073K();
        this.f818a = true;
        if (c1035e != null) {
            intent.setPackage(((ComponentName) c1035e.f14639c).getPackageName());
            BinderC1274b binderC1274b = (BinderC1274b) c1035e.f14638b;
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", binderC1274b);
            intent.putExtras(bundle);
        }
    }

    public C0010c(Context context, V0.p pVar, Boolean bool) {
        Spatializer spatializer;
        int immersiveAudioLevel;
        AudioManager k2 = context == null ? null : AbstractC1404c.k(context);
        if (k2 != null && (bool == null || !bool.booleanValue())) {
            spatializer = k2.getSpatializer();
            this.f819b = spatializer;
            immersiveAudioLevel = spatializer.getImmersiveAudioLevel();
            this.f818a = immersiveAudioLevel != 0;
            V0.k kVar = new V0.k(pVar);
            this.f821d = kVar;
            Looper myLooper = Looper.myLooper();
            AbstractC1506a.j(myLooper);
            Handler handler = new Handler(myLooper);
            this.f820c = handler;
            spatializer.addOnSpatializerStateChangedListener(new E0.y(handler, 0), kVar);
            return;
        }
        this.f819b = null;
        this.f818a = false;
        this.f820c = null;
        this.f821d = null;
    }
}
