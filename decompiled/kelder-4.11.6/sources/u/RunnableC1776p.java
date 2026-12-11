package u;

import D.C0091l;
import D.Q0;
import D.Y0;
import D.a1;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* renamed from: u.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1776p implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f12067S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C1785z f12068T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ String f12069U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Q0 f12070V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ a1 f12071W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ C0091l f12072X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ ArrayList f12073Y;

    public /* synthetic */ RunnableC1776p(C1785z c1785z, String str, Q0 q0, a1 a1Var, C0091l c0091l, ArrayList arrayList, int i5) {
        this.f12067S = i5;
        this.f12068T = c1785z;
        this.f12069U = str;
        this.f12070V = q0;
        this.f12071W = a1Var;
        this.f12072X = c0091l;
        this.f12073Y = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12067S) {
            case 0:
                C1785z c1785z = this.f12068T;
                c1785z.getClass();
                StringBuilder sb = new StringBuilder("Use case ");
                String str = this.f12069U;
                sb.append(str);
                sb.append(" UPDATED");
                c1785z.t(sb.toString(), null);
                c1785z.f12164S.y(str, this.f12070V, this.f12071W, this.f12072X, this.f12073Y);
                c1785z.K();
                break;
            default:
                C1785z c1785z2 = this.f12068T;
                c1785z2.getClass();
                StringBuilder sb2 = new StringBuilder("Use case ");
                String str2 = this.f12069U;
                sb2.append(str2);
                sb2.append(" ACTIVE");
                c1785z2.t(sb2.toString(), null);
                LinkedHashMap linkedHashMap = (LinkedHashMap) c1785z2.f12164S.f193U;
                Y0 y02 = (Y0) linkedHashMap.get(str2);
                Q0 q0 = this.f12070V;
                a1 a1Var = this.f12071W;
                C0091l c0091l = this.f12072X;
                ArrayList arrayList = this.f12073Y;
                if (y02 == null) {
                    y02 = new Y0(q0, a1Var, c0091l, arrayList);
                    linkedHashMap.put(str2, y02);
                }
                y02.f1035f = true;
                c1785z2.f12164S.y(str2, q0, a1Var, c0091l, arrayList);
                c1785z2.K();
                break;
        }
    }
}
