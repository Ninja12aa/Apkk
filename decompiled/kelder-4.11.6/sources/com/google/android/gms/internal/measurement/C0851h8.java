package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.measurement.h8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0851h8 extends r8 {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f7364f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0851h8(String str, Class cls, boolean z2, boolean z6, int i5) {
        super(str, cls, z2, z6);
        this.f7364f = i5;
    }

    @Override // com.google.android.gms.internal.measurement.r8
    public void a(Iterator it, q8 q8Var) {
        switch (this.f7364f) {
            case 0:
                if (it.hasNext()) {
                    Object next = it.next();
                    boolean hasNext = it.hasNext();
                    String str = this.f7537a;
                    if (!hasNext) {
                        ((D8) q8Var).a(next, str);
                        break;
                    } else {
                        StringBuilder sb = new StringBuilder("[");
                        sb.append(next);
                        do {
                            sb.append(',');
                            sb.append(it.next());
                        } while (it.hasNext());
                        sb.append(']');
                        ((D8) q8Var).a(sb.toString(), str);
                        break;
                    }
                }
                break;
            default:
                super.a(it, q8Var);
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.r8
    public void b(Object obj, q8 q8Var) {
        switch (this.f7364f) {
            case 1:
                C0991x c0991x = (C0991x) obj;
                if (c0991x == null) {
                    return;
                }
                C0973v c0973v = c0991x.f7657a.f7629U;
                c0973v.getClass();
                int i5 = 0;
                while (true) {
                    if (!(i5 < c0973v.b() - c0973v.a())) {
                        return;
                    }
                    if (i5 >= c0973v.b() - c0973v.a()) {
                        throw new NoSuchElementException();
                    }
                    int a3 = c0973v.a() + i5;
                    i5++;
                    Map.Entry entry = (Map.Entry) c0973v.f7603T.f7627S[a3];
                    if (((Set) entry.getValue()).isEmpty()) {
                        ((D8) q8Var).a(null, (String) entry.getKey());
                    } else {
                        Iterator it = ((Set) entry.getValue()).iterator();
                        while (it.hasNext()) {
                            ((D8) q8Var).a(it.next(), (String) entry.getKey());
                        }
                    }
                }
            default:
                super.b(obj, q8Var);
                return;
        }
    }
}
