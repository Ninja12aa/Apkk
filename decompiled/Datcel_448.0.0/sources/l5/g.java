package l5;

import D2.p;
import N1.g0;
import a1.u;
import a7.C0363a;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.os.RemoteException;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.A;
import androidx.lifecycle.G;
import androidx.lifecycle.InterfaceC0408t;
import androidx.lifecycle.X;
import androidx.lifecycle.Z;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.r;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import g5.AbstractC0763f;
import g5.C0762e;
import java.io.PrintWriter;
import java.math.BigInteger;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.spec.AlgorithmParameterSpec;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Formatter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.security.auth.x500.X500Principal;
import l0.C0932O;
import n6.C1009a;
import o0.C1020a;
import o0.C1022c;
import o4.C1041k;
import o4.C1042l;
import o5.l;
import o5.m;
import o5.n;
import o5.o;
import o5.q;
import o5.s;
import org.apache.tika.utils.StringUtils;
import q0.C1151a;
import q0.C1152b;
import s4.C1240d;
import t3.C1269b;
import u.AbstractServiceConnectionC1275c;
import u4.AbstractC1288a;
import x.C1433k;

/* loaded from: classes.dex */
public class g implements p4.c, Continuation {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14177a;

    /* renamed from: b, reason: collision with root package name */
    public Object f14178b;

    /* renamed from: c, reason: collision with root package name */
    public Object f14179c;

    public /* synthetic */ g(int i9) {
        this.f14177a = i9;
    }

    public static boolean b(Context context, String str, AbstractServiceConnectionC1275c abstractServiceConnectionC1275c) {
        abstractServiceConnectionC1275c.f16327a = context.getApplicationContext();
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Service Intents must be explicit");
        }
        intent.setPackage(str);
        return context.bindService(intent, abstractServiceConnectionC1275c, 33);
    }

    public static void t(s sVar, o5.h hVar) {
        if (!sVar.o()) {
            if (sVar.isEmpty()) {
                throw new IllegalArgumentException("Can't calculate hash on empty node!");
            }
            if (sVar instanceof o5.f) {
                ((o5.f) sVar).k(new o5.g(hVar), true);
                return;
            } else {
                throw new IllegalStateException("Expected children node, but got: " + sVar);
            }
        }
        hVar.c();
        hVar.f14675c = hVar.f14676d;
        hVar.f14673a.append(((o) sVar).n(2));
        hVar.f14677e = true;
        u uVar = hVar.f14680h;
        uVar.getClass();
        if (hVar.f14673a.length() > uVar.f8384a) {
            if (hVar.a(hVar.f14676d).isEmpty() || !hVar.a(hVar.f14676d).y().equals(o5.c.f14662d)) {
                hVar.b();
            }
        }
    }

    public g a(g gVar) {
        C1009a c1009a = (C1009a) gVar.f14178b;
        C1009a c1009a2 = (C1009a) this.f14178b;
        if (!c1009a2.equals(c1009a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (o()) {
            return gVar;
        }
        if (gVar.o()) {
            return this;
        }
        int[] iArr = (int[]) this.f14179c;
        int length = iArr.length;
        int[] iArr2 = (int[]) gVar.f14179c;
        if (length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length2 = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length2);
        for (int i9 = length2; i9 < iArr.length; i9++) {
            iArr3[i9] = c1009a2.a(iArr2[i9 - length2], iArr[i9]);
        }
        return new g(c1009a2, iArr3);
    }

    public String c() {
        return ((Context) this.f14179c).getPackageName() + ".FlutterSecureStoragePluginKey";
    }

    public void d(String str, PrintWriter printWriter) {
        C1152b c1152b = (C1152b) this.f14179c;
        if (c1152b.f15423b.f17367c <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Loaders:");
        String str2 = str + "    ";
        int i9 = 0;
        while (true) {
            C1433k c1433k = c1152b.f15423b;
            if (i9 >= c1433k.f17367c) {
                return;
            }
            C1151a c1151a = (C1151a) c1433k.f17366b[i9];
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(c1152b.f15423b.f17365a[i9]);
            printWriter.print(": ");
            printWriter.println(c1151a.toString());
            printWriter.print(str2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(str2);
            printWriter.print("mLoader=");
            printWriter.println(c1151a.l);
            s3.d dVar = c1151a.l;
            String str3 = str2 + "  ";
            dVar.getClass();
            printWriter.print(str3);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mListener=");
            printWriter.println(dVar.f16001a);
            if (dVar.f16002b || dVar.f16005e) {
                printWriter.print(str3);
                printWriter.print("mStarted=");
                printWriter.print(dVar.f16002b);
                printWriter.print(" mContentChanged=");
                printWriter.print(dVar.f16005e);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (dVar.f16003c || dVar.f16004d) {
                printWriter.print(str3);
                printWriter.print("mAbandoned=");
                printWriter.print(dVar.f16003c);
                printWriter.print(" mReset=");
                printWriter.println(dVar.f16004d);
            }
            if (dVar.f16007g != null) {
                printWriter.print(str3);
                printWriter.print("mTask=");
                printWriter.print(dVar.f16007g);
                printWriter.print(" waiting=");
                dVar.f16007g.getClass();
                printWriter.println(false);
            }
            if (dVar.f16008h != null) {
                printWriter.print(str3);
                printWriter.print("mCancellingTask=");
                printWriter.print(dVar.f16008h);
                printWriter.print(" waiting=");
                dVar.f16008h.getClass();
                printWriter.println(false);
            }
            if (c1151a.f15421n != null) {
                printWriter.print(str2);
                printWriter.print("mCallbacks=");
                printWriter.println(c1151a.f15421n);
                p pVar = c1151a.f15421n;
                pVar.getClass();
                printWriter.print(str2 + "  ");
                printWriter.print("mDeliveredData=");
                printWriter.println(pVar.f1424b);
            }
            printWriter.print(str2);
            printWriter.print("mData=");
            s3.d dVar2 = c1151a.l;
            Object obj = c1151a.f9041e;
            Object obj2 = obj != A.f9036k ? obj : null;
            dVar2.getClass();
            StringBuilder sb = new StringBuilder(64);
            if (obj2 == null) {
                sb.append("null");
            } else {
                Class<?> cls = obj2.getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}");
            }
            printWriter.println(sb.toString());
            printWriter.print(str2);
            printWriter.print("mStarted=");
            printWriter.println(c1151a.f9039c > 0);
            i9++;
        }
    }

    public int e(int i9) {
        if (i9 == 0) {
            return i(0);
        }
        C1009a c1009a = (C1009a) this.f14178b;
        int[] iArr = (int[]) this.f14179c;
        if (i9 == 1) {
            int i10 = 0;
            for (int i11 : iArr) {
                i10 = c1009a.a(i10, i11);
            }
            return i10;
        }
        int i12 = iArr[0];
        int length = iArr.length;
        for (int i13 = 1; i13 < length; i13++) {
            i12 = c1009a.a(c1009a.c(i9, i12), iArr[i13]);
        }
        return i12;
    }

    public void f(ArrayList arrayList, int i9, ArrayList arrayList2, List list, m mVar) {
        C0980c c0980c;
        o5.c cVar;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            C0980c c0980c2 = (C0980c) it.next();
            if (B.j.a(c0980c2.f14167a, i9)) {
                arrayList3.add(c0980c2);
            }
        }
        Collections.sort(arrayList3, new f(this));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            C0980c c0980c3 = (C0980c) it2.next();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                AbstractC0763f abstractC0763f = (AbstractC0763f) it3.next();
                if (abstractC0763f.g(i9)) {
                    if (B.j.a(c0980c3.f14167a, 5) || B.j.a(c0980c3.f14167a, 1)) {
                        c0980c = c0980c3;
                    } else {
                        s sVar = c0980c3.f14168b.f14685a;
                        n nVar = n.f14688a;
                        l lVar = mVar.f14687c;
                        if (!lVar.equals(nVar) && !lVar.equals((l) this.f14179c)) {
                            throw new IllegalArgumentException("Index not available in IndexedNode!");
                        }
                        mVar.i();
                        boolean j9 = D.j(mVar.f14686b, m.f14684d);
                        o5.c cVar2 = c0980c3.f14170d;
                        if (j9) {
                            cVar = mVar.f14685a.e(cVar2);
                        } else {
                            q qVar = (q) mVar.f14686b.f11450a.y(new q(cVar2, sVar));
                            cVar = qVar != null ? qVar.f14694a : null;
                        }
                        c0980c = new C0980c(c0980c3.f14167a, c0980c3.f14168b, c0980c3.f14170d, cVar, c0980c3.f14169c);
                    }
                    arrayList.add(abstractC0763f.b(c0980c, (i) this.f14178b));
                }
            }
        }
    }

    public AlgorithmParameterSpec g() {
        return null;
    }

    public g0 h(int i9) {
        g0 g0Var;
        g0 g0Var2;
        g0[] g0VarArr = (g0[]) this.f14179c;
        g0 g0Var3 = g0VarArr[n(i9)];
        if (g0Var3 != null) {
            return g0Var3;
        }
        for (int i10 = 1; i10 < 5; i10++) {
            int n2 = n(i9) - i10;
            if (n2 >= 0 && (g0Var2 = g0VarArr[n2]) != null) {
                return g0Var2;
            }
            int n5 = n(i9) + i10;
            if (n5 < g0VarArr.length && (g0Var = g0VarArr[n5]) != null) {
                return g0Var;
            }
        }
        return null;
    }

    public int i(int i9) {
        return ((int[]) this.f14179c)[(r0.length - 1) - i9];
    }

    public s j() {
        C0978a c0978a = (C0978a) this.f14178b;
        if (c0978a.f14162b) {
            return c0978a.f14161a.f14685a;
        }
        return null;
    }

    public s k() {
        C0978a c0978a = (C0978a) this.f14179c;
        if (c0978a.f14162b) {
            return c0978a.f14161a.f14685a;
        }
        return null;
    }

    public int l() {
        return ((int[]) this.f14179c).length - 1;
    }

    public Cipher m() {
        return Cipher.getInstance("RSA/ECB/PKCS1Padding", "AndroidKeyStoreBCWorkaround");
    }

    public int n(int i9) {
        return i9 - ((m6.b) this.f14178b).f14263h;
    }

    public boolean o() {
        return ((int[]) this.f14179c)[0] == 0;
    }

    public KeyGenParameterSpec p(Calendar calendar, Calendar calendar2) {
        String str = (String) this.f14178b;
        return new KeyGenParameterSpec.Builder(str, 3).setCertificateSubject(new X500Principal(U4.e.h("CN=", str))).setDigests("SHA-256").setBlockModes("ECB").setEncryptionPaddings("PKCS1Padding").setCertificateSerialNumber(BigInteger.valueOf(1L)).setCertificateNotBefore(calendar.getTime()).setCertificateNotAfter(calendar2.getTime()).build();
    }

    public void q() {
        if (((G) this.f14178b) == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.f14179c;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof r7.u) {
                r7.u uVar = (r7.u) next;
                G g2 = (G) this.f14178b;
                uVar.getClass();
                g2.getClass();
                ((Z6.h) g2.f9048b).a("VideoError", uVar.f15809a, null);
            } else {
                ((Z6.h) ((G) this.f14178b).f9048b).b((r7.p) next);
            }
        }
        arrayList.clear();
    }

    public g r(int i9) {
        C1009a c1009a = (C1009a) this.f14178b;
        if (i9 == 0) {
            return c1009a.f14382c;
        }
        if (i9 == 1) {
            return this;
        }
        int[] iArr = (int[]) this.f14179c;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr2[i10] = c1009a.c(iArr[i10], i9);
        }
        return new g(c1009a, iArr2);
    }

    public g s(g gVar) {
        C1009a c1009a = (C1009a) gVar.f14178b;
        C1009a c1009a2 = (C1009a) this.f14178b;
        if (!c1009a2.equals(c1009a)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (o() || gVar.o()) {
            return c1009a2.f14382c;
        }
        int[] iArr = (int[]) this.f14179c;
        int length = iArr.length;
        int[] iArr2 = (int[]) gVar.f14179c;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = iArr[i9];
            for (int i11 = 0; i11 < length2; i11++) {
                int i12 = i9 + i11;
                iArr3[i12] = c1009a2.a(iArr3[i12], c1009a2.c(i10, iArr2[i11]));
            }
        }
        return new g(c1009a2, iArr3);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        C1269b c1269b = (C1269b) this.f14178b;
        c1269b.getClass();
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle = (Bundle) task.getResult();
        return (bundle == null || !bundle.containsKey("google.messenger")) ? task : c1269b.a((Bundle) this.f14179c).onSuccessTask(t3.i.f16276c, t3.d.f16269d);
    }

    public String toString() {
        switch (this.f14177a) {
            case 4:
                Formatter formatter = new Formatter();
                try {
                    int i9 = 0;
                    for (g0 g0Var : (g0[]) this.f14179c) {
                        if (g0Var == null) {
                            formatter.format("%3d:    |   %n", Integer.valueOf(i9));
                            i9++;
                        } else {
                            formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i9), Integer.valueOf(g0Var.f4580f), Integer.valueOf(g0Var.f4579e));
                            i9++;
                        }
                    }
                    String formatter2 = formatter.toString();
                    formatter.close();
                    return formatter2;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            formatter.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            case 5:
                StringBuilder sb = new StringBuilder(l() * 8);
                for (int l = l(); l >= 0; l--) {
                    int i10 = i(l);
                    if (i10 != 0) {
                        if (i10 < 0) {
                            sb.append(" - ");
                            i10 = -i10;
                        } else if (sb.length() > 0) {
                            sb.append(" + ");
                        }
                        if (l == 0 || i10 != 1) {
                            sb.append(i10);
                        }
                        if (l != 0) {
                            if (l == 1) {
                                sb.append('x');
                            } else {
                                sb.append("x^");
                                sb.append(l);
                            }
                        }
                    }
                }
                return sb.toString();
            case 6:
            case 7:
            default:
                return super.toString();
            case 8:
                StringBuilder sb2 = new StringBuilder(128);
                sb2.append("LoaderManager{");
                sb2.append(Integer.toHexString(System.identityHashCode(this)));
                sb2.append(" in ");
                Class<?> cls = ((InterfaceC0408t) this.f14178b).getClass();
                sb2.append(cls.getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(cls)));
                sb2.append("}}");
                return sb2.toString();
        }
    }

    public Task u() {
        String str;
        s4.f fVar = (s4.f) this.f14178b;
        Object[] objArr = {fVar.f16036b};
        p5.e eVar = s4.f.f16034c;
        eVar.d("requestInAppReview (%s)", objArr);
        t4.h hVar = fVar.f16035a;
        if (hVar != null) {
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            hVar.a().post(new t4.f(hVar, taskCompletionSource, taskCompletionSource, new C1240d(fVar, taskCompletionSource, taskCompletionSource)));
            return taskCompletionSource.getTask();
        }
        Object[] objArr2 = new Object[0];
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", p5.e.f(eVar.f14960a, "Play Store app is either not installed or not the official version", objArr2));
        }
        Locale locale = Locale.getDefault();
        HashMap hashMap = AbstractC1288a.f16569a;
        if (hashMap.containsKey(-1)) {
            str = ((String) hashMap.get(-1)) + " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#" + ((String) AbstractC1288a.f16570b.get(-1)) + ")";
        } else {
            str = StringUtils.EMPTY;
        }
        return Tasks.forException(new r(new Status(-1, String.format(locale, "Review Error(%d): %s", -1, str), null, null)));
    }

    public void v(Locale locale) {
        Locale.setDefault(locale);
        Context context = (Context) this.f14179c;
        Configuration configuration = context.getResources().getConfiguration();
        configuration.setLocale(locale);
        context.createConfigurationContext(configuration);
    }

    public void w(int i9, int i10, int i11, int i12) {
        CardView cardView = (CardView) this.f14179c;
        cardView.f8765d.set(i9, i10, i11, i12);
        Rect rect = cardView.f8764c;
        super/*android.view.View*/.setPadding(i9 + rect.left, i10 + rect.top, i11 + rect.right, i12 + rect.bottom);
    }

    public g x(g gVar) {
        if (!((C1009a) this.f14178b).equals((C1009a) gVar.f14178b)) {
            throw new IllegalArgumentException("ModulusPolys do not have same ModulusGF field");
        }
        if (gVar.o()) {
            return this;
        }
        int[] iArr = (int[]) gVar.f14179c;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int i9 = 0;
        while (true) {
            C1009a c1009a = (C1009a) gVar.f14178b;
            if (i9 >= length) {
                return a(new g(c1009a, iArr2));
            }
            int i10 = iArr[i9];
            c1009a.getClass();
            iArr2[i9] = (929 - i10) % 929;
            i9++;
        }
    }

    public Key y(byte[] bArr) {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        String str = (String) this.f14178b;
        Key key = keyStore.getKey(str, null);
        if (key == null) {
            throw new Exception(U4.e.h("No key found under alias: ", str));
        }
        if (!(key instanceof PrivateKey)) {
            throw new Exception("Not an instance of a PrivateKey");
        }
        Cipher m = m();
        m.init(4, (PrivateKey) key, g());
        return m.unwrap(bArr, "AES", 3);
    }

    public g z(m mVar, boolean z8, boolean z9) {
        return new g(2, new C0978a(mVar, z8, z9), (C0978a) this.f14179c);
    }

    @Override // p4.c
    public Object zza() {
        return new C1041k(((u3.k) ((C0363a) this.f14178b).f8461b).f16552a, (C1042l) ((p4.c) this.f14179c).zza());
    }

    public /* synthetic */ g(int i9, Object obj, Object obj2) {
        this.f14177a = i9;
        this.f14178b = obj;
        this.f14179c = obj2;
    }

    public g(IBinder iBinder) {
        this.f14177a = 14;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.f14178b = new Messenger(iBinder);
            this.f14179c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.f14179c = new t3.h(iBinder);
            this.f14178b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public g(s4.f fVar) {
        this.f14177a = 12;
        this.f14179c = new Handler(Looper.getMainLooper());
        this.f14178b = fVar;
    }

    public g() {
        this.f14177a = 10;
        this.f14179c = new ArrayList();
    }

    public g(C1009a c1009a, int[] iArr) {
        this.f14177a = 5;
        if (iArr.length != 0) {
            this.f14178b = c1009a;
            int length = iArr.length;
            int i9 = 1;
            if (length > 1 && iArr[0] == 0) {
                while (i9 < length && iArr[i9] == 0) {
                    i9++;
                }
                if (i9 == length) {
                    this.f14179c = new int[]{0};
                    return;
                }
                int i10 = length - i9;
                int[] iArr2 = new int[i10];
                this.f14179c = iArr2;
                System.arraycopy(iArr, i9, iArr2, 0, i10);
                return;
            }
            this.f14179c = iArr;
            return;
        }
        throw new IllegalArgumentException();
    }

    public g(List list, List list2) {
        this.f14177a = 7;
        if (list.size() == list2.size() - 1) {
            this.f14178b = list;
            this.f14179c = list2;
            return;
        }
        throw new IllegalArgumentException("Number of posts need to be n-1 for n hashes in CompoundHash");
    }

    public g(m6.b bVar) {
        this.f14177a = 4;
        this.f14178b = new m6.b(bVar);
        this.f14179c = new g0[(bVar.f14264i - bVar.f14263h) + 1];
    }

    public g(Context context) {
        this.f14177a = 20;
        this.f14179c = context;
        String c3 = c();
        this.f14178b = c3;
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (keyStore.getKey(c3, null) == null) {
            Locale locale = Locale.getDefault();
            try {
                v(Locale.ENGLISH);
                Calendar calendar = Calendar.getInstance();
                Calendar calendar2 = Calendar.getInstance();
                calendar2.add(1, 25);
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                keyPairGenerator.initialize(p(calendar, calendar2));
                keyPairGenerator.generateKeyPair();
            } finally {
                v(locale);
            }
        }
    }

    public g(i iVar) {
        this.f14177a = 0;
        this.f14178b = iVar;
        this.f14179c = iVar.f14190b.f14187g;
    }

    public g(C0762e c0762e) {
        this.f14177a = 1;
        this.f14178b = c0762e.f12179b;
        this.f14179c = c0762e.b("EventRaiser");
    }

    public g(InterfaceC0408t interfaceC0408t, Z store) {
        this.f14177a = 8;
        this.f14178b = interfaceC0408t;
        C0932O c0932o = C1152b.f15422d;
        kotlin.jvm.internal.k.f(store, "store");
        C1020a defaultCreationExtras = C1020a.f14493b;
        kotlin.jvm.internal.k.f(defaultCreationExtras, "defaultCreationExtras");
        C1022c c1022c = new C1022c(store, (X) c0932o, (com.google.crypto.tink.internal.g) defaultCreationExtras);
        kotlin.jvm.internal.e a2 = kotlin.jvm.internal.s.a(C1152b.class);
        String b9 = a2.b();
        if (b9 != null) {
            this.f14179c = (C1152b) c1022c.g(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(b9));
            return;
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    public g(CardView cardView) {
        this.f14177a = 19;
        this.f14179c = cardView;
    }
}
