package com.swmansion.reanimated.nodes;

import com.facebook.react.bridge.ReadableMap;
import com.swmansion.reanimated.MapUtils;
import com.swmansion.reanimated.NodesManager;

/* loaded from: classes2.dex */
public abstract class ClockOpNode extends Node {
    private int clockID;

    protected abstract Double eval(Node clock);

    /* loaded from: classes2.dex */
    public static class ClockStartNode extends ClockOpNode {
        @Override // com.swmansion.reanimated.nodes.ClockOpNode, com.swmansion.reanimated.nodes.Node
        protected /* bridge */ /* synthetic */ Object evaluate() {
            return super.evaluate();
        }

        public ClockStartNode(int nodeID, ReadableMap config, NodesManager nodesManager) {
            super(nodeID, config, nodesManager);
        }

        @Override // com.swmansion.reanimated.nodes.ClockOpNode
        protected Double eval(Node clock) {
            if (clock instanceof ParamNode) {
                ((ParamNode) clock).start();
            } else {
                ((ClockNode) clock).start();
            }
            return ZERO;
        }
    }

    /* loaded from: classes2.dex */
    public static class ClockStopNode extends ClockOpNode {
        @Override // com.swmansion.reanimated.nodes.ClockOpNode, com.swmansion.reanimated.nodes.Node
        protected /* bridge */ /* synthetic */ Object evaluate() {
            return super.evaluate();
        }

        public ClockStopNode(int nodeID, ReadableMap config, NodesManager nodesManager) {
            super(nodeID, config, nodesManager);
        }

        @Override // com.swmansion.reanimated.nodes.ClockOpNode
        protected Double eval(Node clock) {
            if (clock instanceof ParamNode) {
                ((ParamNode) clock).stop();
            } else {
                ((ClockNode) clock).stop();
            }
            return ZERO;
        }
    }

    /* loaded from: classes2.dex */
    public static class ClockTestNode extends ClockOpNode {
        @Override // com.swmansion.reanimated.nodes.ClockOpNode, com.swmansion.reanimated.nodes.Node
        protected /* bridge */ /* synthetic */ Object evaluate() {
            return super.evaluate();
        }

        public ClockTestNode(int nodeID, ReadableMap config, NodesManager nodesManager) {
            super(nodeID, config, nodesManager);
        }

        @Override // com.swmansion.reanimated.nodes.ClockOpNode
        protected Double eval(Node clock) {
            if (clock instanceof ParamNode) {
                return Double.valueOf(((ParamNode) clock).isRunning() ? 1.0d : 0.0d);
            }
            return Double.valueOf(((ClockNode) clock).isRunning ? 1.0d : 0.0d);
        }
    }

    public ClockOpNode(int nodeID, ReadableMap config, NodesManager nodesManager) {
        super(nodeID, config, nodesManager);
        this.clockID = MapUtils.getInt(config, "clock", "Reanimated: Argument passed to clock node is either of wrong type or is missing.");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.swmansion.reanimated.nodes.Node
    public Double evaluate() {
        return eval(this.mNodesManager.findNodeById(this.clockID, Node.class));
    }
}
