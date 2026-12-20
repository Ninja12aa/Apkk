package p076ec;

import android.database.Cursor;
import io.flutter.plugin.common.MethodCall;
import java.util.HashMap;
import p091fc.d;
import p246p8.a;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f26917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f26918c;

    public /* synthetic */ b(f fVar, d dVar, int i10) {
        this.f26916a = i10;
        this.f26917b = fVar;
        this.f26918c = dVar;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f26916a) {
            case 0:
                f fVar = this.f26917b;
                d dVar = this.f26918c;
                MethodCall methodCall = dVar.f27397b;
                Integer num = (Integer) methodCall.argument("cursorId");
                int iIntValue = num.intValue();
                boolean zEquals = Boolean.TRUE.equals(methodCall.argument("cancel"));
                if (l.b(fVar.f26928d)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(fVar.h());
                    sb2.append("cursor ");
                    sb2.append(iIntValue);
                    a.l(zEquals ? " cancel" : " next", "Sqflite", sb2);
                }
                HashMap map = fVar.f26931g;
                n nVar = null;
                if (zEquals) {
                    n nVar2 = (n) map.get(num);
                    if (nVar2 != null) {
                        fVar.b(nVar2);
                    }
                    dVar.c(null);
                    return;
                }
                n nVar3 = (n) map.get(num);
                boolean z10 = false;
                try {
                    try {
                        if (nVar3 == null) {
                            throw new IllegalStateException("Cursor " + iIntValue + " not found");
                        }
                        Cursor cursor = nVar3.f26960c;
                        HashMap mapC = f.c(cursor, Integer.valueOf(nVar3.f26959b));
                        if (!cursor.isLast() && !cursor.isAfterLast()) {
                            z10 = true;
                        }
                        if (z10) {
                            mapC.put("cursorId", num);
                        }
                        dVar.c(mapC);
                        if (z10) {
                            return;
                        }
                        fVar.b(nVar3);
                        return;
                    } catch (Exception e10) {
                        fVar.i(e10, dVar);
                        if (nVar3 != null) {
                            fVar.b(nVar3);
                        } else {
                            nVar = nVar3;
                        }
                        if (0 != 0 || nVar == null) {
                            return;
                        }
                        fVar.b(nVar);
                        return;
                    }
                } catch (Throwable th) {
                    if (0 == 0 && nVar3 != null) {
                        fVar.b(nVar3);
                    }
                    throw th;
                }
            default:
                this.f26917b.d(this.f26918c);
                return;
        }
    }
}
