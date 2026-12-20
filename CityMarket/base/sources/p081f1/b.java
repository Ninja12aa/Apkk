package p081f1;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.InterfaceC1494q;
import androidx.lifecycle.Q;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import androidx.lifecycle.z;
import java.io.PrintWriter;
import p080f0.i;

/* JADX INFO: compiled from: LoaderManagerImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends p081f1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final InterfaceC1494q f27219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final C0323b f27220b;

    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    public static class a<D> extends z<D> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f27221l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final Bundle f27222m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @NonNull
        public final p096g1.a<D> f27223n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public p096g1.a<D> f27224o;

        public a(int i10, Bundle bundle, @NonNull p096g1.a<D> aVar, p096g1.a<D> aVar2) {
            this.f27221l = i10;
            this.f27222m = bundle;
            this.f27223n = aVar;
            this.f27224o = aVar2;
            if (aVar.f27432b != null) {
                throw new IllegalStateException("There is already a listener registered");
            }
            aVar.f27432b = this;
            aVar.f27431a = i10;
        }

        @Override // androidx.lifecycle.AbstractC1499w
        public final void g() {
            p096g1.a<D> aVar = this.f27223n;
            aVar.f27433c = true;
            aVar.f27435e = false;
            aVar.f27434d = false;
        }

        @Override // androidx.lifecycle.AbstractC1499w
        public final void h() {
            this.f27223n.f27433c = false;
        }

        @Override // androidx.lifecycle.AbstractC1499w
        public final void k(D d10) {
            super.k(d10);
            p096g1.a<D> aVar = this.f27224o;
            if (aVar != null) {
                aVar.f27435e = true;
                aVar.f27433c = false;
                aVar.f27434d = false;
                this.f27224o = null;
            }
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("LoaderInfo{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" #");
            sb2.append(this.f27221l);
            sb2.append(" : ");
            D0.b.a(sb2, this.f27223n);
            sb2.append("}}");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: f1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    public static class C0323b extends Q {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f27225c = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final i<a> f27226b = new i<>();

        /* JADX INFO: renamed from: f1.b$b$a */
        /* JADX INFO: compiled from: LoaderManagerImpl.java */
        public static class a implements U.c {
            @Override // androidx.lifecycle.U.c
            @NonNull
            public final <T extends Q> T a(@NonNull Class<T> cls) {
                return new C0323b();
            }
        }

        @Override // androidx.lifecycle.Q
        public final void c() {
            i<a> iVar = this.f27226b;
            int i10 = iVar.f27217c;
            for (int i11 = 0; i11 < i10; i11++) {
                a aVar = (a) iVar.f27216b[i11];
                p096g1.a<D> aVar2 = aVar.f27223n;
                aVar2.getClass();
                aVar2.f27434d = true;
                a aVar3 = aVar2.f27432b;
                if (aVar3 == null) {
                    throw new IllegalStateException("No listener register");
                }
                if (aVar3 != aVar) {
                    throw new IllegalArgumentException("Attempting to unregister the wrong listener");
                }
                aVar2.f27432b = null;
                aVar2.f27435e = true;
                aVar2.f27433c = false;
                aVar2.f27434d = false;
            }
            int i12 = iVar.f27217c;
            Object[] objArr = iVar.f27216b;
            for (int i13 = 0; i13 < i12; i13++) {
                objArr[i13] = null;
            }
            iVar.f27217c = 0;
        }
    }

    public b(@NonNull InterfaceC1494q interfaceC1494q, @NonNull V v10) {
        this.f27219a = interfaceC1494q;
        C0323b.a aVar = C0323b.f27225c;
        this.f27220b = (C0323b) new U(v10, C0323b.f27225c).a(C0323b.class);
    }

    @Deprecated
    public final void b(String str, PrintWriter printWriter) {
        i<a> iVar = this.f27220b.f27226b;
        if (iVar.f27217c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            for (int i10 = 0; i10 < iVar.f27217c; i10++) {
                a aVar = (a) iVar.f27216b[i10];
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(iVar.f27215a[i10]);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                printWriter.print(str2);
                printWriter.print("mId=");
                printWriter.print(aVar.f27221l);
                printWriter.print(" mArgs=");
                printWriter.println(aVar.f27222m);
                printWriter.print(str2);
                printWriter.print("mLoader=");
                p096g1.a<D> aVar2 = aVar.f27223n;
                printWriter.println(aVar2);
                String str3 = str2 + "  ";
                aVar2.getClass();
                printWriter.print(str3);
                printWriter.print("mId=");
                printWriter.print(aVar2.f27431a);
                printWriter.print(" mListener=");
                printWriter.println(aVar2.f27432b);
                if (aVar2.f27433c) {
                    printWriter.print(str3);
                    printWriter.print("mStarted=");
                    printWriter.print(aVar2.f27433c);
                    printWriter.print(" mContentChanged=");
                    printWriter.print(false);
                    printWriter.print(" mProcessingChange=");
                    printWriter.println(false);
                }
                if (aVar2.f27434d || aVar2.f27435e) {
                    printWriter.print(str3);
                    printWriter.print("mAbandoned=");
                    printWriter.print(aVar2.f27434d);
                    printWriter.print(" mReset=");
                    printWriter.println(aVar2.f27435e);
                }
                printWriter.print(str2);
                printWriter.print("mData=");
                D d10 = aVar.d();
                StringBuilder sb2 = new StringBuilder(64);
                D0.b.a(sb2, d10);
                sb2.append("}");
                printWriter.println(sb2.toString());
                printWriter.print(str2);
                printWriter.print("mStarted=");
                printWriter.println(aVar.f15331c > 0);
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        D0.b.a(sb2, this.f27219a);
        sb2.append("}}");
        return sb2.toString();
    }
}
