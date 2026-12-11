package C0;

import X2.AbstractC0323t;
import android.content.Context;
import android.content.SharedPreferences;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* renamed from: C0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0051h extends K4.h implements R4.l {

    /* renamed from: S, reason: collision with root package name */
    public int f636S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ E0.d f637T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0051h(E0.d dVar, I4.f fVar) {
        super(1, fVar);
        this.f637T = dVar;
    }

    @Override // K4.a
    public final I4.f create(I4.f fVar) {
        return new C0051h(this.f637T, fVar);
    }

    @Override // R4.l
    public final Object invoke(Object obj) {
        return ((C0051h) create((I4.f) obj)).invokeSuspend(F4.p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        int i5 = this.f636S;
        F4.p pVar = F4.p.f1660a;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0323t.b(obj);
            return pVar;
        }
        AbstractC0323t.b(obj);
        this.f636S = 1;
        E0.d dVar = this.f637T;
        SharedPreferences.Editor edit = ((SharedPreferences) dVar.f1240e.getValue()).edit();
        LinkedHashSet linkedHashSet = dVar.f1241f;
        if (linkedHashSet == null) {
            edit.clear();
        } else {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                edit.remove((String) it.next());
            }
        }
        if (!edit.commit()) {
            throw new IOException("Unable to delete migrated keys from SharedPreferences.");
        }
        if (((SharedPreferences) dVar.f1240e.getValue()).getAll().isEmpty()) {
            Context context = dVar.f1238c;
            String str = dVar.f1239d;
            if (str != null) {
                E0.b.a(context, str);
            }
        }
        if (linkedHashSet != null) {
            linkedHashSet.clear();
        }
        return pVar == aVar ? aVar : pVar;
    }
}
