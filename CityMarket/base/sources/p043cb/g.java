package p043cb;

import Ya.d;
import Za.b;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Intent;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import androidx.camera.camera2.pipe.internal.j;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p027bb.a;
import p027bb.c;
import p041c9.h;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;
import p215n9.e;
import p238p0.E;
import p238p0.w;
import p238p0.z;

/* JADX INFO: compiled from: SummaryNotificationDisplayer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcb/g;", "Lbb/c;", "Ln9/e;", "_applicationService", "LZa/b;", "_dataController", "Lbb/a;", "_notificationDisplayBuilder", "<init>", "(Ln9/e;LZa/b;Lbb/a;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class g implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f16702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f16703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final a f16704c;

    public g(@NotNull e _applicationService, @NotNull b _dataController, @NotNull a _notificationDisplayBuilder) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_dataController, "_dataController");
        Intrinsics.checkNotNullParameter(_notificationDisplayBuilder, "_notificationDisplayBuilder");
        this.f16702a = _applicationService;
        this.f16703b = _dataController;
        this.f16704c = _notificationDisplayBuilder;
    }

    @Override // p027bb.c
    public final void a(int i10, @NotNull a intentGenerator, @NotNull String group, @NotNull JSONObject gcmBundle, @Nullable w wVar) {
        Intrinsics.checkNotNullParameter(intentGenerator, "intentGenerator");
        Intrinsics.checkNotNullParameter(gcmBundle, "gcmBundle");
        Intrinsics.checkNotNullParameter(group, "group");
        SecureRandom secureRandom = new SecureRandom();
        int iNextInt = secureRandom.nextInt();
        Intent intentPutExtra = intentGenerator.b(i10).putExtra("onesignalData", gcmBundle.toString()).putExtra("grp", group);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        PendingIntent pendingIntentA = intentGenerator.a(iNextInt, intentPutExtra);
        Intrinsics.c(wVar);
        wVar.f34321g = pendingIntentA;
        int iNextInt2 = secureRandom.nextInt();
        a aVar = this.f16704c;
        Intent intentPutExtra2 = aVar.f(i10).putExtra("grp", group);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra2, "putExtra(...)");
        wVar.f34311N.deleteIntent = aVar.h(iNextInt2, intentPutExtra2);
        wVar.f34335u = group;
        try {
            wVar.f34308K = 2;
        } catch (Throwable unused) {
        }
    }

    @Override // p027bb.c
    @Nullable
    public final Object b(@NotNull d dVar, @NotNull p361wb.b bVar) {
        this.f16704c.getClass();
        Object objD = d(dVar, null, 2, bVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f31176a;
    }

    @Override // p027bb.c
    @NotNull
    public final Notification c(@NotNull d notificationJob, @Nullable w wVar) {
        Intrinsics.checkNotNullParameter(notificationJob, "notificationJob");
        Intrinsics.c(wVar);
        Notification notificationA = wVar.a();
        Intrinsics.checkNotNullExpressionValue(notificationA, "build(...)");
        return notificationA;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01fa A[EDGE_INSN: B:110:0x01fa->B:54:0x01fa BREAK  A[LOOP:0: B:35:0x0196->B:53:0x01f1], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x01f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x01f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0185 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x0186  */
    /* JADX WARN: Code duplicated, block: B:37:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:39:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:42:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:46:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:49:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:52:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:65:0x0262  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x0262, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // p027bb.c
    @Nullable
    public final Object d(@NotNull d dVar, @Nullable b.a aVar, int i10, @NotNull p077ed.c cVar) {
        f fVar;
        boolean z10;
        String strOptString;
        b.a aVar2;
        int i11;
        a aVar3;
        JSONObject jSONObject;
        Object obj;
        d dVar2;
        g gVar;
        SecureRandom secureRandom;
        PendingIntent pendingIntent;
        Integer num;
        g gVar2;
        boolean z11;
        String str;
        PendingIntent pendingIntent2;
        SecureRandom secureRandom2;
        d dVar3;
        JSONObject jSONObject2;
        b.a aVar4;
        int i12;
        String str2;
        b.a aVar5;
        d dVar4;
        Integer num2;
        Object objH;
        int i13;
        String str3;
        g gVar3;
        boolean z12;
        ArrayList<SpannableString> arrayList;
        Iterator it;
        String str4;
        b.a aVar6;
        int i14;
        String strConcat;
        PendingIntent pendingIntent3;
        PendingIntent pendingIntentA;
        a aVar7;
        Notification notificationA;
        CharSequence charSequenceO;
        String string;
        b.a aVar8;
        PendingIntent pendingIntent4;
        SpannableString spannableString;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i15 = fVar.f16701n;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                fVar.f16701n = i15 - Integer.MIN_VALUE;
            } else {
                fVar = new f(this, cVar);
            }
        } else {
            fVar = new f(this, cVar);
        }
        Object obj2 = fVar.f16699l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i16 = fVar.f16701n;
        String str5 = "putExtra(...)";
        if (i16 != 0) {
            if (i16 == 1) {
                boolean z13 = fVar.f16698k;
                int i17 = fVar.f16697j;
                PendingIntent pendingIntent5 = fVar.f16695h;
                SecureRandom secureRandom3 = fVar.f16694g;
                String str6 = fVar.f16693f;
                a aVar9 = fVar.f16692e;
                JSONObject jSONObject3 = fVar.f16691d;
                b.a aVar10 = fVar.f16690c;
                dVar2 = fVar.f16689b;
                g gVar4 = fVar.f16688a;
                q.b(obj2);
                z10 = z13;
                gVar = gVar4;
                pendingIntent = pendingIntent5;
                jSONObject = jSONObject3;
                i11 = i17;
                obj = obj2;
                secureRandom = secureRandom3;
                strOptString = str6;
                aVar3 = aVar9;
                aVar2 = aVar10;
            } else if (i16 == 2) {
                boolean z14 = fVar.f16698k;
                i12 = fVar.f16697j;
                num2 = fVar.f16696i;
                pendingIntent = fVar.f16695h;
                secureRandom = fVar.f16694g;
                str2 = fVar.f16693f;
                aVar3 = fVar.f16692e;
                jSONObject2 = fVar.f16691d;
                aVar5 = fVar.f16690c;
                dVar4 = fVar.f16689b;
                gVar = fVar.f16688a;
                q.b(obj2);
                z10 = z14;
                gVar2 = gVar;
                z11 = z10;
                str = str2;
                i11 = i12;
                num = num2;
                aVar4 = aVar5;
                pendingIntent2 = pendingIntent;
                secureRandom2 = secureRandom;
                dVar3 = dVar4;
                b bVar = gVar2.f16703b;
                Intrinsics.c(str);
                fVar.f16688a = gVar2;
                fVar.f16689b = dVar3;
                fVar.f16690c = aVar4;
                fVar.f16691d = jSONObject2;
                fVar.f16692e = aVar3;
                fVar.f16693f = str;
                fVar.f16694g = secureRandom2;
                fVar.f16695h = pendingIntent2;
                fVar.f16696i = num;
                fVar.f16697j = i11;
                fVar.f16698k = z11;
                fVar.f16701n = 3;
                objH = bVar.h(str, fVar);
                if (objH == coroutineSingletons) {
                    return coroutineSingletons;
                }
                i13 = i11;
                str3 = str;
                obj2 = objH;
                gVar3 = gVar2;
                z12 = z11;
            } else {
                if (i16 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z15 = fVar.f16698k;
                i13 = fVar.f16697j;
                num = fVar.f16696i;
                pendingIntent2 = fVar.f16695h;
                secureRandom2 = fVar.f16694g;
                str3 = fVar.f16693f;
                aVar3 = fVar.f16692e;
                jSONObject2 = fVar.f16691d;
                aVar4 = fVar.f16690c;
                dVar3 = fVar.f16689b;
                gVar3 = fVar.f16688a;
                q.b(obj2);
                str5 = "putExtra(...)";
                z12 = z15;
            }
            arrayList = new ArrayList();
            it = ((List) obj2).iterator();
            str4 = null;
            while (true) {
                aVar6 = aVar4;
                i14 = i13;
                strConcat = "";
                if (it.hasNext()) {
                    break;
                }
                aVar8 = (b.a) it.next();
                Iterator it2 = it;
                if (z12 == 0) {
                    pendingIntent4 = pendingIntent2;
                    if (aVar8.f10307a == dVar3.a()) {
                    }
                    aVar4 = aVar6;
                    it = it2;
                    i13 = i14;
                    pendingIntent2 = pendingIntent4;
                } else {
                    pendingIntent4 = pendingIntent2;
                }
                String str7 = aVar8.f10311e;
                strConcat = str7 != null ? str7.concat(" ") : "";
                StringBuilder sbN = android.support.v4.media.session.c.n(strConcat);
                sbN.append(aVar8.f10312f);
                spannableString = new SpannableString(sbN.toString());
                if (strConcat.length() > 0) {
                    spannableString.setSpan(new StyleSpan(1), 0, strConcat.length(), 0);
                }
                arrayList.add(spannableString);
                if (str4 == null) {
                    str4 = aVar8.f10309c;
                }
                aVar4 = aVar6;
                it = it2;
                i13 = i14;
                pendingIntent2 = pendingIntent4;
            }
            pendingIntent3 = pendingIntent2;
            int iNextInt = secureRandom2.nextInt();
            Intrinsics.c(num);
            int iIntValue = num.intValue();
            Intrinsics.c(str3);
            gVar3.getClass();
            Intent intentPutExtra = aVar3.b(iIntValue).putExtra("onesignalData", jSONObject2.toString()).putExtra("summary", str3);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, str5);
            pendingIntentA = aVar3.a(iNextInt, intentPutExtra);
            e eVar = gVar3.f16702a;
            aVar7 = gVar3.f16704c;
            if ((z12 != 0 || arrayList.size() <= 1) && (z12 != 0 || arrayList.size() <= 0)) {
                Intrinsics.c(aVar6);
                w wVar = aVar6.f16656a;
                Intrinsics.c(wVar);
                wVar.f34316b.clear();
                gVar3.f16704c.c(num.intValue(), aVar3, str3, jSONObject2, wVar);
                wVar.f34321g = pendingIntentA;
                wVar.f34311N.deleteIntent = pendingIntent3;
                wVar.d(8, z12);
                wVar.d(16, false);
                wVar.f34335u = str3;
                wVar.f34336v = true;
                try {
                    wVar.f34308K = i14;
                } catch (Throwable unused) {
                }
                notificationA = wVar.a();
                Intrinsics.checkNotNullExpressionValue(notificationA, "build(...)");
                aVar7.i(aVar6, notificationA);
            } else {
                int size = arrayList.size() + (!z12);
                String strI = h.i("grp_msg", jSONObject2);
                if (strI != null) {
                    charSequenceO = n.o(strI, "$[notif_count]", "" + size);
                    if (charSequenceO == null) {
                        charSequenceO = size + " new messages";
                    }
                } else {
                    charSequenceO = size + " new messages";
                }
                w wVar2 = aVar7.e(dVar3).f16656a;
                if (z12 != 0) {
                    aVar7.b(wVar2);
                }
                Intrinsics.c(wVar2);
                wVar2.f34321g = pendingIntentA;
                wVar2.f34311N.deleteIntent = pendingIntent3;
                wVar2.f34319e = w.b(eVar.f().getPackageManager().getApplicationLabel(eVar.f().getApplicationInfo()));
                wVar2.f34320f = w.b(charSequenceO);
                wVar2.f34325k = size;
                wVar2.f34311N.icon = aVar7.g();
                wVar2.e(aVar7.a());
                wVar2.d(8, z12);
                wVar2.d(16, false);
                wVar2.f34335u = str3;
                wVar2.f34336v = true;
                try {
                    wVar2.f34308K = i14;
                } catch (Throwable unused2) {
                }
                if (z12 == 0) {
                    wVar2.i(charSequenceO);
                }
                z zVar = new z();
                if (z12 == 0) {
                    String strValueOf = dVar3.c() != null ? String.valueOf(dVar3.c()) : null;
                    String strConcat2 = strValueOf == null ? "" : strValueOf.concat(" ");
                    Ka.c cVar2 = dVar3.f10112b;
                    Intrinsics.c(cVar2);
                    String str8 = cVar2.f4306h;
                    if (str8 != null && (string = str8.toString()) != null) {
                        strConcat = string;
                    }
                    SpannableString spannableString2 = new SpannableString(j.l(strConcat2, strConcat));
                    if (strConcat2.length() > 0) {
                        spannableString2.setSpan(new StyleSpan(1), 0, strConcat2.length(), 0);
                    }
                    zVar.f34351e.add(w.b(spannableString2));
                }
                for (SpannableString spannableString3 : arrayList) {
                    if (spannableString3 != null) {
                        zVar.f34351e.add(w.b(spannableString3));
                    }
                }
                zVar.f34175b = w.b(charSequenceO);
                wVar2.h(zVar);
                notificationA = wVar2.a();
                Intrinsics.checkNotNullExpressionValue(notificationA, "build(...)");
            }
            E.b(eVar.f()).c(null, num.intValue(), notificationA);
            return Unit.f31176a;
        }
        q.b(obj2);
        z10 = dVar.f10113c;
        JSONObject jSONObject4 = dVar.f10111a;
        Intrinsics.c(jSONObject4);
        a aVar11 = new a(this.f16702a.f());
        strOptString = jSONObject4.optString("grp", null);
        SecureRandom secureRandom4 = new SecureRandom();
        int iNextInt2 = secureRandom4.nextInt();
        a aVar12 = this.f16704c;
        Intent intentPutExtra2 = aVar12.f(0).putExtra("summary", strOptString);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra2, "putExtra(...)");
        PendingIntent pendingIntentH = aVar12.h(iNextInt2, intentPutExtra2);
        Intrinsics.c(strOptString);
        fVar.f16688a = this;
        fVar.f16689b = dVar;
        aVar2 = aVar;
        fVar.f16690c = aVar2;
        fVar.f16691d = jSONObject4;
        fVar.f16692e = aVar11;
        fVar.f16693f = strOptString;
        fVar.f16694g = secureRandom4;
        fVar.f16695h = pendingIntentH;
        i11 = i10;
        fVar.f16697j = i11;
        fVar.f16698k = z10;
        fVar.f16701n = 1;
        Object objB = this.f16703b.b(strOptString, true, fVar);
        if (objB == coroutineSingletons) {
            return coroutineSingletons;
        }
        aVar3 = aVar11;
        jSONObject = jSONObject4;
        obj = objB;
        dVar2 = dVar;
        gVar = this;
        secureRandom = secureRandom4;
        pendingIntent = pendingIntentH;
        num = (Integer) obj;
        if (num == null) {
            Integer num3 = new Integer(secureRandom.nextInt());
            b bVar2 = gVar.f16703b;
            int iIntValue2 = num3.intValue();
            Intrinsics.c(strOptString);
            fVar.f16688a = gVar;
            fVar.f16689b = dVar2;
            fVar.f16690c = aVar2;
            fVar.f16691d = jSONObject;
            fVar.f16692e = aVar3;
            fVar.f16693f = strOptString;
            fVar.f16694g = secureRandom;
            fVar.f16695h = pendingIntent;
            fVar.f16696i = num3;
            fVar.f16697j = i11;
            fVar.f16698k = z10;
            fVar.f16701n = 2;
            if (bVar2.k(iIntValue2, fVar, strOptString) == coroutineSingletons) {
                return coroutineSingletons;
            }
            i12 = i11;
            str2 = strOptString;
            aVar5 = aVar2;
            dVar4 = dVar2;
            jSONObject2 = jSONObject;
            num2 = num3;
            gVar2 = gVar;
            z11 = z10;
            str = str2;
            i11 = i12;
            num = num2;
            aVar4 = aVar5;
            pendingIntent2 = pendingIntent;
            secureRandom2 = secureRandom;
            dVar3 = dVar4;
        } else {
            str5 = "putExtra(...)";
            gVar2 = gVar;
            z11 = z10;
            str = strOptString;
            pendingIntent2 = pendingIntent;
            secureRandom2 = secureRandom;
            dVar3 = dVar2;
            jSONObject2 = jSONObject;
            aVar4 = aVar2;
        }
        b bVar3 = gVar2.f16703b;
        Intrinsics.c(str);
        fVar.f16688a = gVar2;
        fVar.f16689b = dVar3;
        fVar.f16690c = aVar4;
        fVar.f16691d = jSONObject2;
        fVar.f16692e = aVar3;
        fVar.f16693f = str;
        fVar.f16694g = secureRandom2;
        fVar.f16695h = pendingIntent2;
        fVar.f16696i = num;
        fVar.f16697j = i11;
        fVar.f16698k = z11;
        fVar.f16701n = 3;
        objH = bVar3.h(str, fVar);
        if (objH == coroutineSingletons) {
            return coroutineSingletons;
        }
        i13 = i11;
        str3 = str;
        obj2 = objH;
        gVar3 = gVar2;
        z12 = z11;
        arrayList = new ArrayList();
        it = ((List) obj2).iterator();
        str4 = null;
        while (true) {
            aVar6 = aVar4;
            i14 = i13;
            strConcat = "";
            if (it.hasNext()) {
                break;
                break;
            }
            aVar8 = (b.a) it.next();
            Iterator it3 = it;
            if (z12 == 0) {
                pendingIntent4 = pendingIntent2;
                if (aVar8.f10307a == dVar3.a()) {
                }
                aVar4 = aVar6;
                it = it3;
                i13 = i14;
                pendingIntent2 = pendingIntent4;
            } else {
                pendingIntent4 = pendingIntent2;
            }
            String str9 = aVar8.f10311e;
            if (str9 != null) {
            }
            StringBuilder sbN2 = android.support.v4.media.session.c.n(strConcat);
            sbN2.append(aVar8.f10312f);
            spannableString = new SpannableString(sbN2.toString());
            if (strConcat.length() > 0) {
                spannableString.setSpan(new StyleSpan(1), 0, strConcat.length(), 0);
            }
            arrayList.add(spannableString);
            if (str4 == null) {
                str4 = aVar8.f10309c;
            }
            aVar4 = aVar6;
            it = it3;
            i13 = i14;
            pendingIntent2 = pendingIntent4;
        }
        pendingIntent3 = pendingIntent2;
        int iNextInt3 = secureRandom2.nextInt();
        Intrinsics.c(num);
        int iIntValue3 = num.intValue();
        Intrinsics.c(str3);
        gVar3.getClass();
        Intent intentPutExtra3 = aVar3.b(iIntValue3).putExtra("onesignalData", jSONObject2.toString()).putExtra("summary", str3);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra3, str5);
        pendingIntentA = aVar3.a(iNextInt3, intentPutExtra3);
        e eVar2 = gVar3.f16702a;
        aVar7 = gVar3.f16704c;
        if (z12 != 0) {
            Intrinsics.c(aVar6);
            w wVar3 = aVar6.f16656a;
            Intrinsics.c(wVar3);
            wVar3.f34316b.clear();
            gVar3.f16704c.c(num.intValue(), aVar3, str3, jSONObject2, wVar3);
            wVar3.f34321g = pendingIntentA;
            wVar3.f34311N.deleteIntent = pendingIntent3;
            wVar3.d(8, z12);
            wVar3.d(16, false);
            wVar3.f34335u = str3;
            wVar3.f34336v = true;
            wVar3.f34308K = i14;
            notificationA = wVar3.a();
            Intrinsics.checkNotNullExpressionValue(notificationA, "build(...)");
            aVar7.i(aVar6, notificationA);
        } else {
            Intrinsics.c(aVar6);
            w wVar4 = aVar6.f16656a;
            Intrinsics.c(wVar4);
            wVar4.f34316b.clear();
            gVar3.f16704c.c(num.intValue(), aVar3, str3, jSONObject2, wVar4);
            wVar4.f34321g = pendingIntentA;
            wVar4.f34311N.deleteIntent = pendingIntent3;
            wVar4.d(8, z12);
            wVar4.d(16, false);
            wVar4.f34335u = str3;
            wVar4.f34336v = true;
            wVar4.f34308K = i14;
            notificationA = wVar4.a();
            Intrinsics.checkNotNullExpressionValue(notificationA, "build(...)");
            aVar7.i(aVar6, notificationA);
        }
        E.b(eVar2.f()).c(null, num.intValue(), notificationA);
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // p027bb.c
    @Nullable
    public final Object e(@NotNull d dVar, @NotNull a aVar, int i10, int i11, @NotNull p077ed.c cVar) {
        e eVar;
        JSONObject jSONObject;
        SecureRandom secureRandom;
        String str;
        String str2;
        g gVar;
        d dVar2;
        int i12;
        a aVar2;
        int i13;
        int i14 = i10;
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i15 = eVar.f16687m;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                eVar.f16687m = i15 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, cVar);
            }
        } else {
            eVar = new e(this, cVar);
        }
        Object obj = eVar.f16685k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i16 = eVar.f16687m;
        if (i16 == 0) {
            q.b(obj);
            jSONObject = dVar.f10111a;
            Intrinsics.c(jSONObject);
            secureRandom = new SecureRandom();
            str = i14 + " new messages";
            eVar.f16675a = this;
            eVar.f16676b = dVar;
            eVar.f16677c = aVar;
            eVar.f16678d = jSONObject;
            eVar.f16679e = secureRandom;
            str2 = "os_group_undefined";
            eVar.f16680f = "os_group_undefined";
            eVar.f16681g = str;
            eVar.f16682h = i14;
            eVar.f16683i = i11;
            eVar.f16684j = -718463522;
            eVar.f16687m = 1;
            if (this.f16703b.k(-718463522, eVar, "os_group_undefined") == coroutineSingletons) {
                return coroutineSingletons;
            }
            gVar = this;
            dVar2 = dVar;
            i12 = i11;
            aVar2 = aVar;
            i13 = -718463522;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i17 = eVar.f16684j;
            int i18 = eVar.f16683i;
            int i19 = eVar.f16682h;
            str = eVar.f16681g;
            str2 = eVar.f16680f;
            secureRandom = eVar.f16679e;
            jSONObject = eVar.f16678d;
            aVar2 = eVar.f16677c;
            dVar2 = eVar.f16676b;
            gVar = eVar.f16675a;
            q.b(obj);
            i13 = i17;
            i12 = i18;
            i14 = i19;
        }
        int iNextInt = secureRandom.nextInt();
        gVar.getClass();
        Intent intentPutExtra = aVar2.b(i13).putExtra("onesignalData", jSONObject.toString()).putExtra("summary", str2);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
        PendingIntent pendingIntentA = aVar2.a(iNextInt, intentPutExtra);
        int iNextInt2 = secureRandom.nextInt();
        a aVar3 = gVar.f16704c;
        Intent intentPutExtra2 = aVar3.f(0).putExtra("summary", str2);
        Intrinsics.checkNotNullExpressionValue(intentPutExtra2, "putExtra(...)");
        PendingIntent pendingIntentH = aVar3.h(iNextInt2, intentPutExtra2);
        w wVar = aVar3.e(dVar2).f16656a;
        Intrinsics.c(wVar);
        wVar.f34321g = pendingIntentA;
        wVar.f34311N.deleteIntent = pendingIntentH;
        e eVar2 = gVar.f16702a;
        wVar.f34319e = w.b(eVar2.f().getPackageManager().getApplicationLabel(eVar2.f().getApplicationInfo()));
        wVar.f34320f = w.b(str);
        wVar.f34325k = i14;
        wVar.f34311N.icon = aVar3.g();
        wVar.e(aVar3.a());
        wVar.d(8, true);
        wVar.d(16, false);
        wVar.f34335u = str2;
        wVar.f34336v = true;
        try {
            wVar.f34308K = i12;
        } catch (Throwable unused) {
        }
        z zVar = new z();
        zVar.f34175b = w.b(str);
        wVar.h(zVar);
        Notification notificationA = wVar.a();
        Intrinsics.checkNotNullExpressionValue(notificationA, "build(...)");
        E.b(eVar2.f()).c(null, i13, notificationA);
        return Unit.f31176a;
    }
}
