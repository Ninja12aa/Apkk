package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.m;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.commons.io.IOUtils;

/* loaded from: classes.dex */
public class q extends m {

    /* renamed from: c, reason: collision with root package name */
    int f4774c;

    /* renamed from: a, reason: collision with root package name */
    private ArrayList f4772a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private boolean f4773b = true;

    /* renamed from: d, reason: collision with root package name */
    boolean f4775d = false;

    /* renamed from: e, reason: collision with root package name */
    private int f4776e = 0;

    class a extends n {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f4777a;

        a(m mVar) {
            this.f4777a = mVar;
        }

        @Override // androidx.transition.m.g
        public void onTransitionEnd(m mVar) {
            this.f4777a.runAnimators();
            mVar.removeListener(this);
        }
    }

    static class b extends n {

        /* renamed from: a, reason: collision with root package name */
        q f4779a;

        b(q qVar) {
            this.f4779a = qVar;
        }

        @Override // androidx.transition.m.g
        public void onTransitionEnd(m mVar) {
            q qVar = this.f4779a;
            int i10 = qVar.f4774c - 1;
            qVar.f4774c = i10;
            if (i10 == 0) {
                qVar.f4775d = false;
                qVar.end();
            }
            mVar.removeListener(this);
        }

        @Override // androidx.transition.n, androidx.transition.m.g
        public void onTransitionStart(m mVar) {
            q qVar = this.f4779a;
            if (qVar.f4775d) {
                return;
            }
            qVar.start();
            this.f4779a.f4775d = true;
        }
    }

    private void L() {
        b bVar = new b(this);
        Iterator it = this.f4772a.iterator();
        while (it.hasNext()) {
            ((m) it.next()).addListener(bVar);
        }
        this.f4774c = this.f4772a.size();
    }

    private void x(m mVar) {
        this.f4772a.add(mVar);
        mVar.mParent = this;
    }

    @Override // androidx.transition.m
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public q removeListener(m.g gVar) {
        return (q) super.removeListener(gVar);
    }

    @Override // androidx.transition.m
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public q removeTarget(int i10) {
        for (int i11 = 0; i11 < this.f4772a.size(); i11++) {
            ((m) this.f4772a.get(i11)).removeTarget(i10);
        }
        return (q) super.removeTarget(i10);
    }

    @Override // androidx.transition.m
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public q removeTarget(View view) {
        for (int i10 = 0; i10 < this.f4772a.size(); i10++) {
            ((m) this.f4772a.get(i10)).removeTarget(view);
        }
        return (q) super.removeTarget(view);
    }

    @Override // androidx.transition.m
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public q removeTarget(Class cls) {
        for (int i10 = 0; i10 < this.f4772a.size(); i10++) {
            ((m) this.f4772a.get(i10)).removeTarget((Class<?>) cls);
        }
        return (q) super.removeTarget((Class<?>) cls);
    }

    @Override // androidx.transition.m
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public q removeTarget(String str) {
        for (int i10 = 0; i10 < this.f4772a.size(); i10++) {
            ((m) this.f4772a.get(i10)).removeTarget(str);
        }
        return (q) super.removeTarget(str);
    }

    public q F(m mVar) {
        this.f4772a.remove(mVar);
        mVar.mParent = null;
        return this;
    }

    @Override // androidx.transition.m
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    public q setDuration(long j10) {
        ArrayList arrayList;
        super.setDuration(j10);
        if (this.mDuration >= 0 && (arrayList = this.f4772a) != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((m) this.f4772a.get(i10)).setDuration(j10);
            }
        }
        return this;
    }

    @Override // androidx.transition.m
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public q setInterpolator(TimeInterpolator timeInterpolator) {
        this.f4776e |= 1;
        ArrayList arrayList = this.f4772a;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((m) this.f4772a.get(i10)).setInterpolator(timeInterpolator);
            }
        }
        return (q) super.setInterpolator(timeInterpolator);
    }

    public q I(int i10) {
        if (i10 == 0) {
            this.f4773b = true;
        } else {
            if (i10 != 1) {
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i10);
            }
            this.f4773b = false;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.transition.m
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public q setSceneRoot(ViewGroup viewGroup) {
        super.setSceneRoot(viewGroup);
        int size = this.f4772a.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((m) this.f4772a.get(i10)).setSceneRoot(viewGroup);
        }
        return this;
    }

    @Override // androidx.transition.m
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public q setStartDelay(long j10) {
        return (q) super.setStartDelay(j10);
    }

    @Override // androidx.transition.m
    protected void cancel() {
        super.cancel();
        int size = this.f4772a.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((m) this.f4772a.get(i10)).cancel();
        }
    }

    @Override // androidx.transition.m
    public void captureEndValues(t tVar) {
        if (isValidTarget(tVar.f4784b)) {
            Iterator it = this.f4772a.iterator();
            while (it.hasNext()) {
                m mVar = (m) it.next();
                if (mVar.isValidTarget(tVar.f4784b)) {
                    mVar.captureEndValues(tVar);
                    tVar.f4785c.add(mVar);
                }
            }
        }
    }

    @Override // androidx.transition.m
    void capturePropagationValues(t tVar) {
        super.capturePropagationValues(tVar);
        int size = this.f4772a.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((m) this.f4772a.get(i10)).capturePropagationValues(tVar);
        }
    }

    @Override // androidx.transition.m
    public void captureStartValues(t tVar) {
        if (isValidTarget(tVar.f4784b)) {
            Iterator it = this.f4772a.iterator();
            while (it.hasNext()) {
                m mVar = (m) it.next();
                if (mVar.isValidTarget(tVar.f4784b)) {
                    mVar.captureStartValues(tVar);
                    tVar.f4785c.add(mVar);
                }
            }
        }
    }

    @Override // androidx.transition.m
    /* renamed from: clone */
    public m mo0clone() {
        q qVar = (q) super.mo0clone();
        qVar.f4772a = new ArrayList();
        int size = this.f4772a.size();
        for (int i10 = 0; i10 < size; i10++) {
            qVar.x(((m) this.f4772a.get(i10)).mo0clone());
        }
        return qVar;
    }

    @Override // androidx.transition.m
    protected void createAnimators(ViewGroup viewGroup, u uVar, u uVar2, ArrayList arrayList, ArrayList arrayList2) {
        long startDelay = getStartDelay();
        int size = this.f4772a.size();
        for (int i10 = 0; i10 < size; i10++) {
            m mVar = (m) this.f4772a.get(i10);
            if (startDelay > 0 && (this.f4773b || i10 == 0)) {
                long startDelay2 = mVar.getStartDelay();
                if (startDelay2 > 0) {
                    mVar.setStartDelay(startDelay2 + startDelay);
                } else {
                    mVar.setStartDelay(startDelay);
                }
            }
            mVar.createAnimators(viewGroup, uVar, uVar2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.m
    public m excludeTarget(int i10, boolean z10) {
        for (int i11 = 0; i11 < this.f4772a.size(); i11++) {
            ((m) this.f4772a.get(i11)).excludeTarget(i10, z10);
        }
        return super.excludeTarget(i10, z10);
    }

    @Override // androidx.transition.m
    void forceToEnd(ViewGroup viewGroup) {
        super.forceToEnd(viewGroup);
        int size = this.f4772a.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((m) this.f4772a.get(i10)).forceToEnd(viewGroup);
        }
    }

    @Override // androidx.transition.m
    public void pause(View view) {
        super.pause(view);
        int size = this.f4772a.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((m) this.f4772a.get(i10)).pause(view);
        }
    }

    @Override // androidx.transition.m
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public q addListener(m.g gVar) {
        return (q) super.addListener(gVar);
    }

    @Override // androidx.transition.m
    public void resume(View view) {
        super.resume(view);
        int size = this.f4772a.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((m) this.f4772a.get(i10)).resume(view);
        }
    }

    @Override // androidx.transition.m
    protected void runAnimators() {
        if (this.f4772a.isEmpty()) {
            start();
            end();
            return;
        }
        L();
        if (this.f4773b) {
            Iterator it = this.f4772a.iterator();
            while (it.hasNext()) {
                ((m) it.next()).runAnimators();
            }
            return;
        }
        for (int i10 = 1; i10 < this.f4772a.size(); i10++) {
            ((m) this.f4772a.get(i10 - 1)).addListener(new a((m) this.f4772a.get(i10)));
        }
        m mVar = (m) this.f4772a.get(0);
        if (mVar != null) {
            mVar.runAnimators();
        }
    }

    @Override // androidx.transition.m
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public q addTarget(int i10) {
        for (int i11 = 0; i11 < this.f4772a.size(); i11++) {
            ((m) this.f4772a.get(i11)).addTarget(i10);
        }
        return (q) super.addTarget(i10);
    }

    @Override // androidx.transition.m
    void setCanRemoveViews(boolean z10) {
        super.setCanRemoveViews(z10);
        int size = this.f4772a.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((m) this.f4772a.get(i10)).setCanRemoveViews(z10);
        }
    }

    @Override // androidx.transition.m
    public void setEpicenterCallback(m.f fVar) {
        super.setEpicenterCallback(fVar);
        this.f4776e |= 8;
        int size = this.f4772a.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((m) this.f4772a.get(i10)).setEpicenterCallback(fVar);
        }
    }

    @Override // androidx.transition.m
    public void setPathMotion(g gVar) {
        super.setPathMotion(gVar);
        this.f4776e |= 4;
        if (this.f4772a != null) {
            for (int i10 = 0; i10 < this.f4772a.size(); i10++) {
                ((m) this.f4772a.get(i10)).setPathMotion(gVar);
            }
        }
    }

    @Override // androidx.transition.m
    public void setPropagation(p pVar) {
        super.setPropagation(pVar);
        this.f4776e |= 2;
        int size = this.f4772a.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((m) this.f4772a.get(i10)).setPropagation(pVar);
        }
    }

    @Override // androidx.transition.m
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public q addTarget(View view) {
        for (int i10 = 0; i10 < this.f4772a.size(); i10++) {
            ((m) this.f4772a.get(i10)).addTarget(view);
        }
        return (q) super.addTarget(view);
    }

    @Override // androidx.transition.m
    String toString(String str) {
        String mVar = super.toString(str);
        for (int i10 = 0; i10 < this.f4772a.size(); i10++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(mVar);
            sb2.append(IOUtils.LINE_SEPARATOR_UNIX);
            sb2.append(((m) this.f4772a.get(i10)).toString(str + "  "));
            mVar = sb2.toString();
        }
        return mVar;
    }

    @Override // androidx.transition.m
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public q addTarget(Class cls) {
        for (int i10 = 0; i10 < this.f4772a.size(); i10++) {
            ((m) this.f4772a.get(i10)).addTarget((Class<?>) cls);
        }
        return (q) super.addTarget((Class<?>) cls);
    }

    @Override // androidx.transition.m
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public q addTarget(String str) {
        for (int i10 = 0; i10 < this.f4772a.size(); i10++) {
            ((m) this.f4772a.get(i10)).addTarget(str);
        }
        return (q) super.addTarget(str);
    }

    public q w(m mVar) {
        x(mVar);
        long j10 = this.mDuration;
        if (j10 >= 0) {
            mVar.setDuration(j10);
        }
        if ((this.f4776e & 1) != 0) {
            mVar.setInterpolator(getInterpolator());
        }
        if ((this.f4776e & 2) != 0) {
            getPropagation();
            mVar.setPropagation(null);
        }
        if ((this.f4776e & 4) != 0) {
            mVar.setPathMotion(getPathMotion());
        }
        if ((this.f4776e & 8) != 0) {
            mVar.setEpicenterCallback(getEpicenterCallback());
        }
        return this;
    }

    public m y(int i10) {
        if (i10 < 0 || i10 >= this.f4772a.size()) {
            return null;
        }
        return (m) this.f4772a.get(i10);
    }

    public int z() {
        return this.f4772a.size();
    }

    @Override // androidx.transition.m
    public m excludeTarget(View view, boolean z10) {
        for (int i10 = 0; i10 < this.f4772a.size(); i10++) {
            ((m) this.f4772a.get(i10)).excludeTarget(view, z10);
        }
        return super.excludeTarget(view, z10);
    }

    @Override // androidx.transition.m
    public m excludeTarget(Class cls, boolean z10) {
        for (int i10 = 0; i10 < this.f4772a.size(); i10++) {
            ((m) this.f4772a.get(i10)).excludeTarget((Class<?>) cls, z10);
        }
        return super.excludeTarget((Class<?>) cls, z10);
    }

    @Override // androidx.transition.m
    public m excludeTarget(String str, boolean z10) {
        for (int i10 = 0; i10 < this.f4772a.size(); i10++) {
            ((m) this.f4772a.get(i10)).excludeTarget(str, z10);
        }
        return super.excludeTarget(str, z10);
    }
}
