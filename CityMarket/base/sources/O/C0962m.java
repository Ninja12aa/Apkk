package O;

import androidx.camera.core.impl.CameraCaptureFailure;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: O.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraCaptureCallbacks.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0962m {

    /* JADX INFO: renamed from: O.m$a */
    /* JADX INFO: compiled from: CameraCaptureCallbacks.java */
    public static final class a extends AbstractC0961l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f5383a = new ArrayList();

        public a(List<AbstractC0961l> list) {
            for (AbstractC0961l abstractC0961l : list) {
                if (!(abstractC0961l instanceof b)) {
                    this.f5383a.add(abstractC0961l);
                }
            }
        }

        @Override // O.AbstractC0961l
        public final void a(int i10) {
            Iterator it = this.f5383a.iterator();
            while (it.hasNext()) {
                ((AbstractC0961l) it.next()).a(i10);
            }
        }

        @Override // O.AbstractC0961l
        public final void b(int i10, InterfaceC0963n interfaceC0963n) {
            Iterator it = this.f5383a.iterator();
            while (it.hasNext()) {
                ((AbstractC0961l) it.next()).b(i10, interfaceC0963n);
            }
        }

        @Override // O.AbstractC0961l
        public final void c(int i10, CameraCaptureFailure cameraCaptureFailure) {
            Iterator it = this.f5383a.iterator();
            while (it.hasNext()) {
                ((AbstractC0961l) it.next()).c(i10, cameraCaptureFailure);
            }
        }

        @Override // O.AbstractC0961l
        public final void d(int i10, int i11) {
            Iterator it = this.f5383a.iterator();
            while (it.hasNext()) {
                ((AbstractC0961l) it.next()).d(i10, i11);
            }
        }

        @Override // O.AbstractC0961l
        public final void e(int i10) {
            Iterator it = this.f5383a.iterator();
            while (it.hasNext()) {
                ((AbstractC0961l) it.next()).e(i10);
            }
        }
    }

    /* JADX INFO: renamed from: O.m$b */
    /* JADX INFO: compiled from: CameraCaptureCallbacks.java */
    public static final class b extends AbstractC0961l {
        @Override // O.AbstractC0961l
        public final void b(int i10, InterfaceC0963n interfaceC0963n) {
        }

        @Override // O.AbstractC0961l
        public final void c(int i10, CameraCaptureFailure cameraCaptureFailure) {
        }

        @Override // O.AbstractC0961l
        public final void e(int i10) {
        }
    }

    private C0962m() {
    }

    public static AbstractC0961l a(AbstractC0961l... abstractC0961lArr) {
        List listAsList = Arrays.asList(abstractC0961lArr);
        if (listAsList.isEmpty()) {
            return new b();
        }
        return listAsList.size() == 1 ? (AbstractC0961l) listAsList.get(0) : new a(listAsList);
    }
}
