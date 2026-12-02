package com.swmansion.reanimated.nodes;

import android.graphics.PointF;
import com.facebook.react.bridge.ReadableMap;
import com.swmansion.reanimated.MapUtils;
import com.swmansion.reanimated.NodesManager;

/* loaded from: classes2.dex */
public class BezierNode extends Node {
    private final int mInputID;
    private final CubicBezierInterpolator mInterpolator;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class CubicBezierInterpolator {
        protected PointF a;
        protected PointF b;
        protected PointF c;
        protected PointF end;
        protected PointF start;

        public CubicBezierInterpolator(PointF start, PointF end) {
            this.a = new PointF();
            this.b = new PointF();
            this.c = new PointF();
            this.start = start;
            this.end = end;
        }

        public CubicBezierInterpolator(float startX, float startY, float endX, float endY) {
            this(new PointF(startX, startY), new PointF(endX, endY));
        }

        public float getInterpolation(float time) {
            return getBezierCoordinateY(getXForTime(time));
        }

        protected float getBezierCoordinateY(float time) {
            this.c.y = this.start.y * 3.0f;
            this.b.y = ((this.end.y - this.start.y) * 3.0f) - this.c.y;
            this.a.y = (1.0f - this.c.y) - this.b.y;
            return time * (this.c.y + ((this.b.y + (this.a.y * time)) * time));
        }

        protected float getXForTime(float time) {
            float f = time;
            for (int i = 1; i < 14; i++) {
                float bezierCoordinateX = getBezierCoordinateX(f) - time;
                if (Math.abs(bezierCoordinateX) < 0.001d) {
                    break;
                }
                f -= bezierCoordinateX / getXDerivate(f);
            }
            return f;
        }

        private float getXDerivate(float t) {
            return this.c.x + (t * ((this.b.x * 2.0f) + (this.a.x * 3.0f * t)));
        }

        private float getBezierCoordinateX(float time) {
            this.c.x = this.start.x * 3.0f;
            this.b.x = ((this.end.x - this.start.x) * 3.0f) - this.c.x;
            this.a.x = (1.0f - this.c.x) - this.b.x;
            return time * (this.c.x + ((this.b.x + (this.a.x * time)) * time));
        }
    }

    public BezierNode(int nodeID, ReadableMap config, NodesManager nodesManager) {
        super(nodeID, config, nodesManager);
        this.mInputID = MapUtils.getInt(config, "input", "Reanimated: Argument passed to bezier node is either of wrong type or is missing.");
        this.mInterpolator = new CubicBezierInterpolator((float) config.getDouble("mX1"), (float) config.getDouble("mY1"), (float) config.getDouble("mX2"), (float) config.getDouble("mY2"));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.swmansion.reanimated.nodes.Node
    public Double evaluate() {
        return Double.valueOf(this.mInterpolator.getInterpolation(((Double) this.mNodesManager.getNodeValue(this.mInputID)).floatValue()));
    }
}
