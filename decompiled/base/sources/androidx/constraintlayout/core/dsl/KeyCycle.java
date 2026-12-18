package androidx.constraintlayout.core.dsl;

/* loaded from: classes.dex */
public class KeyCycle extends KeyAttribute {
    private float mWaveOffset;
    private float mWavePeriod;
    private float mWavePhase;
    private Wave mWaveShape;

    /* loaded from: classes.dex */
    public enum Wave {
        SIN,
        SQUARE,
        TRIANGLE,
        SAW,
        REVERSE_SAW,
        COS
    }

    public Wave getShape() {
        return this.mWaveShape;
    }

    public void setShape(Wave wave) {
        this.mWaveShape = wave;
    }

    public float getPeriod() {
        return this.mWavePeriod;
    }

    public void setPeriod(float f) {
        this.mWavePeriod = f;
    }

    public float getOffset() {
        return this.mWaveOffset;
    }

    public void setOffset(float f) {
        this.mWaveOffset = f;
    }

    public float getPhase() {
        return this.mWavePhase;
    }

    public void setPhase(float f) {
        this.mWavePhase = f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.core.dsl.KeyAttribute
    public void attributesToString(StringBuilder sb) {
        super.attributesToString(sb);
        if (this.mWaveShape != null) {
            sb.append("shape:'");
            sb.append(this.mWaveShape);
            sb.append("',\n");
        }
        append(sb, "period", this.mWavePeriod);
        append(sb, "offset", this.mWaveOffset);
        append(sb, "phase", this.mWavePhase);
    }
}
